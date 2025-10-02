public class Grid{
    private int[][] grid;
    private String[] colors = new String[]{"\u001B[32m","\u001B[30m","\u001B[31m","\u001B[33m","\u001B[34m","\u001B[35m","\u001B[36m"};
    public Grid(int[][] grid){
        this.grid=grid;
    }
    public void compress(int direction){
        switch(direction){
            case 0:
                compressUp();
                break;
            case 1:
                compressRight();
                break;
            case 3:
                compressLeft();
                break;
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