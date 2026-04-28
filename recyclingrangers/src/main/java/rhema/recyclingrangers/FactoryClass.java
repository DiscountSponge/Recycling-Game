package rhema.recyclingrangers;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class FactoryClass implements FactoryIF {
	private GraphicsContext gc;
	private Image oakPic, cherryPic, bushPic, squirrelPic, ratPic, rabbitPic, applePic, pizzaPic, bottlePic, newsPic, bagPic, recycleBinPic, compostBinPic, landFillBinPic;

	public FactoryClass(GraphicsContext gc) {
		this.gc = gc;
		
		oakPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/oakTree.png").toExternalForm());
		cherryPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/liveCherryTree.png").toExternalForm());
		bushPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/liveBush.png").toExternalForm());
		
		// Loading the animal images
		squirrelPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/squirrel.png").toExternalForm());
		ratPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/rat.png").toExternalForm());
		
		// CHECK THIS PATH: You had "/recyclerangers/" (missing 'ing') in your code
		rabbitPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/bunny.png").toExternalForm());
		applePic = new Image(getClass().getResource("/rhema/recyclingrangers/images/appleCore.png").toExternalForm());
		bottlePic = new Image(getClass().getResource("/rhema/recyclingrangers/images/bottle.png").toExternalForm());
		pizzaPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/pizza.png").toExternalForm());
		bagPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/paperBag.png").toExternalForm());
		newsPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/newspaper.png").toExternalForm());
		
		recycleBinPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/recycleBin.png").toExternalForm());
		compostBinPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/compostBin.png").toExternalForm());
		landFillBinPic = new Image(getClass().getResource("/rhema/recyclingrangers/images/landFillBin.png").toExternalForm());
	}

	@Override
	public GameObject createProduct(String discrim, double x, double y) {
		if (discrim.equalsIgnoreCase("squirrel")) {
			return new Squirrel(gc, x, y, squirrelPic);
		} else if (discrim.equalsIgnoreCase("cherry")) {
			return new CherryTree(gc, x, y, cherryPic);
		} else if (discrim.equalsIgnoreCase("oak")) {
			return new OakTree(gc, x, y, oakPic);
		} else if (discrim.equalsIgnoreCase("bush")) {
			return new Bush(gc, x, y, bushPic);
		} else if (discrim.equalsIgnoreCase("rat")) {
			return new Rat(gc, x, y, ratPic);
		} else if (discrim.equalsIgnoreCase("rabbit")) {
			// FIX: You had "return new Rat" here previously!
			return new Rabbit(gc, x, y, rabbitPic);
		}
		
		
		else if (discrim.equalsIgnoreCase("bottle")){
		    return new Trash(gc, x, y, bottlePic, "recycle");
		} 
		else if (discrim.equalsIgnoreCase("news")) {
			 return new Trash(gc, x, y, newsPic, "recycle");
		}
		else if (discrim.equalsIgnoreCase("apple")) {
		    return new Trash(gc, x, y, applePic, "compost");
		} 
		else if (discrim.equalsIgnoreCase("pizza")) {
			return new Trash(gc,x,y,pizzaPic,"compost");
		}
		
		else if (discrim.equalsIgnoreCase("bag")) {
		    return new Trash(gc, x, y, bagPic, "landfill");
		}

		// --- BINS ---
		else if (discrim.equalsIgnoreCase("recycleBin")) {
		    return new Bin(gc, x, y, recycleBinPic, "recycle");
		}
		
		else if (discrim.equalsIgnoreCase("compostBin")) {
		    return new Bin(gc, x, y, compostBinPic, "compost");
		}
		
		else if (discrim.equalsIgnoreCase("landFillBin")) {
		    return new Bin(gc, x, y, landFillBinPic, "landFill");
		}
		

		return null;
	} // Closed the method properly
} // Closed the class properly