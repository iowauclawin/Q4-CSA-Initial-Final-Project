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
//	Player player = new Player(925,480, 51, 49, 10);
	Player player = new Player(740,350, 51, 49, 10);
		
//	Door door = new Door(1300, 100, "mphouse_close.png", 490, 1060, 100, 50, 300, 10, 11, 32, 32, "Doorway.png");
	Door door = new Door(1300, 100, "mphouse_close.png", 490, 780, 100, 50, 300, 10, 11, 32, 32, "Doorway.png");
	House basicHouse = new House(400,0);
	Enemy enemy1 = new Enemy(3500, 4000, 64, 64, 100, 15, 15, "shark.png", "shark_emotional_damage.gif", "shark_carry_the_flame.gif", 84, 100, 40);
	BattleBackground battle = new BattleBackground(0,0);
	Item ironSword = new Item(700, 100, 36, 36, "iron sword.png");
	Item shoes = new Item(1550, 1550, 36, 36, "Running_Shoes.png");
	Enemy yaoming = new Enemy(1350, 490, 64, 64, 50, 10, 10, "yaoming.png", "yaoming_basic_attack.gif", "yaoming_special_attack.gif", 80, 120, 20);
	Enemy finalBoss = new Enemy(7100, 2460, 256, 96, 150, 20, 20, "tung tuff (1).png", "", "tuff_tung_megaattack.gif", 80, 70, 100);
	Item castle = new Item(7700, 2360, 128, 128, "castle_close.png");
	
	Enemy currEnemy;
	
	
	
	boolean battleMode = false;
	Font healthFont = new Font("Times New Roman", Font.BOLD, 70);
	boolean playerTurn = true;
	boolean playerAttack = false;
	boolean playerSpecialAttack = false;
	boolean enemyAttack = false;
	boolean enemySpecialAttack = false;
	boolean tutorialOver = false;
	
	int[] size = {2,4};
	int battleEndTimer = 0;
	
	
	//frame width/height
