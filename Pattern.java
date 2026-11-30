

public class Pattern {
    
    public static void main(String[] args) {
        int[][] array1 = new int[5][5]; 
        // System.out.println("the values of the array are:");

        // for (int i = 0; i < 5; i++) {
        //     for (int j = 0; j < i; j++) {
        //     System.out.print("* ");
        // }
        //     System.out.println();
    // }

    for (int a = 1; a < 4; a++) {
        for (int i = 1; i < 4; i++){
            System.out.print(a+" ");}
     System.out.println(); 
    } 
    System.out.println();  
    for (int a = 1; a < 4; a++) {
        for (int i = 1; i < 4; i++){
            System.out.print(i+" ");}
     System.out.println(); 
    }
    System.out.println();
    for (int a = 1; a < 4; a++) {
        for (int i = 1; i < 4; i++){
            System.out.print((char) ('A' + a - 1) + " ");}
     System.out.println(); 
    }System.out.println();
    
    for (int a = 1; a < 4; a++) {
        for (int i = 1; i < 4; i++){
            System.out.print((char) ('a' + i - 1) + " ");}
     System.out.println(); 
    }
    System.out.println();
}
}