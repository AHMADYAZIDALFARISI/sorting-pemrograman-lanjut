public class SelectionSortEksperimen {

    public static void selectionSort(int[] A) {
        int numItems = A.length;
        int perbandingan = 0;
        int pertukaran = 0;

        for (int i = 0; i < numItems - 1; i++) {

            for (int j = i + 1; j < numItems; j++) {
                perbandingan++;

                // Jika elemen saat ini lebih besar dari elemen pembanding (ascending)
                if (A[i] > A[j]) {

                    // Tukar posisi kedua elemen
                    int temp = A[i];
                    A[i] = A[j];
                    A[j] = temp;
                    pertukaran++;
                }
            }
        }

        System.out.println("Jumlah perbandingan : " + perbandingan);
        System.out.println("Jumlah pertukaran   : " + pertukaran);
    }

    public static void ujiData(String label, int[] data) {
        System.out.println("=== " + label + " ===");
        System.out.print("Data sebelum sorting : ");
        printArray(data);

        selectionSort(data);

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
