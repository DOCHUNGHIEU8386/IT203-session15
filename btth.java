import java.util.*;

interface IHospitalManagement {
    void add();
    void display();
    void search(String keyword);
    void sort();
}

abstract class BasePerson {
    protected String id;
    protected String fullName;
    protected int age;

    public BasePerson(String id, String fullName, int age) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public int getAge() { return age; }

    public abstract void showInfo();
}

class HospitalPatient extends BasePerson {
    protected String medicalCondition;
    protected Stack<String> history = new Stack<>();

    public HospitalPatient(String id, String fullName, int age, String medicalCondition) {
        super(id, fullName, age);
        this.medicalCondition = medicalCondition;
    }

    public void addHistory(String record) {
        history.push(record);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No treatment history.");
            return;
        }

        System.out.println("Treatment history (latest first):");
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println("- " + history.get(i));
        }
    }

    @Override
    public void showInfo() {
        System.out.println("ID: " + id + " | Name: " + fullName +
                " | Age: " + age + " | Condition: " + medicalCondition);
    }
}

class CriticalPatient extends HospitalPatient {
    private final int priorityLevel;

    public CriticalPatient(String id, String fullName, int age,
                           String medicalCondition, int priorityLevel) {
        super(id, fullName, age, medicalCondition);
        this.priorityLevel = priorityLevel;
    }

    @Override
    public void showInfo() {
        System.out.println("ID: " + id + " | Name: " + fullName +
                " | Age: " + age + " | Condition: " + medicalCondition +
                " | Priority: " + priorityLevel);
    }
}

class HospitalManager implements IHospitalManagement {

    private final Queue<HospitalPatient> queue = new LinkedList<>();
    private final Scanner sc = new Scanner(System.in);

    @Override
    public void add() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter condition: ");
        String condition = sc.nextLine();

        System.out.print("Is emergency? (y/n): ");
        String type = sc.nextLine();

        if (type.equalsIgnoreCase("y")) {
            System.out.print("Enter priority (1-5): ");
            int priority = Integer.parseInt(sc.nextLine());
            queue.add(new CriticalPatient(id, name, age, condition, priority));
        } else {
            queue.add(new HospitalPatient(id, name, age, condition));
        }

        System.out.println("Patient registered.");
    }

    public void callNext() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        HospitalPatient p = queue.poll();
        System.out.println("Examining:");
        p.showInfo();

        System.out.print("Enter diagnosis/medicine: ");
        String record = sc.nextLine();
        p.addHistory(record);

        System.out.println("Treatment updated.");
    }

    @Override
    public void display() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        for (HospitalPatient p : queue) {
            p.showInfo();
        }
    }

    @Override
    public void search(String keyword) {
        for (HospitalPatient p : queue) {
            if (p.getId().equalsIgnoreCase(keyword)
                    || p.getFullName().equalsIgnoreCase(keyword)) {
                p.showInfo();
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    @Override
    public void sort() {
        List<HospitalPatient> list = new ArrayList<>(queue);
        list.sort(Comparator.comparingInt(BasePerson::getAge));
        queue.clear();
        queue.addAll(list);
        System.out.println("Sorted by age.");
    }

    public void viewHistory(String id) {
        for (HospitalPatient p : queue) {
            if (p.getId().equalsIgnoreCase(id)) {
                p.showHistory();
                return;
            }
        }
        System.out.println("Patient not in queue.");
    }
}

public class btth {

    public static void main(String[] args) {

        HospitalManager hm = new HospitalManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Register");
            System.out.println("2. Call next");
            System.out.println("3. Display queue");
            System.out.println("4. Search");
            System.out.println("5. Sort by age");
            System.out.println("6. View history");
            System.out.println("0. Exit");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> hm.add();
                case 2 -> hm.callNext();
                case 3 -> hm.display();
                case 4 -> {
                    System.out.print("Enter ID or name: ");
                    hm.search(sc.nextLine());
                }
                case 5 -> hm.sort();
                case 6 -> {
                    System.out.print("Enter ID: ");
                    hm.viewHistory(sc.nextLine());
                }
                case 0 -> { return; }
            }
        }
    }
}