//	int width = 2560;
//	int height = 1440;	
	int width = 1920;
	int height = 1080;
	
	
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
			castle.paint(g);
			finalBoss.paint(g);
			
			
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
			g.drawRect((int)finalBoss.hitbox.getX(), (int)finalBoss.hitbox.getY(), (int)finalBoss.hitbox.getWidth(), (int)finalBoss.hitbox.getHeight());

			
			if(!tutorialOver) {
				yaoming.paint(g);
				g.drawRect((int)yaoming.hitbox.getX(), (int)yaoming.hitbox.getY(), (int)yaoming.hitbox.getWidth(), (int)yaoming.hitbox.getHeight());
			}
			g.setColor(Color.GREEN);
			g.drawRect((int)door.doorHitbox.getX(),(int) door.doorHitbox.getY(), (int)door.doorHitbox.getWidth(), (int)door.doorHitbox.getHeight());
			
			g.setColor(Color.RED);
			g.drawRect((int)player.hitbox.getX(), (int)player.hitbox.getY(), (int)player.hitbox.getWidth(), (int)player.hitbox.getHeight());
			if(!shoes.picked) {
				shoes.paint(g);
				g.drawRect((int)shoes.hitbox.getX(), (int)shoes.hitbox.getY(), (int)shoes.hitbox.getWidth(), (int)shoes.hitbox.getHeight());
				if(player.hitbox.intersects(shoes.hitbox)) {
					g.drawString("Press E to Pick Up Shoes", (int)shoes.hitbox.getX()+15, (int)(shoes.hitbox.getY()));
				}
			}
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
					Enemy.speedGone();
				}
			}
			if(player.hitbox.intersects(yaoming.hitbox) && !tutorialOver) {
				bg.setVy(0);
				door.setVy(0);
				bg.setVx(0);
				door.setVx(0);
				Enemy.speedGone();
				player.setVx(0);
				player.setVy(0);
				g.drawString("I'll teach you how to fight", (int)door.doorHitbox.getX()+15, (int)(door.doorHitbox.getY()-10));
				battleEndTimer++;
				System.out.println(battleEndTimer);
				if(battleEndTimer == 120) {
					currEnemy = yaoming;
					battleMode = true;
					battleEndTimer = 0;
					
				}
			}
			
			if(player.hitbox.intersects(enemy1.hitbox)) {
				g.drawString("Press E to Fight", (int)enemy1.hitbox.getX()+15, (int)(enemy1.hitbox.getY()-10));
			}
			if(player.hitbox.intersects(finalBoss.hitbox)) {
				g.drawString("Press E to Fight", (int)finalBoss.hitbox.getX()+15, (int)(finalBoss.hitbox.getY()-10));
			}
			
		}
		else if(bg.normal == false) {
			basicHouse.paint(g);
			door.paint(g);
			player.paint(g);
			
			if(bg.getVx() > 0 || player.getVx() < 0) {
				player.setMovement("character_moving_left.gif");
			}
			else if(bg.getVx() < 0 || player.getVx() > 0) {
				player.setMovement("character_moving_right.gif");
			}
			else {
				player.setMovement("character_v2.png");
			}
			
			if(bg.normal == false) {
				if(player.hitbox.intersects(door.doorHitbox)) {
					g.drawString("Press E to Enter", (int)door.doorHitbox.getX()+15, (int)(door.doorHitbox.getY()-10));
				}
			}
			if(ironSword.picked == false) {
				ironSword.paint(g);
				if(player.hitbox.intersects(ironSword.hitbox)) {
					g.drawString("Press E to Pick Up Sword", (int)ironSword.hitbox.getX(), (int)(ironSword.hitbox.getY()-10));
				}
				g.setColor(Color.RED);
				g.drawRect((int)ironSword.hitbox.getX(), (int)ironSword.hitbox.getY(), (int)ironSword.hitbox.getWidth(), (int)ironSword.hitbox.getHeight());
			}	
		}
		else {
			battle.paint(g);
			player.setX(200);
			if(!playerSpecialAttack) {
				player.setY(300);
			}
			else {
				player.setY(-100);
			}
			player.scaleWidth = size[1];
			player.scaleHeight = size[1];
			player.paint(g);
			currEnemy.setX(1000);
//			currEnemy.setY(630);
			currEnemy.setY(400);

			currEnemy.scaleWidth = size[1];
			currEnemy.scaleHeight = size[1];
			currEnemy.paint(g);
			
			g.setFont(healthFont);
			g.drawString("HP: " + (player.hp-player.damageTaken), (int)player.hitbox.getX()+10, (int)(player.hitbox.getY()-10));
			g.drawString("HP: " + (currEnemy.hp-currEnemy.damageTaken), (int)currEnemy.hitbox.getX()+10, (int)(currEnemy.hitbox.getY()-10));

			
			g.setFont(myFont);
			
			g.drawString("Press F to normal attack and R to special attack", 370, 800);
			
			if(playerAttack) {
				if(player.basicAttackTime > player.timer) {
					if(!ironSword.picked) {
						player.setMovement("Basic_Attack_Animation.gif");
					}
					else {
						player.setMovement("Iron_Attack_Idle.gif");
					}
					player.timer++;
				}
				else {
					player.timer = 0;
					playerAttack = false;
				}
			}
			else if(!playerAttack && !playerSpecialAttack) {
				if(!ironSword.picked) {
					player.setMovement("Attack Idle.png");
				}
				else {
					player.setMovement("Iron_Attack_Idle.png");
				}
			}
			
			if(playerSpecialAttack) {
				
				if(player.specialAttackTime > player.timer) {
					if(!ironSword.picked) {
						player.setMovement("Special_Attack_Animation.gif");
					}
					else {
						player.setMovement("Iron_Special_Attack.gif");
					}
					
					player.timer++;
				}
				else {
					player.timer = 0;
					playerSpecialAttack = false;
				}
			}
			else if(!playerAttack && !playerSpecialAttack) {
				if(!ironSword.picked) {
					player.setMovement("Attack Idle.png");
				}
				else {
					player.setMovement("Iron_Attack_Idle.png");
				}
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
			if(currEnemy == yaoming) {
//				g.drawString("After attacking three times, you can do a special attack", 500, 300);
				g.drawString("After attacking three times, you can do a special attack", 300, 250);

			}
			
		
			
			if(currEnemy.damageTaken >= currEnemy.hp) {
				g.setFont(battleEnd);
				//g.drawString("You Win!", 900, 200);
				g.drawString("You Win!", 600, 350);
				battleEndTimer++;
				if(currEnemy == yaoming) {
					tutorialOver = true;
				}
				if(battleEndTimer == 120) {
					battleMode = false;
					player.setMiddle();
					enemy1.damageTaken = 0;
					player.damageTaken = 0;
					player.exp += currEnemy.exp;
					battleEndTimer = 0;
					if(player.exp >= 50) {
						player.levelUp();
						System.out.println("Level UP!");
					}
				}
			}
			if(player.damageTaken >= player.hp) {
				g.setFont(battleEnd);
//				g.drawString("You Lose!", 900, 200);
				g.drawString("You Lose!", 600, 350);
				battleEndTimer++;
				player.damageTaken = 0;
				if(battleEndTimer == 120) {
					battleMode = false;
					player.setMiddle();
					battleEndTimer = 0;
					player.damageTaken = 0;
					player.damageTaken = 0;
				}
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
					bg.setVy(5+player.increaseSpeed);
					door.setVy(5+player.increaseSpeed);
					Enemy.setVy(5+player.increaseSpeed);
					shoes.setVy(5+player.increaseSpeed);
					castle.setVy(5+player.increaseSpeed);
				}
		
				if(arg0.getKeyCode() == 83) {
					bg.setVy(-5-player.increaseSpeed);
					door.setVy(-5-player.increaseSpeed);
					Enemy.setVy(-5-player.increaseSpeed);
					shoes.setVy(-5-player.increaseSpeed);
					castle.setVy(-5-player.increaseSpeed);
				}
				
				if(arg0.getKeyCode() == 68) {
					bg.setVx(-5-player.increaseSpeed);
					door.setVx(-5-player.increaseSpeed);
					Enemy.setVx(-5-player.increaseSpeed);
					shoes.setVx(-5-player.increaseSpeed);
					castle.setVx(-5-player.increaseSpeed);
				}
				if(arg0.getKeyCode() == 65) {
					bg.setVx(5+player.increaseSpeed);
					door.setVx(5+player.increaseSpeed);
					Enemy.setVx(5+player.increaseSpeed);
					shoes.setVx(5+player.increaseSpeed);
					castle.setVx(5+player.increaseSpeed);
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
					Enemy.setVy(0);
					shoes.setVy(0);
					castle.setVy(0);
				}
		
				if(arg0.getKeyCode() == 83) {
					bg.setVy(0);
					door.setVy(0);
					Enemy.setVy(0);
					shoes.setVy(0);
					castle.setVy(0);

				}
				
				if(arg0.getKeyCode() == 68) {
					bg.setVx(0);
					door.setVx(0);
					Enemy.setVx(0);
					shoes.setVx(0);
					castle.setVx(0);

				}
				if(arg0.getKeyCode() == 65) {
					bg.setVx(0);
					door.setVx(0);
					Enemy.setVx(0);
					shoes.setVx(0);
					castle.setVx(0);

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
					enemy1.changeImg("");
					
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
					enemy1.setIdle();
	
				}
			}
			if(player.hitbox.intersects(enemy1.hitbox) && arg0.getKeyCode() == 69) {
				battleMode = true;
				currEnemy = enemy1;
			}
			if(player.hitbox.intersects(finalBoss.hitbox) && arg0.getKeyCode() == 69) {
				battleMode = true;
				currEnemy = finalBoss;
			}
			if(player.hitbox.intersects(ironSword.hitbox) && bg.normal == false && arg0.getKeyCode() == 69) {
				ironSword.picked = true;
				player.attack += 10;
			}
			if(player.hitbox.intersects(shoes.hitbox) && arg0.getKeyCode() == 69) {
				shoes.picked = true;
				player.increaseSpeed = 15;
			}
		}
		
	}
	
	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub
		if(playerTurn && battleMode) {
			if(arg0.getKeyChar() == 'f' || arg0.getKeyChar() == 'F') {
				playerAttack = true;
				currEnemy.setDamaged(player.attack*(100-enemy1.defence)/100);
				player.charge++;
			}
			else if(player.charge >= 3 && (arg0.getKeyChar() == 'R' || arg0.getKeyChar() == 'r')) {
				playerSpecialAttack = true;
				player.charge = 0;
				currEnemy.setDamaged(2*player.attack*(100-enemy1.defence)/100);
				
			}
			playerTurn = false;
		}
		
		else if(battleMode && !playerTurn && (!playerAttack || !playerSpecialAttack)) {
			if(currEnemy.charge == 3) {
				enemySpecialAttack = true;
				currEnemy.charge = 0;
				player.setDamaged(2*currEnemy.attack*(100-player.defence)/100);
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
