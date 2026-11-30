
import java.util.Scanner;

public class Arrays {
        public static void main(String[] args) {
            Scanner dk = new Scanner(System.in);
        // 1d array
        // int[] arr = new int[5];
        // //input of an array 
        // for (int a = 0; a<5; a++){
        //     System.out.print("enter the value of index " + a + " :");
        // //         arr[a] = dk.nextInt();
        //     }
        //output of an array
        // System.out.println("the values of the array are:");
        // for (int a = 0; a<5; a++){
        //     System.out.print(arr[a] + " " + "\n");
        // }
        // // OR
        // System.out.println(java.util.Arrays.toString(arr));

        //2D array
        // int[][] array = new int[3][];
        // for (int row = 0; row <array.length; row++){
        //     for (int col = 0; col<array[row].length; col++){
        //         System.out.print("enter the value of index " + row + " " + col + " :");
        //         array[row][col] = dk.nextInt();
        //     }
        // }

        // for (int row = 0; row <array.length; row++){
        //     for (int col = 0; col<array[row].length; col++){
        //         System.out.print(array[row][col] + " ");
               
        //     }
        // }

        // PATTERN BASED QUESTIONS
    //     int[][] array1 = new int[5][5]; 
    //     System.out.println("the values of the array are:");

    //     for (int i = 0; i < 5; i++) {
    //         for (int j = 0; j < 5; j++) {
    //         System.out.print("* ");
    // }
    //         System.out.println();

    //     int [][] ok = new int[5][5];
    //     for ( int a =  0; a<ok.length; a++){
    //         for (int b = 0; b<ok[a].length; b++){
    //             System.out.print(a + " ");
    //         }
    //         System.out.println();
//        }
// }

        // ArrayList<Integer> list = new ArrayList<>();
        // int b = dk.nextInt();
        // for (int a= 0; a<b; a++){
        //     list.add(dk.nextInt());
        // }
        // System.out.println(list);




    // System.out.println("enter element to search");
    // int target = dk.nextInt();
    // int[] arr = {22,33,6,5,96,456,65,45,458,54,854,5,4,41,85};
    // for (int idx = 0; idx < arr.length; idx++) {
    //     if (arr[idx]== target) {
    //         System.out.println("found at idx :"+ idx);
    //         break;   
    //     }}

// String name = "darshil";
// char target2 = 'i';
// for (char ch : name.toCharArray()){
//     if (ch == target2 ){
//         System.out.println("found");
//     }
// }
System.out.println("enter target,start,end");
int target = dk.nextInt();
int start =dk.nextInt();
int end= dk.nextInt();
int[] array = {1,2,3,4,5,6,4,5,4,56,65,46,55};
for (int idx = start; idx < end; idx++) {
    if (array[idx] == target){
        System.out.println("found at idx from start "+ idx);
    }
    
    
}

    }
}