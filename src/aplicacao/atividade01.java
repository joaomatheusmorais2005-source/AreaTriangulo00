package aplicacao;

import java.util.Locale;
import java.util.Scanner;
import entidades.Triangulo;

public class Programa {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Triangulo trianguloX = new Triangulo();
        Triangulo trianguloY = new Triangulo();
        Triangulo trianguloZ = new Triangulo();

        System.out.println("Digite as medidas do triângulo X:");
        trianguloX.a = sc.nextDouble();
        trianguloX.b = sc.nextDouble();
        trianguloX.c = sc.nextDouble();

        System.out.println("Digite as medidas do triângulo Y:");
        trianguloY.a = sc.nextDouble();
        trianguloY.b = sc.nextDouble();
        trianguloY.c = sc.nextDouble();

        System.out.println("Digite as medidas do triângulo Z:");
        trianguloZ.a = sc.nextDouble();
        trianguloZ.b = sc.nextDouble();
        trianguloZ.c = sc.nextDouble();

        double areaX = trianguloX.calcularArea();
        double areaY = trianguloY.calcularArea();
        double areaZ = trianguloZ.calcularArea();

        System.out.printf("Área do triângulo X: %.4f%n", areaX);
        System.out.printf("Área do triângulo Y: %.4f%n", areaY);
        System.out.printf("Área do triângulo Z: %.4f%n", areaZ);

        if (areaX > areaY && areaX > areaZ) {
            System.out.println("Maior área: X");
        } 
        else if (areaY > areaZ) {
            System.out.println("Maior área: Y");
        } 
        else {
            System.out.println("Maior área: Z");
        }

        sc.close();
    }
}