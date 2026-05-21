class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}


class ATM {
    double balance = 50000;


    void withdraw(double amount) throws InsufficientBalanceException {   //we will use throws keyword to declare that this method can throw an exception of type InsufficientBalanceException
            System.out.println("Attempting Withdrawal: Rs." + amount + "/-");


        if(amount > balance) {
            throw new InsufficientBalanceException("Insufficient Account Balance! Cannot withdraw amount");//we will use throw to call the constructor of the custom exception class and pass the message
            //throw acts like a object of exception
        }


        balance -= amount;


        System.out.println("Withdrawal Successful!");
        System.out.println("Current Balance: Rs." + balance + "/- \n");
    }
}


public class CustomException {
    public static void main(String[] args) {
        ATM atm = new ATM();


        try {
            atm.withdraw(20000);


            atm.withdraw(45000);
        } catch (InsufficientBalanceException e){
            System.out.println("Transaction Failed!");
            System.out.println("Reason: "+ e.getMessage());
        }
    }
}


