// Student Names:    Kamile Kacinskaite & Rachel O'Shea
// Student ID's:     C00312390 & C00248457
// Date:             08/12/2025
// Purpose:          Part 3 DSA Code

import java.util.Scanner;

public class KamileRachelExe
{
    private String[] sites;                                 // Array to hold site names
    private int[][] adjacencyMatrix;                        // Adjacency matrix to hold edge weights
    private String[] xCoords;                               // Array to hold x coordinates
    private String[] yCoords;                               // Array to hold y coordinates
    private int siteCount;                                  // Number of sites

    public static void main(String[] args) 
    {
        KamileRachelExe graph = new KamileRachelExe(10);          // Initialise graph with 10 sites
        graph.menu();
    }

    public KamileRachelExe(int numSites) 
    {
        sites = new String[numSites];                       // Initialise site names array
        adjacencyMatrix = new int[numSites][numSites];      // Initialise adjacency matrix
        xCoords = new String[numSites];                     // Initialise x coordinates array
        yCoords = new String[numSites];                     // Initialise y coordinates array   
        siteCount = 10;                                     // Set number of sites  
        
        
        sites[0] = "Colosseum";                             // Initialise site names
        sites[1] = "Roman Forum";
        sites[2] = "Great Synagogue";
        sites[3] = "St Maria in Trastevere";
        sites[4] = "St Peter's Basilica";
        sites[5] = "Vatican Museum";
        sites[6] = "Piazza Navona";
        sites[7] = "Pantheon";
        sites[8] = "Trevi Fountain";
        sites[9] = "Spanish Steps";
        
        
        xCoords[0] = "41.8902°N";                           // Initialise x coordinates
        xCoords[1] = "41.8921°N";
        xCoords[2] = "41.8846°N";
        xCoords[3] = "41.8895°N";
        xCoords[4] = "41.9022°N";
        xCoords[5] = "41.9029°N";
        xCoords[6] = "41.8992°N";
        xCoords[7] = "41.8986°N";
        xCoords[8] = "41.9009°N";
        xCoords[9] = "41.9060°N";
        
        
        yCoords[0] = "12.4922°E";                           // Initialise y coordinates
        yCoords[1] = "12.4864°E";
        yCoords[2] = "12.4864°E";
        yCoords[3] = "12.4698°E";
        yCoords[4] = "12.4539°E";
        yCoords[5] = "12.4534°E";
        yCoords[6] = "12.4731°E";
        yCoords[7] = "12.4769°E";
        yCoords[8] = "12.4833°E";
        yCoords[9] = "12.4828°E";

        adjacencyMatrix[0][1] = 2;                          // Initialise edge weights
        adjacencyMatrix[1][7] = 2;
        adjacencyMatrix[2][3] = 1;
        adjacencyMatrix[2][7] = 2;
        adjacencyMatrix[3][4] = 4;
        adjacencyMatrix[4][5] = 3;
        adjacencyMatrix[5][6] = 3;
        adjacencyMatrix[5][8] = 3;
        adjacencyMatrix[6][7] = 1;
        adjacencyMatrix[0][9] = 5;
        adjacencyMatrix[0][8] = 6;
        adjacencyMatrix[5][9] = 7;

        adjacencyMatrix[1][0] = 2;                          // Initialise edge weights
        adjacencyMatrix[7][1] = 2;
        adjacencyMatrix[3][2] = 1;
        adjacencyMatrix[7][2] = 2;
        adjacencyMatrix[4][3] = 4;
        adjacencyMatrix[5][4] = 3;
        adjacencyMatrix[6][5] = 3;
        adjacencyMatrix[8][5] = 3;
        adjacencyMatrix[7][6] = 1;
        adjacencyMatrix[9][0] = 5;
        adjacencyMatrix[8][0] = 6;
        adjacencyMatrix[9][5] = 7;

    }

    // Search
    public void search(String siteName)                     // Method to search for a site
    {
        int siteIndex = -1;

        for (int currentIndex = 0; currentIndex < siteCount; currentIndex++) 
            {
                if (sites[currentIndex].equalsIgnoreCase(siteName)) 
                    {
                        siteIndex = currentIndex;
                        break;
                    }
        }

        if (siteIndex == -1)                                // If site not found
        {
            System.out.println("Site not found!");
            return;
        }

        System.out.println("Site name: " + sites[siteIndex]);
        System.out.println("Coordinates: " + xCoords[siteIndex] + ", " + yCoords[siteIndex]);
    }

