package plExtraCondicionais;

import java.util.Scanner;

public class Ex02 { //PESO DA LUA
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double pesoTerra;
        double pesoLua;

        System.out.println("Introduza o peso (em Kg.):");
        pesoTerra = input.nextDouble();

        if (pesoTerra > 0) {
            pesoLua = pesoTerra * 0.16;
            System.out.println("Peso na Lua: " + pesoLua + " Kg.");
        } else {
            System.out.println("Peso inválido.");
        }

        input.close();
    }
}
