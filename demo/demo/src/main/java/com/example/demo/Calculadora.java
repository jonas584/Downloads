package com.example.demo;

public class Calculadora {
    public int somar(int a, int b){
        return a + b;
    }
}
 class TesteCalculadora{
    public static void  main(String[]args){
        Calculadora calc = new Calculadora();
        if (calc.somar(2,3) == 5) {
            System.out.println("teste passsou");

        }else{
            System.out.println("teste falhou");
        }
    }
}
