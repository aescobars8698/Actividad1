/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicioresuelto4;

/**
 *
 * @author Usuario
 */
public class EjercicioResuelto4 {

    public static void main(String[] args) {
    double edjuan = 9;
    double edalber = Calculos.calcular_redalber(edjuan);
    
    double edana = Calculos.calcular_edana(edjuan);
    
    double edmama = Calculos.calcular_edmama(edjuan, edalber, edana);
    
    System.out.println(" Juan: " + edjuan);
    System.out.println(" Ana: " + edana);
    System.out.println(" Alberto: " + edalber);
    System.out.println(" Mama: " + edmama);
    }
}
   