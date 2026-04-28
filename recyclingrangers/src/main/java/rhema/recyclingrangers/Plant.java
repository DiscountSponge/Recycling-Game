package rhema.recyclingrangers;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class Plant extends GameObject {

    public Plant(GraphicsContext gc, double x, double y, Image img) {
        super(gc, x, y);
        this.img = img;
    }

    @Override
    public void update(double width, double height) {
        // Plants stay completely still. We just draw the image 
        // using the dimensions provided by the specific subclasses.
        if (img != null) {
            gc.drawImage(img, x, y, getPlantWidth(), getPlantHeight());
        }
    }

    // Every specific plant must define how big it is
    public abstract double getPlantWidth();
    public abstract double getPlantHeight();
}