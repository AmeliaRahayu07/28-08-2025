public class AccountTest3 {

public static void main(String[] args){
SavingsAccount2 sa1 = new SavingsAccount2();

System.out.println("---Transaksi Amel---");
sa1.name = "Amel";
sa1.deposit(5000);
sa1.balance += sa1.calcInterest();
sa1.withdraw(200);
System.out.println("saldo setelah : "+sa1.balance);

SavingsAccount2 sa2 = new SavingsAccount2();

System.out.println("---Transaksi Ferrer---");
sa2.name = "Ferer";
sa2.deposit(10000);
sa2.balance += sa2.calcInterest();
sa2.withdraw(500);
System.out.println("saldo setelah : "+sa2.balance);

System.out.println();
System.out.println("===Tabungan Amel===");


        // Buat objek dari BondTabungan
        BondTabungan bond = new BondTabungan();

        // Set jangka waktu (misalnya 12 bulan)
        bond.setTermAndRate(160);

        // Cetak saldo awal
        System.out.println("Saldo awal: $" + bond.balance);
        System.out.println("Nama nasabah: " + bond.name);
        System.out.println("Rate per bulan: " + bond.rate);
        System.out.println("Jangka waktu: " + bond.term + " bulan");
        System.out.println("--------------------------------");

        // Simulasikan bunga setiap bulan
        for (int i = 2; i < bond.term; i++) {
            bond.earnInterest();

        }
    }
}

//end class AccountTest

