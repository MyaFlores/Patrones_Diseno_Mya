// AlertMensaje.js
class AlertMensaje {
    constructor(mensaje) {
        this.mensaje = mensaje;
        this.tipo = 'alert';
    }
    
    mostrar() {
        // Crear elemento alert de Bootstrap
        const alertId = 'alert-' + Date.now();
        
        const alertHtml = `
            <div id="${alertId}" class="alert alert-success alert-dismissible fade show position-fixed top-0 start-50 translate-middle-x mt-3" role="alert" style="z-index: 1050; max-width: 400px;">
                <i class="bi bi-check-circle-fill me-2"></i>
                <strong>¡Éxito!</strong> ${this.mensaje}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        `;
        
        // Insertar el alert en el body
        document.body.insertAdjacentHTML('beforeend', alertHtml);
        
        // Eliminar el alert después de 3 segundos
        setTimeout(() => {
            const alertElement = document.getElementById(alertId);
            if (alertElement) {
                alertElement.remove();
            }
        }, 3000);
        
        console.log(`Alert creado: ${this.mensaje}`);
    }
}