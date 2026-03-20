// ============================================
// CompanyWebsite – Admin JS
// ============================================

document.addEventListener('DOMContentLoaded', function () {

    // Auto-dismiss flash alerts after 4 seconds
    setTimeout(() => {
        document.querySelectorAll('.alert-dismissible').forEach(el => {
            try {
                bootstrap.Alert.getOrCreateInstance(el).close();
            } catch (e) {}
        });
    }, 4000);

    // Confirm delete actions
    document.querySelectorAll('[data-confirm]').forEach(el => {
        el.addEventListener('click', function (e) {
            if (!confirm(this.dataset.confirm)) {
                e.preventDefault();
            }
        });
    });

    // Tooltip initialization
    document.querySelectorAll('[data-bs-toggle="tooltip"]').forEach(el => {
        new bootstrap.Tooltip(el);
    });
});
