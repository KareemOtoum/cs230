import java.util.ArrayList;

public class LevelGrid {
    ArrayList<ArrayList<GridCell>> grid;

    // move a colorbased movable
    public Pair<Integer, Integer> 
        moveMovable(ColorBasedMovable movable, MoveDirection direction) {
        
        // get objects current position
        Pair<Integer, Integer> pos = movable.getPosition();

        // walk through level grid to see where it can move to next
        // and return that position
        return new Pair<Integer, Integer>(0, 0);
    }

    // move a non colorbased movable
    public Pair<Integer, Integer> 
        moveMovable(NonColorBasedMovable movable, MoveDirection direction) {
        
        // get objects current position
        Pair<Integer, Integer> pos = movable.getPosition();

        // walk through level grid to see where it can move to next
        // and return that position
        return new Pair<Integer, Integer>(0, 0);
    }

    public ArrayList<GameObject> getObjectsAt(Pair<Integer, Integer> position) {
        return grid.get(position.x).get(position.y).getObjects();
    }
}
