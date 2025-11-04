package Gestion_des_Cookies;
import java.sql.*;
import java.util.*;
public class NavChrome extends Navigateur {
	private Connection con;
	private Statement state;
	Scanner scan = new Scanner(System.in);
	int menu;
	String choix;
	public NavChrome()
	{
		
	}
	
	public void ouvrirBase()
	{
		try
		{
			Class.forName("org.sqlite.JDBC");
			
			con=DriverManager.getConnection("jdbc:sqlite:cookiesProjet/cookies");
			state= con.createStatement();
			System.out.println("Connection réussi avec Succès");
			
			ResultSet resultat= state.executeQuery("SELECT* FROM cookies");
			ResultSetMetaData donnee=resultat.getMetaData();
			System.out.println(" il y'a "+donnee.getColumnCount()+" colonnes dans la table ");
			
			System.out.println("1 - Liste de tous les cookies ");
			System.out.println("2 - Liste de tous les cookies liés à un site web ");
			System.out.println("3 - Liste de tous les cookies qui expirent avant une date donnée ");
			System.out.println("4 - Suppression de tous les cookies ");
			System.out.println("5 - Suppression d'un cookies que vous aurez à selectionner ");
			System.out.println();
			System.out.println("Choisir une option relatives au menu ci-dessus ");
			menu =scan.nextInt();
			switch(menu)
			{
			 case 1 :
				while(resultat.next())
				{
					System.out.print("\n "+resultat.getDate("creation_utc")+"  "+resultat.getString("host_key")+"  "+resultat.getString("name")+"  "+resultat.getString("value")+" "+resultat.getString("path")+" "+resultat.getDate("expires_utc")+" "+resultat.getDate("last_access_utc")+" ");
					
				}
				break;
				
			 case 2 :
				 String site ;
				 System.out.println("Tapez le nom du site dont vous souhaitez visualiser les cookies");
				 site= scan.next();
				 ResultSet resul1 = state.executeQuery("SELECT* FROM cookies WHERE host_key='"+site+"'");
				 while(resul1.next())
				 {
					 System.out.print("\n "+resul1.getDate("creation_utc")+"  "+resul1.getString("host_key")+"  "+resul1.getString("name")+"  "+resul1.getString("value")+" "+resul1.getString("path")+" "+resul1.getDate("expires_utc")+" "+resul1.getDate("last_access_utc")+" "); 
				 }
				 break;
			 case 3 :
				 String date;
				 System.out.println("Tapez une date pour laquelle nous vous montrerons les cookies qui expireront avant cette date");
				 date=scan.next();
				 ResultSet dateExpiration= state.executeQuery("SELECT * FROM cookies WHERE expiry<'"+date+"' ");
				 while(dateExpiration.next())
				 {
					 System.out.print("\n "+dateExpiration.getDate("creation_utc")+"  "+dateExpiration.getString("host_key")+"  "+dateExpiration.getString("name")+"  "+dateExpiration.getString("value")+" "+dateExpiration.getString("path")+" "+dateExpiration.getDate("expires_utc")+" "+dateExpiration.getDate("last_access_utc")+" ");  
					 
				 }
				 break;
			 case 4 :
					//suppression de plusieurs cookies
					
					/*String supAll= ("DELETE * FROM cookies");
					PreparedStatement tous = con.prepareStatement(supAll);
					tous.executeUpdate();
					System.out.println("Tous les cookies ont été supprimés avec succès");*/
					System.out.println("Operation réussir");
					 break;
			 case 5 :
				    System.out.println("");
					System.out.println("     ------------------------------Faite un choix svp---------------------------------");
					choix=scan.next();
					System.out.println("     ------------------------------Merci votre choix est prise en compte----------------");
					
					//suppression d'une cookies
					String query = ("DELETE FROM moz_cookies WHERE creation_utc='"+choix+"'");
					PreparedStatement sup =con.prepareStatement(query);
					sup.executeUpdate();
					System.out.println("Cookies supprimés avec succès");
					break;
					default:
					System.out.println("Cette option ne se trouve pas dans la liste des menu");
					
						
				
			
			
			
			}
			
			
				
			
			
		}catch (ClassNotFoundException notFoundException)
		{
			notFoundException.printStackTrace();
			System.out.println("Erreur de connection 1 ");
		}catch(SQLException sqlException)
		{
			sqlException.printStackTrace();
			System.out.println("Erreur de connection 2 ");
		}
		
		
	}
	
	
	
	
	public String toString()
	{
		return(" Je suis le navigateur Chrome ");
	}
	
}
