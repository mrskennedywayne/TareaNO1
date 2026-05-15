/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareano1clase07052026;

import java.util.Scanner;

/**
 *
 * @author audri
 */
public class TareaNo1Clase07052026 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //1 - Hacer triangulo con base impar
        // 2- - Palabra al reves hacer que las posiciones se inviertan hacer contador de outofbounds xdd
        Scanner entrada = new Scanner(System.in);
        
        //NO.1 Hacer un triangulo equilatero
        System.out.print("Ingrese la altura del Triangulo: ");
        int altura = entrada.nextInt();
        int contadorLineas = 1;
        int contadorEspacios = contadorLineas;
        int contadorAsteriscos = 1;

        while (contadorLineas <= altura) {
            contadorEspacios = 1;

            while (contadorEspacios <= altura - contadorLineas) {
                System.out.print(" ");
                contadorEspacios++;
            }
            contadorAsteriscos = 1;
            while (contadorAsteriscos <= (2 * contadorLineas - 1)) { //aca multiplicas por 2 para obtener los numeros impares y restas menos 1 para lo mismo
                System.out.print("*");
                contadorAsteriscos++;
            }
            System.out.println(" ");
            contadorLineas++;
            
            // COMENTAR EL PRIMER EJERCICIO PARA PODER CORRER EL SEGUNDO! Y VICEVERSA! SI NO, SE IRA FORMANDO EL TRIANGULO POCO A POCO!!!!!!!
            
            
            // NO.2 Invertir palabras/Forma NO.3
            System.out.println("Ingrese una palabrita: ");
            String palabra = entrada.nextLine();
            int contador = palabra.length() - 1;
            String reves = "";

            while (contador >= 0) {
                char letra = palabra.charAt(contador);
                reves += letra;
                contador--;
            }
            System.out.println("La palabra al reves: " + reves);

                
                        
        }
        
        
    }
}