    // Insert
    public void insert(String site1, String site2, int weight)                     // Method to insert an edge
    {
        int firstSiteIndex = -1;
        int secondSiteIndex = -1;

        for(int currentIndex = 0; currentIndex < siteCount; currentIndex++)
        {
            if(sites[currentIndex].equalsIgnoreCase(site1))
                {
                    firstSiteIndex = currentIndex;
                }

            if(sites[currentIndex].equalsIgnoreCase(site2))
                {
                    secondSiteIndex = currentIndex;
                }
        }

        if(firstSiteIndex > -1 && secondSiteIndex > -1)                            // Check if both sites exist
        {
            if(adjacencyMatrix[firstSiteIndex][secondSiteIndex] > 0)
            {
                System.out.println("Edge already exists!");
                return;
            }
        }

        if(firstSiteIndex != -1 && secondSiteIndex != -1)                           // If both sites are found, insert edge
        {
            adjacencyMatrix[firstSiteIndex][secondSiteIndex] = weight;              // Insert edge in both directions for undirected graph
            adjacencyMatrix[secondSiteIndex][firstSiteIndex] = weight;              // Bidirectional
            System.out.println("Edge inserted successfully!");
        }
        else
        {
            System.out.println("One or both sites not found!");
        }
    }

     // All Connections
    public void allCons(String siteName)                    // Method to display all connections for a site
    {
        int siteIndex = -1;

        for (int currentIndex = 0; currentIndex < siteCount; currentIndex++) 
        {
            if (sites[currentIndex].equalsIgnoreCase(siteName)) 
            {
                siteIndex = currentIndex;
                break;
            }
        }

        if (siteIndex == -1)                                                                        // If site not found
        {
            System.out.println("Site not found!");
            return;
        }

        System.out.println("All connections from " + sites[siteIndex] + ":");
        boolean hasConnections = false;

        for (int connectionIndex = 0; connectionIndex < siteCount; connectionIndex++) 
        {
            if (adjacencyMatrix[siteIndex][connectionIndex] > 0)                        // If there is a connection
            {
                System.out.println(" -> " + sites[connectionIndex] + ". Distance: " + adjacencyMatrix[siteIndex][connectionIndex]);
                hasConnections = true;
            }
        }

        if (!hasConnections)                                                            // If no connections are found
        {
            System.out.println("No connections.");
        }
    }

    // Closest
    public void closest(String siteName)                                            // Method to find the closest connected site
    {
        int sitePosition = -1;
        
        for(int currentIndex = 0; currentIndex < siteCount; currentIndex++)
        {
            if(sites[currentIndex].equalsIgnoreCase(siteName))
            {
                sitePosition = currentIndex;
                break;
            }
        }

        if(sitePosition == -1)
        {
            System.out.println("Site not found!");
            return;
        }

        int closestSiteIndex = -1;
        for(int connectionIndex = 0; connectionIndex < siteCount; connectionIndex++)
        {
            if(adjacencyMatrix[sitePosition][connectionIndex] > 0)              // If there is a connection
            {
                if(closestSiteIndex == -1 || adjacencyMatrix[sitePosition][connectionIndex] < adjacencyMatrix[sitePosition][closestSiteIndex])
                {
                    closestSiteIndex = connectionIndex;
                }
            }
        }

        if(closestSiteIndex == -1)
        {
            System.out.println("No connected sites!");
        }
        else
        {
            System.out.println("Closest site is: " + sites[closestSiteIndex] + " (Distance: " + adjacencyMatrix[sitePosition][closestSiteIndex] + ")");
        }
    }

    // Menu
    public void menu() 
    {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while(choice != 5) 
        {
            System.out.println("\nPlease select one of the options below");
            System.out.println("1. Search for a site");
            System.out.println("2. Insert an edge");
            System.out.println("3. List all connections from site");
            System.out.println("4. List closest site");
            System.out.println("5. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) 
            {
                case 1:
                    System.out.println("Enter site name:");
                    search(scanner.nextLine());
                    break;
                case 2:
                    System.out.println("Enter first site:");
                    String firstSite = scanner.nextLine();
                    System.out.println("Enter second site:");
                    String secondSite = scanner.nextLine();
                    System.out.println("Enter distance:");
                    int distance = scanner.nextInt();
                    scanner.nextLine();
                    insert(firstSite, secondSite, distance);
                    break;
                case 3:
                    System.out.println("Enter site name:");
                    allCons(scanner.nextLine());
                    break;
                case 4:
                    System.out.println("Enter site name:");
                    closest(scanner.nextLine());
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }

}