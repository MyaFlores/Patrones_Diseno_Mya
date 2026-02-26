import { UsuarioBuilder }
from "./UsuarioBuilder.js";
var mainContent =
document.getElementById("main-content");

window.mostrarFormularioA=function(){
    let builder=
    new UsuarioBuilder();
    let html=
    builder
    .addTitulo()
    .addNombre()
    .addApellidos()
    .addCorreo()
    .addBoton("Mostrar otro")
    .build();
    mainContent.innerHTML=
    html;
}

window.mostrarFormularioB=function(){
    let builder=
    new UsuarioBuilder();
    let html= builder
    .addTitulo()
    .addNombre()
    .addApellidos()
    .addTelefono()
    .addCorreo()
    .addDomicilio()
    .addDropdown()
    .addBoton("Crear y acceder")
    .build();
    mainContent.innerHTML= html;
}

mostrarFormularioB();