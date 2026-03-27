public class HelloSubstring {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            StringBuilder greeting = new StringBuilder("Hello, ");
            for (String name : args) {
                greeting.append(name).append(", ");
            }
            // Remove the last trailing comma and space
            String result = greeting.substring(0, greeting.length() - 2);
            System.out.println(result + "!");
        }
    }
}