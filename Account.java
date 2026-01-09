import java.util.Scanner;

class Account {
double balance = 0.0;
Scanner sc = new Scanner(System.in);

        public void add() {System.out.print("\nIevadiet pievienojamo summu: ");
                    double dep = Double.parseDouble(sc.nextLine());
                    if (dep < 0) {
                        System.out.println("\nSummai jābūt pozitīvai");
                    } else {
                        balance += dep;
                    }
        }

        public void remove()  {       
            System.out.print("\nIevadiet izņemto summu: ");
                    double wit = Double.parseDouble(sc.nextLine());
                    if (wit < 0) {
                        System.out.println("\nSummai jābūt pozitīvai");
                    } else if (wit > balance) {
                        System.out.println("\nNepietiekami līdzekļi");
                    } else {
                        balance -= wit;
                    }
        }

        public void balance() {
        System.out.println("Konta balanss: " + balance);

    }
}