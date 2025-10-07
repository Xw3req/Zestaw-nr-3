import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();

    public static void main(String[] args) {
        while (true) {
            System.out.println("Wybierz zadanie (1-9) lub 0 aby wyjść:");
            int choice = sc.nextInt();
            switch (choice) {
                case 0: return;
                case 1: zad1(); break;
                case 2: zad2(); break;
                case 3: zad3(); break;
                case 4: zad4(); break;
                case 5: zad5(); break;
                case 6: zad6(); break;
                case 9: zad9(); break;
                default: System.out.println("Nieprawidłowy wybór.");
            }
            System.out.println();
        }
    }

    static void zad1() {
        int[] a = new int[10];
        for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(21) - 10;
        System.out.print("Wylosowane liczby: ");
        for (int v : a) System.out.print(v + " ");
        System.out.println();
        int min = a[0], max = a[0];
        int sum = 0;
        for (int v : a) {
            if (v < min) min = v;
            if (v > max) max = v;
            sum += v;
        }
        double avg = sum / (double)a.length;
        System.out.println("Min: " + min + ", max: " + max);
        System.out.printf("Średnia: %.2f%n", avg);
        int less = 0, greater = 0;
        for (int v : a) {
            if (v < avg) less++;
            if (v > avg) greater++;
        }
        System.out.println("Mniejszych od śr.: " + less);
        System.out.println("Większych od śr.: " + greater);
        System.out.println("Liczby w odwrotnej kolejności:");
        for (int i = a.length - 1; i >= 0; i--) System.out.print(a[i] + (i==0? "":" "));
        System.out.println();
    }

    static void zad2() {
        int[] a = new int[20];
        for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(10) + 1;
        System.out.print("Wylosowane liczby: ");
        for (int v : a) System.out.print(v + " ");
        System.out.println();
        int[] count = new int[11];
        for (int v : a) count[v]++;
        System.out.println("Wystąpienia:");
        for (int i = 1; i <= 10; i++) System.out.println(i + " - " + count[i]);
    }

    static void zad3() {
        int[][] m = new int[5][5];
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                m[i][j] = rnd.nextInt(11) - 5;
        System.out.println("Macierz 5x5:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) System.out.printf("%3d ", m[i][j]);
            System.out.println();
        }
        int[] colMin = new int[5];
        int[] colMax = new int[5];
        for (int j = 0; j < 5; j++) {
            int mn = m[0][j], mx = m[0][j];
            for (int i = 1; i < 5; i++) {
                if (m[i][j] < mn) mn = m[i][j];
                if (m[i][j] > mx) mx = m[i][j];
            }
            colMin[j] = mn;
            colMax[j] = mx;
        }
        System.out.println("Minima kolumn:");
        for (int j = 0; j < 5; j++) System.out.print(colMin[j] + (j==4? "":" "));
        System.out.println();
        System.out.println("Maksima kolumn:");
        for (int j = 0; j < 5; j++) System.out.print(colMax[j] + (j==4? "":" "));
        System.out.println();
    }

    static String bitsFromArray(int[] arr) {
        StringBuilder sb = new StringBuilder();
        boolean nonzero = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) nonzero = true;
            if (nonzero) sb.append(arr[i]);
        }
        if (sb.length() == 0) return "0";
        return sb.toString();
    }

    static void to32BitsArray(int[] arr, int value) {
        for (int i = 31; i >= 0; i--) {
            arr[31 - i] = (value >>> i) & 1;
        }
    }

    static String signMagnitude(int value) {
        int[] bits = new int[32];
        int sign = value < 0 ? 1 : 0;
        int mag = Math.abs(value);
        for (int i = 31; i >= 0; i--) {
            bits[31 - i] = (mag >>> i) & 1;
        }
        String magStr = bitsFromArray(bits);
        return sign + "." + magStr;
    }

    static String onesComplement(int value) {
        int sign = value < 0 ? 1 : 0;
        int mag = Math.abs(value);
        int[] bits = new int[32];
        for (int i = 31; i >= 0; i--) bits[31 - i] = (mag >>> i) & 1;
        if (sign == 1) {
            for (int i = 0; i < 32; i++) bits[i] = bits[i] == 0 ? 1 : 0;
        }
        String magStr = bitsFromArray(bits);
        return sign + "." + magStr;
    }

    static String twosComplement(int value) {
        int width = 32;
        int[] bits = new int[width];
        int v = value;
        for (int i = width-1; i >= 0; i--) {
            bits[i] = v & 1;
            v >>>= 1;
        }
        StringBuilder sb = new StringBuilder();
        int firstOne = -1;
        for (int i = 0; i < width; i++) if (bits[i] == 1) { firstOne = i; break; }
        if (firstOne == -1) return "0.0";
        for (int i = firstOne; i < width; i++) sb.append(bits[i]);
        return ((value < 0) ? "1." : "0.") + sb.toString();
    }

    static void zad4() {
        System.out.println("Podaj liczbe calkowita:");
        int x = sc.nextInt();
        int[] arr = new int[32];
        to32BitsArray(arr, Math.abs(x));
        String mag = bitsFromArray(arr);
        if (mag.equals("0")) mag = "0";
        String sign = x < 0 ? "1" : "0";
        System.out.println("Liczba " + x + " binarnie: " + sign + "." + mag);
    }

    static void zad5() {
        System.out.println("Podaj liczbe calkowita:");
        int x = sc.nextInt();
        System.out.println("ZM: " + signMagnitude(x));
        System.out.println("ZU1: " + onesComplement(x));
        System.out.println("ZU2: " + twosComplement(x));
    }

    static int[] intToFixedBits(int value, int width) {
        int[] bits = new int[width];
        for (int i = 0; i < width; i++) bits[i] = (value >>> (width-1-i)) & 1;
        return bits;
    }

    static int bitsToIntTwoComplement(int[] bits) {
        int width = bits.length;
        int res = 0;
        for (int i = 0; i < width; i++) res = (res << 1) | bits[i];
        if (bits[0] == 1) {
            res -= (1 << width);
        }
        return res;
    }

    static int[] addBitsTwoComplement(int[] a, int[] b) {
        int n = a.length;
        int[] r = new int[n];
        int carry = 0;
        for (int i = n - 1; i >= 0; i--) {
            int s = a[i] + b[i] + carry;
            r[i] = s & 1;
            carry = s >>> 1;
        }
        return r;
    }

    static String bitsArrayToStringCompact(int[] bits) {
        StringBuilder sb = new StringBuilder();
        boolean nonzero = false;
        for (int i = 0; i < bits.length; i++) {
            if (bits[i] == 1) nonzero = true;
            if (nonzero) sb.append(bits[i]);
        }
        if (sb.length() == 0) return "0";
        return sb.toString();
    }

    static void zad6() {
        System.out.println("Operacje dodawania i odejmowania w kodach. Podaj dwie liczby a i b:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("ZM: ");
        System.out.println("a ZM: " + signMagnitude(a));
        System.out.println("b ZM: " + signMagnitude(b));
        int zmResult = a + b;
        System.out.println("a+b (wynik arytmetyczny): " + zmResult);
        System.out.println("ZM wynik (algorytmicznie): " + signMagnitude(zmResult));
        System.out.println("ZU1: ");
        int width = 32;
        int[] a_z2 = intToFixedBits(a, width);
        int[] b_z2 = intToFixedBits(b, width);
        int[] sum_z2 = addBitsTwoComplement(a_z2, b_z2);
        System.out.println("a ZU2: " + (a<0?"1.":"0.") + bitsArrayToStringCompact(a_z2));
        System.out.println("b ZU2: " + (b<0?"1.":"0.") + bitsArrayToStringCompact(b_z2));
        System.out.println("a+b ZU2: " + ( (bitsToIntTwoComplement(sum_z2)<0)?"1.":"0.") + bitsArrayToStringCompact(sum_z2));
        System.out.println("ZU1: prezentacja przez odwrócenie bitów (dla ujemnych):");
        System.out.println("a ZU1: " + onesComplement(a));
        System.out.println("b ZU1: " + onesComplement(b));
        int ar = a + b;
        System.out.println("Wynik arytmetyczny: " + ar);
        System.out.println("ZU1 wynik (konwersja z ZU2->ZU1):");
        System.out.println("ZU1 wynik: " + onesComplement(ar));
    }

    static long boothMultiply(int m, int r) {
        long M = m;
        long Q = r & 0xFFFFFFFFL;
        int n = 32;
        long A = 0;
        int Q_1 = 0;
        for (int i = 0; i < n; i++) {
            int q0 = (int)(Q & 1);
            if (q0 == 1 && Q_1 == 0) {
                A = A - M;
            } else if (q0 == 0 && Q_1 == 1) {
                A = A + M;
            }
            long combined = ((A << 32) | Q) & 0xFFFFFFFFFFFFFFFFL;
            combined = (combined >> 1);
            A = (combined >> 32);
            Q = combined & 0xFFFFFFFFL;
            Q_1 = q0;
        }
        long product = (A << 32) | Q;
        return product;
    }

    static int[] nonRestoringDivision(int dividend, int divisor) {
        int n = 32;
        long A = 0;
        long Q = dividend & 0xFFFFFFFFL;
        long M = divisor & 0xFFFFFFFFL;
        for (int i = 0; i < n; i++) {
            A = (A << 1) | ((Q >>> 31) & 1);
            Q = (Q << 1) & 0xFFFFFFFFL;
            A = A - M;
            if (A < 0) {
                Q = Q | 0;
                A = A + M;
            } else {
                Q = Q | 1;
            }
        }
        int quotient = (int)(Q & 0xFFFFFFFFL);
        int remainder = (int)(A & 0xFFFFFFFFL);
        return new int[]{quotient, remainder};
    }

    static int gcd(int x, int y) {
        x = Math.abs(x); y = Math.abs(y);
        while (y != 0) {
            int t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    static void zad9() {
        System.out.println("Podaj liczbe (>0):");
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Liczba musi byc > 0"); return; }
        boolean[][] tab = new boolean[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                tab[i][j] = gcd(i+1, j+1) == 1;
        for (int i = 1; i <= n; i++) {
            System.out.print(i + (i==n? "\n":" "));
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print((tab[i][j] ? "+" : "."));
                if (j < n-1) System.out.print(" ");
            }
            System.out.println();
        }
    }
}
