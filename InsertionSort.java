public class InsertionSort {

   

    public void sort(int[] array) {
        if (array == null || array.length <= 1) {
            return; 
        }

        int n = array.length;
        for (int i = 1; i < n; i++) {
            int key = array[i]; 
            int j = i - 1;

           
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j = j - 1;
            }
            array[j + 1] = key;
        }
    }

   
    public void sort(int[] array, boolean descending) {
        if (array == null || array.length <= 1) {
            return; 
        }

        int n = array.length;
        if (descending) {
           
            for (int i = 1; i < n; i++) {
                int key = array[i];
                int j = i - 1;

               
                while (j >= 0 && array[j] < key) { 
                    array[j + 1] = array[j];
                    j = j - 1;
                }
                array[j + 1] = key;
            }
        } else {
            sort(array);
        }
    }

    public static void main(String[] args) {
        InsertionSort sorter = new InsertionSort();

   
        int[] arrayCresc = {64, 25, 12, 22, 11};
        System.out.println("Array original: " + java.util.Arrays.toString(arrayCresc));
        sorter.sort(arrayCresc);
        System.out.println("Array ordenado: " + java.util.Arrays.toString(arrayCresc));
        System.out.println("---");

        int[] arrDecresc = {64, 25, 12, 22, 11};
        System.out.println("Array original : " + java.util.Arrays.toString(arrDecresc));
        sorter.sort(arrDecresc, true); 
        System.out.println("Array ordenado : " + java.util.Arrays.toString(arrDecresc));
        System.out.println("---");
      
        int[] arrayCresc = {5, 1, 4, 2, 8};
        System.out.println("Array original (crescente - via sobrecarga): " + java.util.Arrays.toString(arrayCresc));
        sorter.sort(arrayCresc, false);
        System.out.println("Array ordenado (crescente - via sobrecarga): " + java.util.Arrays.toString(arrayCresc));
    }
}
