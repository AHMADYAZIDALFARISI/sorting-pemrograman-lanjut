public class BubbleSort {

    public static void bubbleSort(int[] A) {
        int n = A.length;
        boolean swapped;

        do {
            swapped = false;

            for (int i = 1; i < n; i++) {

                // Jika pasangan elemen tidak sesuai urutan (descending)
                if (A[i - 1] < A[i]) {

                    // Tukar posisi kedua elemen
                    int temp = A[i - 1];
                    A[i - 1] = A[i];
                    A[i] = temp;

                    // Menandai bahwa telah terjadi pertukaran
                    swapped = true;
                }
            }

        } while (swapped);
    }

    public static void main(String[] args) {

        int[] data = {5, 3, 8, 4, 2};

        System.out.println("Data sebelum sorting:");
        printArray(data);

        bubbleSort(data);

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
