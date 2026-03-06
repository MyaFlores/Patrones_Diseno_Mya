document.addEventListener('DOMContentLoaded', () => {
    // Crear una instancia de la fábrica
    const factory = new MensajeFactory();
    
    // Función que ambos botones van a llamar
    function crearYMostrarMensaje(tipo) {
        try {
            // El factory method recibe el tipo de mensaje a crear
            const mensaje = factory.crearMensaje(tipo, obtenerMensajeParaTipo(tipo));
            mensaje.mostrar();
        } catch (error) {
            console.error('Error al crear el mensaje:', error);
        }
    }
    
    function obtenerMensajeParaTipo(tipo) {
        const mensajes = {
            toast: '¡Hello :D! este es un mensaje tipo Toast',
            alert: '¡Por aqui! este es un mensaje tipo Alert'
        };
        return mensajes[tipo] || 'Mensaje por defecto';
    }
    
    // Obtener los botones
    const btnToast = document.getElementById('btnToast');
    const btnAlert = document.getElementById('btnAlert');
    
    // Asignar eventos a los botones
    btnToast.addEventListener('click', () => {
        crearYMostrarMensaje('toast');
    });
    
    btnAlert.addEventListener('click', () => {
        crearYMostrarMensaje('alert');
    });
    
    console.log('Aplicación inicializada - Ambos botones usan el mismo método');
});