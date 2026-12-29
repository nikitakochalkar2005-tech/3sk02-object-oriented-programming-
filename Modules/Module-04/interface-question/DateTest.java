import java.util.Date;

public class DateTest{
    public static void main(String args[]){
        Date d1 = new Date();
        System.out.println("System Date and Time: "+ d1);
        java.sql.Date d2 = new java.sql.Date(System.currentTimeMillis());
        System.out.println("SQL Database Date: "+d2 );
    }
}