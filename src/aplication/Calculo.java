package aplication;

import java.util.Locale;
import java.util.Scanner;

public class Calculo {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Bem Vindo ao Sistema de calculo de formas geometricas");
		System.out.println("Me informe 3 valores e descubra o resultados");
		double pi = 3.14159;
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		double c = sc.nextDouble();

		double area = a * c / 2;
		double raio = c * c * pi;
		double trapezio = (a + b) * c / 2.0;
		double quadrado = b * b;
		double retangulo = a * b;
		System.out.printf("Calculo area de um triangulo retangulo: %.3f%n", area);
		System.out.printf("Calculo area do circulo do raio: %.3f%n", raio);
		System.out.printf("Calculo area do trapezio: %.3f%n", trapezio);
		System.out.printf("Calculo area do quadrado: %.3f%n", quadrado);
		System.out.printf("Calculo area do retangulo: %.3f%n", retangulo);

		sc.close();
	}

}
