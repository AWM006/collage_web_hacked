package justtest;

public class setYear {
    public boolean isyear(){
        
        System.out.println("\n\ndo you wanna change Starting and Ending Year \nY for 'yes' | N for 'no' ");
        String choice = new java.util.Scanner(System.in).next().toUpperCase();
        System.out.println(choice);
        
        if(choice.equals("Y") ||choice.equals("N")){
            if (choice.equals("Y")) {
                return true;
            }
            else if (choice.equals("N")) {
                return false;
            }
        }
        else{
            System.out.println("enter correct input");
            return isyear();
        }
        return false;
    }
}
