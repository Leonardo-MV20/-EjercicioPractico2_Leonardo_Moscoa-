document.addEventListener('DOMContentLoaded', function () {

    const confirmModal = document.getElementById('confirmModal');
    if (confirmModal) {
        confirmModal.addEventListener('show.bs.modal', function (event) {
            const button = event.relatedTarget;
            document.getElementById('modalId').value = button.getAttribute('data-bs-id');
            document.getElementById('modalDescripcion').textContent = button.getAttribute('data-bs-descripcion');
        });
    }

    const confirmModalRol = document.getElementById('confirmModalRol');
    if (confirmModalRol) {
        confirmModalRol.addEventListener('show.bs.modal', function (event) {
            const button = event.relatedTarget;
            document.getElementById('modalIdRol').value = button.getAttribute('data-bs-id');
            document.getElementById('modalDescripcionRol').textContent = button.getAttribute('data-bs-descripcion');
        });
    }

    const confirmModalEvento = document.getElementById('confirmModalEvento');
    if (confirmModalEvento) {
        confirmModalEvento.addEventListener('show.bs.modal', function (event) {
            const button = event.relatedTarget;
            document.getElementById('modalIdEvento').value = button.getAttribute('data-bs-id');
            document.getElementById('modalDescripcionEvento').textContent = button.getAttribute('data-bs-descripcion');
        });
    }
});

// Para quitar toast
setTimeout(() => {
    document.querySelectorAll('.toast').forEach(t => t.classList.remove('show'));
}, 4000);