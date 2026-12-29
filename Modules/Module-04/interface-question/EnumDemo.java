enum Day{
    MONDAY,SUNDAY,FRIDAY,TUESDAY,THURSDAY,WEDNESDAY,SATURDAY
}

public class EnumDemo{
    public static void main(String args[]){
        Day today = Day.SATURDAY;
        switch(today){
            case SUNDAY:
                System.out.println("22 nov is sunday");
                break;
            case TUESDAY:
                System.out.println("24 nov is tuesday");
                break;
            case THURSDAY:
                System.out.println("26 nov is thursday");
                break;
            case WEDNESDAY:
                System.out.println("25 nov is wednesday");
                break;
            case MONDAY:
                System.out.println("23 is saturday");
                break;
            case FRIDAY:
                System.out.println("27 nov is friday");
                break;
            case SATURDAY:
                System.out.println("today is saturday");
                break;
        }
        for (Day status : Day.values()) {
     System.out.println(status.ordinal() + " : " + status.name());
}
    }
}