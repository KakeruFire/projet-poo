package Sprite;

public abstract class Machine extends Sprite {
    private String type;
    private int capacity;
    
    public Machine(String type, int capacity, int x, int y, int width, int height){
        super(x, y, width, height);
        this.type = type;
        this.capacity = capacity;
    }

    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public abstract void fonctionner();
}