public class Grid{
    private int[][] grid;
    private String[] colors = new String[]{"\u001B[32m","\u001B[30m","\u001B[31m","\u001B[33m","\u001B[34m","\u001B[35m","\u001B[36m"};
    public Grid(int[][] arr){
        grid= new int[arr.length][arr.length];
        setGrid(arr);
    }
    public void setGrid(int[][] arr){
        for(int i = 0;i<arr.length;i++){
            for(int j = 0;j<arr.length;j++){
                grid[i][j]=arr[i][j];
            }
        }
        //System.out.println("SET GRID");
    }
    public void executeMoves(int[] moves){
        for(int i : moves){
            if(i==-1){
                break;
            }
            compress(i);
            //printGrid();
            clear();
            //printGrid();
        }
 
    }
    public boolean isZero(){
        for(int[] row : grid){
            for(int i : row){
                if(!(i==-1||i==0)){
                    return false;
                }
            }
        }
        return true;
    }
    public void clear(){
        for(int i = 0;i<grid.length;i++){
            for(int j = 0;j<grid.length;j++){
                if(grid[i][j]>0){
                    int connected = getConnected(grid[i][j],i,j,new boolean[grid.length][grid.length]);
                    //System.out.println(connected + " at "+i+", "+j+" Value: "+grid[i][j]);
                    if(connected==4){
                        clearAt(grid[i][j], i, j);
                    }
                }
            }
        }
    }
    private void clearAt(int value, int i, int j){
        if(!inBounds(i,j)){
            return;
        }
        if(grid[i][j]!=value){
            return;
        }
        grid[i][j]=0;
        clearAt(value, i+1, j);
        clearAt(value, i-1, j);
        clearAt(value, i, j+1);
        clearAt(value, i, j-1);
    }
    private int getConnected(int value, int i, int j, boolean[][] checked){
        if(!inBounds(i,j)){
            return 0;
        }
        if(grid[i][j]!=value){
            return 0;
        }
        if(checked[i][j]){
            return 0;
        }

        checked[i][j]=true;
        return 1+getConnected(value, i+1, j,checked)+getConnected(value, i-1, j,checked)+getConnected(value, i, j+1,checked)+getConnected(value, i, j-1,checked);

    }
    private boolean inBounds(int i, int j){
        return !(i<0 || j<0 || i>=grid.length || j>=grid.length);
    }
    public void compress(int direction){
        switch(direction){
            case 0:
                compressUp();
                break;
            case 1:
                compressRight();
                break;
            case 2:
                compressDown();
                break;
            case 3:
                compressLeft();
                break;
        }
    }
    private void compressDown(){
        for(int k = 0;k<grid.length;k++){
            for(int i = grid.length-2;i>=0;i--){
                if(grid[i][k]!=-1 && grid[i+1][k]==0){
                    grid[i+1][k]=grid[i][k];
                    grid[i][k]=0;
                }
            }
        }
    }
    private void compressUp(){
        for(int k = 0;k<grid.length;k++){
            for(int i = 1;i<grid.length;i++){
                if(grid[i][k]!=-1 && grid[i-1][k]==0){
                    grid[i-1][k]=grid[i][k];
                    grid[i][k]=0;
                }
            }
        }
    }
    private void compressLeft(){
        for(int[] row : grid){
            for(int i = 1;i<row.length;i++){
                if(row[i]!=-1 && row[i-1]==0){
                    row[i-1]=row[i];
                    row[i]=0;
                }
            }
        }
    }
    private void compressRight(){
        for(int[] row : grid){
            for(int i = row.length-2;i>=0;i--){
                if(row[i]!=-1 && row[i+1]==0){
                    row[i+1]=row[i];
                    row[i]=0;
                }
            }
        }
    }
    private String format(int i){
        String s = i+"";
        if(s.length()==2){
            return s;
        }
        return " "+s;
    }
    public void printGrid(){
        for(int[] row : grid){
            for(int i : row){
                System.out.print(colors[i+1]+format(i));
            }   
            System.out.println();
        }
        System.out.println("\u001B[37m");
    }
}