import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        boolean done = false;

        do {
            displayListAndMenu(list);
            String choice = SafeInput.getRegExString(
                    in,
                    "Enter a command [A, D, I, P, Q]",
                    "[AaDdIiPpQq]"
            ).toUpperCase();

            switch (choice) {
                case "A":
                    addItem(in, list);
                    break;
                case "D":
                    deleteItem(in, list);
                    break;
                case "I":
                    insertItem(in, list);
                    break;
                case "P":
                    printList(list);
                    break;
                case "Q":
                    done = quitProgram(in);
                    break;
            }
        } while (done == false);

        System.out.println("Goodbye");
    }


    private static void addItem(Scanner in, ArrayList<String> list) {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add to the end of the list");
        list.add(item);
        System.out.println("Item added.");
    }

    private static void deleteItem(Scanner in, ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("The list is currently empty. Nothing to delete.");
            return;
        }

        displayNumberedList(list);
        int itemNumber = SafeInput.getRangedInt(
                in,
                "Enter the item number to delete",
                1,
                list.size()
        );
        String removed = list.remove(itemNumber - 1);
        System.out.println("Deleted: \"" + removed + "\"");
    }

    private static void insertItem(Scanner in, ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("List is empty—inserting at position 1.");
            String item = SafeInput.getNonZeroLenString(in, "Enter item to insert");
            list.add(0, item);
            System.out.println("Item inserted.");
            return;
        }

        displayNumberedList(list);
        int position = SafeInput.getRangedInt(
                in,
                "Enter the location number to insert at (1 to " + (list.size() + 1) + ")",
                1,
                list.size() + 1
        );
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert");
        list.add(position - 1, item);
        System.out.println("Item inserted at position " + position + ".");
    }

    private static void printList(ArrayList<String> list) {
        System.out.println("\n================ CURRENT LIST ================");
        if (list.isEmpty()) {
            System.out.println("[The list is empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("==============================================\n");
    }

    private static boolean quitProgram(Scanner in) {
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }
    

    private static void displayListAndMenu(ArrayList<String> list) {
        printList(list);
        System.out.println("Menu Options:");
        System.out.println("  [A] Add an item to the end of the list");
        System.out.println("  [D] Delete an item from the list");
        System.out.println("  [I] Insert an item into the list");
        System.out.println("  [P] Print the list");
        System.out.println("  [Q] Quit the program");
    }

    private static void displayNumberedList(ArrayList<String> list) {
        System.out.println("\n--- Select an Item Number ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("  %d: %s%n", i + 1, list.get(i));
        }
    }
}