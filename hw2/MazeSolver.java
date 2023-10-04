package hw2;
// add your class hre
import java.util.ArrayList;
public class MazeSolver {
    //fields
    private final char OPEN = '.';
    private final char BLOCKED = '#';
    private final char START = 'S';
    private final char GOAL = 'G';
    private final char MARKED = '+';
    private final char UNMARKED = 'x';
    private char[][] maze;
    private ArrayList<String> mazePath = new ArrayList<String>();
    private int numCellsVisited;
    private int mazesSolved = 0;
    private int mazesTried = 0;
 
    public MazeSolver(){
 
    }
 
    /*
     * Find Starting Position and returns True if maze can be solved
     */
    public boolean solveMaze(char[][] maze){
        mazePath.clear();
        numCellsVisited = 0;
        mazesTried++;
        this.maze = maze;
        int startx = 0;
        int starty = 0;
        for(int i = 0;i < maze.length; i++){
            for (int j = 0; j < maze[i].length; j++) {
                if(maze[i][j] == START){
                    starty = i;
                    startx = j;
                }
            }
        }
        if(findPath(starty, startx)){
            maze[starty][startx] = START;
            mazesSolved++;
            return true;
        }else{
            return false;
        }
    }
    private boolean findPath(int y, int x){
        if(y >= 0 && y < maze.length){
            if(x >= 0 && x < maze[y].length){
                if(maze[y][x] == GOAL){
                    return true;
                }
                else if (maze[y][x] == BLOCKED || maze[y][x] == MARKED || maze[y][x] == UNMARKED){
                    return false;
                }else if(maze[y][x] == OPEN || maze[y][x] == START){
                    numCellsVisited++;
                    maze[y][x] = MARKED;
                    //North
                    if(findPath(y-1, x)){
                        mazePath.add("North");
                         return true;
                    }
                    //East
                    if(findPath(y, x+1)){
                        mazePath.add("East");
                        return true;
                    }
                    //South
                    if(findPath(y+1, x)){
                        mazePath.add("South");
                        return true;
                    }
                    //West
                    if(findPath(y, x-1)){
                        mazePath.add("West");
                        return true;
                    }
                    maze[y][x] = UNMARKED;
                    return false;
                }else{
                    return false;
                }
            }else
                return false;        
        }else
            return false;
    }
    public String[] getMoves(){
        String[] temp = new String[mazePath.size()];
        for(int i = 0; i < temp.length; i++){
            temp[i] = mazePath.get(temp.length-1-i);
        }
        return temp;
    }
    public int getNumCellsVisited(){
        return numCellsVisited;
    }
    public double getPerformance(){
        double performance = mazesSolved/mazesTried;
        return performance;
    }
}
 




