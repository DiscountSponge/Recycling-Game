package rhema.recyclingrangers;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Bush extends Plant {

    public Bush(GraphicsContext gc, double x, double y, Image img) {
        super(gc, x, y, img);
        // Make sure to add a bush.png to your images folder!
    }

    @Override
    public double getPlantWidth() {
        return 100.0; // Small and compact
    }

    @Override
    public double getPlantHeight() {
        return 100.0; 
    }
}