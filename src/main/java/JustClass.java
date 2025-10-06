public class JustClass {

    public static void main(String[] args) {
        String s = "Hello World!";
        System.out.println(s);

        int[] array = {5, 7, 1, 15, 4, 9, 2, 27, 13};

        JustClass justClass = new JustClass();
        justClass.insertionSort(array);
        for(int value : array){
            System.out.print(value + " ");
        }
    }

    public void bubbleSort(int[] array){

        for(int i = 0; i < array.length; i++){

            for(int j = 0; j < array.length - 1 - i; j++){
                if(array[j] > array[j+1]){
                    int current = array[j];
                    array[j] = array[j+1];
                    array[j+1] = current;
                }
            }
        }
    }

    public void insertionSort(int[] array){

        for(int i = 1; i < array.length; i++){
            int current = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > current){
                array[j+1] = array[j];
                j--;
            }

            array[j+1] = current;
        }
    }
}
