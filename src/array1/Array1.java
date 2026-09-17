/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package array1;

/**
 *
 * @author Contributor
 */
public class Array1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double dArr[] = new double[10];
        
        for (int i = 0; i < 10; i++) {
            dArr [i] = Math.random()*100;
            System.out.println(dArr[i]);
        }
    
        int countb = 0;
        
        for (int i = 0; i < 10; i++) {
            if (dArr[i] > 26.5) {
                System.out.println("Bigger than 26.5 Number: " + dArr[i]);
                countb = countb + 1;
            }
            
        }
        System.out.println("The number of elements bigger than 26.5 : " + countb);
    
        double sumArr = 0;
        for (int i = 0; i < 10; i++) {
            sumArr = sumArr + dArr[i];
        }
        double avg = (double)(sumArr/10) ;
        System.out.println("The average is : "+ avg);
     
        
    }
    
}
