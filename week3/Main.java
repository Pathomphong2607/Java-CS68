package week3;

import java.util.Scanner;

public class Main {

    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);

        String accountNo;
        int pinCode;
        int menu = -1;

        System.out.print("กรอกเลขบัญชี : ");
        accountNo = sc.nextLine();

        System.out.print("กรอกรหัส PIN : ");
        pinCode = sc.nextInt();

        BankAccount account =  new BankAccount(accountNo,  "", 0, pinCode);
        ATM atm = new ATM(account);
        
        if (atm.checkAccount(accountNo, pinCode)== true){
            do{
            System.out.println("\n=== MAIN AtM SYSTEM ===");
            System.out.println("1. แสดงข้อมูล");
            System.out.println("2. ฝาก");
            System.out.println("3. ถอน");
            System.out.println("4. เช็คข้อมูล");
            System.out.println("0. ออกจากโปรแกรม");
            System.out.println("เลือกเมนู");
            
            menu = sc.nextInt();

            if(menu == 1){
                atm.showAccountInfo();

            }else if(menu == 2){
                System.out.println("จำนวนเงินที่ต้องการฝาก : ");
                double amount = sc.nextDouble();
                atm.depositMoney(amount);

            }else if(menu == 3){
                System.out.println("จำนวนเงินที่ต้องการถอน : ");
                double amount = sc.nextDouble();
                atm.withdrawMoney(amount);
            }else if(menu == 4){
                atm.checkBalance();
            }else if(menu == 0){
                System.out.println("ออกจากระบบเรียบร้อย");
            }else{
                System.out.println("เลือกเมนูไม่ถูกต้อง");
            }


        }while(menu != 0);

        } else {
            System.out.println("เลขบัญชีหรือ PIN ไม่ถูกต้อง");
        }

        sc.close();
    }
}
