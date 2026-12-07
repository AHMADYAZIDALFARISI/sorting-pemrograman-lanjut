public class SelectionSort {

    public static void selectionSort(int[] A) {
        int numItems = A.length;

        for (int i = 0; i < numItems - 1; i++) {

            for (int j = i + 1; j < numItems; j++) {

                // Jika elemen saat ini lebih kecil dari elemen pembanding (descending)
                if (A[i] < A[j]) {

                    // Tukar posisi kedua elemen
                    int temp = A[i];
                    A[i] = A[j];
                    A[j] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {

        int[] data = {5, 3, 8, 4, 2};

        System.out.println("Data sebelum sorting:");
        printArray(data);

        selectionSort(data);

        System.out.println("\nData setelah sorting:");
        printArray(data);
    }

    // Method untuk menampilkan array
    public static void printArray(int[] A) {
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }
        System.out.println();
    }
}
