public abstract class NonColorBasedMovable extends Moveable {

    protected boolean move(MoveDirection direction) {
        Pair<Integer, Integer> prevPos = position;

        Pair<Integer, Integer> next = levelGrid.moveMovable(this, direction);

        if(prevPos != next) { // need to check collisions on new cell
            handleCollisions(levelGrid.getObjectsAt(next));
        }

        return prevPos != next;
    }
}