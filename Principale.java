package Gestion_des_Cookies;

import java.util.*;



public class Principale {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner lire = new Scanner(System.in);
		NavFirefox connecxion = new NavFirefox() ;
		NavChrome connecter = new NavChrome();
		
		int numero;
		System.out.println(" Quelle navigateur desirez vous utliser :");
		System.out.println(" 1 - Navigateur Firefox");
		System.out.println(" 2 - Navigateur Chrome");
		System.out.println();
		System.out.println(" Donner le numero du navigateur dont vous desirez utiliser");
		System.out.println();
		numero=lire.nextInt(); 
		switch(numero)
		{
		case 1 :
			System.out.println(connecxion.toString());
		 connecxion.ouvrirBase();
		 break;
		case 2 :
			System.out.println(connecter.toString());
			connecter.ouvrirBase();
			break;
			default:
				System.out.println("Ce numero n'est pas prise en compte dans la liste des menus");
			
		}
	
lire.close();

	}

}
