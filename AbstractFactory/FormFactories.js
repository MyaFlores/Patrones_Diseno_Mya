import { 
    DarkButton, DarkInput, LightButton, LightInput, 
    CyberButton, CyberInput, RetroButton, RetroInput 
} from './UIComponents.js';

// Fábrica Abstracta
class IFormFactory {
    createButton() { throw new Error("Método no implementado"); }
    createInput() { throw new Error("Método no implementado"); }
}

// Fábricas Concretas
export class DarkFormFactory extends IFormFactory {
    createButton() { return new DarkButton(); }
    createInput() { return new DarkInput(); }
}

export class LightFormFactory extends IFormFactory {
    createButton() { return new LightButton(); }
    createInput() { return new LightInput(); }
}

export class CyberFormFactory extends IFormFactory {
    createButton() { return new CyberButton(); }
    createInput() { return new CyberInput(); }
}

export class RetroFormFactory extends IFormFactory {
    createButton() { return new RetroButton(); }
    createInput() { return new RetroInput(); }
}