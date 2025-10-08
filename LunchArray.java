package topics;

public class LunchArray {
    public static void main(String[] args) {
        String[] lunchMenu = {"Rice", "Sambar", "Curd", "Papad", "Pickle"};

        // 1. Print All Food Items
        System.out.println("Today's Lunch Menu:");
        for (String item : lunchMenu) {
            System.out.println(item);
        }
        
        for (int i=0 ; i< lunchMenu.length ; i++) {
            System.out.println(lunchMenu[i]);
        }
        
        

        // 2. Access a Specific Item
        System.out.println("\nSpecial Item: " + lunchMenu[1]); // Sambar

        // 3. Update the Menu (replace "Curd" with "Buttermilk")
        lunchMenu[2] = "Buttermilk";
        System.out.println("\nUpdated Menu:");
        for (String item : lunchMenu) {
            System.out.println(item);
        }

        // 4. Count the Dishes
        System.out.println("\nNumber of items: " + lunchMenu.length);

        // 5. Check if an Item Exists
        String searchItem = "Papad";
        boolean found = false;
        for (String item : lunchMenu) {
            if (item.equals(searchItem)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println(searchItem + " is available.");
        } else {
            System.out.println(searchItem + " is not available.");
        }
    }
}
