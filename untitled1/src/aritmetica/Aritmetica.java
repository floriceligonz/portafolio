package aritmetica;

public class Aritmetica {
    int operando1;
    int operando2;

    public Aritmetica(int operando1, int operando2){
        this.operando1=operando1;
        this.operando2=operando2;

    }

    public void sumar(){
        int resultado= operando1 + operando1;
        System.out.println("resultado = " + resultado);
    }

    public void restar(){
        int resultado = operando1- operando2;
        System.out.println("resultado = " + resultado);
    }
    public void multiplicar(){
        int resultado = operando1 * operando2;
        System.out.println("resultado = " + resultado);
    }
    public void dividir(){
        int resultado = operando1/operando2;
        System.out.println("resultado = " + resultado);
    }



}
