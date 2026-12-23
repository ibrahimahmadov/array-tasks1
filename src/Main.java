import java.util.Arrays;
import java.util.Scanner;

public class Main {

    // 1) Sıralama (Bubble Sort)
    static int[] sortArray(int[] a, boolean ascending) {
        int[] copy = Arrays.copyOf(a, a.length); // orijinal dəyişməsin
        int n = copy.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if ((ascending && copy[j] > copy[j + 1]) ||
                        (!ascending && copy[j] < copy[j + 1])) {
                    int temp = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = temp;
                }
            }
        }
        return copy;
    }

    // 3) Yalnız cüt ədədləri saxlamaq
    static int[] keepEven(int[] a) {
        int count = 0;
        for (int x : a) {
            if (x % 2 == 0) count++;
        }
        int[] result = new int[count];
        int k = 0;
        for (int x : a) {
            if (x % 2 == 0) result[k++] = x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 2, 9, 1, 8, 4, 7, 6, 3};
        System.out.println("Başlanğıc array: " + Arrays.toString(arr));

        // 1) Artan və azalan
        System.out.println("Artan: " + Arrays.toString(sortArray(arr, true)));
        System.out.println("Azalan: " + Arrays.toString(sortArray(arr, false)));

        // 2) Swap
        System.out.print("Birinci indeksi daxil edin: ");
        int i = sc.nextInt();
        System.out.print("Ikinci indeksi daxil edin: ");
        int j = sc.nextInt();

        if (i >= 0 && i < arr.length && j >= 0 && j < arr.length) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            System.out.println("Swap-dan sonra: " + Arrays.toString(arr));
        } else {
            System.out.println("Yanlış indeks! 0 ilə " + (arr.length - 1) + " arasında olmalıdır.");
        }

        // 3) Cüt ədədlər
        System.out.println("Yalnız cüt ədədlər: " + Arrays.toString(keepEven(arr)));

        sc.close();
    }
}