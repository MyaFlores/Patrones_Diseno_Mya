// Interfaces abstractas (Clases base)
class IButton {
    render() { throw new Error("Método render() debe ser implementado"); }
}

class IInput {
    render() { throw new Error("Método render() debe ser implementado"); }
}

// Productos Concretos: Botones
export class DarkButton extends IButton {
    render() { return `<button class="btn btn-dark">Enviar Oscuro</button>`; }
}
export class LightButton extends IButton {
    render() { return `<button class="btn btn-light">Enviar Claro</button>`; }
}
export class CyberButton extends IButton {
    render() { return `<button class="btn btn-cyber">Enviar Cyberpunk</button>`; }
}
export class RetroButton extends IButton {
    render() { return `<button class="btn btn-retro">ACEPTAR</button>`; }
}

// Productos Concretos: Inputs
export class DarkInput extends IInput {
    render() { return `<input type="text" class="in-dark" placeholder="Escribe en las sombras...">`; }
}
export class LightInput extends IInput {
    render() { return `<input type="text" class="in-light" placeholder="Escribe aquí...">`; }
}
export class CyberInput extends IInput {
    render() { return `<input type="text" class="in-cyber" placeholder="> Coloca un texto aquí...">`; }
}
export class RetroInput extends IInput {
    render() { return `<input type="text" class="in-retro" placeholder="Nombre completo:">`; }
}