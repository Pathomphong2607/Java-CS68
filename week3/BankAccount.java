package week3;

public class BankAccount {
    private String accountNo;
    private String ownerName;
    private double Balance;
    private int pin;

    public BankAccount(String accountNo, String ownerName, double Balance, int pin) {
        this.accountNo = accountNo;
        this.ownerName = ownerName;
        this.Balance = Balance;
        this.pin = pin;

    }

    public boolean AuthAccount(String accountNo, int pin) {

        if(accountNo.equals("001-comsci") && pin == 1234){
            this.ownerName = "pathomphong";
            this.Balance = 10000;
            return true;
        }else{
            return false;
        }

    }

    public String getAccountNo() {
        return accountNo;

    }

    public String getownerName() {
        return ownerName;
    }

    public double getBalance() {
        return Balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            Balance += amount;
            System.out.println(" ฝากเงินสำเร็จ " + amount + " บาท ");
        } else {
            System.out.println("จำนวนเงินไม่ถุกต้อง");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("จำนวนเงินที่ถอนต้องมากกว่า 0");
        } else if (amount > Balance) {
            System.out.println("ยอดเงินไม่พอ");
        } else {
            Balance -= amount;
            System.out.println("ถอนเงินสำเร็จ" + amount + "บาท");
        }
    }

    public void showInfo() {
        System.out.println(" เลขที่บัญชี" + accountNo);
        System.out.println(" ชื่อบัญชี" + ownerName);
        System.out.println(" ยอดเงินคงเหลือ" + Balance + " บาท");
    }
}
