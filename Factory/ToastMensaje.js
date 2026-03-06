// ToastMensaje.js
class ToastMensaje {
    constructor(mensaje) {
        this.mensaje = mensaje;
        this.tipo = 'toast';
    }
    
    mostrar() {
        // Crear elemento toast de Bootstrap
        const toastContainer = document.querySelector('.toast-container');
        const toastId = 'toast-' + Date.now();
        
        const toastHtml = `
            <div id="${toastId}" class="toast align-items-center text-white bg-primary border-0" role="alert" aria-live="assertive" aria-atomic="true" data-bs-autohide="true" data-bs-delay="3000">
                <div class="d-flex">
                    <div class="toast-body">
                        <i class="bi bi-info-circle me-2"></i>
                        ${this.mensaje}
                    </div>
                    <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
                </div>
            </div>
        `;
        
        // Insertar el toast en el contenedor
        toastContainer.insertAdjacentHTML('beforeend', toastHtml);
        
        // Inicializar y mostrar el toast
        const toastElement = document.getElementById(toastId);
        const toast = new bootstrap.Toast(toastElement);
        toast.show();
        
        // Eliminar el toast después de que se oculte
        toastElement.addEventListener('hidden.bs.toast', () => {
            toastElement.remove();
        });
        
        console.log(`Toast creado: ${this.mensaje}`);
    }
}