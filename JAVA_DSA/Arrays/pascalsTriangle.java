import java.util.*;

class PascalTriangle {

    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> result = new ArrayList<List<Integer>>();

        result.add(new ArrayList<Integer>());
        result.get(0).add(1);

        for(int row = 1; row < numRows; row++) {

            List<Integer> newRow = new ArrayList<Integer>();

            // first element always 1
            newRow.add(1);

            List<Integer> prevRow = result.get(row - 1);

            for(int i = 1; i < row; i++) {

                newRow.add(
                    prevRow.get(i)
                    +
                    prevRow.get(i - 1)
                );
            }

            // last element always 1
            newRow.add(1);

            result.add(newRow);
        }

        return result;
    }


    public static void main(String[] args) {

        PascalTriangle obj = new PascalTriangle();

        int numRows = 5;

        List<List<Integer>> ans = obj.generate(numRows);

        System.out.println("Pascal Triangle:");

        for(List<Integer> row : ans) {
            System.out.println(row);
        }
    }
}