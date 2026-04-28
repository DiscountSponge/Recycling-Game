package rhema.recyclingrangers;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.geometry.Rectangle2D;

public class Trash extends GameObject {
    private String trashType; // "recycle", "compost", or "landfill"

    public Trash(GraphicsContext gc, double x, double y, Image img, String trashType) {
        super(gc, x, y);
        this.img = img;
        this.trashType = trashType;
    }

    public String getTrashType() { return trashType; }

    public Rectangle2D getBounds() {
        return new Rectangle2D(x, y, 60, 60); // Trash is a bit smaller
    }
    
    @Override
    public void update(double width, double height) {
        if (img != null) gc.drawImage(img, x, y, 40, 40);
    }
}