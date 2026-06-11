import java.util.*;

public class OnlineVotingSystem {

    static Scanner sc = new Scanner(System.in);

    static HashMap<String, Boolean> voters = new HashMap<>();
    static LinkedHashMap<String, Integer> candidates = new LinkedHashMap<>();

    public static void main(String[] args) {

        // ✅ MANY VOTERS
        String[] voterArray = {
            "VOTER101", "VOTER102", "VOTER103", "VOTER104", "VOTER105",
            "VOTER106", "VOTER107", "VOTER108", "VOTER109", "VOTER110",
            "VOTER111", "VOTER112", "VOTER113", "VOTER114", "VOTER115",
            "VOTER116", "VOTER117", "VOTER118", "VOTER119", "VOTER120"
        };

        for (String v : voterArray) {
            voters.put(v, false);
        }

        // Candidates
        candidates.put("Alice", 0);
        candidates.put("Bob", 0);
        candidates.put("Charlie", 0);
        candidates.put("David", 0);

        while (true) {

            System.out.println("\n===== ONLINE VOTING SYSTEM =====");
            System.out.println("1. Vote");
            System.out.println("2. View Results");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    vote();
                    break;

                case 2:
                    showResults();
                    break;

                case 3:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // 🔹 Voting function (many voters can vote)
    static void vote() {

        System.out.print("Enter Voter ID: ");
        String id = sc.nextLine().toUpperCase();

        if (!voters.containsKey(id)) {
            System.out.println("❌ Invalid Voter ID!");
            return;
        }

        if (voters.get(id)) {
            System.out.println("⚠️ You already voted!");
            return;
        }

        List<String> list = new ArrayList<>(candidates.keySet());

        System.out.println("\nCandidates:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }

        System.out.print("Choose candidate number: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice < 1 || choice > list.size()) {
            System.out.println("❌ Invalid choice!");
            return;
        }

        String selected = list.get(choice - 1);
        candidates.put(selected, candidates.get(selected) + 1);

        voters.put(id, true);

        System.out.println("✅ Vote submitted successfully for " + selected);
    }

    // 🔹 Show results
    static void showResults() {

        System.out.println("\n===== FINAL RESULT =====");

        for (Map.Entry<String, Integer> entry : candidates.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " votes");
        }
    }
}