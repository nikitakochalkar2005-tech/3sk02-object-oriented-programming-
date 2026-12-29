import java.util.EnumSet;
enum WorkingDay{
    SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;
}

class EnumSetDemo{
    public static void main(String args[]){
  
  EnumSet<WorkingDay>  weekend = EnumSet.of(WorkingDay.SATURDAY, WorkingDay.SUNDAY);
  System.out.println("weekend "+weekend);
  EnumSet<WorkingDay>  workday = EnumSet.range(WorkingDay.MONDAY, WorkingDay.FRIDAY);
   System.out.println("work day"+workday);
   EnumSet<WorkingDay>  noweekend = EnumSet.complementOf(weekend);
   System.out.println("no weekend" + noweekend);
   System.out.println("====== working day========");
   for(WorkingDay d : workday){
    System.out.println("office day:"+d);
   }
    }
}