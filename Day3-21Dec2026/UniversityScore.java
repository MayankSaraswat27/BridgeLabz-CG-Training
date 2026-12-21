import java.util.*;
public class UniversityScore{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of Subject 1: ");
        double m1 = sc.nextDouble();
        System.out.print("Enter marks of Subject 2: ");
        double m2 = sc.nextDouble();
        System.out.print("Enter marks of Subject 3: ");
        double m3 = sc.nextDouble();
        double percentage = (m1+m2+m3) / 3;
        double score = percentage/10;
        String standing;
        if(m1<40 || m2<40 || m3<40){
            standing = "Fail";
        }
        else if(score>=8.5 && m1>=50 && m2>=50 && m3>=50){
            standing = "First Division with Distinction";
        }
        else if(score>=6.0){
            standing = "First Division";
        }
        else if(score>=4.0){
            standing = "Pass";
        }
        else{
            standing = "Fail";
        }
        System.out.printf("Percentage: %.2f%%", percentage);
        System.out.printf(" | 10-Point Score: %.2f",score);
        System.out.println(" | Standing: "+standing);
    }
}