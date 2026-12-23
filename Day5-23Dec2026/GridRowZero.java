import java.util.*;
public class GridRowZero {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[3][3];
        boolean row[] = new boolean[3];
        boolean col[] = new boolean[3];
        System.out.println("Enter the Grid: ");
        for(int i = 0; i<3; i++){
            for(int j = 0; j<3; j++){
                arr[i][j] = sc.nextInt();
                if(arr[i][j]==0){
                    row[i] = true;
                    col[j] = true;
                }
            }
        }
        System.out.println("Updated Grid: ");
        for(int i = 0; i<3; i++){
            for(int j = 0; j<3; j++){
                if(row[i]||col[j]){
                    arr[i][j] = 0;
                }
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
   } 
}
