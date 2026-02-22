import java.util.ArrayList;

public class ISChecker {

    public static boolean isIndependentSet(ArrayList<Integer> hypothesizedSet, int[][] adjacencyMatrix) {
        // Implement this function
    }

    public static void main(String[] args) {
        int[][] graph = {
                {0, 1, 0, 1},
                {1, 0, 1, 0},
                {0, 1, 0, 1},
                {1, 0, 1, 0}
        };

        ArrayList<Integer> potentialSet = new ArrayList<>();
        potentialSet.add(1);
        potentialSet.add(3);
        
        System.out.println(isIndependentSet(potentialSet, graph));
    }

}
