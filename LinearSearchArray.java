import java.util.Scanner;

public class LinearSearchArray {
    public static void main(String[] args) {
        int row=0,column=0;
        int num;

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        row = scan.nextInt();
        
        System.out.print("Enter number of columns: ");
        column = scan.nextInt();


        int[][] array = new int[row][column];


        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                System.out.print("Enter element for the position " + "(" + i + "," + j +")" + ": ");
                array[i][j]=scan.nextInt();
            }
        }

        System.out.print("Enter number which is to be searched in the array: ");
        num = scan.nextInt();

        System.out.println("Your matrix is: ");
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
            System.out.print(array[i][j] + " ");
            
            }
            System.out.println();
        }

        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
            if(num==array[i][j]){
                System.out.println("The numer " + num + " is found at " + "(" + i + "," + j + ")" + " location.");
            }

            
            }
        }

        


    scan.close();
    }
}
