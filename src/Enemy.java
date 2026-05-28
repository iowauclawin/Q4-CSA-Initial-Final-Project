import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;
import java.net.URL;

public class Enemy{
	private Image forward, backward, left, right; 	
	private AffineTransform tx;
	
	int dir = 0; 					//0-forward, 1-backward, 2-left, 3-right
	int width, height;
	int x, y;						//position of the object
	static int vx, vy;						//movement variables
	double scaleWidth = 2;		//change to scale image
	double scaleHeight = 2; 		//change to scale image
	Rectangle hitbox;
	boolean movementNormal = true;
	int hp;
	int attack;
	int defence;
	int damageTaken;
	int charge = 0;
	String idle;
	int basicTimer;
	int specialTimer;
	int timer = 0;
	String basicAttack;
	String specialAttack;
	int exp;
	
	public Enemy() {
		 //load the image for Tree

		//alter these

		x = 0;
		y = 0;
		vx = 0;
		vy = 0;
		tx = AffineTransform.getTranslateInstance(0, 0);
		
		init(x, y); 				//initialize the location of the images
									//use your variables

		damageTaken = 0;
	}
	
	public Enemy(int x, int y, int width, int height, int hp, int defence, int attack, String image, String basicAttack, String specialAttack, int basicTimer, int specialTimer, int exp) {
		this();
		forward = getImage("/imgs/" + image);
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		idle = image;
		hitbox = new Rectangle(x,y, width, height);
		this.hp = hp;
		this.defence = defence;
		this.attack = attack;
		this.basicTimer = basicTimer;
		this.specialTimer = specialTimer;
		this.basicAttack = basicAttack;
		this.specialAttack = specialAttack;
		this.exp = exp;
		init(x,y);
	}
	public void setDamaged(int num) {
		damageTaken += num;
	}
	
	public int getVx() {
		return vx;
	}
	public static void speedGone() {
		vx = 0;
		vy = 0;
	}
	
	public static void setVx(int x) {
		vx = x;
	}
	public static void setVy(int y) {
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
	
	public void changeImg(String image) {
		forward = getImage("/imgs/" + image);
	}
	
	public void setIdle() {
		forward = getImage("/imgs/" + idle);
	}
	
	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		Graphics2D g2 = (Graphics2D) g;
		
		x+=vx;
		y+=vy;	
		hitbox.setFrame(x+60,y+30, width *scaleWidth, height *scaleHeight);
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