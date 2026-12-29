import java.util.Scanner;
class SwitchCondition {

    static void printArrayElements(int array_Size, int[] array) {

        for (int index = 0; index < array_Size; index++) {
            System.out.println("Element at index " + index + ": " + array[index]);
        }
    }

    static void bubbleSort(int array_Size, int[] array) {
        for (int counter = 0; counter < array_Size; counter++) {
            for (int index = 0; index < (array_Size - 1); index++) {
                if (array[index] > array[index + 1]) {

                    array[index] = array[index] + array[index + 1];
                    array[index + 1] = array[index] - array[index + 1];
                    array[index] = array[index] - array[index + 1];
                }
            }
        }
    }
    public static void main(String[] args) {
        int array_Size = 5;
        int[] array = { 5, 2, 8, 1, 3 };
        Scanner scanner = new Scanner(System.in);
        int choice;
        System.out.println("Enter your choice (1 for print array, 2 for sort array, 3 to exit): ");
        choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Array before sorting:");
                printArrayElements(array_Size, array);
                break;
            case 2:
                bubbleSort(array_Size, array);
                System.out.println("Array after sorting:");
                printArrayElements(array_Size, array);
                break;
            case 3:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice!");
        }
        scanner.close();
    }

}
