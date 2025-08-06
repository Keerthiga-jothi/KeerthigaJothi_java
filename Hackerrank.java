import java.util.Scanner;

public class SolveMeFirst {
    
    public static int solveMeFirst(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        int a = scanner.nextInt();
        int b = scanner.nextInt();

       
        int result = solveMeFirst(a, b);
        System.out.println(result);

        scanner.close();
    }
}

import java.util.Scanner;

public class SolveMeFirst {
    
    public static int solveMeFirst(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        int a = scanner.nextInt();
        int b = scanner.nextInt();

       
        int result = solveMeFirst(a, b);
        System.out.println(result);

        scanner.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);


        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        int quotient = a / b;
        int remainder = a % b;

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);
        System.out.println("Remainder: " + remainder);


    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner scan = new Scanner (System.in);
        String name = scan.next();
        int followers =scan.nextInt();
        int posts = scan.nextInt();
        float hours = scan.nextFloat();
        System.out.println("My name is "+name+", my Instagram has "+followers+" followers, I have posted "+posts+" posts, and I use Instagram for "+hours+" hours daily.");
        
        
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        
        int cost1 = sc.nextInt();
        int quantity1 = sc.nextInt();
        int cost2 = sc.nextInt();
        int quantity2 = sc.nextInt();
        int cost3 = sc.nextInt();
        int quantity3 = sc.nextInt();
        int budget = sc.nextInt();

        
        int totalBeforeTax = (cost1 * quantity1) + (cost2 * quantity2) + (cost3 * quantity3);

        
        double tax = totalBeforeTax * 0.10;
        double totalAfterTax = totalBeforeTax + tax;

        
        System.out.printf("Total (Before Tax): %.2f\n", (double)totalBeforeTax);
        System.out.printf("Total (After Tax): %.2f\n", totalAfterTax);

        
        if (totalAfterTax <= budget) {
            System.out.println("Within Budget");
        } else {
            System.out.println("Over Budget");
        }
        
        sc.close();

    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        int amount = scanner.nextInt();
        scanner.nextLine(); 
        String noteStatus = scanner.nextLine().trim();

        
        if (noteStatus.equals("available") && amount % 100 == 0) {
            System.out.println("Amount " + amount + " can be withdrawn");
        } else if (noteStatus.equals("not available") && amount % 500 == 0) {
            System.out.println("Amount " + amount + " can be withdrawn");
        } else {
            System.out.println("Enter amount in multiples of 500");
        }
        
        scanner.close();

    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalPlayers = scanner.nextInt();
        int playersPerTeam = scanner.nextInt();

        int totalTeams = totalPlayers / playersPerTeam;
        int playersLeftOut = totalPlayers % playersPerTeam;

        System.out.println("Total teams formed: " + totalTeams);
        System.out.println("Players left out: " + playersLeftOut);
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();
        int fitnessScore = scanner.nextInt();

        if (age >= 18 && fitnessScore >= 60) {
            System.out.println("Eligible for marathon");
        } else {
            System.out.println("Not eligible for marathon");
        }
    }
}

import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        if (a > b) {
            System.out.println(a + " is greater");
        } else if (b > a) {
            System.out.println(b + " is greater");
        } else {
            System.out.println("Both are equal");
        }

        scanner.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);

        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();


        if (a > b && a > c) {
            System.out.println(a + " is the greatest");
        } else if (b > a && b > c) {
            System.out.println(b + " is the greatest");
        } else if (c > a && c > b) {
            System.out.println(c + " is the greatest");
        } else {
            System.out.println("There is a tie for the greatest number");
        }

        sc.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        char ch = scanner.next().charAt(0);

        if (Character.isUpperCase(ch)) {
            System.out.println("Uppercase Alphabet");
        } else if (Character.isLowerCase(ch)) {
            System.out.println("Lowercase Alphabet");
        } else if (Character.isDigit(ch)) {
            System.out.println("Digit");
        } else {
            System.out.println("Special Character");
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if (a + b > c && b + c > a && c + a > b) {
            
            if (a == b && b == c) {
                System.out.println("Equilateral Triangle");
            } else if (a == b || b == c || c == a) {
                System.out.println("Isosceles Triangle");
            } else {
                System.out.println("Scalene Triangle");
            }
        } else {

            System.out.println("Not a valid triangle");
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int year = sc.nextInt(); 
       
        if ((year % 400 == 0) || (year % 100 !=0 && year % 4 == 0)){
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }
   
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        if (n > 0) {
            System.out.println("Positive");
        } else if (n < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
       
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        int marks = scanner.nextInt();

        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade A");
        } else if (marks >= 80) {
            System.out.println("Grade B");
        } else if (marks >= 70) {
            System.out.println("Grade C");
        } else if (marks >= 60) {
            System.out.println("Grade D");
        } else if (marks >= 50) {
            System.out.println("Grade E");
        } else {
            System.out.println("Fail");
        }
    }
}

import java.util.Scanner;

public class CatAndMouse {

