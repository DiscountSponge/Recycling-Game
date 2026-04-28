package rhema.recyclingrangers;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class OakTree extends Plant {

    public OakTree(GraphicsContext gc, double x, double y, Image img) {
        super(gc, x, y, img);
        // Make sure to add an oak.png to your images folder!
       // this.img = new Image(getClass().getResource("/rhema/recyclingrangers/images/oakTree.png").toExternalForm());
    }

    @Override
    public double getPlantWidth() {
        return 100.0;
    }

    @Override
    public double getPlantHeight() {
        return 150.0;
    }
}