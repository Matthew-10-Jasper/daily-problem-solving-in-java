import java.util.*;
public class BrickBreaker{
    public static void main(String[] args){
        GameBoard board = new GameBoard(7,7);
        board.placebrick(3, 2, 1);
        board.placebrick(3, 3, 1);
        Scanner sc = new Scanner(System.in);
        while (true) {
            board.displaygrid();
            if (board.getRemainingLives() <= 0) {
                System.out.println("Game Over! No lives remaining.");
                break;
            }
            if(board.areAllBricksDestroyed()){
                System.out.println("Hurry! you won the game");
                System.exit(0);
            }
            System.out.print("Enter direction (st/lt/rt): ");
            String direction = sc.next().toLowerCase();

            int[] currentPos = board.getBallLocation();

            switch (direction) {
                case "lt" ->
                    board.moveBall(currentPos[0], currentPos[1], -1, -1);

                case "rt" ->
                    board.moveBall(currentPos[0], currentPos[1], -1, 1);

                case "st" ->
                    board.moveBall(currentPos[0], currentPos[1], -1, 0);

                default ->
                    System.out.println("Invalid direction! Use st, lt, or rt.");
            }
        }

        sc.close();
    }
    static class GameBoard{
        private final String WALL = "w";
        private final String BRICK = "b";
        private final String BALL = "o";
        private final String EMPTY = " ";
        private final String GROUND = "g";

        private final String[][] grid;
        Map<Integer,Integer> brickstrength = new HashMap<>();
        private int[] ballpos;
        private int lives;

        public GameBoard(int row,int col){
            grid = new String[row][col];
            brickstrength = new HashMap<>();
            lives = 10;

            initailizeboard();
            placeball();
        }
        public void initailizeboard(){
            for(int i=0;i<grid.length;i++){
                for(int j=0;j<grid[0].length;j++){
                    if(i==0 || j==0 || j==grid[0].length - 1){
                        grid[i][j] = WALL;
                    }
                    else if(i==grid.length-1){
                        grid[i][j] = GROUND;
                    }
                    else{
                        grid[i][j] = EMPTY;
                    }
                }
            }
        }
        public void placeball(){
            int r = grid.length-1;
            int c = grid[0].length / 2;
            grid[r][c] = BALL;
            ballpos = new int[]{r,c};
        }
        public void placebrick(int r,int c,int s){
            grid[r][c] = BRICK;
            brickstrength.put(calculatepos(r,c),s);
        }
        private int calculatepos(int r,int c){
            return r*grid[0].length + c + 1;
        }
        public void moveBall(int startrow,int startcol,int rowdir,int coldir){
            moveBallinDir(startrow,startcol,rowdir,coldir);
            if(!grid[startrow][startcol].equals(BALL)){
                grid[startrow][startcol]=GROUND;
            }
        }
        public boolean areAllBricksDestroyed() {
            return brickstrength.isEmpty();
        }
        public void moveBallinDir(int row,int col,int rowdir,int coldir){
            while(!grid[row][col].equals(WALL)){
                if(grid[row][col].equals(BRICK)){
                    handleBrickCollision(row,col);
                    return;
                }
                animateBallmove(row,col);
                col+=coldir;
                row+=rowdir;
            }
            handlewallcollision(row,col);
            rowdir = 0;
            coldir *= -1;
            if(coldir==0){
                moveBalldown(row+1,col);
            }
            else{
                moveBallinDir(row, col+coldir, rowdir, coldir);
            }
        }
        private void handleBrickCollision(int row,int col){
            moveBalldown(row,col);
        }
        private void handlewallcollision(int row,int col){
            grid[row][col]=BALL;
            displaygrid();
            pause();
            grid[row][col]=WALL;
        }
        private void moveBalldown(int startrow,int col){
            int row = startrow;
            while(row<grid.length){
                animateBallmove(row,col);
                row++;
            }
            ballpos = new int[]{row-1,col};
            grid[ballpos[0]][ballpos[1]]=BALL;
        }
        private void animateBallmove(int row,int col){
            if(grid[row][col].equals(BRICK)){
                reducestrength(row,col);
                if(brickstrength.get(calculatepos(row, col))==0){
                    brickstrength.remove(calculatepos(row, col));
                    grid[row][col] = EMPTY;
                }
            }
            else{
                grid[row][col]=BALL;

                displaygrid();
                pause();

                grid[row][col]=EMPTY;
            }
        }
        public void reducestrength(int row,int col){
            int pos = calculatepos(row, col);
            lives--;
            if(lives>=0){
                brickstrength.put(pos,brickstrength.get(pos)-1);
            }
        }
        private void pause(){
            try {

                Thread.sleep(1000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }
        }
        public void displaygrid(){
            for(int i=0;i<grid.length;i++){
                for(int j=0;j<grid[0].length;j++){
                    System.out.print(grid[i][j]+" ");
                }
                System.out.println();
            }
            System.out.println("Remaining lives: " + lives);
        }
        public int[] getBallLocation() {
            return ballpos;
        }

        public int getRemainingLives() {
            return lives;
        }
    }
}
