package rhema.recyclingrangers;
//SIngleton
public class Manager {
	private static Manager instance = null;
	private int score=0;

	private boolean gameOver = false;
	private Manager() {
		
	}
	
	public static Manager getInstance() {
		if (instance==null) {
			instance = new Manager();
		}
		return instance;
	}
	
	public void addScore(int amount) {
		score += amount;
		
	}
	
	public int getLevel() {
		return level;
	}
	
	public int getScore() {
		return score;
	}
	public boolean isGameOver() { 
	    return gameOver; 
	}

	public void setGameOver(boolean isOver) { 
	    this.gameOver = isOver; 
	}

	// Add a helper to reset for restarts
	public void reset() {
	    score = 0;
	    gameOver = false;
	}
	
}
