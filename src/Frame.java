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
	
	Font battleEnd = new Font("SansSerif", Font.BOLD, 80);
	//SimpleAudioPlayer backgroundMusic = new SimpleAudioPlayer("scifi.wav", false);
	//	Music soundBang = new Music("bang.wav", false);
	//	Music soundHaha = new Music("haha.wav", false);
	Background bg = new Background(-13000,-10000);
	Player player = new Player(925,480, 51, 49, 10);
	Door door = new Door(1300, 100, "mphouse_close.png", 490, 1060, 100, 50, 300, 10, 11, 32, 32, "Doorway.png");
	House basicHouse = new House(400,0);
	Enemy enemy1 = new Enemy(200, 200, 64, 64, 50, 10, 10, "shark.png", "shark_emotional_damage.gif", "shark_carry_the_flame.gif", 84, 100);
	BattleBackground battle = new BattleBackground(0,0);
	Enemy currEnemy;
	
	
	
	boolean battleMode = false;
	Font healthFont = new Font("Times New Roman", Font.BOLD, 70);
	boolean playerTurn = true;
	boolean playerAttack = false;
	boolean playerSpecialAttack = false;
	boolean enemyAttack = false;
	boolean enemySpecialAttack = false;
	
	int[] size = {2,4};
	int battleEndTimer = 0;
	
	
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
		
		if(battleMode == false && bg.normal) {
			g.setFont(timeFont);
			bg.paint(g);
			enemy1.scaleHeight = size[0];
			enemy1.scaleWidth = size[0];
			enemy1.paint(g);
			player.scaleHeight = size[0];
			player.scaleWidth = size[0];
			
			basicHouse.paint(g);
			door.paint(g);
			
			if(bg.getVx() > 0 || player.getVx() < 0) {
				player.setMovement("character_moving_left.gif");
			}
			else if(bg.getVx() < 0 || player.getVx() > 0) {
				player.setMovement("character_moving_right.gif");
			}
			else {
				player.setMovement("character_v2.png");
			}
			player.paint(g);
			g.setColor(Color.BLUE);
			g.drawRect((int)door.buildingHitbox.getX(),(int) door.buildingHitbox.getY(), (int)door.buildingHitbox.getWidth(), (int)door.buildingHitbox.getHeight());
			
			g.drawRect((int)enemy1.hitbox.getX(), (int)enemy1.hitbox.getY(), (int)enemy1.hitbox.getWidth(), (int)enemy1.hitbox.getHeight());
			
			g.setColor(Color.GREEN);
			g.drawRect((int)door.doorHitbox.getX(),(int) door.doorHitbox.getY(), (int)door.doorHitbox.getWidth(), (int)door.doorHitbox.getHeight());
			
			g.setColor(Color.RED);
			g.drawRect((int)player.hitbox.getX(), (int)player.hitbox.getY(), (int)player.hitbox.getWidth(), (int)player.hitbox.getHeight());
			
			
			
			if(player.hitbox.intersects(door.buildingHitbox)) {
				if(player.hitbox.intersects(door.doorHitbox)) {
					g.drawString("Press E to Enter", (int)door.doorHitbox.getX()+15, (int)(door.doorHitbox.getY()-10));
				}
				else {
				//	if()
					bg.setVy(0);
					door.setVy(0);
					bg.setVx(0);
					door.setVx(0);
					enemy1.setVx(0);
					enemy1.setVy(0);
				}
			}
			
			if(player.hitbox.intersects(enemy1.hitbox)) {
				g.drawString("Press E to Fight", (int)enemy1.hitbox.getX()+15, (int)(enemy1.hitbox.getY()-10));
			}
			
		}
		else if(bg.normal == false) {
			basicHouse.paint(g);
			door.paint(g);
			player.paint(g);
			if(bg.normal == false) {
				if(player.hitbox.intersects(door.doorHitbox)) {
					g.drawString("Press E to Enter", (int)door.doorHitbox.getX()+15, (int)(door.doorHitbox.getY()-10));
				}
			}
		}
		else {
			battle.paint(g);
			player.setX(300);
			player.setY(500);
			player.scaleWidth = size[1];
			player.scaleHeight = size[1];
			player.paint(g);
			enemy1.setX(1400);
			enemy1.setY(600);
			enemy1.scaleWidth = size[1];
			enemy1.scaleHeight = size[1];
			enemy1.paint(g);
			g.setFont(healthFont);
			g.drawString("HP: " + (player.hp-player.damageTaken), (int)player.hitbox.getX()+10, (int)(player.hitbox.getY()-10));
			g.drawString("HP: " + (enemy1.hp-enemy1.damageTaken), (int)enemy1.hitbox.getX()+10, (int)(enemy1.hitbox.getY()-10));

			
			g.setFont(myFont);
			
			g.drawString("Press F to normal attack and R to special attack", 500, 950);
			
			if(playerAttack) {
				if(player.basicAttackTime > player.timer) {
					player.setMovement("Basic_Attack_Animation.gif");
					player.timer++;
				}
				else {
					player.timer = 0;
					playerAttack = false;
				}
			}
			else {
				player.setMovement("Attack Idle.png");
			}
			
			if(enemyAttack) {
				if(currEnemy.timer < currEnemy.basicTimer) {
					currEnemy.changeImg(currEnemy.basicAttack);
					currEnemy.timer++;
				}
				else {
					currEnemy.timer = 0;
					enemyAttack = false;
				}
			}
			else if(!enemyAttack && !enemySpecialAttack){
				currEnemy.setIdle();
			}
			
			if(enemySpecialAttack) {
				if(currEnemy.timer < currEnemy.specialTimer) {
					currEnemy.changeImg(currEnemy.specialAttack);
					currEnemy.timer++;
				}
				else {
					currEnemy.timer = 0;
					enemySpecialAttack = false;
				}
			}
			else if(!enemyAttack && !enemySpecialAttack) {
				currEnemy.setIdle();
			}
			
			
		
			
			if(enemy1.damageTaken >= enemy1.hp) {
				g.setFont(battleEnd);
				g.drawString("You Win!", 900, 200);
				battleEndTimer++;
				if(battleEndTimer == 120) {
					battleMode = false;
					player.setMiddle();
					enemy1.damageTaken = 0;
				}
			}
			if(player.damageTaken >= player.hp) {
				g.setFont(battleEnd);
				g.drawString("You Lose!", 900, 200);
				battleEndTimer++;
			}
			if(battleEndTimer == 120) {
				battleMode = false;
				player.setMiddle();
				player.damageTaken = 0;
			}
			
				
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
	
	public void stopMovement(boolean normal) {
		if(normal == true) {
			
		}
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
		if(battleMode == false) {
			if(bg.normal) {
				if(arg0.getKeyCode() == 87) {
					bg.setVy(5);
					door.setVy(5);
					enemy1.setVy(5);
				}
		
				if(arg0.getKeyCode() == 83) {
					bg.setVy(-5);
					door.setVy(-5);
					enemy1.setVy(-5);
				}
				
				if(arg0.getKeyCode() == 68) {
					bg.setVx(-5);
					door.setVx(-5);
					enemy1.setVx(-5);
				}
				if(arg0.getKeyCode() == 65) {
					bg.setVx(5);
					door.setVx(5);
					enemy1.setVx(5);
				}
			}
			else {
				if(arg0.getKeyCode() == 87) {
					player.setVy(-5);
				}
		
				if(arg0.getKeyCode() == 83) {
					player.setVy(5);
				}
				
				if(arg0.getKeyCode() == 68) {
					player.setVx(5);
				}
				if(arg0.getKeyCode() == 65) {
					player.setVx(-5);
				}
			}
		}
		
		
		System.out.println(bg.getX() + " " + bg.getY());
	//	System.out.println(arg0.getKeyCode());
		
	}

	@Override
	public void keyReleased(KeyEvent arg0) {
		// TODO Auto-generated method stub
		if(battleMode == false) {
			if(bg.normal == true) {
				if(arg0.getKeyCode() == 87) {
					bg.setVy(0);
					door.setVy(0);
					enemy1.setVy(0);
				}
		
				if(arg0.getKeyCode() == 83) {
					bg.setVy(0);
					door.setVy(0);
					enemy1.setVy(0);
				}
				
				if(arg0.getKeyCode() == 68) {
					bg.setVx(0);
					door.setVx(0);
					enemy1.setVx(0);
				}
				if(arg0.getKeyCode() == 65) {
					bg.setVx(0);
					door.setVx(0);
					enemy1.setVx(0);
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
			if(arg0.getKeyCode() == 69 && player.hitbox.intersects(door.doorHitbox)) {
				if(bg.normal) {
					player.x = door.afterX-100;
					player.y = door.afterY-200;
					door.changeLoc();
					bg.changeBackground("");
					basicHouse.setBackground("Bedroom.png");
					player.scaleWidth = size[1];
					player.scaleHeight = size[1];
					currEnemy.changeImg("");
				}
				else {
					player.x = 925;
					player.y = 480;
					
					bg.goBack();
					door.goBack(player.x-78, player.y-380);
					basicHouse.setBackground("");
					System.out.println("Good");
					player.scaleWidth = size[0];
					player.scaleHeight = size[0];
					currEnemy.setIdle();
	
				}
			}
			if(player.hitbox.intersects(enemy1.hitbox) && arg0.getKeyCode() == 69) {
				battleMode = true;
				currEnemy = enemy1;
			}
		}
		
	}
	
	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub
		if(playerTurn && battleMode) {
			if(arg0.getKeyChar() == 'f' || arg0.getKeyChar() == 'F') {
				playerAttack = true;
				enemy1.setDamaged(player.attack*(100-enemy1.defence)/100);
				
			}
			else if(player.charge >= 3 && (arg0.getKeyChar() == 'R' || arg0.getKeyChar() == 'r')) {
				playerSpecialAttack = true;
			}
			playerTurn = false;
		}
		
		else if(battleMode && !playerTurn && (!playerAttack || !playerSpecialAttack)) {
			if(currEnemy.charge == 3) {
				enemySpecialAttack = true;
			}
			else {
				enemyAttack = true;
				player.setDamaged(currEnemy.attack*(100-player.defence)/100);
				currEnemy.charge++;
			}
			playerTurn = true;
		}
	}

}
