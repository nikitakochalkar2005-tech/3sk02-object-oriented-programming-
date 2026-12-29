package MyBankApp;

class AtmMachine extends Account{
    public void accessProtectedData(){
        System.out.println("PIN accessed via Inheritance: "+ accountPin);
            displayAccountType();
    }

public static void main(String args[]){
    AtmMachine atmmachine = new AtmMachine();
    atmmachine.accessProtectedData();
}
}
