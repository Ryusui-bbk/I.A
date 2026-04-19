package i.a_em_java;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Olá, sou o vinicius, uma i.a programada por Bernardo Boges, fique a vontade para digitar algo!");
        sc.nextLine(); 
        
        System.out.println("pensando...");
        
        try {
           
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            System.err.println("Erro no intervalo.");
        }
        
        System.out.println("vai toma no seu cu");
        System.out.println(); 
        sc.close();
    }
}
