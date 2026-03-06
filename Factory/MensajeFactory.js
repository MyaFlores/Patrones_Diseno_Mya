class MensajeFactory {
    // Este es el Factory Method 
    crearMensaje(tipo, contenido) {
        switch(tipo.toLowerCase()) {
            case 'toast':
                return new ToastMensaje(contenido);
            case 'alert':
                return new AlertMensaje(contenido);
            default:
                throw new Error(`Tipo de mensaje no soportado: ${tipo}`);
        }
    }
}