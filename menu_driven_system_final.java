import java.util.Scanner;

public class menu_driven_system {
    // ANSI Colors for text
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";

    // Standard box width for consistency
    public static final int BOX_WIDTH = 60;

    // Flush Console Function
    public static void flushConsole() {
        System.out.flush();
    }

    // Box Drawing Helper
    public static void printBox(String title, String color) {
        System.out.println(color + "╔" + "═".repeat(BOX_WIDTH) + "╗" + RESET);
        System.out.println(color + "║" + RESET + centerText(title, BOX_WIDTH) + color + "║" + RESET);
        System.out.println(color + "╚" + "═".repeat(BOX_WIDTH) + "╝" + RESET);
    }

    public static void printMenuBox(String[] items, String color) {
        System.out.println(color + "┌" + "─".repeat(BOX_WIDTH) + "┐" + RESET);
        for (String item : items) {
            int padding = BOX_WIDTH - item.length() - 1;
            if (padding < 0) padding = 0;
            System.out.println(color + "│" + RESET + " " + item + " ".repeat(padding) + color + "│" + RESET);
        }
        System.out.println(color + "└" + "─".repeat(BOX_WIDTH) + "┘" + RESET);
    }

    public static void printInfoBox(String header, String[] content, String color) {
        System.out.println(color + "┌" + "─".repeat(BOX_WIDTH) + "┐" + RESET);
        
        // Print header
        int headerPadding = BOX_WIDTH - header.length() - 1;
        if (headerPadding < 0) headerPadding = 0;
        System.out.println(color + "│" + RESET + " " + header + " ".repeat(headerPadding) + color + "│" + RESET);
        System.out.println(color + "├" + "─".repeat(BOX_WIDTH) + "┤" + RESET);
        
        // Print content lines
        for (String line : content) {
            int padding = BOX_WIDTH - line.length() - 1;
            if (padding < 0) padding = 0;
            System.out.println(color + "│" + RESET + " " + line + " ".repeat(padding) + color + "│" + RESET);
        }
        
        System.out.println(color + "└" + "─".repeat(BOX_WIDTH) + "┘" + RESET);
    }

