export class UsuarioBuilder{
    constructor(){
        this.html="";
    }

addTitulo(){
    this.html+=`
    <div class="row mb-4 text-center">
    <h2>Formulario de datos</h2>
    </div>
    `;
    return this;
}

addNombre(){
    this.html+=`
    <div class="mb-3">
    <label>Nombre(s)</label>
    <input type="text" class="form-control">
    </div>
    `;
    return this;
}

addApellidos(){
    this.html+=`
    <div class="mb-3">
    <label>Apellidos</label>
    <input type="text" class="form-control">
    </div>
    `;
    return this;
}

addTelefono(){
    this.html+=`
    <div class="mb-3">
    <label>Telefono</label>
    <input type="text" class="form-control">
    </div>
    `;
    return this;
}

addCorreo(){
    this.html+=`
    <div class="mb-3">
    <label>Correo Electrónico</label>
    <input type="text" class="form-control">
    </div>
    `;
    return this;
}

addDomicilio(){
    this.html+=`
    <div class="mb-3">
    <label>Domicilio</label>
    <input type="text" class="form-control">
    </div>
    `;
    return this;
}

addDropdown(){
    this.html+=`
    <div class="dropdown mt-3">
    <button class="btn btn-secondary dropdown-toggle" data-bs-toggle="dropdown">
    Dropdown button
    </button>
    <ul class="dropdown-menu">
    <li class="dropdown-item">
    Action
    </li>
    <li class="dropdown-item">
    Another action
    </li>
    <li class="dropdown-item">
    Something else
        </li>
    </ul>
    </div>
    `;
    return this;
}

addBoton(texto){
    this.html+=`
    <button class="btn btn-primary mt-3">
    ${texto}
    </button>
    `;
    return this;
}

build(){
    return this.html;
  } 
}