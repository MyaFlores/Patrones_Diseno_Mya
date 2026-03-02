import { DarkFormFactory, LightFormFactory, CyberFormFactory, RetroFormFactory } from './FormFactories.js';

const factories = {
    dark: new DarkFormFactory(),
    light: new LightFormFactory(),
    cyber: new CyberFormFactory(),
    retro: new RetroFormFactory()
};

const renderForm = (theme) => {
    const factory = factories[theme];
    const container = document.getElementById('form-container');
    
    // El cliente usa la fábrica para obtener componentes abstractos
    const input = factory.createInput();
    const button = factory.createButton();

    container.innerHTML = `
        <h3>Formulario ${theme.toUpperCase()}</h3>
        ${input.render()}
        ${button.render()}
    `;
};

// Eventos de botones en el HTML
document.querySelectorAll('.theme-btn').forEach(btn => {
    btn.addEventListener('click', (e) => renderForm(e.target.dataset.theme));
});