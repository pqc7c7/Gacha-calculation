package SparseArr;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TwoDArr {
    int row;
    int col;
    int[][] arr;
    public void creat(int row, int col) {
        arr = new int[row][col];
        this.row = row;
        this.col = col;
    }
    public void insert(int row, int col, int value){
        arr[row-1][col-1] = value;
    }

    public void transform(SparseArr s) {
        int sum = s.arr[0][2];
        this.arr = new int[s.arr[0][0]][s.arr[0][1]];
        for (int i = 1; i <= sum; i++) {
            this.arr[s.arr[i][0]][s.arr[i][1]] = s.arr[i][2];
        }
    }

    public void print() {
        for (int[] i: arr) {
            for (int j: i) {
                System.out.print(j + "\t");
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        TwoDArr q = new TwoDArr();
        q.creat(11,11);
        q.insert(2,3, 1);
        q.insert(3,4, 4);
        SparseArr s = new SparseArr();
        s.transform(q);
        s.print();
        TwoDArr p = new TwoDArr();
        p.transform(s);
        p.print();
    }
}
