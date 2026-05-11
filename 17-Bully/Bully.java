import java.util.Scanner;

public class Bully {

    static boolean[] state = new boolean[5];  //Stores status of processes. true false
    static int coordinator = 5;  //initially p5 is coordinator

    // Display current status
    public static void display() {  //display process status and current co ordinator
        System.out.print("Processes: ");
        for (int i = 0; i < 5; i++) {   //Checks all processes. If process is up, it prints "Up", otherwise "Down".
            System.out.print("P" + (i + 1) + "(" + (state[i] ? "Up" : "Down") + ") ");
        }
        System.out.println();
        System.out.println("Current Coordinator: P" + coordinator);
    }

    // Bring a process up
    public static void up(int up) {     //Brings process back online. If process is already up, it prints a message. Otherwise, it sets the process state to true and initiates an election if necessary.
        if (state[up - 1]) {   //If already active message displayed.
            System.out.println("Process " + up + " is already up");
        } else {
            state[up - 1] = true;  //Marks process as active.
            System.out.println("Process " + up + " held election"); //Election Started,Recovered process starts election.

            for (int i = up; i < 5; i++) {
                System.out.println("Election message sent from process " + up +
                                   " to process " + (i + 1));  //Sends election messages to higher-numbered processes. if p2 strts election, it sends messages to p3, p4, and p5.
            }

            for (int i = up + 1; i <= 5; i++) {
                if (!state[i - 1])
                    continue;

                System.out.println("Alive message sent from process " + i +
                                   " to process " + up);
                break;
            }
        }
    }

    // Bring a process down
    public static void down(int down) {
        if (!state[down - 1]) {     //Process becomes inactive. If process is already down, it prints a message. Otherwise, it sets the process state to false.
            System.out.println("Process " + down + " is already down.");
        } else {
            state[down - 1] = false;
            System.out.println("Process " + down + " is now down.");
        }
    }

    // Send message from a process initiate election, send message
    public static void mess(int mess) {
        if (state[mess - 1]) {      //If process active: continue. otherwise Process is down

            if (state[4]) {
                System.out.println("OK");
                coordinator = 5;
            } else {
                System.out.println("Process " + mess + " starts election");

                for (int i = mess; i < 5; i++) {        //Initially All Processes Active
                    System.out.println("Election message sent from process " + mess +
                                       " to process " + (i + 1));
                }

                for (int i = 5; i >= mess; i--) {       //Messages sent to higher processes.
                    if (!state[i - 1])  //Skip inactive processes. First active highest process becomes coordinator.
                        continue;

                    System.out.println("Coordinator message sent from process " +
                                       i + " to all");
                    coordinator = i;
                    break;
                }
            }
        } else {
            System.out.println("Process " + mess + " is down");
        }
    }

    public static void main(String[] args) {
        int choice;
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            state[i] = true;
        }

        System.out.println("5 active processes are:");
        System.out.println("Processes: P1 P2 P3 P4 P5");
        System.out.println("Process 5 is coordinator");

        do {
            System.out.println("\n--------- MENU ---------");
            System.out.println("1. Bring a process up");
            System.out.println("2. Bring down a process");
            System.out.println("3. Initiate Election");
            System.out.println("4. Display status");   
            System.out.println("5. Exit");           
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter process number to bring up: ");
                    int up = sc.nextInt();

                    if (up == 5) {
                        System.out.println("Process 5 is coordinator");
                        state[4] = true;
                        coordinator = 5;
                    } else {
                        up(up);
                    }
                    break;

                case 2:
                    System.out.print("Enter process number to bring down: ");
                    int down = sc.nextInt();
                    down(down);
                    break;

                case 3:
                    System.out.print("Enter process number to send message: ");
                    int mess = sc.nextInt();
                    mess(mess);
                    break;

                case 4:
                    display();   // ✅ new feature
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