    public static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
    }

    // Circle Loading Animation
    public static void circleLoader() {
        String[] frames = {"◐", "◓", "◑", "◒"};
        System.out.print(CYAN + "\n  Loading ");
        
        for (int cycle = 0; cycle < 5; cycle++) {
            for (String frame : frames) {
                System.out.print("\r" + CYAN + "  Loading " + frame + RESET);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        System.out.print("\r" + GREEN + "  Loading ✓" + RESET + "\n");
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Loading Screen
    public static void loadingScreen() {
        flushConsole();
        System.out.println("\n");
        printBox("CALCULATOR || CONVERSION", CYAN);
        
        circleLoader();
        
        System.out.println("\n" + GREEN + "Welcome to our calculator and conversion application!" + RESET);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Calculator
    public static void calculator(Scanner sc) {
        flushConsole();
        System.out.println("\n");
        printBox("CALCULATOR", YELLOW);
        System.out.println();
        
        String[] menuItems = {
            "1. Addition",
            "2. Subtraction",
            "3. Multiplication",
            "4. Division"
        };
        printMenuBox(menuItems, YELLOW);
        
        System.out.print("\n" + YELLOW + "►" + RESET + " Enter choice: ");
        int choice = sc.nextInt();
        System.out.print(YELLOW + "►" + RESET + " Enter first number: ");
        double a = sc.nextDouble();
        System.out.print(YELLOW + "►" + RESET + " Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("\n" + YELLOW + "═".repeat(BOX_WIDTH + 2) + RESET);
        if (choice == 1) {
            System.out.println(GREEN + "  ✓ Result = " + (a + b) + RESET);
        } else if (choice == 2) {
            System.out.println(GREEN + "  ✓ Result = " + (a - b) + RESET);
        } else if (choice == 3) {
            System.out.println(GREEN + "  ✓ Result = " + (a * b) + RESET);
        } else if (choice == 4) {
            if (b != 0)
                System.out.println(GREEN + "  ✓ Result = " + (a / b) + RESET);
            else
                System.out.println(RED + "  ✗ Error: Division by zero!" + RESET);
        } else {
            System.out.println(RED + "  ✗ Invalid choice!" + RESET);
        }
        System.out.println(YELLOW + "═".repeat(BOX_WIDTH + 2) + RESET);
    }

    // Conversion
    public static void conversion(Scanner sc) {
        flushConsole();
        System.out.println("\n");
        printBox("CONVERSION", BLUE);
        System.out.println();
        
        String[] menuItems = {
            "1. mm/cm/m Conversion",
            "2. Odd or Even",
            "3. Area & Circumference of Circle"
        };
        printMenuBox(menuItems, BLUE);
        
        System.out.print("\n" + BLUE + "►" + RESET + " Enter choice: ");
        int choice = sc.nextInt();

        System.out.println("\n" + BLUE + "═".repeat(BOX_WIDTH + 2) + RESET);
        if (choice == 1) {
            System.out.print(BLUE + "►" + RESET + " Enter millimeters: ");
            double mm = sc.nextDouble();
            double cm = mm / 10;
            double m = mm / 1000;
            System.out.println(GREEN + "  ✓ " + mm + " mm = " + cm + " cm = " + m + " m" + RESET);

        } else if (choice == 2) {
            System.out.print(BLUE + "►" + RESET + " Enter a number: ");
            int num = sc.nextInt();
            if (num % 2 == 0)
                System.out.println(GREEN + "  ✓ " + num + " is Even." + RESET);
            else
                System.out.println(GREEN + "  ✓ " + num + " is Odd." + RESET);

        } else if (choice == 3) {
            System.out.print(BLUE + "►" + RESET + " Enter radius: ");
            double r = sc.nextDouble();
            double area = Math.PI * r * r;
            double circumference = 2 * Math.PI * r;
            System.out.println(GREEN + "  ✓ Area = " + area + RESET);
            System.out.println(GREEN + "  ✓ Circumference = " + circumference + RESET);

        } else {
            System.out.println(RED + "  ✗ Invalid choice!" + RESET);
        }
        System.out.println(BLUE + "═".repeat(BOX_WIDTH + 2) + RESET);
    }

    // About Us
    public static void aboutUs() {
        flushConsole();
        System.out.println("\n");
        printBox("ABOUT US", PURPLE);
        System.out.println();
        
        // Project Description Section
        String[] descContent = {
            "This project is a Java Menu-Driven System Application.",
            "It includes a Calculator, Conversions, and basic info.",
            "It demonstrates the use of loops, conditionals, and",
            "user input."
        };
        printInfoBox("PROJECT DESCRIPTION", descContent, PURPLE);
        
        System.out.println();
        
        // Developers Section
        String[] devContent = {
            "• Rodriguez, Theorenz Matthew",
            "• Agbayani, Steve Francis",
            "• Villa, Louie Francis",
            "• Agbay, Mjay",
            "• Siobal, Justine Carlo",
            "• Abrasaldo, Trisha Mae"
        };
        printInfoBox("DEVELOPERS", devContent, PURPLE);

        // Printing project title one char at a time using for loop + charAt
        String title = "MENU-DRIVEN SYSTEM PROJECT";
        System.out.print("\n" + YELLOW + "Project Title Animation: ");
        for (int i = 0; i < title.length(); i++) {
            System.out.print(title.charAt(i));
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(RESET + "\n");
    }

    // Main Menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadingScreen();

        while (true) {
            flushConsole();
            System.out.println("\n");
            printBox("MAIN MENU", CYAN);
            System.out.println();
            
            String[] menuItems = {
                "1. Calculator",
                "2. Conversion",
                "3. About Us",
                "4. Exit"
            };
            printMenuBox(menuItems, CYAN);
            
            System.out.print("\n" + CYAN + "►" + RESET + " Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                calculator(sc);
            } else if (choice == 2) {
                conversion(sc);
            } else if (choice == 3) {
                aboutUs();
            } else if (choice == 4) {
                flushConsole();
                System.out.println("\n");
                printBox("GOODBYE!", RED);
                System.out.println("\n" + RED + "Thank you for using our application!" + RESET + "\n");
                break;
            } else {
                System.out.println("\n" + RED + "✗ Invalid choice! Try again." + RESET);
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                continue;
            }
            
            System.out.print("\n" + CYAN + "Press Enter to return to main menu..." + RESET);
            try {
                System.in.read();
                sc.nextLine();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sc.close();
    }
}