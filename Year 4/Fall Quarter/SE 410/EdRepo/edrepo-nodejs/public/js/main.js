// Main JavaScript for EdRepo

document.addEventListener('DOMContentLoaded', function() {

    // Auto-hide alerts after 5 seconds
    const alerts = document.querySelectorAll('.alert:not(.alert-permanent)');
    alerts.forEach(alert => {
        setTimeout(() => {
            alert.style.opacity = '0';
            setTimeout(() => {
                alert.remove();
            }, 300);
        }, 5000);
    });

    // Form validation helpers
    const forms = document.querySelectorAll('form[data-validate]');
    forms.forEach(form => {
        form.addEventListener('submit', function(e) {
            if (!form.checkValidity()) {
                e.preventDefault();
                e.stopPropagation();
            }
            form.classList.add('was-validated');
        });
    });

    // File upload drag and drop
    const fileUploadAreas = document.querySelectorAll('.file-upload-area');
    fileUploadAreas.forEach(area => {
        const input = area.querySelector('input[type="file"]');

        area.addEventListener('dragover', (e) => {
            e.preventDefault();
            area.classList.add('dragover');
        });

        area.addEventListener('dragleave', () => {
            area.classList.remove('dragover');
        });

        area.addEventListener('drop', (e) => {
            e.preventDefault();
            area.classList.remove('dragover');

            if (input && e.dataTransfer.files.length) {
                input.files = e.dataTransfer.files;
                // Trigger change event
                input.dispatchEvent(new Event('change', { bubbles: true }));
            }
        });

        area.addEventListener('click', () => {
            if (input) input.click();
        });
    });

    // Confirmation dialogs
    const confirmButtons = document.querySelectorAll('[data-confirm]');
    confirmButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            const message = button.dataset.confirm || 'Are you sure?';
            if (!confirm(message)) {
                e.preventDefault();
            }
        });
    });

    // Loading states for forms
    const loadingForms = document.querySelectorAll('form[data-loading]');
    loadingForms.forEach(form => {
        form.addEventListener('submit', function() {
            const submitBtn = form.querySelector('[type="submit"]');
            if (submitBtn) {
                submitBtn.disabled = true;
                submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>Processing...';
            }
            form.classList.add('loading');
        });
    });

    // Search functionality
    const searchForms = document.querySelectorAll('form[role="search"]');
    searchForms.forEach(form => {
        const input = form.querySelector('input[type="search"]');
        if (input) {
            // Auto-submit after typing stops
            let searchTimeout;
            input.addEventListener('input', function() {
                clearTimeout(searchTimeout);
                searchTimeout = setTimeout(() => {
                    if (input.value.length >= 3 || input.value.length === 0) {
                        form.submit();
                    }
                }, 500);
            });
        }
    });

    // Module relationship management
    const relationshipForms = document.querySelectorAll('.relationship-form');
    relationshipForms.forEach(form => {
        const select = form.querySelector('select[name="moduleId"]');
        const typeSelect = form.querySelector('select[name="type"]');

        if (select && typeSelect) {
            // Update form action based on relationship type
            typeSelect.addEventListener('change', function() {
                const formAction = form.dataset.baseAction || form.action;
                form.action = formAction.replace(/\/[^\/]*$/, '/' + this.value);
            });
        }
    });

    // Repository tree functionality
    const treeTriggers = document.querySelectorAll('.tree-toggle');
    treeTriggers.forEach(trigger => {
        trigger.addEventListener('click', function(e) {
            e.preventDefault();
            const target = document.querySelector(trigger.dataset.target);
            if (target) {
                target.style.display = target.style.display === 'none' ? 'block' : 'none';
                trigger.querySelector('i').classList.toggle('fa-folder');
                trigger.querySelector('i').classList.toggle('fa-folder-open');
            }
        });
    });
});

// Utility functions
window.EdRepo = {

    // Show toast notification
    showToast: function(message, type = 'info') {
        const toast = document.createElement('div');
        toast.className = `alert alert-${type} alert-dismissible fade show position-fixed`;
        toast.style.top = '20px';
        toast.style.right = '20px';
        toast.style.zIndex = '9999';
        toast.innerHTML = `
            ${message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        `;
        document.body.appendChild(toast);

        // Auto remove after 5 seconds
        setTimeout(() => {
            toast.remove();
        }, 5000);
    },

    // AJAX form submission
    submitForm: function(form, successCallback) {
        const formData = new FormData(form);

        fetch(form.action, {
            method: form.method || 'POST',
            body: formData,
            headers: {
                'X-Requested-With': 'XMLHttpRequest'
            }
        })
        .then(response => response.json())
        .then(data => {
            if (data.success) {
                if (successCallback) successCallback(data);
                this.showToast(data.message || 'Operation completed successfully', 'success');
            } else {
                this.showToast(data.message || 'An error occurred', 'danger');
            }
        })
        .catch(error => {
            console.error('Form submission error:', error);
            this.showToast('An unexpected error occurred', 'danger');
        });
    },

    // Format file size
    formatFileSize: function(bytes) {
        if (bytes === 0) return '0 Bytes';
        const k = 1024;
        const sizes = ['Bytes', 'KB', 'MB', 'GB'];
        const i = Math.floor(Math.log(bytes) / Math.log(k));
        return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i];
    }
};