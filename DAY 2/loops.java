public class loops {
    public static void main(String[] args) {
        // for loop
        for (int i = 0; i < 5; i++) {
            System.out.println("For loop iteration: " + i);
        }

        // while loop
        int j = 10;
        int i=0;
        while (i<j) {
            System.out.println(i);
            i++;
        }

        // do-while loop
        int k = 10;
        do {
            System.out.println("Do-while loop iteration: " + k);
            k++;
        } while (k > 20);
    }
} 