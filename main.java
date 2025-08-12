import java.io.*;
import java.util.*;
public class main {
    private static final String FILE_NAME ="notes.txt";
    private static Scanner sc= new Scanner(System.in);

    public static void main(String[] args) {
        while(true){
            System.out.println("\n--- Notes Manager ---");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Delete All Notes");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice=getIntInput();
            switch(choice){
                case 1-> addnote();
                case 2-> viewnote();
                case 3-> delnotes();
                case 4-> {
                    System.out.println("EXIT");
                    return;
                }
                default -> System.out.println("INVALID CHOICE. TRY AGAIN");
            }
        }
    }

    private static void addnote(){
        System.out.println("Enter your note: ");
        String note=sc.nextLine();
        try(FileWriter fw=new FileWriter(FILE_NAME,true)){
            fw.write(note + System.lineSeparator());
            System.out.println("NOTE SAVED!");
        }catch(IOException e){
            System.out.println("ERROR WRITING NOTE: " + e.getMessage());
        }
    }

    private static void viewnote(){
        File file=new File(FILE_NAME);
        if(!file.exists()){
            System.out.println("NO NOTES AVAILABLE");
            return;
        }
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            int count=1;
            System.out.println("\n--- YOUR NOTES ---");
            while ((line = br.readLine()) != null) {
               if (line.trim().isEmpty()) continue; // skip blank lines
            System.out.println(count++ +"."+ line);
                
            }
        } catch (IOException e){
            System.out.println("ERROR READING NOTES" + e.getMessage());
        }

    }

    private static void delnotes(){
        try(FileWriter fw=new FileWriter(FILE_NAME)){
            System.out.println("ALL NOTES DELETED");
        }catch (IOException e){
            System.out.println("ERROR IN DELETING" + e.getMessage());
        }
    }
    private static int getIntInput(){
        try{
            return Integer.parseInt(sc.nextLine());
        }catch (NumberFormatException e){

            return -1;
        }
    }
}
