import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;
import java.net.URL;

public class Door{
	private Image forward, backward, left, right; 	
	private AffineTransform tx;
	
	int dir = 0; 					//0-forward, 1-backward, 2-left, 3-right
	int width, height;
	int x, y;						//position of the object
	int vx, vy;						//movement variables
	double scaleWidth = 18.0;		//change to scale image
	double scaleHeight = 18.0; 		//change to scale image
	
	
	boolean keyPut = false;
	Rectangle buildingHitbox;
	Rectangle doorHitbox;
	boolean locChange = false;
	String location;
	int startingX, startingY;
	int afterX, afterY;
	int minusBottom;
	int doorX, doorY;
	int doorWidth, doorHeight;
	String doorAfter;
	
	public Door() {
		 //load the image for Tree

		//alter these

		x = 0;
		y = 0;
		vx = 0;
		vy = 0;
		
		tx = AffineTransform.getTranslateInstance(0, 0);
		
		init(x, y); 				//initialize the location of the images
									//use your variables
		
	}
	
	public Door(int x, int y, String location, int afterX, int afterY, int minusBottom, int doorX, int doorY, int doorWidth, int doorHeight, int pixelWidth, int pixelHeight, String doorAfter) {
		this();
		forward = getImage("/imgs/" + location);
		this.x = x;
		this.y = y;
		startingX = x;
		startingY = y;
		this.afterX = afterX;
		this.afterY = afterY;
		this.location = location;
		width = pixelWidth;
		height = pixelHeight;
		buildingHitbox = new Rectangle(x, y-50, width, height);
		doorHitbox = new Rectangle(doorX, doorY, doorWidth, doorHeight);
		this.minusBottom = minusBottom;
		this.doorX = doorX;
		this.doorY = doorY;
		this.doorWidth = doorWidth;
		this.doorHeight = doorHeight;
		this.doorAfter = doorAfter;
		init(x,y);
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
	
	public void changeLoc() {
		if(locChange == false) {
			locChange = true;
			x = afterX;
			y = afterY;
		}
		forward = getImage("/imgs/" + doorAfter);
		scaleWidth = 2.0;
		scaleHeight = 2.0;
	}
	
	public void goBack(int x, int y) {
		if(locChange) {
			locChange = false;
			this.x = x;
			this.y = y;
		}
		forward = getImage("/imgs/" + location);
		scaleWidth = 18.0;
		scaleHeight = 18.0;
		
	}
	
	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		Graphics2D g2 = (Graphics2D) g;
		
		x+=vx;
		y+=vy;	
		if(locChange == false) {
			buildingHitbox.setFrame(x,y,width* scaleWidth,height* scaleHeight - minusBottom);
			doorHitbox.setFrame(x + doorX, y + doorY, doorWidth* scaleWidth, doorHeight* scaleHeight);
					init(x,y);
		}
		else {
			buildingHitbox.setFrame(0, 0, 0, 0);
			doorHitbox.setFrame(x, y, 63* scaleWidth, 30* scaleHeight);
				init(x,y);
		}
		
			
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