enum MathOperation{
    ADDTION{
        public int Calculator(int firstNumber, int secondNumber){
            return firstNumber + secondNumber;
        }
    },
    MULTIPLY{
        public int Calculator(int firstNumber, int secondNumber){
            return firstNumber * secondNumber;
        }
    },
    DIVISION{
        public int Calculator(int firstNumber, int secondNumber){
            return firstNumber % secondNumber;
        }
    }, 
    SUBTRACTION{
        public int Calculator(int firstNumber, int secondNumber){
            return firstNumber - secondNumber;
        }
    };
    public abstract int  Calculator(int firstNumber, int secondNumber);  

}

class EunCalculateDemo{
    public static void main(String args[]){
        int  a = 10;
        int b = 30;
        for(MathOperation status : MathOperation.values()){
            System.out.println(status.name() + " (" + a + ", " + b + ") = " + status.Calculator(a, b));
        }
    }
}