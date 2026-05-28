import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;
import java.net.URL;

public class BattleBackground{
	private Image forward, backward, left, right; 	
	private AffineTransform tx;
	
	int dir = 0; 					//0-forward, 1-backward, 2-left, 3-right
	int width, height;
	int x, y;						//position of the object
	int vx, vy;						//movement variables
//	double scaleWidth = 8.52;		//change to scale image
//	double scaleHeight = 8; 		//change to scale image
	double scaleWidth = 6.5;		//change to scale image
	double scaleHeight = 5.8; 		//change to scale image
	
	boolean normal;
	String currentLocation;
	String returnLocation = "worldsbestbattlebg.png";
	
	public BattleBackground() {
		forward = getImage("/imgs/" + returnLocation); //load the image for Tree
		normal = true;

		//alter these

		x = 0;
		y = 0;
		vx = 0;
		vy = 0;
		
		tx = AffineTransform.getTranslateInstance(0, 0);
		currentLocation = "bg map (2)";
		init(x, y); 				//initialize the location of the images
									//use your variables
		
	}
	
	public BattleBackground(int x, int y) {
		this();
		this.x = x;
		this.y = y;
		init(x,y);
	}
	
	public void setVx(int x) {
		vx = x;
	}
	public void setVy(int y) {
		vy = y;
	}
	public int getVx() {
		return vx;
	}
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
	
	
	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		Graphics2D g2 = (Graphics2D) g;
		
		x+=vx;
		y+=vy;	
				init(x,y);
				
		g2.drawImage(forward, tx, null);
		
		switch(dir) {
		case 0:
			g2.drawImage(forward, tx, null);
			break;
		case 1:
			g2.drawImage(backward, tx, null);

			break;
		case 2:
			g2.drawImage(left, tx, null);

			break;
		case 3:
			g2.drawImage(right, tx, null);
			break;
		}

	}
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}
		
	private Image getImage(String path) {
		Image tempImage = null;
		try {
			URL imageURL = Sprite.class.getResource(path);
			tempImage = Toolkit.getDefaultToolkit().getImage(imageURL);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tempImage;
	}

}