
import java.util.ArrayList;
import java.util.Scanner;

class Issue {
    int id;
    String title;
    String category;
    String location;
    String description;
    String status;
    String priority;

    Issue(int id, String title, String category,
          String location, String description) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.location = location;
        this.description = description;
        this.status = "Pending";

        if (category.equalsIgnoreCase("Flooding")
                || category.equalsIgnoreCase("Road Damage")) {
            priority = "High";
        } else if (category.equalsIgnoreCase("Drainage")
                || category.equalsIgnoreCase("Water Leakage")) {
            priority = "Medium";
        } else {
            priority = "Low";
        }
    }

    void displayIssue() {
        System.out.println("\nIssue ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Category: " + category);
        System.out.println("Location: " + location);
        System.out.println("Description: " + description);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
        System.out.println("----------------------------");
    }
}

public class CityPulse {

    static ArrayList<Issue> issues = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== CITYPULSE =====");
            System.out.println("Urban Issue Reporting System");
            System.out.println("1. Report a New Issue");
            System.out.println("2. View All Issues");
            System.out.println("3. Search Issue by ID");
            System.out.println("4. Update Issue Status");
            System.out.println("5. View Issue Statistics");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    reportIssue();
                    break;

                case 2:
                    viewIssues();
                    break;

                case 3:
                    searchIssue();
                    break;

                case 4:
                    updateStatus();
                    break;

                case 5:
                    viewStatistics();
                    break;

                case 6:
                    System.out.println("Thank you for using CityPulse!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    static void reportIssue() {

        System.out.println("\n--- Report a New Issue ---");

        System.out.print("Enter Issue Title: ");
        String title = sc.nextLine();

        System.out.println("\nSelect Category:");
        System.out.println("1. Road Damage");
        System.out.println("2. Drainage");
        System.out.println("3. Flooding");
        System.out.println("4. Waste Management");
        System.out.println("5. Water Leakage");
        System.out.println("6. Streetlight");

        System.out.print("Enter category number: ");
        int categoryChoice = sc.nextInt();
        sc.nextLine();

        String[] categories = {
            "Road Damage",
            "Drainage",
            "Flooding",
            "Waste Management",
            "Water Leakage",
            "Streetlight"
        };

        if (categoryChoice < 1 || categoryChoice > 6) {
            System.out.println("Invalid category!");
            return;
        }

        String category = categories[categoryChoice - 1];

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        Issue issue = new Issue(
            nextId++, title, category, location, description
        );

        issues.add(issue);

        System.out.println("\nIssue reported successfully!");
        System.out.println("Your Issue ID: " + issue.id);
        System.out.println("Priority: " + issue.priority);
    }

    static void viewIssues() {

        System.out.println("\n--- All Reported Issues ---");

        if (issues.isEmpty()) {
            System.out.println("No issues reported yet.");
            return;
        }

        for (Issue issue : issues) {
            issue.displayIssue();
        }
    }

    static void searchIssue() {

        System.out.print("\nEnter Issue ID: ");
        int id = sc.nextInt();

        for (Issue issue : issues) {
            if (issue.id == id) {
                issue.displayIssue();
                return;
            }
        }

        System.out.println("Issue not found!");
    }

    static void updateStatus() {

        System.out.print("\nEnter Issue ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Issue issue : issues) {

            if (issue.id == id) {

                System.out.println("1. Pending");
                System.out.println("2. Verified");
                System.out.println("3. In Progress");
                System.out.println("4. Resolved");

                System.out.print("Select New Status: ");
                int statusChoice = sc.nextInt();

                switch (statusChoice) {
                    case 1:
                        issue.status = "Pending";
                        break;
                    case 2:
                        issue.status = "Verified";
                        break;
                    case 3:
                        issue.status = "In Progress";
                        break;
                    case 4:
                        issue.status = "Resolved";
                        break;
                    default:
                        System.out.println("Invalid status!");
                        return;
                }

                System.out.println("Status updated successfully!");
                return;
            }
        }

        System.out.println("Issue not found!");
    }

    static void viewStatistics() {

        int pending = 0;
        int verified = 0;
        int progress = 0;
        int resolved = 0;

        for (Issue issue : issues) {

            switch (issue.status) {
                case "Pending":
                    pending++;
                    break;
                case "Verified":
                    verified++;
                    break;
                case "In Progress":
                    progress++;
                    break;
                case "Resolved":
                    resolved++;
                    break;
            }
        }

        System.out.println("\n--- CityPulse Statistics ---");
        System.out.println("Total Issues: " + issues.size());
        System.out.println("Pending: " + pending);
        System.out.println("Verified: " + verified);
        System.out.println("In Progress: " + progress);
        System.out.println("Resolved: " + resolved);
    }
}
