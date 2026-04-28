package rhema.recyclingrangers;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class CherryTree extends Plant {

    public CherryTree(GraphicsContext gc, double x, double y, Image img) {
        super(gc, x, y, img);
        // Make sure to add a cherry.png to your images folder!
      
    }

    @Override
    public double getPlantWidth() {
        return 200.0; // Much wider
    }

    @Override
    public double getPlantHeight() {
        return 250.0; // Much taller
    }
}