    public static String catAndMouse(int x, int y, int z) {
        int distA = Math.abs(z - x);
        int distB = Math.abs(z - y);

        if (distA < distB) {
            return "Cat A";
        } else if (distB < distA) {
            return "Cat B";
        } else {
            return "Mouse C";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = scanner.nextInt(); 

        for (int i = 0; i < q; i++) {
            int x = scanner.nextInt();
            int y = scanner.nextInt(); 
            int z = scanner.nextInt(); 

            String result = catAndMouse(x, y, z);
            System.out.println(result);
        }

        scanner.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        for (int i = 1; i <= N; i++) {
            System.out.print(i + " ");
        }

        for (int i = N; i >= 1; i--) {
            System.out.print(i + (i != 1 ? " " : ""));
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        for (int i = 1; i <= N; i++) {
            System.out.print(i + " ");
        }

        for (int i = N; i >= 1; i--) {
            System.out.print(i + (i != 1 ? " " : ""));
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        if (n % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        for (int i = 1; i <= N; i++) {
            if (N % i == 0) {
                System.out.print(i + " ");
            }
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
     
       Scanner scanner = new Scanner(System.in);
        
        int N = scanner.nextInt();
        int count = 0;

        for (int i = 1; i <= N; i++) {
            if (N % i == 0) {
                count++;
            }
        }

        System.out.println(count);
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();
        boolean isPrime = true;

        if (N < 2) {
            isPrime = false;
        } else {
            for (int i = 2; i * i <= N; i++) {
                if (N % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        int sum = N * (N + 1) / 2;

        long factorial = 1;
        for (int i = 1; i <= N; i++) {
            factorial *= i;
        }

        System.out.println(sum);
        System.out.println(factorial);
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
         int N = scanner.nextInt();
        scanner.close();
        
        int sum = 0;
        for (int i = 1; i <= N / 2; i++) {
            if (N % i == 0) {
                sum += i;
            }
        }

        if (sum == N) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not a Perfect Number");
        }
    }
}
          
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); 
        int sum = 0;
        int product = 1;
        int axis = N;

        while (axis > 0) {
            int digit = axis % 10;
            sum += digit;
            product *= digit;
            axis /= 10;
        }

        if (sum == product) {
            System.out.println("Spy Number");
        } else {
            System.out.println("Not a Spy Number");
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
        
        int n = scanner.nextInt();
        for (int i = 1; i <= 10; i++ ){
            
            System.out.println(n + " * " + i + " = " + (n * i));
     
        }   
        scanner.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

        int base = scanner.nextInt();
        int exponent = scanner.nextInt();

        int result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }
        
        System.out.println(result);
    }
}

import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int start = scanner.nextInt();
        int end = scanner.nextInt();
        boolean foundPrime = false;

        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
                foundPrime = true;
            }
        }

        if (!foundPrime) {
            System.out.println("No prime numbers");
        }

        scanner.close();
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

 }

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
         N = Math.abs(N);
        int count = String.valueOf(N).length();
        
        System.out.println(count);
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();

        N = Math.abs(N); 
        int sum = 0;

        while (N > 0) {
            sum += N % 10; 
            N /= 10;       
        }

        System.out.println(sum);
        scanner.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();
        N = Math.abs(N); 
        int sumOdd = 0;
        int sumEven = 0;

        while (N > 0) {
            int digit = N % 10;
            if (digit % 2 == 0) {
                sumEven += digit;
            } else {
                sumOdd += digit;
            }
            N /= 10;
        }

        System.out.println(sumOdd + " " + sumEven);

    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();

        N = Math.abs(N);
        int maxDigit = 0;
        int minDigit = 9;

        if (N == 0) {
            maxDigit = minDigit = 0;
        } else {
            while (N > 0) {
                int digit = N % 10;
                if (digit > maxDigit) maxDigit = digit;
                if (digit < minDigit) minDigit = digit;
                N /= 10;
            }
        }

        System.out.println(maxDigit + " " + minDigit);
        scanner.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();

        N = Math.abs(N); 
        int lastDigit = N % 10;

        int firstDigit = N;
        while (firstDigit >= 10) {
            firstDigit /= 10;
        }

        int sum = firstDigit + lastDigit;
        System.out.println(sum);

        scanner.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int r = 0;
        while(n!=0)
        {
            int last = n % 10;
            r = (r*10) + last;
            n=n/10;
        }
        System.out.println(r);
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int r = 0;
        int copy=n;
        while(copy!=0) {
            int digit=copy%10;
            r=r*10+digit;
            copy=copy/10;
        }
        if(n==r&&n>0){
            System.out.println("true");
                
        }
        else{
             System.out.println("false");
        }
        
      
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        scanner.close();

        int original = N;
        int sum = 0;
        int digits = String.valueOf(N).length();

        int temp = N;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }

        System.out.println(sum == original);
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        scanner.close();

        int square = N * N;
        int sumOfDigits = 0;

        while (square > 0) {
            sumOfDigits += square % 10;
            square /= 10;
        }

        System.out.println(sumOfDigits == N);
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.close();

        int square = n * n;
        String nStr = String.valueOf(n);
        String squareStr = String.valueOf(square);

        if (squareStr.endsWith(nStr)) {
            System.out.println("Automorphic");
        } else {
            System.out.println("Not Automorphic");
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.close();

        int original = n;
        int sumOfDigits = 0;

        while (n > 0) {
            sumOfDigits += n % 10;
            n /= 10;
        }

        if (original % sumOfDigits == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not Harshad Number");
        }
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int m = sc.nextInt();
        int n = sc.nextInt();
        
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
               System.out.print("*");
            }
                System.out.println();
        }
        sc.close();
        
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print("*"); 
            }
            System.out.println();
            
        }
        sc.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
          for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); 
        }

        sc.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();  
        }

        sc.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); 

        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < n; j++) { 
                
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  "); 
                }
            }
            System.out.println(); 
        }

        sc.close();
    }
}

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
         for(int i = 0; i < n; i++)
         {
             int space = n - i - 1;
             for(int j = 0; j < space; j++)
             {
                 System.out.print(" "); 
             }
             
             int star = 2 * i + 1;
             for(int k = 0; k < star; k++)
             {
                 System.out.print("*");
             }
             System.out.println();
        
    }
  }
}














