interface Worker{
    void detailsOfWorker();
}

enum WorkingDay implements Worker{
   SUNDAY("NIKITA"),
   MONDAY("RITIKA"),
   TUESDAY("MANISHA"),
   WEDNESDAY("SARIKA"),
   THURSDAY("NILIMA"),
   FRIDAY("MONALISA"),
   SATURDAY("MONIKA");

    private final String workerName;

    WorkingDay(String workerName){
        this.workerName = workerName;
    }

    public void detailsOfWorker(){
        System.out.println("Worker: " + workerName + ", Day: " + this.name());
    }
}

public class EnumInterfaceDemo{
    public static void main(String[] args){
        WorkingDay details = WorkingDay.MONDAY;
        for(WorkingDay status : WorkingDay.values()){
            //System.out.println(status.ordinal() + " : " + status.name());
            status.detailsOfWorker();
        }
        System.out.println("*****************************");
        details.detailsOfWorker();
    }
}