class ErrorDemo{

   static void causeStackOverflow(){
     causeStackOverflow();
   }

   static void causeOutOfMemory(){
    long[] hugeArray = new long[Integer.MAX_VALUE];
   }
   public static void main(String args[]){
    System.out.println("========Error Demonstration==========");
    try{
        System.out.println("infinite recursion shuru ho raha hai");
        causeStackOverflow();
    }
    catch(StackOverflowError errorFind){
        System.out.println("catch block is active");
        System.out.println("error get it: = "+errorFind.getClass().getName());
        System.out.println("is wajase memory puri taraha bhar gai:");

    }
    try{
         System.out.println("========= memory error ==========");
        System.out.println("massive  heap memory bhar gai:");
        causeOutOfMemory();
    }
    catch(OutOfMemoryError errorGetIt){
       
        System.out.println("catch block is active");
        System.out.println("error get it: = "+ errorGetIt.getClass().getName());
        System.out.println("is wajase memory puri taraha bhar gai");
    }
   }
}