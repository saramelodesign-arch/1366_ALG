package fichaPratica02;

import java.util.Scanner;

public class Ex13 {
    static void main() {

        // Importar Scanner + Leitura do teclado
        Scanner sc = new Scanner(System.in);

        // Declarar as variaveis
        int horas, minutos;
        String periodo;

        // Ler horas
        System.out.print("Introduza horas(0-23):  ");
        horas = sc.nextInt();

        // Ler minutos
        System.out.print("Introduza minutos (0-59):  ");
        minutos = sc.nextInt();

        // Definir AM ou PM
        if (horas < 12) {
            periodo = "AM";
        } else {
            periodo = "PM";
        }

        // Converter horas para formato 12h
        if (horas == 0) {
            horas = 12; // Meia noite - 12 AM
        } else if (horas > 12) {
            horas = horas -12;
        }

// Mostrar resultado com 2 diditos nos minutos
        System.out.printf("%d:%02d %s\n", horas, minutos, periodo);


    }
}