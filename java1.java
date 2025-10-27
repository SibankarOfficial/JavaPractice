//Question1:Inaprogram,input3numbers:A,BandC.Youhavetooutputtheaverageofthese 3 numbers.(Hint : Average of N numbers is sum of those numbers divided by N)

// import java.util.Scanner;

// public class java1 {

//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int input1 = sc.nextInt();
//         int input2 = sc.nextInt();
//         int input3 = sc.nextInt();
//         float  average = (input1 + input2 + input3) / 3;
//         System.out.println(average);
//     }
// }

//Question2:Inaprogram,inputthesideofasquare.Youhavetooutputtheareaofthesquare.(Hint : area of a square is (side x side))

 import java.util.Scanner;

// public class java1 {

//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Give one of the side of the square: ");
//         int side = sc.nextInt();
//         int area = side * side ;
//         System.out.println("Area of the square: "  + area);
//     }
// }
public class java1 {
    public static void main(String args[]){
        // print num 1 to 10

    //   int num = 1;
    //   while (num <= 10){
    //     System.out.println(num);
    //     num++;
    //   }
    // print num 1 to n
// Scanner sc = new Scanner(System.in);
// int num = 1;
//     int count = sc.nextInt();
//     while (num <= count) {
//         System.out.println(num);
//         num++;
//     }
        
//     }

 // print sum of first n natural number
//  Scanner sc = new Scanner(System.in);
//  int range = sc.nextInt();
//  int sum = 0;
//  int number = 1;
//  while (number <= range) {
    
//     sum ==  number;
//     number++;
    
    
//  }
//  System.out.println(sum);

// print sqare pattern

// Scanner sc = new Scanner(System.in);
// int range = 4;
// for(int i = 1; i<= range; i++){
// for (int j = 1; j <= range; j++) {
//     System.out.print("*");
// }
// System.out.println();
// }

//Print reverse of a number
// Scanner sc = new Scanner(System.in);
// int n = sc.nextInt();
// while (n > 0) {
//     int ld = n % 10;
//     System.out.print(ld);
//     n /= 10;  //n = n / 10;
// }
//Print reverse of a number
// Scanner sc = new Scanner(System.in);
// int reverse =  0;
// for (int n =  sc.nextInt(); n > 0; n /= 10) {
//     int ld = n % 10;
//     reverse =  (reverse * 10) + ld;
// }
// System.out.println(reverse);
// }
// int n = 11;
// do {
//    System.out.println("hello");
//    n++;
// } while (n <= 10);
Scanner sc = new Scanner(System.in);
int i = null;
while( i > 0){
    i = sc.nextInt();
    if((i % 10 ) == 0){
        break;
    }
    System.out.println(i);
}
}
}