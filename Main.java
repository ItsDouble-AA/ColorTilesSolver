
public class Main{
    public static void main(String[] args){
        System.out.println("Color Tiles Solver");
        
        int[][] arr = new int[][]{
            {-1,-1,1},
            {0,1,1},
            {0,0,2}
        };
        Grid grid = new Grid(arr);
        grid.printGrid();
        grid.compress(3);
        grid.printGrid();
        grid.compress(3);
        grid.printGrid();
        grid.compress(1);
        grid.printGrid();
        grid.compress(1);
        grid.printGrid();


    }
}
