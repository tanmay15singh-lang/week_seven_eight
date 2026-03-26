import java.util.Random;

public class FootballTeamStats {

    // Method to calculate sum
    public static int sum(int[] arr) {
        int sum = 0;
        for (int i : arr) sum += i;
        return sum;
    }

    // Mean
    public static double mean(int[] arr) {
        return (double) sum(arr) / arr.length;
    }

    // Shortest
    public static int min(int[] arr) {
        int min = arr[0];
        for (int i : arr) {
            if (i < min) min = i;
        }
        return min;
    }

    // Tallest
    public static int max(int[] arr) {
        int max = arr[0];
        for (int i : arr) {
            if (i > max) max = i;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] heights = new int[11];
        Random rand = new Random();

        // Generate random heights (150–250 cm)
        for (int i = 0; i < heights.length; i++) {
            heights[i] = rand.nextInt(101) + 150;
        }

        System.out.println("Player Heights:");
        for (int h : heights) {
            System.out.print(h + " ");
        }

        System.out.println("\nShortest Height = " + min(heights));
        System.out.println("Tallest Height = " + max(heights));
        System.out.println("Mean Height = " + mean(heights));
    }
}