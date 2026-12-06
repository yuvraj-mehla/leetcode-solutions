package arrays;

import java.util.Arrays;

public class leetcode_832 {
    public static void main(String[] args) {

        int[][] image = {{1,1,0},{1,0,1},{0,0,0}};
        System.out.println(Arrays.toString(flipImage(image)));
        
    }
    static int[][] flipImage(int[][] image)
    {
        for (int i = 0; i < image.length; i++) {

            // Reverse each row
            int left = 0;
            int right = image[i].length - 1;

            while (left <= right) {

                int temp = image[i][left];
                image[i][left] = image[i][right];
                image[i][right] = temp;

                // Invert both elements
                image[i][left] ^= 1;

                if (left != right) {
                    image[i][right] ^= 1;
                }

                left++;
                right--;
            }
        }

        return image;
    }
}
