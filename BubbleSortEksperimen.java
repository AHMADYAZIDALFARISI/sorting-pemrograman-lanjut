public class BubbleSortEksperimen {

    public static void bubbleSort(int[] A) {
        int n = A.length;
        boolean swapped;
        int pass = 0;
        int perbandingan = 0;
        int pertukaran = 0;

        do {
            swapped = false;
            pass++;

            for (int i = 1; i < n; i++) {
                perbandingan++;

                // Jika pasangan elemen tidak sesuai urutan (ascending)
                if (A[i - 1] > A[i]) {

                    // Tukar posisi kedua elemen
                    int temp = A[i - 1];
                    A[i - 1] = A[i];
                    A[i] = temp;

                    // Menandai bahwa telah terjadi pertukaran
                    swapped = true;
                    pertukaran++;
                }
            }

        } while (swapped);

        System.out.println("Jumlah pass         : " + pass);
        System.out.println("Jumlah perbandingan : " + perbandingan);
        System.out.println("Jumlah pertukaran   : " + pertukaran);
    }

    public static void ujiData(String label, int[] data) {
        System.out.println("=== " + label + " ===");
        System.out.print("Data sebelum sorting : ");
        printArray(data);

        bubbleSort(data);

        System.out.print("Data setelah sorting : ");
        printArray(data);
        System.out.println();
    }

    public static void main(String[] args) {
        int[] dataAcak = {64, 34, 25, 12, 22};
        int[] dataTerurut = {11, 12, 22, 25, 64};
        int[] dataTerbalik = {64, 34, 25, 22, 11};

        ujiData("1. Data Acak", dataAcak);
        ujiData("2. Data Terurut", dataTerurut);
        ujiData("3. Data Terurut Terbalik", dataTerbalik);
    }

    // Method untuk menampilkan array
    public static void printArray(int[] A) {
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }
        System.out.println();
    }
}
