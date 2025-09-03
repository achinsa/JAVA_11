public class MyException {
    public static void main(String[] args) {
        bank b=new bank();
        try{
        b.withdraw(5000);
        b.withdraw(15000);
        }
        catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}
