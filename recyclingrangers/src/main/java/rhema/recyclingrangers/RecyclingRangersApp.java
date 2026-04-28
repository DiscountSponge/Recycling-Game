package rhema.recyclingrangers;

import java.util.ArrayList;
import java.util.Random;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

public class RecyclingRangersApp extends Application {
    // --- UI and Engine Components ---
    Pane root;
    Scene scene;
    Canvas canvas;
    GraphicsContext gc;
    FactoryClass factory;
    
    // --- Game State Tracking ---
    ArrayList<GameObject> list = new ArrayList<GameObject>(); // Holds all active game objects
    Random rnd = new Random(System.currentTimeMillis());
    Image deadPark, greenPark, alivePark;
    
    // --- Flags to prevent repeated spawning logic ---
    boolean rabbitsAdded = false;
    boolean squirrelsAdded = false;
    
    // --- Interaction Variables ---
    Trash draggedTrash = null;

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * The Main Game Loop (Runs ~60 frames per second)
     */
    AnimationTimer timer = new AnimationTimer() {
        @Override
        public void handle(long now) {
            double score = Manager.getInstance().getScore(); 
            double width = canvas.getWidth();
            double height = canvas.getHeight();
            
            // 1. GAME OVER CHECK: If the game is over, stop logic and show UI
            if (Manager.getInstance().isGameOver()) {
                drawGameOverUI(); 
                return; 
            }
            
            // 2. CLEAR/RESET FRAME: Prepare canvas and reset trash counter
            gc.setGlobalAlpha(1.0);
            gc.drawImage(deadPark, 0, 0, width, height);

            // --- DYNAMIC BACKGROUND: Shifts based on score ---
            double greenAlpha = Math.min(1.0, score / 50.0);
            gc.setGlobalAlpha(greenAlpha);
            gc.drawImage(greenPark, 0, 0, width, height);

            double aliveAlpha = Math.max(0.0, (score - 50) / 50.0);
            gc.setGlobalAlpha(aliveAlpha);
            gc.drawImage(alivePark, 0, 0, width, height);

            gc.setGlobalAlpha(1.0); // Reset alpha for sprites
            
            // 3. UPDATE & RENDER ANIMALS: Handle collisions and movement
            for (GameObject obj : list) {
                if (obj instanceof Animal) {
                    Animal a = (Animal) obj;
                    a.checkCollisions(list); 
                    a.update(width, height); 
                }
            }

            // 4. RENDERING ORDER: Draw squirrels, then trees/bushes based on score
            for(GameObject obj : list) {
                if (obj instanceof Squirrel) obj.update(width, height);
            }

            if (score >= 20) {
                double bushAlpha = Math.min(1.0, (score - 20) / 20.0);
                gc.setGlobalAlpha(bushAlpha);
                for(GameObject obj : list) {
                    if (obj instanceof Bush) obj.update(width, height);
                }
            }

            if (score >= 50) {
                double oakAlpha = Math.min(1.0, (score - 50) / 20.0);
                gc.setGlobalAlpha(oakAlpha);
                for(GameObject obj : list) {
                    if (obj instanceof OakTree) obj.update(width, height);
                }
            }

            if (score >= 100) {
                gc.setGlobalAlpha(1.0);
                for(GameObject obj : list) {
                    if (obj instanceof CherryTree) obj.update(width, height);
                }
            }

            // 5. DRAW STATIC OBJECTS: Bins and Trash
            gc.setGlobalAlpha(1.0);
            boolean currentlyHasTrash = false; // Local flag to check win condition
            
            for (GameObject obj : list) {
                if (obj instanceof Bin || obj instanceof Trash) {
                    obj.update(width, height);
                    if (obj instanceof Trash) currentlyHasTrash = true;
                }
            }

            // 6. POPULATION LOGIC: Swap Rats for Squirrels/Rabbits as score increases
            if (score >= 20 && score < 50 && !squirrelsAdded) {
                removeSpecificAnimals("rat");
                addSpecificAnimals("squirrel", 6, width, height);
                squirrelsAdded = true;
                rabbitsAdded = false; 
            } 
            else if (score < 20 && squirrelsAdded) {
                removeSpecificAnimals("squirrel");
                addSpecificAnimals("rat", 6, width, height);
                squirrelsAdded = false;
            }

            if (score >= 50 && !rabbitsAdded) {
                addSpecificAnimals("rabbit", 3, width, height);
                rabbitsAdded = true;
            } 
            else if (score < 50 && score >= 20 && rabbitsAdded) {
                removeSpecificAnimals("rabbit");
                rabbitsAdded = false;
            }
            
            // 7. UI & WIN/LOSE CONDITIONS
            drawScore(score);

            // END GAME: If score is too low OR all trash is cleaned up
            if (score < -10 || !currentlyHasTrash) {
                Manager.getInstance().setGameOver(true);
            }
        } 
    }; 

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Initialization of Scene and Canvas
        root = new Pane();
        Screen screen = Screen.getPrimary();
        Rectangle2D bounds = screen.getVisualBounds(); 
        double width = bounds.getWidth();
        double height = bounds.getHeight();
        scene = new Scene(root, width, height);
        canvas = new Canvas(width, height);
        gc = canvas.getGraphicsContext2D();
        
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true); 
        root.getChildren().add(canvas);
        primaryStage.show();
    
        // Load Environmental Assets
        deadPark = new Image(getClass().getResource("/rhema/recyclingrangers/images/deadPark.png").toExternalForm());
        greenPark = new Image(getClass().getResource("/rhema/recyclingrangers/images/nearDeadPark.png").toExternalForm());
        alivePark = new Image(getClass().getResource("/rhema/recyclingrangers/images/alivePark.png").toExternalForm());
        
        factory = new FactoryClass(gc);
        setupInitialLevel(canvas.getWidth(), canvas.getHeight());
        
        // MOUSE EVENTS: Handle clicking, dragging, and dropping trash
        scene.setOnMousePressed(e -> {
            for (int i = list.size() - 1; i >= 0; i--) {
                GameObject obj = list.get(i);
                if (obj instanceof Trash && ((Trash)obj).getBounds().contains(e.getX(), e.getY())) {
                    draggedTrash = (Trash)obj;
                    break; 
                }
            }
        });

        scene.setOnMouseDragged(e -> {
            if (draggedTrash != null) {
                draggedTrash.x = e.getX() - 20; 
                draggedTrash.y = e.getY() - 20;
            }
        });

        scene.setOnMouseReleased(e -> {
            if (draggedTrash != null) {
                for (GameObject obj : list) {
                    if (obj instanceof Bin) {
                        Bin bin = (Bin) obj;
                        if (draggedTrash.getBounds().intersects(bin.getBounds())) {
                            if (draggedTrash.getTrashType().equalsIgnoreCase(bin.getAcceptedType())) {
                                list.remove(draggedTrash); 
                                Manager.getInstance().addScore(5);  
                            } else {
                                Manager.getInstance().addScore(-2); 
                            }
                            break;
                        }
                    }
                }
                draggedTrash = null; 
            }
        });

        timer.start(); // Start the game clock
    }

    /**
     * Initial setup for the park's static objects
     */
    private void setupInitialLevel(double screenWidth, double screenHeight) {
        // [Existing logic for spawning Trees, Bins, Initial Rats, and Trash scatter]
        // This is where you call factory.createProduct(...) for your initial setup.
    }

    /**
     * Removes all animals of a specific type (class name) from the game list
     */
    public void removeSpecificAnimals(String type) {
        for (int i = list.size() - 1; i >= 0; i--) {
            GameObject obj = list.get(i);
            if (obj.getClass().getSimpleName().equalsIgnoreCase(type)) {
                list.remove(i);
            }
        }
    }
    
    /**
     * Adds a specified number of animals to the game list
     */
    public void addSpecificAnimals(String type, int amount, double width, double height) {
        for (int i = 0; i < amount; i++) {
            double rx = Math.random() * (width - 60);
            double ry = Math.random() * (height - 60);
            list.add(factory.createProduct(type, rx, ry));
        }
    }
    
    /**
     * Draws the score HUD
     */
    private void drawScore(double score) {
        gc.setFill(Color.WHITE);
        gc.setStroke(Color.BLACK);
        gc.setFont(new javafx.scene.text.Font("Arial", 30));
        gc.fillText("Score: " + (int)score, 20, 40);
        gc.strokeText("Score: " + (int)score, 20, 40);
    }

    /**
     * Draws the full-screen Game Over message
     */
    private void drawGameOverUI() {
        gc.setGlobalAlpha(0.6);
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setGlobalAlpha(1.0);

        gc.setFill(Color.RED);
        gc.setFont(new javafx.scene.text.Font("Arial", 80));
        gc.fillText("GAME OVER", canvas.getWidth()/2 - 220, canvas.getHeight()/2);
    }
}