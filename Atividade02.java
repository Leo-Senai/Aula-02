package Aula02;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade02 {
public static void main(String[] args) {
	Scanner ler=new Scanner(System.in);
	ArrayList<Integer>numeros = new ArrayList<>();
    int numero=0;
     for(int i=0;i<=4;i++) {
    	 System.out.println("Informe os numeros : ");
    	 numero=ler.nextInt();
    	 numeros.add(numero);
     }
    for(int i=0;i<=4;i++) {
    	if(numeros.get(i)% 2 ==0) {
    		System.out.println(numeros.get(i) + " é par");
    	}else
    		System.out.println(numeros.get(i)+ " é impar");
   
    }
 ler.close();

}
}
