/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5;

/**
 *
 * @author Profesor
 */
public class ArraysBidimensionales {
    public static void main(String[] args) {
        int tabla[][]={{1,2,5},{6,10,3},{9,0,4}};//tabla[0]  tabla[1]   tabla[2]
        for(int i=0;i<tabla.length;i++){
            for(int j=0;j<tabla[0].length;j++)
                System.out.print(tabla[i][j]+"\t");
            System.out.println();
        }
       /* System.out.println(tabla[0][0]);
        System.out.println(tabla[0][1]);
        System.out.println(tabla[0][2]);*/


       // System.out.println(tabla[1][0]);

    }
}
