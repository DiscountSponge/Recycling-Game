package rhema.recyclingrangers;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.geometry.Rectangle2D;

public class Bin extends GameObject {
    private String acceptedType; // What this bin accepts

    public Bin(GraphicsContext gc, double x, double y, Image img, String acceptedType) {
        super(gc, x, y);
        this.img = img;
        this.acceptedType = acceptedType;
    }

    public String getAcceptedType() { return acceptedType; }

    public Rectangle2D getBounds() {
        return new Rectangle2D(x, y, 80, 100); // Bins are much bigger!
    }
    
    @Override
    public void update(double width, double height) {
        if (img != null) gc.drawImage(img, x, y, 120, 120);
    }
}