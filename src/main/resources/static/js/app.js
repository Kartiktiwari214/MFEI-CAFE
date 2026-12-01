(function () {
    'use strict';

    function getCsrfHeaders() {
        const tokenMeta = document.querySelector('meta[name="_csrf"]');
        const headerMeta = document.querySelector('meta[name="_csrf_header"]');
        const headers = { 'X-Requested-With': 'XMLHttpRequest' };
        if (tokenMeta && headerMeta) {
            headers[headerMeta.getAttribute('content')] = tokenMeta.getAttribute('content');
        }
        return headers;
    }

    function showToast(message) {
        const toastEl = document.getElementById('mfeoCartToast');
        const toastBody = document.getElementById('mfeoCartToastBody');
        if (!toastEl || !toastBody || typeof bootstrap === 'undefined') {
            return;
        }
        toastBody.textContent = message;
        const toast = bootstrap.Toast.getOrCreateInstance(toastEl, { delay: 2800 });
        toast.show();
    }

    function updateCartBadge(count) {
        document.querySelectorAll('.js-cart-count').forEach(function (badge) {
            badge.textContent = String(count);
            badge.classList.toggle('d-none', count <= 0);
        });
    }

    document.addEventListener('submit', async function (event) {
        const form = event.target;
        if (!form.classList.contains('js-add-to-cart-form')) {
            return;
        }

        event.preventDefault();
        const submitBtn = form.querySelector('button[type="submit"]');
        const originalHtml = submitBtn ? submitBtn.innerHTML : '';
        if (submitBtn) {
            submitBtn.disabled = true;
            submitBtn.innerHTML = '<span class="spinner-border spinner-border-sm me-1" aria-hidden="true"></span>Adding...';
        }

        try {
            const formData = new FormData(form);
            const returnUrlField = form.querySelector('input[name="returnUrl"]');
            if (returnUrlField && !returnUrlField.value) {
                returnUrlField.value = window.location.pathname + window.location.search + window.location.hash;
            }

            const response = await fetch(form.action, {
                method: 'POST',
                headers: getCsrfHeaders(),
                body: new URLSearchParams(formData)
            });

            const data = await response.json();

            if (response.status === 401 && data.redirectUrl) {
                window.location.href = data.redirectUrl;
                return;
            }

            if (!response.ok) {
                showToast(data.message || 'Could not add item to cart.');
                return;
            }

            updateCartBadge(data.cartCount || 0);
            showToast(data.message || 'Item added to cart.');
        } catch (err) {
            form.submit();
        } finally {
            if (submitBtn) {
                submitBtn.disabled = false;
                submitBtn.innerHTML = originalHtml;
            }
        }
    });
})();
