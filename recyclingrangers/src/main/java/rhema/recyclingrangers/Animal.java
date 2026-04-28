package rhema.recyclingrangers;

import javafx.scene.image.Image;
import java.util.ArrayList;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * Animal Class
 * -------------------------------------------------------------------------
 * This class handles the logic for all moving creatures (Rats, Squirrels, Rabbits).
 * It extends GameObject to inherit positioning and basic rendering, adding 
 * autonomous movement, complex collision resolution, and screen boundary checks.
 */
public class Animal extends GameObject {

    // Velocity components: dx (change in x) and dy (change in y) per frame
    protected double dx; 
    protected double dy;

    /**
     * Constructor: Initializes the animal with a random velocity.
     */
    public Animal(GraphicsContext gc, double x, double y, Image img) {
        super(gc, x, y); // Initialize parent coordinates and graphics context
        this.img = img;
        
        /**
         * VELOCITY INITIALIZATION:
         * We want the animals to move immediately upon spawning.
         * 1. (Math.random() * 2 + 1) generates a speed between 1.0 and 3.0 pixels/frame.
         * This ensures they never have a 0 velocity (which would keep them stationary).
         * 2. The ternary check (Math.random() > 0.5 ? 1 : -1) randomly picks a 
         * left/right or up/down direction.
         */
        this.dx = (Math.random() * 2 + 1) * (Math.random() > 0.5 ? 1 : -1); 
        this.dy = (Math.random() * 2 + 1) * (Math.random() > 0.5 ? 1 : -1);
    }

    /**
     * HITBOX LOGIC:
     * Returns a Rectangle2D representing the "physical" presence of the animal.
     * Note: The image is drawn at 60x60, but the hitbox is 50x50. 
     * This "Inner Hitbox" technique allows sprites to overlap slightly before 
     * bouncing, preventing the game from feeling too "clunky" or rigid.
     */
    public Rectangle2D getBounds() {
        return new Rectangle2D(x, y, 50, 50); 
    }

    /**
     * COLLISION RESOLUTION:
     * Iterates through all objects to check for overlaps with other animals.
     * Logic is only applied if the 'other' object is an instance of Animal.
     */
    public void checkCollisions(ArrayList<GameObject> list) {
        for (GameObject other : list) {
            // Ensure we aren't checking collision against ourselves
            if (other != this && other instanceof Animal) {
                Animal a2 = (Animal) other;
                
                // Check if our 50x50 hitboxes are touching
                if (this.getBounds().intersects(a2.getBounds())) {
                    
                    /**
                     * 1. THE BOUNCE:
                     * Multiply velocity by -1 to instantly reverse the direction.
                     */
                    this.dx *= -1;
                    this.dy *= -1;
                    
                    /**
                     * 2. THE NUDGE (Anti-Stuck Logic):
                     * When two objects overlap, they can get "stuck" in a loop of 
                     * reversing direction every frame. To prevent this, we 
                     * manually push 'this' animal 3 pixels away from 'a2'.
                     * This ensures they are no longer intersecting in the next frame.
                     */
                    double nudgeX = (this.x < a2.x) ? -3 : 3;
                    double nudgeY = (this.y < a2.y) ? -3 : 3;
                    
                    this.x += nudgeX;
                    this.y += nudgeY;
                }
            }
        }
    }

    /**
     * FRAME UPDATE:
     * Handles movement and screen boundary collisions. 
     * Executed once per frame by the AnimationTimer.
     */
    @Override
    public void update(double width, double height) {
        // Apply the current velocity to the position
        x += dx;
        y += dy;

        /**
         * HORIZONTAL BOUNDARY CHECK:
         * width - 60 accounts for the image width so the animal doesn't 
         * walk partially off-screen.
         *
         * POSITION SNAPPING:
         * By setting x = 0 or x = width-60, we "snap" the animal back into 
         * the playable area, preventing it from getting trapped outside the wall.
         */
        if (x < 0) {
            dx *= -1;
            x = 0; 
        } else if (x > width - 60) {
            dx *= -1;
            x = width - 60;
        }

        /**
         * VERTICAL BOUNDARY CHECK:
         * Logic is identical to horizontal checks, applied to the y-axis.
         */
        if (y < 0) {
            dy *= -1;
            y = 0;
        } else if (y > height - 60) {
            dy *= -1;
            y = height - 60;
        }

        // RENDER: Draw the sprite at the final calculated x, y position
        if (img != null) {
            gc.drawImage(img, x, y, 60, 60);
        }
    }
}