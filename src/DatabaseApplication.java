import java.util.Scanner;

public class DatabaseApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InMemoryDatabase db = new InMemoryDatabase();

        System.out.println("In-Memory DB Started. Enter commands (or type END to exit):");

        while (true) {
            String input = sc.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] tokens = input.split("\\s+");
            String command = tokens[0].toUpperCase();

            try {
                switch (command) {
                    case "SET":
                        if (tokens.length < 3) throw new IllegalArgumentException("Usage: SET <name> <value>");
                        db.set(tokens[1], tokens[2]);
                        break;
                    case "GET":
                        if (tokens.length < 2) throw new IllegalArgumentException("Usage: GET <name>");
                        System.out.println(db.get(tokens[1]));
                        break;
                    case "UNSET":
                        if (tokens.length < 2) throw new IllegalArgumentException("Usage: UNSET <name>");
                        db.unset(tokens[1]);
                        break;
                    case "COUNT":
                        if (tokens.length < 2) throw new IllegalArgumentException("Usage: COUNT <value>");
                        System.out.println(db.count(tokens[1]));
                        break;
                    case "BEGIN":
                        db.begin();
                        break;
                    case "ROLLBACK":
                        db.rollback();
                        break;
                    case "COMMIT":
                        db.commit();
                        break;
                    case "END":
                        sc.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("UNKNOWN COMMAND");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}