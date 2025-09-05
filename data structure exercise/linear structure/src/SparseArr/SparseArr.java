package SparseArr;

public class SparseArr {

    int[][] arr;
    public void transform(TwoDArr q) {
        int sum = getValueNum(q);
        arr = new int[sum+1][3];
        arr[0][0] = q.row;
        arr[0][1] = q.col;
        arr[0][2] = sum;
        int count = 1;
        for (int i = 0; i < q.row; i++ ) {
            for (int j = 0; j < q.col; j++) {
                if(q.arr[i][j] != 0) {
                    this.arr[count][0] = i;
                    this.arr[count][1] = j;
                    this.arr[count][2] = q.arr[i][j];
                    count++;
                }
            }
        }
    }
    public int getValueNum(TwoDArr q) {
        int sum =0;
        for (int[] row: q.arr) {
            for (int element: row) {
                if(element != 0) {
                    sum++;
                }
            }
        }

        return sum;
    }
    public void print() {
        for (int[] i : arr) {
            for (int j : i) {
                System.out.print(j + "\t");
            }
            System.out.println();
        }
    }

//    public int getCount(TwoDArr q) {
//        int count = 0;
//        for (int[] i: q.arr) {
//            for (int j: i) {
//
//            }
//        }
//        return count;
//    }

}
