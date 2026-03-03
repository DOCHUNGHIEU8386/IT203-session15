import java.util.PriorityQueue;
import java.util.Comparator;

class EmergencyPatient {
    private String id;
    private String name;
    private int priority;
    private long arrivalTime;

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.arrivalTime = System.nanoTime();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public long getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public String toString() {
        String level = (priority == 1) ? "Cấp cứu" : "Thông thường";
        return "ID: " + id + ", Tên: " + name + ", Mức: " + level;
    }
}

class EmergencyQueue {

    private PriorityQueue<EmergencyPatient> queue;

    public EmergencyQueue() {

        queue = new PriorityQueue<>(new Comparator<EmergencyPatient>() {
            @Override
            public int compare(EmergencyPatient p1, EmergencyPatient p2) {

                if (p1.getPriority() != p2.getPriority()) {
                    return p1.getPriority() - p2.getPriority();
                }

                return Long.compare(p1.getArrivalTime(), p2.getArrivalTime());
            }
        });
    }

    public void addPatient(EmergencyPatient p) {
        queue.add(p);
        System.out.println("Đã thêm: " + p);
    }

    public EmergencyPatient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân.");
            return null;
        }

        EmergencyPatient p = queue.poll();
        System.out.println("Đang khám: " + p);
        return p;
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống.");
            return;
        }

        System.out.println("Danh sách chờ:");
        for (EmergencyPatient p : queue) {
            System.out.println(p);
        }
    }
}

public class bai4 {
    public static void main(String[] args) {

        EmergencyQueue eq = new EmergencyQueue();

        eq.addPatient(new EmergencyPatient("BN01", "Nguyễn Văn A", 2));
        eq.addPatient(new EmergencyPatient("BN02", "Trần Thị B", 1));
        eq.addPatient(new EmergencyPatient("BN03", "Lê Văn C", 1));
        eq.addPatient(new EmergencyPatient("BN04", "Phạm Thị D", 2));

        System.out.println("\n--- Thứ tự khám ---");
        eq.callNextPatient();
        eq.callNextPatient();
        eq.callNextPatient();
        eq.callNextPatient();
    }
}