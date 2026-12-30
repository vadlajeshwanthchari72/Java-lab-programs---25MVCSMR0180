package labprograms.bank03;

class bankacc {
    private double balance;

    public void setBalance(double balance){
        if(balance >= 0){
            this.balance = balance;

        }else {
            System.out.println("-ve bal is not allowed ");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class bankaccountEX {
    public static void main(String[] args) {
        bankacc a1=new bankacc();
        a1.setBalance(5000);
        System.out.println("bal" + a1.getBalance());

        a1.setBalance(-2000);
        System.out.println("bal" + a1.getBalance());

    }
}
