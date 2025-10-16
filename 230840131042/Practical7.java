import java.util.*;
public class Practical7{
    public static void main(String args[]){
        Random r=new Random();
        int i;
        System.out.print("Vehical plate number is ");
        for(i=0;i<7;i++){
            if(i<3){
                System.out.print((char)(r.nextInt(26)+65));
            }
            else{
                System.out.print(r.nextInt(10));
            }
        }
    }
}