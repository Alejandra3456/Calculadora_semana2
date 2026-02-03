/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadora;

/**
 *
 * @author Usuario
 */
public class calculadora {
   //colocamos las tres variables para hacer funcionar la calculadora (#1 #2 y operador) 
    int number1;
    int number2;
    String operator;
    

    //transferimos los datos del usuario al objeto
    public calculadora(int first, int second, String operador) {
        this.number1 = first;
        this.number2 = second;
        this.operator = operador;
    }

    public double calcular() {
        if (this.operator == null) {
            throw new IllegalArgumentException("Operación no especificada.");
        }

        switch (this.operator) {
            case "+":
                return this.number1 + this.number2;
            case "-":
                return this.number1 - this.number2;
            case "x":
                return this.number1 * this.number2;
            case "/":
                if (this.number2 == 0) {
                    throw new ArithmeticException("No se puede dividir entre cero.");
                }
                return this.number1 / this.number2;
            default:
                throw new IllegalArgumentException("Operación inválida: " + this.operator);
        }
    }
    
    public String EntregarRespuesta(){
         return "el resultado de la operacion: " +  this.number1 + " " + this.operator 
                 + " " + this.number2 + " = " + calcular(); 
    } 
}
