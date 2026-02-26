/*function saludar() {
    console.log("Hola Mundo");
}

function mainFunction(callback) {
    console.log("Saludo desde mainFunction");
    callback();
}

function fncConPara(a, b ,callback) {
   console.log(callback(a, b));
}

function suma (a, b){
    return a + b;
   
}

function suma(a, b) {
    return a + b;
}
mainFunction(saludar);
fncConPara(5, 10, suma);
mainFunction((numero=3) =>{ console.log(numero)});

var milista = ["patro", "gallina", "pollo", "gallo", "pato"];
milista.forEach((animal)=>{console.log(animal)});

export class Tarjeta{
constructor(){
this.titulo = "sin titulo";
   }
}
   

*/

/* Botones y sus funciones*/
const btnPrimary = document.getElementById("btn1");
btnPrimary.addEventListener("click", () => {console.log("Este es el boton azul")});

const btnSecondary = document.getElementById("btn2");
btnSecondary.addEventListener("click", () => {console.log("Este es el boton gris")});

const btnSuccess = document.getElementById("btn3");
btnSuccess.addEventListener("click", () => {console.log("Este es el boton verde")});

const btnDanger = document.getElementById("btn4");
btnDanger.addEventListener("click", () => {console.log("Este es el boton rojo")});

const btnWarning = document.getElementById("btn5");
btnWarning.addEventListener("click", () => {console.log("Este es el boton amarillo")});

const btnInfo = document.getElementById("btn6");
btnInfo.addEventListener("click", () => {console.log("Este es el boton celeste")});

const btnLight = document.getElementById("btn7");
btnLight.addEventListener("click", () => {console.log("Este es el boton blanco")});

const btnDark = document.getElementById("btn8");    
btnDark.addEventListener("click", () => {console.log("Este es el boton  negro")});
