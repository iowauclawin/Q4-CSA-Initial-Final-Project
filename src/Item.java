import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;
import java.net.URL;

public class Item{
	private Image forward, backward, left, right; 	
	private AffineTransform tx;
	
	int dir = 0; 					//0-forward, 1-backward, 2-left, 3-right
	int width, height;
	int x, y;						//position of the object
	int vx, vy;						//movement variables
	double scaleWidth = 3;		//change to scale image
	double scaleHeight = 3; 		//change to scale image
	Rectangle hitbox;
	boolean movementNormal = true;
	String original;
	boolean picked = false;
	boolean normal = true;
	
	public Item() {
		 //load the image for Tree

		//alter these

		x = 0;
		y = 0;
		vx = 0;
		vy = 0;
		width = 56;
		height= 120;
		tx = AffineTransform.getTranslateInstance(0, 0);
		
		init(x, y); 				//initialize the location of the images
									//use your variables
	
		
	}
	
	public Item(int x, int y, int width, int height, String item) {
		this();
		this.x = x;
		this.y = y;
		original = item;
		forward = getImage("/imgs/" + item);
		hitbox = new Rectangle(x,y, width, height);
		init(x,y);
	}
	public void setMovement(String dir) {
		forward = getImage("/imgs/" + dir);
	}
	public void goBack() {
		forward = getImage("/imgs/" + original);
	}
	public void pickUp() {
		picked = true;
	}

	
	public int getVx() {
		return vx;
	}
	
	public void setVx(int x) {
		vx = x;
	}
	public void setVy(int y) {
		vy = y;
	}
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
	
	public void setX(int x) {
		this.x = x;
	}
	public void setY(int y) {
		this.y = y;
	}
	

	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		Graphics2D g2 = (Graphics2D) g;
		
		x+=vx;
		y+=vy;	
		hitbox.setFrame(x,y, width *scaleWidth*0.5, height *scaleHeight*0.5);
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