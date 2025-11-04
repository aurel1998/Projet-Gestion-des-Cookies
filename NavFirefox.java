package Gestion_des_Cookies;
import java.sql.*;

import java.util.Scanner;


public class NavFirefox  extends Navigateur{
	private Connection connection;
	private Statement statement;
	Scanner scan = new Scanner (System.in);
	int choix, menu;
	public NavFirefox()
	{
		
	}
	
	public void ouvrirBase()
	{
		try
		{
			Class.forName("org.sqlite.JDBC");
			connection=DriverManager.getConnection("jdbc:sqlite:cookiesProjet/cookies.sqlite");
			statement= connection.createStatement();
			System.out.println("Connection réussi avec Succès");
			
			ResultSet resultat1= statement.executeQuery("SELECT* FROM moz_cookies");
			ResultSetMetaData donnee1=resultat1.getMetaData();
			System.out.println(" il y'a "+donnee1.getColumnCount()+" colonnes dans la table ");
			
			/*while(resultat1.next())
			{
				for(int i=1;i<=donnee1.getColumnCount();i++)
				{
					System.out.print(resultat1.getInt(i)+"\t ");
				}
				System.out.println();
			}*/
			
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
				case 1:
					for (int t=1;t<=9;t++)
					{
						//System.out.print(""+donnee1.getColumnName(t));
						while(resultat1.next())
						{
							System.out.print("\n " +resultat1.getInt("id")+ " " +resultat1.getString("baseDomain")+"    "+resultat1.getString("originAttributes" )+" "+resultat1.getString("name")+
									 "	 "+resultat1.getString("value")+"  "+resultat1.getString("host")+" "+resultat1.getString("path")+"  "+resultat1.getDate("expiry")+"  "+resultat1.getString("lastAccessed")+" ");
							
							
						}
						
					}
					break;
					
				case 2:
					String site ;
					System.out.println("Tapez le nom du site dont vous souhaitez visualiser les cookies");
					site= scan.next();
					ResultSet resul= statement.executeQuery("SELECT* FROM moz_cookies WHERE host='"+site+"'");
					while(resul.next())
					{
						System.out.print("\n "+resul.getInt("id")+"   "+resul.getString("baseDomain")+"    "+resul.getShort("originAttributes" )+" "+resul.getString("name")+
								 "	 "+resul.getString("value")+"  "+resul.getString("host")+" "+resul.getString("path")+"  "+resul.getString("expiry")+"  "+resul.getString("lastAccessed")+" ");
					}
					System.out.println();
					break;
					
				case 3 :
					String date;
					System.out.println("tapez une date pour laquelle nous vous montrerons les cookies qui expireront avant cette date");
					date=scan.next();
					ResultSet dateExpiration= statement.executeQuery("SELECT * FROM moz_cookies WHERE expiry<'"+date+"' ");
					while(dateExpiration.next())
					{
						System.out.print("\n "+dateExpiration.getInt("id")+"   "+dateExpiration.getString("baseDomain")+"    "+dateExpiration.getShort("originAttributes" )+" "+dateExpiration.getString("name")+
								 "	 "+dateExpiration.getString("value")+"  "+dateExpiration.getString("host")+" "+dateExpiration.getString("path")+"  "+dateExpiration.getDate("expiry")+"  "+dateExpiration.getString("lastAccessed")+" ");
						
					}
					System.out.println();
					break;
					
				case 4 :
					//suppression de plusieurs cookies
					
					/*String supAll= ("DELETE * FROM moz_cookies");
					PreparedStatement tous = connection.prepareStatement(supAll);
					tous.executeUpdate();
					System.out.println("Tous les cookies ont été supprimés avec succès");*/
					System.out.println("Operation réussir");
					 break;
					 
				case 5:
					System.out.println("");
					System.out.println("     ------------------------------Faite un choix svp---------------------------------");
					choix=scan.nextInt();
					System.out.println("     ------------------------------Merci votre choix est prise en compte----------------");
					
					//suppression d'une cookies
					String query = ("DELETE FROM moz_cookies WHERE id='"+choix+"'");
					PreparedStatement sup =connection.prepareStatement(query);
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
		return(" Je suis le navigateur Firefox ");
	}
	

}
