import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;
import java.net.URL;

public class Player{
	private Image forward, backward, left, right; 	
	private AffineTransform tx;
	
	int dir = 0; 					//0-forward, 1-backward, 2-left, 3-right
	int width, height;
	int x, y;						//position of the object
	int vx, vy;						//movement variables
	double scaleWidth = 2;		//change to scale image
	double scaleHeight = 2; 		//change to scale image
	Rectangle hitbox;
	boolean movementNormal = true;
	int hp;
	int attack;
	int defence;
	int damageTaken;
	int basicAttackTime = 85;
	int specialAttackTime = 200;
	int timer = 0;
	int charge = 0;
	boolean ironEquipped = false;
	int increaseSpeed = 0;
	int level = 1;
	int exp = 0;
	
	public Player() {
		forward = getImage("/imgs/" + "character_v2.png"); //load the image for Tree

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
		hp = 51;
		defence = 49;
		attack = 20;
		damageTaken = 0;
		
	}
	
	public Player(int x, int y, int hp, int defence, int attack) {
		this();
		this.x = x;
		this.y = y;
		this.hp = hp;
		this.defence = defence;
		this.attack = attack;
		hitbox = new Rectangle(x+30,y, width, height);
		init(x,y);
	}
	public void setMovement(String dir) {
		forward = getImage("/imgs/" + dir);
	}
	public void levelUp() {
		level++;
		exp -= 50;
		attack += 10;
		defence += 10;
		hp += 10;
	}
	public void setMiddle() {
//		x = 925;
//		y = 480;
		x=740;
		y=350;
	}
	
	public void setDamaged(int num) {
		damageTaken += num;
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
		hitbox.setFrame((x+scaleWidth*0.5*35),y, width *scaleWidth*0.5, height *scaleHeight*0.5);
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