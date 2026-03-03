import java.util.Stack;

class EditAction {

    private String description;
    private String time;

    public EditAction(String description, String time) {
        this.description = description;
        this.time = time;
    }

    public String getDescription() {
        return description;
    }

    public String getTime() {
        return time;
    }

    @Override
    public String toString() {
        return time + " - " + description;
    }
}

class MedicalRecordHistory {

    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("Đã thêm chỉnh sửa: " + action);
        displayHistory();
    }

    public EditAction undoEdit() {
        if (history.isEmpty()) {
            System.out.println("Không có chỉnh sửa để hoàn tác.");
            return null;
        }

        EditAction removed = history.pop();
        System.out.println("Đã hoàn tác: " + removed);
        displayHistory();
        return removed;
    }

    public EditAction getLatestEdit() {
        if (history.isEmpty()) {
            System.out.println("Chưa có chỉnh sửa nào.");
            return null;
        }

        return history.peek();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        System.out.println("---- LỊCH SỬ HIỆN TẠI (Top -> Bottom) ----");

        if (history.isEmpty()) {
            System.out.println("Stack rỗng.");
            return;
        }

        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }

        System.out.println("------------------------------------------");
    }
}

public class bai1 {

    public static void main(String[] args) {

        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Thêm chẩn đoán: Cúm A", "08:00"));
        history.addEdit(new EditAction("Cập nhật thuốc: Paracetamol", "08:10"));
        history.addEdit(new EditAction("Sửa liều lượng thuốc", "08:20"));

        System.out.println("Chỉnh sửa gần nhất: " + history.getLatestEdit());

        history.undoEdit();
        history.undoEdit();
    }
}