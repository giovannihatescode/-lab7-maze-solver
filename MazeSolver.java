public class MazeSolver {

    private char[][] maze;

    public MazeSolver(char[][] maze) {
        this.maze = maze;
    }

    // Print the current maze
    public void printMaze() {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("--------------------");
    }

    // Find the starting position
    public boolean solve() {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (maze[i][j] == 'S') {
                    return solve(i, j);
                }
            }
        }
        return false;
    }

    // Recursively search for the finish
    private boolean solve(int row, int col) {

        // Check maze boundaries
        if (row < 0 || row >= maze.length ||
            col < 0 || col >= maze[row].length) {
            return false;
        }

        // Check for walls or visited cells
        if (maze[row][col] == '#' ||
            maze[row][col] == '.') {
            return false;
        }

        // Check if the finish has been reached
        if (maze[row][col] == 'F') {
            return true;
        }

        // Save the original cell and mark it as visited
        char original = maze[row][col];
        maze[row][col] = '.';

        // Try North, East, South, and West
        if (solve(row - 1, col) ||
            solve(row, col + 1) ||
            solve(row + 1, col) ||
            solve(row, col - 1)) {

            // Preserve the starting position
            if (original == 'S') {
                maze[row][col] = 'S';
            }

            return true;
        }

        // Backtrack if no direction works
        maze[row][col] = original;
        return false;
    }

    public static void main(String[] args) {

        // Test 1: Maze with a solution
        char[][] solvableMaze = {
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', 'S', ' ', '#', ' ', ' ', '#'},
            {'#', ' ', ' ', '#', ' ', '#', '#'},
            {'#', ' ', '#', ' ', ' ', ' ', '#'},
            {'#', ' ', ' ', ' ', '#', 'F', '#'},
            {'#', '#', '#', '#', '#', '#', '#'}
        };

        // Test 2: Maze without a solution
        char[][] unsolvableMaze = {
            {'#', '#', '#', '#', '#'},
            {'#', 'S', ' ', '#', '#'},
            {'#', ' ', '#', 'F', '#'},
            {'#', '#', '#', '#', '#'}
        };

        System.out.println("TEST 1: Solvable Maze");

        MazeSolver solver1 = new MazeSolver(solvableMaze);

        System.out.println("Original Maze:");
        solver1.printMaze();

        if (solver1.solve()) {
            System.out.println("Solution Found:");
        } else {
            System.out.println("No Solution Found:");
        }

        solver1.printMaze();

        System.out.println("TEST 2: Unsolvable Maze");

        MazeSolver solver2 = new MazeSolver(unsolvableMaze);

        System.out.println("Original Maze:");
        solver2.printMaze();

        if (solver2.solve()) {
            System.out.println("Solution Found:");
        } else {
            System.out.println("No Solution Found:");
        }

        solver2.printMaze();
    }
}