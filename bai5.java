import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;


class Patient {
    private String id;
    private String name;

    public Patient(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Tên: " + name;
    }
}


class TreatmentStep {
    private String description;
    private String time;

    public TreatmentStep(String description, String time) {
        this.description = description;
        this.time = time;
    }

    @Override
    public String toString() {
        return description + " (Thời gian: " + time + ")";
    }
}

class EmergencyCase {
    private Patient patient;
    private Stack<TreatmentStep> steps;

    public EmergencyCase(Patient patient) {
        this.patient = patient;
        this.steps = new Stack<>();
    }

    public void addStep(TreatmentStep step) {
        steps.push(step);
        System.out.println("Đã thêm bước xử lý: " + step);
    }

    public TreatmentStep undoStep() {
        if (steps.isEmpty()) {
            System.out.println("Không có bước nào để hoàn tác.");
            return null;
        }
        TreatmentStep removed = steps.pop();
        System.out.println("Đã hoàn tác bước: " + removed);
        return removed;
    }

    public void displaySteps() {
        if (steps.isEmpty()) {
            System.out.println("Chưa có bước xử lý.");
            return;
        }

        System.out.println("Các bước xử lý của bệnh nhân " + patient.getName() + ":");
        for (TreatmentStep step : steps) {
            System.out.println(step);
        }
    }

    public Patient getPatient() {
        return patient;
    }
}


class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases;

    public EmergencyCaseQueue() {
        cases = new LinkedList<>();
    }

    public void addCase(EmergencyCase c) {
        cases.add(c);
        System.out.println("Đã tiếp nhận ca của: " + c.getPatient().getName());
    }

    public EmergencyCase getNextCase() {
        if (cases.isEmpty()) {
            System.out.println("Không còn ca nào.");
            return null;
        }

        EmergencyCase c = cases.poll();
        System.out.println("Đang xử lý ca của: " + c.getPatient().getName());
        return c;
    }
}

public class bai5 {
    public static void main(String[] args) {

        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        EmergencyCase case1 = new EmergencyCase(new Patient("BN01", "Nguyễn Văn A"));
        EmergencyCase case2 = new EmergencyCase(new Patient("BN02", "Trần Thị B"));

        queue.addCase(case1);
        queue.addCase(case2);

        System.out.println("\n--- Bắt đầu xử lý ---");

        EmergencyCase current = queue.getNextCase();

        if (current != null) {

            current.addStep(new TreatmentStep("Tiếp nhận", "08:00"));
            current.addStep(new TreatmentStep("Chẩn đoán", "08:10"));
            current.addStep(new TreatmentStep("Điều trị", "08:30"));

            System.out.println("\nHiển thị các bước:");
            current.displaySteps();

            System.out.println("\nHoàn tác bước gần nhất:");
            current.undoStep();

            System.out.println("\nSau khi Undo:");
            current.displaySteps();
        }
    }
}