/*
Author: Jack Johnson
Date: 4/28/2025
Class: CSC222
Project: Mini Project
File Name: Johnson_Mini-Project/src/SpaceObjectDatabase.java
Description: The program is a database that lists multiple satellites and probes;
The objects are listed with various status' [Active, Inactive, Destroyed];
The user can try to fix the inactive objects with random scenarios;
*/
import java.util.*; // Provides access to classes.
import java.nio.file.*; // File input & output requirement! Source: https://docs.oracle.com/javase/8/docs/api/java/nio/file/package-summary.html (for nio/io imports).
import java.nio.charset.*; // All imports to meet file input & output requirements.
import java.io.*; // File resource import.
class Issue extends Exception { // Issue (exception class); Class, Exception, Inheritance requirements!
    public Issue(String issue) {
        super(issue); // Example: 10.5.3
    }
}
class Instructions { // The instructions class shows how to repair satellites and probes (when status is inactive).
    static void instruct() { // User-defined method requirement!
        System.out.println(); // Space for readability.
        System.out.println("=== INACTIVITY INSTRUCTIONS ==="); // Instruction header.
        System.out.println("1. Loss of Signal --> Adjust Signal Strength"); // Problem --> Solution (1/3).
        System.out.println("2. Low Battery --> Use Backup Battery"); // Problem --> Solution (2/3).
        System.out.println("3. Poor Trajectory --> Adjust Direction"); // Problem --> Solution (3/3).
        System.out.println("-------------------------------"); // The hyphens indicate where the instructions end.
    }
}
class ActiveMissions { // The active mission class is used to display current probe missions (loosely based on current probe tasks).
    static void am (Scanner in) { // am = active mission
        while (true) { // While loop (when user is within the active mission menu; Loop requirement!
            System.out.println(); // Space for readability.
            System.out.println("=== Active Missions ==="); // Active Missions header.
            System.out.println("1. Solar Probe"); // Select "1" to collect samples from the solar probe; Inspired by: https://science.nasa.gov/mission/parker-solar-probe/
            System.out.println("2. Europa Probe"); // Select "2" to confirm coordinates (to Europa); Inspired by: https://science.nasa.gov/mission/europa-clipper/
            System.out.println("3. Capture Probe"); // Select "3" to capture images of various deep sky objects; Inspired by: https://science.nasa.gov/mission/webb/faqs-full/#h-what-are-the-main-science-goals-of-webb
            System.out.println("4. Back"); // Select "4" to go back into the main interface.
            System.out.print("Select: "); // Space for user input.
            int select = in.nextInt(); // Accepts integer provided by user; Variable requirement!
            if (select == 4) { // Conditional statement requirement!
                return; // If user enters "4", they're returned to the main interface.
            }
            boolean missionsuccess = false; // Boolean is used to determine the outcome of each active mission (successful or not).
            switch (select) { // Switch statement is used to display the mission that coordinates with the user's input (selection).
                case 1: // Mission when user enters "1".
                    int ransample = 1 + new Random().nextInt(4); // ransample = random sample (there's a 1 in 4 chance of collecting a proper data sample).
                    System.out.print("Enter a value [1 - 4]: "); // Ask user to enter a random value (1 - 4).
                    missionsuccess = in.nextInt() == ransample; // missionsuccess is dependent on if the user entered the correct random value.
                    System.out.println(missionsuccess ? "Data Sample Collected" : "No Sample Collected"); // A successful mission displays "Data Sample Collected"; Else "No Sample Collected".
                    break; // Returns user to main interface after results are displayed.
                case 2: // Mission when user enters "2".
                    System.out.print("Coordinates correct? (Y/N): "); // Add coordinates!!!!!!!!!!!!!!!!!!!!!!!!!!
                    missionsuccess = in.next().equals("Y"); // When the user enters "Y", the first message below is displayed to ensure the coordinates are still confirmed.
                    System.out.println(missionsuccess ? "Coordinates Confirmed" : "Coordinates Not Confirmed."); // Anything other than "Y" = Coordinates Not Confirmed.
                    break; // Returns user to main interface after results are displayed.
                case 3: // Mission when user enters "3".
                    System.out.println("Objects Available for Capture:"); // Header for objects that can be photographed.
                    System.out.println("1. Pillars of Creation"); // https://en.wikipedia.org/wiki/Pillars_of_Creation
                    System.out.println("2. Distant Galaxies"); // Random galaxies.
                    System.out.println("3. Nebula"); // Random nebula.
                    System.out.print("Select: "); // Space for user input.
                    int dso = in.nextInt(); // dso = deep sky object.
                    String object = dso == 1 ? "Pillars of Creation" : dso == 2 ? "Distant Galaxies" : "Nebula"; // object = object selected (displays when successfully captured).
                    missionsuccess = new Random().nextBoolean(); // Randomly chooses the success of a photo taken.
                    System.out.println(missionsuccess ? "Picture Successfully Captured - " + "[" + object + "]" : "Picture is Inadequate"); // Photo is either Successful or Inadequate.
                    break; // Returns user to main interface after results are displayed.
                default: // If the user enters an invalid value, the following error message is displayed.
                    System.out.println("Error - Invalid Input");
            }
        }
    }
}
abstract class SpaceObject { // Abstract class example: https://www.geeksforgeeks.org/abstract-classes-in-java/
    String name, startIssue; // Name of space object and issue with object.
    SpaceObject(String name) { this.name = name; } // Name of object.
    abstract String getStatus(); // Obtains object status through "get".
    void setLast(String issue) { this.startIssue = issue; } // Set and Get are used to determine the status of an objects' activity.
    String getLast() { return startIssue; } // Gets the initial issue (start-issue).
}
class Satellite extends SpaceObject { // Satellite class.
    private final String status; // The status of a satellite is private until the user makes the request to view the status.
    Satellite(String name, String status) { super(name); this.status = status; } // Super is used to obtain the name of the satellite.
    @Override String getStatus() { return status; } // Override is used to display the current status of each satellite in the database.
}
class Probe extends SpaceObject { // Probe class.
    private final String status; // The status of a probe is private until the user makes the request to view the status.
    Probe(String name, String status) { super(name); this.status = status; } // Super is used to obtain the name of the probe.
    @Override String getStatus() { return status; } // Override is used to display the current status of each probe in the database.
}
class SpaceDatabase { // The SpaceDatabase class is used to display all the information for the satellites and probes in the database.
    private static final Path FILE = Paths.get("status.txt"); // Path is used to get a random status file; Path info: https://www.geeksforgeeks.org/different-ways-reading-text-file-java/ & https://docs.oracle.com/javase/tutorial/essential/io/pathClass.html, txt file is used (as it's straight forward) instead of the html in this example: https://docs.oracle.com/javase/tutorial/essential/io/find.html
    private final List<SpaceObject> objects = new ArrayList<>(); // Array & Composition requirements! List is inspired by composition example: https://www.geeksforgeeks.org/difference-between-aggregation-and-composition-in-java/
    private final Scanner scan; // Scan is declared (will be used further below).
    private final String[] issues = {"Loss of signal", "Battery issue", "Poor trajectory"}; // Issues with the satellites and probes are typically loss of signal, poor battery condition, or incorrect direction; All of which is stated in the instructions.
    SpaceDatabase(Scanner scan1) { // The constructor is used to make the scanner == scan and to view the previously stated file.
        this.scan = scan1;
        if (!file_exist()) spaceobs(); // Load is used to determine if status.txt exists in the program.
    }
    private void spaceobs() { // spaceobs = space objects.
        for (int i = 1; i <= 45; i++) objects.add(spaceobject("Satellite " + i)); // This for loop is used to create 45 satellite objects.
        for (int i = 1; i <= 30; i++) objects.add(spaceobject("Probe " + i)); // This for loop is used to create 30 probe objects.
    }
    private SpaceObject spaceobject(String name) { // The SpaceObject class is used to randomly determine the status of the satellites and probes.
        double random = Math.random(); // ran is a variable used to determine the likelihood of the various status'.
        String status = random < 0.5 ? "ACTIVE" : random < 0.8 ? "INACTIVE" : "DESTROYED"; // Chance of different status'
        SpaceObject sot = name.startsWith("Satellite") ? new Satellite(name, status) : new Probe(name, status); // Outputs the various data for each object (sot = space object).
        if (status.equals("INACTIVE")) sot.setLast(issues[new Random().nextInt(issues.length)]); // If an object is deemed inactive, it provides a random reason (issue).
        return sot; // Returns the new space object.
    }
    void objectslisted() { // objectslisted is used to print each menu for each object.
        System.out.println("=== Satellites ==="); // Satellite header.
        for (int i = 0; i < 45; i++) {
            SpaceObject o = objects.get(i);
            System.out.printf("%2d) %s : %s%n", i + 1, o.name, o.getStatus());
        }
        System.out.println("=== Probes ==="); // Probe header.
        for (int i = 45; i < objects.size(); i++) {
            SpaceObject o = objects.get(i);
            System.out.printf("%2d) %s : %s%n", i - 44, o.name, o.getStatus());
        }
        System.out.print("Select [1 = Satellite] [2 = Probe] [3 = Exit]: "); // User can check on satellites, probes, or exit this menu.
        int soinput = scan.nextInt(); // soinput = space object input (user input).
        if (soinput == 3) return;
        System.out.print(soinput == 1 ? "Satellite [select for maintenance]: " : "Probe [select for maintenance]: ");
        int objecthan = scan.nextInt() - 1 + (soinput == 2 ? 45 : 0);
        wio (objects.get(objecthan)); // objecthan = object handled through wio = work inactive object.
    }
    private void wio (SpaceObject fix) { // Used to work on inactive object.
        try { // Try block.
            if ("INACTIVE".equals(fix.getStatus())) recovery(fix); // When an object is fixed, it goes from inactive to active.
            else { // After an attempted fix, the object is either active or unrecoverable.
                System.out.println(fix.name + " is " + fix.getStatus() + ("ACTIVE".equals(fix.getStatus()) ? " - Operating Under Normal Conditions" : " - Unrecoverable")); // Objects that are active or destroyed display either corresponding message.
            }
        }
        catch (Issue i) { // Exception handler.
            System.out.println(i.getMessage());
            us(fix, "LOST"); // Status is updated.
        }
    }
    private void recovery (SpaceObject cso) throws Issue { // The recovery class refers to the outcome of the users maintenance decisions (throw clause is utilized).
        System.out.println(cso.name + " inactive due to: " + cso.getLast()); // cso = current space object.
        String[] opts = {"Reset system", "Replace battery module", "Adjust flight path"};
        for (int i = 0; i < opts.length; i++) {
            System.out.printf("%d) %s%n", i + 1, opts[i]);
        }
        System.out.print("Select: ");
        int issuefixed = scan.nextInt() - 1;
        int correctinput = Arrays.asList(issues).indexOf(cso.getLast());
        if (issuefixed == correctinput) {
            System.out.println("Recovered — Status: [ACTIVE]"); // Status is updated to active if the user makes the correct choice to solve the issue.
            us(cso, "ACTIVE"); // Status is active when object is fixed.
        }
        else {
            throw new Issue("Failed - Status: [Inoperable]"); // Status is inoperable if the user doesn't successfully solve the issue (throw clause is utilized).
        }
    }
    private void us (SpaceObject cso, String newStatus) { // us = updated status, is used to update the status of the objects fixed or failed to fix.
        int ns = objects.indexOf(cso); // ns = new status.
        objects.set(ns, cso instanceof Satellite ? new Satellite(cso.name, newStatus) : new Probe(cso.name, newStatus));
    }
    private boolean file_exist() {
        if (Files.notExists(FILE)) { // notExists: https://stackoverflow.com/questions/21334793/why-both-files-exists-and-files-notexists
            return false; // If the file does not exist, returns false to indicate file not found.
        }
        try { // Try block.
            for (String s : Files.readAllLines(FILE, StandardCharsets.UTF_8)) { // https://medium.com/@AlexanderObregon/javas-files-readalllines-method-explained-14312314c1c4
                String[] p = s.split(":", 3); // ":" is used instead of the examples "@", https://www.geeksforgeeks.org/split-string-java-examples/
                String name = p[0].trim(), st = p[1].trim(), x = p.length == 3 ? p[2].trim() : null; // https://docs.oracle.com/javame/config/cldc/ref-impl/cldc1.0/jsr030/java/lang/String.html?utm_source=chatgpt.com
                SpaceObject so = name.startsWith("Satellite") ? new Satellite(name, st) : new Probe(name, st);
                if (x != null) so.setLast(x); // https://docs.oracle.com/javase/8/docs/api/java/lang/String.html?utm_source=chatgpt.com
                objects.add(so); // https://www.w3schools.com/java/ref_arraylist_add.asp
            }
            return true; // True is returned if the file is successfully opened.
        }
        catch (IOException e) { // Exception handler.
            return false; // Else the file is not successfully opened.
        }
    }
    void update() { // Update is used to update the status of the space objects with their updated status.
        try { // Try block.
            List<String> out = new ArrayList<>(); // Sources for the update class are provided in file_exist class.
            for (SpaceObject so : objects) {
                String line = so.name + " : " + so.getStatus() + ("INACTIVE".equals(so.getStatus()) ? " : " + so.getLast() : "");
                out.add(line);
            }
            Files.write(FILE, out, StandardCharsets.UTF_8);
        }
        catch (IOException e) { // Exception handler.
        }
    }
}
public class SpaceObjectDatabase { // The SpaceObjectDatabase class acts and the main interface of the program; It is used to access various menus or exit the interface.
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        SpaceDatabase sdb = new SpaceDatabase(in); // sdb = space database.
        while (true) { // while loop for when the user is running the database.
            System.out.println(); // Space for readability.
            System.out.println("=== Space Object Database ==="); // Database header.
            System.out.println("1. Object Inactivity Instructions"); // Gives users instructions on how to repair satellites and probes that have an inactive status.
            System.out.println("2. Satellite & Probe Status"); // Provides a list of all monitored objects to be checked for routine maintenance.
            System.out.println("3. Active Probe Monitoring Missions"); // Active missions list probe missions that are more active than the other objects and need to be checked more regularly.
            System.out.println("4. Exit Interface"); // Exits the database.
            System.out.print("Select: "); // Space for user to enter a menu option.
            switch (in.nextInt()) { // The switch statement brings the user to their desired input.
                case 1: Instructions.instruct();
                break; // instruct goes to Instructions.
                case 2: sdb.objectslisted();
                break; // Listed objects.
                case 3: ActiveMissions.am(in);
                break; // am goes to active missions class.
                case 4: sdb.update(); System.out.println("=== Exiting Interface ===");
                return; // Message is displayed when the user exits the database.
                default: System.out.println("Error - Invalid Input"); // If the user enters anything besides the established options, the interface will reset after displaying this error message.
            }
        }
    }
}