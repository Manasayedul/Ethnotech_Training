import java.util.HashMap;

public class hashmapEx {
    public static void main(String args[]) {

        HashMap<String, String> livingbeing = new HashMap<String, String>();

        livingbeing.put("Tree", "NeemTree");
        livingbeing.put("Bird", "Parrot");
        livingbeing.put("Animal", "Lion");

        System.out.println("Animal: " + livingbeing.get("Animal"));
        System.out.println("contains key of Animal :" +livingbeing.containsKey("Animal"));
        System.out.println("contains value of Bird :" +livingbeing.containsValue("Parrot"));
        System.out.println(livingbeing);
        livingbeing.remove("Bird");

        System.out.println(livingbeing);

        
    }
}