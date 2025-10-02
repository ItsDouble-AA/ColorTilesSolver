
public class Main{
    private static int[] moves;
    private static int[][] arr;
    public static void main(String[] args){
        System.out.println("Color Tiles Solver");
        
        arr = new int[][]{
            {1,2,0,0,0,2,2,0,0},
            {3,-1,2,1,-1,0,0,0,0},
            {0,0,0,0,3,1,0,0,0},
            {3,1,-1,0,-1,4,0,0,0},
            {3,-1,5,-1,4,4,0,4,0},
            {-1,5,0,0,5,6,7,0,6},
            {8,0,7,0,5,8,6,0,0},
            {0,0,7,0,7,0,6,0,0},
            {0,0,0,0,8,8,0,0,0},

            
        };
        int[][] oldGrid = arr;
        Grid grid = new Grid(arr);
        int numMoves = 15;
        moves = new int[numMoves];
        for(int i = 0;i<moves.length;i++){
            moves[i]=-1;
        }
        String[] dir = new String[]{"Up","Right","Down","Left"};
        while(!isDone()){
            moves[0]++;
            carryOver();
            // for(int j : moves){
            //     System.out.print(j+", ");
            // }
            // System.out.println();
            grid.setGrid(oldGrid);
            grid.executeMoves(moves);
            //grid.printGrid();
            if(grid.isZero()){
                for(int j : moves){
                    System.out.print((j!=-1?dir[j]:"")+", ");
                    
                }
                break;

            }
            
        }
        System.out.println("DONE");
        //printArr(arr);
        



    }
    public static void printArr(int[][] arr){
        for(int[] row : arr){
            for(int i : row){
                System.out.print(i);
            }   
            System.out.println();
        }
        System.out.println("\u001B[37m");
    }
    public static boolean isDone(){
        for(int i : moves){
            if(i!=4){
                return false;
            }
        }
        return true;
    }
    public static void carryOver(){
        int i = 0;
        while(moves[i]==5){
            moves[i]=0;
            i++;
            moves[i]++;
        }
    }
}
