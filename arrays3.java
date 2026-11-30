import java.util.Scanner;

public class arrays3 {
    public static void main(String[] args) {
        
        // Take an array as input frmo user. Search given number x and print the index at which it occurs.

        Scanner scan = new Scanner(System.in);
        int n=0;
        int num;

        


        System.out.print("Enter size of array: ");
        n = scan.nextInt();
        int[] array = new int[n];
        for(int i = 0;i<n;i++){
            System.out.print("Enter element: ");
            array[i]=scan.nextInt();

            scan.nextLine();
        }

        System.out.print("Enter number x to be searched in the array: ");
        num= scan.nextInt();

        scan.nextLine();

        for(int j = 0;j<n;j++){
            if(array[j]==num){
                System.out.println("The number " + num + " is found and its index number is: " + j);
            }
        }


        

        scan.close();
    }
}
