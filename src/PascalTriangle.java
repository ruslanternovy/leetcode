import java.util.ArrayList;
import java.util.List;

/**
 *
 118. Pascal's Triangle
 Easy
 Topics
 conpanies icon
 Companies
 You are given an integer numRows.

 Return the first numRows of Pascal's triangle.

 In Pascal's triangle, each number is the sum of the two numbers directly above it and the first and last number on each row must be equal to 1, as shown below:

      1
     1 1
    1 2 1
   1 3 3 1
  1 4 6 4 1

 Example 1:

 Input: numRows = 5
 Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
 Example 2:

 Input: numRows = 1
 Output: [[1]]


 Constraints:

 1 <= numRows <= 30
 */
public class PascalTriangle {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < numRows; i++ ) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < i + 1; j++) {
                if (j == 0 || j == i) {
                    Integer elementVal = 1;
                    row.add(elementVal);
                } else {
                    Integer prevRowElement1 = triangle.get(i - 1).get(j-1);
                    Integer prevRowElement2 = triangle.get(i - 1).get(j);
                    row.add(prevRowElement1 + prevRowElement2);
                }
            }
            triangle.add(row);
        }
        return triangle;
    }
}
