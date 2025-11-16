import java.util.Stack;
import java.util.Scanner;

public class BrowserHistory {
    private Stack<String> history;

    public BrowserHistory() {
        history = new Stack<>();
    }

    public void browse(String url) {
        history.push(url);
        System.out.println("Browsing: " + url);
    }

    public void back() {
        if (history.isEmpty()) {
            System.out.println("History kosong. Tidak bisa kembali.");
        } else {
            String removed = history.pop();
            System.out.println("Kembali dari: " + removed);

            if (!history.isEmpty()) {
                System.out.println("Sekarang di: " + history.peek());
            } else {
                System.out.println("Tidak ada halaman lagi di history.");
            }
        }
    }

    public void view() {
        if (history.isEmpty()) {
            System.out.println("History kosong.");
            return;
        }

        System.out.println("\n=== HISTORY (dari yang terbaru) ===");
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
        System.out.println("===================================\n");
    }

    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nMENU:");
            System.out.println("1. Browse Website");
            System.out.println("2. Back");
            System.out.println("3. View History");
            System.out.println("0. Exit");
            System.out.print("Pilih: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Masukkan URL: ");
                    String url = sc.nextLine();
                    browser.browse(url);
                    break;

                case 2:
                    browser.back();
                    break;

                case 3:
                    browser.view();
                    break;

                case 0:
                    System.out.println("Keluar program...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (choice != 0);

        sc.close();
    }
}
