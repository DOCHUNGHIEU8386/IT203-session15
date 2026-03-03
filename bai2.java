import java.util.LinkedList;
import java.util.Queue;

class ClinicPatient {
    private String id;
    private String name;
    private int age;

    public ClinicPatient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Tên: " + name + ", Tuổi: " + age;
    }
}

class PatientQueue {
    private Queue<ClinicPatient> queue;

    public PatientQueue() {
        queue = new LinkedList<>();
    }

    public void addPatient(ClinicPatient p) {
        queue.add(p);
        System.out.println("Đã thêm bệnh nhân: " + p.getName());
    }

    public ClinicPatient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân nào trong hàng đợi.");
            return null;
        }
        ClinicPatient p = queue.poll();
        System.out.println("Đang khám: " + p.getName());
        return p;
    }

    public ClinicPatient peekNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống.");
            return null;
        }
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống.");
            return;
        }
        System.out.println("Danh sách bệnh nhân đang chờ:");
        for (ClinicPatient p : queue) {
            System.out.println(p);
        }
    }
}

public class bai2 {
    public static void main(String[] args) {

        PatientQueue pq = new PatientQueue();

        pq.addPatient(new ClinicPatient("BN01", "Nguyễn Văn A", 30));
        pq.addPatient(new ClinicPatient("BN02", "Trần Thị B", 25));
        pq.addPatient(new ClinicPatient("BN03", "Lê Văn C", 40));

        System.out.println("\nBệnh nhân tiếp theo:");
        System.out.println(pq.peekNextPatient());

        System.out.println("\nGọi khám:");
        pq.callNextPatient();

        System.out.println("\nDanh sách còn lại:");
        pq.displayQueue();
    }
}