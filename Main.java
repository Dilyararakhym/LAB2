import java.util.Scanner;

//task1
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("Екі сан енгізіңіз: ");
//        int a = in.nextInt();
//        int b = in.nextInt();
//        if (a > b) {
//            System.out.println("Кіші сан: " + b);
//        } else if (b > a) {
//            System.out.println("Кіші сан: " + a);
//        } else {
//            System.out.println("Сандар тең: " + a);
//        }
//    }
//}


//task2

//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("Сан енгізіңіз: ");
//        int num = in.nextInt();
//        if (num % 2 == 0) {
//            System.out.println(num + " - жұп сан");
//        } else {
//            System.out.println(num + " - тақ сан");
//        }
//    }
//}


//task3

//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("N санын енгізіңіз: ");
//        int n = in.nextInt();
//        int sum = 0;
//        for (int i = 1; i <= n; i++) {
//            sum += i;
//        }
//        System.out.println("1-ден " + n + "-ге дейінгі қосынды: " + sum);
//    }
//}


//task4

//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("N санын енгізіңіз: ");
//        int n = in.nextInt();
//        System.out.println(n + " санының көбейту кестесі:");
//        for (int i = 1; i <= 10; i++) {
//            System.out.println(n + " * " + i + " = " + (n * i));
//        }
//    }
//}


//task5

//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("N санын енгізіңіз: ");
//        int n = in.nextInt();
//        long fact = 1;
//        for (int i = 1; i <= n; i++) {
//            fact *= i;
//        }
//        System.out.println(n + "! = " + fact);
//    }
//}


//task6

//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("Жол енгізіңіз: ");
//        String text = in.nextLine().toLowerCase();
//        String vowels = "аәіүұөеыоэяиу";
//        int count = 0;
//        for (char c : text.toCharArray()) {
//            if (vowels.indexOf(c) != -1) {
//                count++;
//            }
//        }
//        System.out.println("Дауысты әріптердің саны: " + count);
//    }
//}


//task7

//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("Жол енгізіңіз: ");
//        String text = in.nextLine();
//        String reversed = new StringBuilder(text).reverse().toString();
//        System.out.println("Кері жол: " + reversed);
//    }
//}


//task8

//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("Массив элементтерін енгізіңіз: ");
//        String[] parts = in.nextLine().split(" ");
//        int[] arr = new int[parts.length];
//        for (int i = 0; i < parts.length; i++) {
//            arr[i] = Integer.parseInt(parts[i]);
//        }
//        int max = arr[0];
//        for (int num : arr) {
//            if (num > max)
//                max = num;
//        }
//        System.out.println("Максимум: " + max);
//    }
//}


//task9

//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.print("Массив элементтерін енгізіңіз: ");
//        String[] parts = in.nextLine().split(" ");
//        int sum = 0;
//        for (String part : parts) {
//            sum += Integer.parseInt(part);
//        }
//        System.out.println("Элементтердің қосындысы: " + sum);
//    }
//}


//task10

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Массивтің өлшемін енгізіңіз: ");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.println("Массив элементтерін енгізіңіз:");
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        System.out.print("Ізделетін санды енгізіңіз (X): ");
        int x = in.nextInt();
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            System.out.println(x + " массив ішінде бар, индексі: " + index);
        } else {
            System.out.println(x + " массив ішінде жоқ");
        }
    }
}
