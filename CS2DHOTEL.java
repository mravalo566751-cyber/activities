package RAVALO;

import java.util.*;

public class CS2DHOTEL {
	public static void println(Object txt) {
		System.out.println(txt);
	}public static void print(Object txt) {
		System.out.print(txt);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int hotel[][] = new int[7][5];
		
		int choice;
		
		while (true) {
			System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
			System.out.println("1.View Rooms");
			System.out.println("2.Check In");
			System.out.println("3.Check Out");
			System.out.println("4.Exit");
			System.out.println("Enter choice: ");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				room(hotel);
				break;
				
			case 2:
				System.out.println("Enter Floor (1-7): ");
				int floorIn = sc.nextInt();
				System.out.println("Enter room (1-5): ");
				int roomIn = sc.nextInt();
				
				
				if (hotel[floorIn - 1][roomIn - 1] == 0) {
					hotel[floorIn - 1][roomIn - 1] = 1;
					System.out.println("Check-in Successfully!");
				} else {
					System.out.println("Room already occupied!");
				}
				break;
			
			case 3:
				System.out.println("Enter floor (1-7): ");
				int floorOut = sc.nextInt();
				System.out.println("Emter room (1-5): ");
				int roomOut = sc.nextInt();
				
				if (hotel[floorOut - 1][roomOut - 1] == 1){
					hotel[floorOut - 1][roomOut - 1] = 0;
					System.out.println("Check-out Successfully!");
				}else {
					System.out.println("Room already empty!");
				}
				break;
				
			case 4:
				System.out.println("Thank you! Existing program.");
				System.exit(0);
				break;
				
			default:
				System.out.println("Invalid choice.");
			}
		}
				
		}
		public static void room(int[][] hotel) {

			println("Hotel room status:\n");

			int floorNum = 0;

			for(int[] floor : hotel) {

			println("	   F" + floorNum + ": " + Arrays.toString(floor));

			floorNum++;



			}

			println("\n Room numbers: [0, 1, 2, 3, 4]\n");

	}

}
