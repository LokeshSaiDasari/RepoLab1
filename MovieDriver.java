package application;
import java.util.Scanner;

/**The class prompts the user to enter information about a movie, and displays it on the screen.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 */
public class MovieDriver {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Movie movie = new Movie();
		char retry = 'y';
		
		do {
		System.out.println("Enter the name of a movie: ");
		movie.setTitle(scan.nextLine());
		
		System.out.println("Enter the rating of the movie: ");
		movie.setRating(scan.nextLine());
		
		System.out.println("Enter the number of tickets sold for the movie: ");
		movie.setSoldTickets(scan.nextInt());
		
		System.out.println(movie.toString());
		
		System.out.println("Do you want to enter another? (y or n)");
		retry = scan.next().charAt(0);
		scan.nextLine();
		} while(retry == 'y');
		
		System.out.println("Goodbye");
		scan.close();
		System.exit(0);
	}
	
}
