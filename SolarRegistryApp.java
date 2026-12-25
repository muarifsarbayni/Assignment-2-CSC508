import java.util.Scanner;

public class SolarRegistryApp
{
    public static void main(String[] args)
    {
        System.out.print("\f");
        Scanner input = new Scanner(System.in);
        
        BSTSolarRegistry registry = new BSTSolarRegistry();
        
        //sample data
        registry.insertInstallation(new SolarInstallation("48291", "Aina", "Shah Alam", 12.5, "Active"));
        registry.insertInstallation(new SolarInstallation("10473", "Hakim", "Cyberjaya", 8.0, "Active"));
        registry.insertInstallation(new SolarInstallation("85920", "Nadia", "Bangi", 20.0, "Maintenance"));
        registry.insertInstallation(new SolarInstallation("31654", "Farah", "Klang", 5.5, "Active"));
        registry.insertInstallation(new SolarInstallation("72019", "Danial", "Subang Jaya", 10.0, "Pending"));
        registry.insertInstallation(new SolarInstallation("53424", "Zaki", "Puchong", 15.2, "Active"));
        registry.insertInstallation(new SolarInstallation("63624", "Mira", "Putrajaya", 25.0, "Active"));

        int choice = -1;
        do
        {
            printMenu();
            System.out.print("Choose a number (0 - 8): ");
            choice = input.nextInt();
            while(choice < 0 || choice > 8)
            {
                System.out.print("Invalid input. Choose a number (0 - 8): ");
                choice = input.nextInt();
            }
            System.out.println();

            if (choice == 1)
            {
                handleInsert(registry, input);
                System.out.println();
            }
            else if (choice == 2)
            {
                System.out.print("Enter Installation ID to search: ");
                registry.searchInstallation(input.next());
                System.out.println();
            }
            else if (choice == 3)
            {
                registry.displayAllInOrder();
                System.out.println();
            }
            else if (choice == 4)
            {
                System.out.println("Total installations: " + registry.countTotalInstallations());
                System.out.println();
            }
            else if (choice == 5)
            {
                System.out.print("Enter minimum Installation ID: ");
                String minID = input.next();
                System.out.print("Enter maximum Installation ID: ");
                String maxID = input.next();
                System.out.println();
                registry.displayRange(minID, maxID);
                System.out.println();
            }
            else if (choice == 6)
            {
                System.out.println("Tree height: " + registry.getTreeHeight());
                System.out.println();
            }
            else if (choice == 7)
            {
                System.out.println("Leaf nodes count: " + registry.countLeafNodes());
                System.out.println();
            }
            else if (choice == 8)
            {
                System.out.print("Enter threshold Installation ID: ");
                String threshold = input.next();
                System.out.println();
                System.out.println("Installations above '" + threshold + "': " + registry.countAboveThreshold(threshold));
                System.out.println();
            }
            else if (choice == 0)
            {
                boolean confirm = true;
                while(confirm)
                {
                    System.out.print("Are you sure you want to exit? [y/n]:");
                    char confirmInput = input.next().charAt(0);
                    if(confirmInput == 'y' || confirmInput == 'Y')
                        confirm = false;
                    else if(confirmInput == 'n' || confirmInput == 'N')
                    {
                        confirm = false;
                        choice = 9;
                    }
                    else
                        System.out.println("Invalid input. Please re-enter valid input");
                } 
                System.out.println();
            }
        }while(choice != 0);
    }

    private static void handleInsert(BSTSolarRegistry registry, Scanner input)
    {
        boolean insertResult = true;
        do
        {
            System.out.print("Installation ID: ");
            String id = input.next();
            
            System.out.print("Owner Name: ");
            String owner = input.next();
            input.nextLine();
            
            System.out.print("Location: ");
            String location = input.next();
    
            System.out.print("Capacity (kW): ");
            double capacity = input.nextDouble();
    
            System.out.print("Status (Active/Pending/Maintenance): ");
            String status = input.next();
    
            System.out.println();
            SolarInstallation si = new SolarInstallation(id, owner, location, capacity, status);
            insertResult = registry.insertInstallation(si);
            if (insertResult)
                System.out.println("Solar installation inserted successfully.");
            else
                System.out.println("Failed to insert: duplicate ID detected. Please try again");
            System.out.println();
        }while(!insertResult);
    }

    private static void printMenu()
    {
        System.out.println("====== Solar Energy Installation Registry ======");
        System.out.println("1. Insert new solar installation");
        System.out.println("2. Search installation (with path tracking)");
        System.out.println("3. Display all installations (In-Order Traversal)");
        System.out.println("4. Count total installations");
        System.out.println("5. Retrieve installations within range");
        System.out.println("6. Determine tree height");
        System.out.println("7. Count leaf nodes");
        System.out.println("8. Count installations above threshold");
        System.out.println("0. Exit");
        System.out.println("================================================");
    }
}