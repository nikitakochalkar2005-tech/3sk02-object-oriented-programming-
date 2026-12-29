import library.staff.BookArchive;

class StudentMemeber extends BookArchive{
    void instructionOfBookInAlibrary(){
        System.out.println("if you go it this shelf book plz keep in the this code shelf is ="+ BookShelfCode);
    }
    void instruction(){
        showArchiveInformation();
    }
    
  public static void main(String args[]){
    StudentMemeber  library = new StudentMemeber();
    library.instructionOfBookInAlibrary();
    library.instruction();
  }
}