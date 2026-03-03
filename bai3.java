import java.util.Stack;

class MedicationProcessChecker {

    private Stack<String> stack;

    public MedicationProcessChecker() {
        stack = new Stack<>();
    }

    public boolean checkProcess(String[] actions) {

        reset();

        for (int i = 0; i < actions.length; i++) {

            String action = actions[i];

            if (action.equalsIgnoreCase("PUSH")) {

                stack.push("Phát thuốc");
                System.out.println("Bước " + (i + 1) + ": PUSH -> Đã phát thuốc");

            } else if (action.equalsIgnoreCase("POP")) {

                if (stack.isEmpty()) {
                    System.out.println("Bước " + (i + 1) + ": POP -> LỖI! Không thể hoàn tất vì chưa phát thuốc.");
                    return false;
                }

                stack.pop();
                System.out.println("Bước " + (i + 1) + ": POP -> Hoàn tất phát thuốc");

            } else {
                System.out.println("Bước " + (i + 1) + ": LỖI! Thao tác không hợp lệ.");
                return false;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Kết thúc ca trực: LỖI! Còn thuốc chưa hoàn tất.");
            return false;
        }

        System.out.println("Kết thúc ca trực: Quy trình hợp lệ.");
        return true;
    }

    public void reset() {
        stack.clear();
    }
}

public class bai3 {
    public static void main(String[] args) {

        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] process1 = {"PUSH", "PUSH", "POP", "POP"};

        System.out.println("=== Kiểm tra quy trình 1 ===");
        checker.checkProcess(process1);

        System.out.println("\n=========================\n");

        String[] process2 = {"PUSH", "POP", "POP"};

        System.out.println("=== Kiểm tra quy trình 2 ===");
        checker.checkProcess(process2);
    }
}