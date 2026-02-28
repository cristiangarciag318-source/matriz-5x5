/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana11;

import java.util.Scanner;
public class SEMANA11 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[5][5];
            System.out.println("--- INGRESO DE DATOS PARA MATRIZ 5x5 ---");
            System.out.println("Por favor, escriba un numero y presione ENTER.");
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print("Fila [" + i + "] Columna [" + j + "]: ");
                    if (teclado.hasNextInt()) {
                        matriz[i][j] = teclado.nextInt();
                    } else {
                        System.out.println("Dato invalido, se guardara un 0.");
                        teclado.next(); 
                        matriz[i][j] = 0;
                    }
                }
            }
            System.out.println("\nMATRIZ FINAL:");
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print(matriz[i][j] + "\t");
                }
                System.out.println();
            }
            
        } catch (Exception e) {
            System.out.println("Error en la ejecucion: " + e.getMessage());
        }
    }
}