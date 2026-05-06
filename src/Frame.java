import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Frame extends JPanel implements ActionListener, MouseListener, KeyListener {
	
	//Timer related variables
	int waveTimer = 5; //each wave of enemies is 20s
	long ellapseTime = 0;
	Font timeFont = new Font("Courier", Font.BOLD, 20);
	int level = 0;
	
	
	Font myFont = new Font("Courier", Font.BOLD, 40);
	//SimpleAudioPlayer backgroundMusic = new SimpleAudioPlayer("scifi.wav", false);
	//	Music soundBang = new Music("bang.wav", false);
	//	Music soundHaha = new Music("haha.wav", false);
	Background bg = new Background(-13000,-10000);
	Player player = new Player(925,480);
	Door door = new Door(850+250, 440 + 490, "hi", 500, 1075);
	House basicHouse = new House(400,0);
	//frame width/height
	int width = 2560;
	int height = 1440;	
	
	
	//1 object example
	//Bat bat = new Bat(100, 100);
	
	//multiple objects! - for a row of obstacles
	//Bat[] batRow = new Bat[10];
	
	/* paint the objects */
	public void paint(Graphics g) {
		super.paintComponent(g);
		g.setFont(timeFont);
		bg.paint(g);
		
		
		basicHouse.paint(g);
		door.paint(g);
		
		if(bg.getVx() > 0) {
			player.setMovement("character_moving_left.gif");
		}
		else if(bg.getVx() < 0) {
			player.setMovement("character_moving_right.gif");
		}
		else {
			player.setMovement("character_v2.png");
		}
		player.paint(g);
		g.setColor(Color.BLUE);
		g.drawRect((int)door.hitbox.getX(),(int) door.hitbox.getY(), (int)door.hitbox.getWidth(), (int)door.hitbox.getHeight());
		g.setColor(Color.RED);
		g.drawRect((int)player.hitbox.getX(), (int)player.hitbox.getY(), (int)player.hitbox.getWidth(), (int)player.hitbox.getHeight());
		
		if(player.hitbox.intersects(door.hitbox)) {
			g.drawString("Press E to Enter", (int)door.hitbox.getX(), (int)(door.hitbox.getY()-20));
		}
		
		
		//enhanced for loop for reading is nice
//		for(Bat obj : batRow) { //for each Bat object in batRow
//			
//			obj.paint(g);
//			
//		}
		
		
	}
	
	
	public static void main(String[] arg) {
		Frame f = new Frame();
	}
	
	public Frame() {
		JFrame f = new JFrame("Ghost Hunter");
		f.setSize(new Dimension(width, height));
		f.setBackground(Color.white);
		f.add(this);
		f.setResizable(false);
 		f.addMouseListener(this);
		f.addKeyListener(this);
	
		//backgroundMusic.play();

		//The constructor for Frame should init the objects before
		//the frame is displayed
		
		//batrow - create the objects
//		for(int i = 0; i < batRow.length; i++) {
//			
//			//create a new bat each iteration, assign it to a pos
//			batRow[i] = new Bat(i*100+20, 100);
//			
//		}
		
		
		
		
	
		
		//the cursor image must be outside of the src folder
		//you will need to import a couple of classes to make it fully 
		//functional! use eclipse quick-fixes
		setCursor(Toolkit.getDefaultToolkit().createCustomCursor(
				new ImageIcon("cursor2.png").getImage(),
				new Point(0,0),"custom cursor"));	
		
		
		Timer t = new Timer(16, this);
		t.start();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setVisible(true);
	}
	
	
	@Override
	public void mouseClicked(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent m) {
		
	
		
	}

	@Override
	public void mouseReleased(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		repaint();
	}

	@Override
	public void keyPressed(KeyEvent arg0) {
		// TODO Auto-generated method stub
		if(bg.normal) {
			if(arg0.getKeyCode() == 87) {
				bg.setVy(20);
				door.setVy(20);
			}
	
			if(arg0.getKeyCode() == 83) {
				bg.setVy(-20);
				door.setVy(-20);
			}
			
			if(arg0.getKeyCode() == 68) {
				bg.setVx(-20);
				door.setVx(-20);
			}
			if(arg0.getKeyCode() == 65) {
				bg.setVx(20);
				door.setVx(20);
			}
		}
		else {
			if(arg0.getKeyCode() == 87) {
				player.setVy(-20);
			}
	
			if(arg0.getKeyCode() == 83) {
				player.setVy(20);
			}
			
			if(arg0.getKeyCode() == 68) {
				player.setVx(20);
			}
			if(arg0.getKeyCode() == 65) {
				player.setVx(-20);
			}
		}
		
		System.out.println(bg.getX() + " " + bg.getY());
//		System.out.println(arg0.getKeyCode());
		
	}

	@Override
	public void keyReleased(KeyEvent arg0) {
		// TODO Auto-generated method stub
		if(bg.normal == true) {
			if(arg0.getKeyCode() == 87) {
				bg.setVy(0);
				door.setVy(0);
			}
	
			if(arg0.getKeyCode() == 83) {
				bg.setVy(0);
				door.setVy(0);
			}
			
			if(arg0.getKeyCode() == 68) {
				bg.setVx(0);
				door.setVx(0);
			}
			if(arg0.getKeyCode() == 65) {
				bg.setVx(0);
				door.setVx(0);
			}
		}
		else {
			if(arg0.getKeyCode() == 87) {
				player.setVy(0);
			}
	
			if(arg0.getKeyCode() == 83) {
				player.setVy(0);
			}
			
			if(arg0.getKeyCode() == 68) {
				player.setVx(0);
			}
			if(arg0.getKeyCode() == 65) {
				player.setVx(0);
			}
		}
		if(arg0.getKeyCode() == 69 && player.hitbox.intersects(door.hitbox)) {
			if(bg.normal) {
				player.x = door.afterX-100;
				player.y = door.afterY-200;
				bg.x = 0;
				bg.y = 0;
				door.changeLoc();
				bg.changeBackground();
				basicHouse.setBackground("Bedroom.png");
				player.scaleWidth *= 2;
				player.scaleHeight *= 2;
			}
			else {
				player.x = 850;
				player.y = 440;
				bg.x = -220;
				bg.y = -440;
				bg.goBack();
				door.goBack(player.x+30, player.y+45);
				basicHouse.setBackground("");
				System.out.println("Good");
				player.scaleWidth /= 2;
				player.scaleHeight /= 2;
			}
		}
		
	}

	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}

}
