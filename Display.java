import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Display extends BaseFrame{
  //back is the play button image
  private ArrayList<Image> drawers = new ArrayList<Image>();
  private Image instructions;
  
  private ArrayList<Player> player = new ArrayList<Player>();
  

  
  private ArrayList<Integer> inventory = new ArrayList<Integer>();
  Font fnt = new Font("Comic Sans MS", Font.BOLD, 24);
  
  private boolean movingLeft,movingRight,jumping;
  private boolean movingLeft2, movingRight2, jumping2;
  private int money = 0;
  
  //MUST BE SET AT EVERY LEVEL
  private ArrayList<Collisions> collisions = new ArrayList<Collisions>();
  private Collisions exit = new Collisions(750,350,50,100);
  private int levelno = 0;
  
  private ArrayList<Collisions> drawer = new ArrayList<Collisions>();
  private ArrayList<Collisions> closet = new ArrayList<Collisions>();
  private ArrayList<Darkpixel> dark = new ArrayList<Darkpixel>();

  private Image background;
  
  
  //Temporary next level storage
  private ArrayList<Collisions> level = new ArrayList<Collisions>();
  private ArrayList<Collisions> nextdrawer = new ArrayList<Collisions>();
  private ArrayList<Collisions> nextcloset = new ArrayList<Collisions>();
  private ArrayList<Darkpixel> darkness = new ArrayList<Darkpixel>();
  
  private Image nextbackground;
  
  private Collisions nextexit = new Collisions(0,0,0,0);
  private int nextX = 0;
  private int nextY = 0;
  
  
  
  
  
  
  //Initializer
  public Display(){
    super("Hash Table Example 2", 1600,1000);
    
    player.add(new Player(400,400,50,75));
    player.add(new Player(400,400,50,75));
    
    
    instructions = loadImage("instructions.png");
    
    
    
    drawers.add(loadImage("broken_drawer_closed.png"));
    drawers.add(loadImage("broken_drawer_opened.png"));
    drawers.add(loadImage("regular_drawer_closed.png"));
    drawers.add(loadImage("regular_drawer_opened.png"));
    
    loadLevel(2, 50, false, 0);
    openLevel();

  }
  
  //setCollisions
  
  
  public void loadLevel(double levelno, int darken, boolean entity, int entityno){
    level = new ArrayList<Collisions>();
    nextdrawer = new ArrayList<Collisions>();
    nextcloset = new ArrayList<Collisions>();
    darkness = new ArrayList<Darkpixel>();
    
    if (levelno == 0){
      level.add(new Collisions(0,900,1600,100));
      
      nextdrawer.add(new Collisions(600,825-15,90,90));
      nextdrawer.get(0).drawer(randint(-1,5));
      
      nextcloset.add(new Collisions(750,800,75,100));
      
      nextdrawer.add(new Collisions(900,825-15,90,90));
      nextdrawer.get(1).drawer(randint(-1,5));  
      
      nextbackground = loadImage("background_0.png");
    
      nextexit = new Collisions(1550,800,50,100);
      nextX = 0;
      nextY = 800;
    }
    
    else if (levelno == 1){
      level.add(new Collisions(0,900,300,100));
      level.add(new Collisions(459,900,2000,100));
      nextexit = new Collisions(1550,800,50,100);
      
      nextbackground = loadImage("background_0.png");
      
      nextcloset.add(new Collisions(750,800,75,100));
      
      nextdrawer.add(new Collisions(1200,810,90,90));
      nextdrawer.get(0).drawer(randint(-1,5));  
      
      
      nextX = 0;
      nextY = 825;
    }
    else if (levelno == 2){
      nextbackground = loadImage("background_2.png");
      
      level.add(new Collisions(0,900,200,100));
      level.add(new Collisions(650,900,950,100));
      
      nextdrawer.add(new Collisions(100,810,90,90));
      nextdrawer.get(0).drawer(randint(-1,5));
      
      nextdrawer.add(new Collisions(1200,810,90,90));
      nextdrawer.get(1).drawer(randint(-1,5));
      
      nextcloset.add(new Collisions(800,800,75,100));
      
      Collisions movingblock = new Collisions(200,900,75,50);
      movingblock.moving(200, 900, 600, 900, 50);
      level.add(movingblock);
      nextX = 0;
      nextY = 825;
    }
    
    else if (levelno == 3){
      nextbackground = loadImage("background_3.png");
      level.add(new Collisions(0,900,200,100));
      level.add(new Collisions(300,900,200,100));
      level.add(new Collisions(600,900,200,100));
      level.add(new Collisions(900,900,200,100));
      level.add(new Collisions(1100,900,200,100));
      level.add(new Collisions(1300,900,400,100));
      
      
      
      nextdrawer.add(new Collisions(600,810,75,75));
      nextdrawer.get(0).drawer(randint(-1,4));
      
      nextcloset.add(new Collisions(1300,800,75,100));
    
      nextexit = new Collisions(1550,800,50,100);
      nextX = 0;
      nextY = 825;
    }
    
    else if (levelno == 4){
      nextbackground = loadImage("background_4.png");
      level.add(new Collisions(0,300,300,100));
      level.add(new Collisions(300,600,300,700));
      level.add(new Collisions(800,900,1000,700));
      nextexit = new Collisions(1550,800,50,100);
      
      nextX = 200;
      nextY = 225;
    }
    
    
    
    else {
      level.add(new Collisions(0,900,1600,100));
      nextexit = new Collisions(1550,800,50,100);
      nextX = 0;
      nextY = 825;
    }
    for (int x = 0; x < 1600; x+=10){
      for (int y = 0; y < 1000; y+=10){
        darkness.add(new Darkpixel(x,y,darken));
      }
    }
    
    
    nextexit = new Collisions(1550,800,50,100);
  }


  
  //this opens a level
  public void openLevel(){
    collisions = level;
    background = nextbackground;
    for (Player p : player){
      p.setCollisions(level);
      p.setX(nextX);
      p.setY(nextY);
      p.setFX(0);
      p.setFY(0);
    }
    exit = nextexit;
    
    closet = nextcloset;
    drawer = nextdrawer;
    
    dark = darkness;
    

    
  }

  public void picklevel(){
    int dark = 0;
    
    int seed = randint(0,25);
    
    if (levelno == 11){
      dark = 150;
    }
    if (levelno >= 12 && seed >= 5){
      dark = 150;
    }
    
    
    loadLevel(randint(0,4),dark,false,0);
    //loadLevel(4,dark,false,0);
  }

  
  //INITIALIZER
  
  

  
  @Override
  public void move(){
    
    player.get(0).move(movingLeft, movingRight, jumping);
    player.get(1).move(movingLeft2, movingRight2, jumping2);
    
    for (Collisions blocks : collisions){
      blocks.move();
    }
    if (exit.collideing(player.get(0).getRect()) && exit.collideing(player.get(1).getRect())){
      picklevel();
      openLevel();
      
      levelno+=1;
    }
  }
  @Override
  public void draw(Graphics g){
    
    
    g.drawImage(background,0,0,null);
    
    for (Collisions rectangles: collisions){
      rectangles.draw(g, new Color(100,100,100));
    }
    for (Collisions rectangles: drawer){
      int iteminside = rectangles.getCont();
      int xpos = rectangles.getX();
      int ypos = rectangles.getY();
      
      
    
      if (iteminside == -1){
        g.drawImage(drawers.get(0),xpos,ypos,null);
      }
      else if (iteminside == -2){
        g.drawImage(drawers.get(1),xpos,ypos,null);
      }
      else if (iteminside == 0){
        g.drawImage(drawers.get(3),xpos,ypos,null);
      } else {
        g.drawImage(drawers.get(2), xpos, ypos, null);
      }
      
    }
    for (Collisions rectangles: closet){
      rectangles.draw(g, new Color(250,175,100));
      g.drawImage(loadImage("safe_locker.png"),rectangles.getX(),rectangles.getY(),null);
    }
    exit.draw(g, new Color(0,0,255));
    
    int index = 0;
    
    for (Player p : player){
      Color playercolor = new Color(255,255,255);
      if (index == 0){
        playercolor = new Color(255,0,0,125);
      }
      else {
        playercolor = new Color(0,255,0,125);
      }
      p.draw(g, playercolor);
      index++;
    }
    
    
    
    index = 0;
    for (Integer i : inventory){
      
      int inventorysize = inventory.size();
      
      if (i == 0){
        g.setColor(new Color(255,255,255));
        g.fillRect(500-inventorysize*75+index*75,100,60,60);
      }
      if (i == 3){
        //Flashlight
        g.setColor(new Color(255,255,0));
        g.fillRect(500-inventorysize*75+index*75,100,60,60);
      }
      if (i == 4){
        //Gun
        g.setColor(new Color(0,255,255));
        g.fillRect(500-inventorysize*75+index*75,100,60,60);
      }
      index++;
      
    }
    
    if (levelno == 0){
      g.drawImage(instructions, 100,600,null);
    }
    
    
    

    
    for (Darkpixel i : dark){
      i.draw(g);
    }
    
    index = 0;
    
    for (Player p : player){
      if (p.getHealth() >= 0 && p.getHealth() <= 255){
        g.setColor(new Color(0,0,0));
        g.fillRect(1200,50+index*100,255,50);
        
        g.setColor(new Color(255-p.getHealth(),p.getHealth(),0));
        
        g.fillRect(1200,50+index*100,p.getHealth(),50);
      }
      index++;
    }
    
    fnt = new Font("Comic Sans MS", Font.BOLD, 24);
    g.setColor(new Color(0,0,0));
    g.setFont(fnt);
    g.drawString(""+money, 100, 50);
  }
  
  
  @Override
  public void keyPressed(KeyEvent e){
   if (e.getKeyChar() > 8 && e.getKeyChar() < 126){
      char c = e.getKeyChar();
      if (c=='e'){
        for (Collisions i : drawer){
          int playerhealth = player.get(0).getHealth();
          
          if (i.collideing(player.get(0).getRect())){
            int itemrecieved = i.opendrawer();
            
            if (itemrecieved >= 3){
              inventory.add(itemrecieved);
            } else {
              if (itemrecieved==2){
                money += 10;
                i.drawer(0);
              }
              if (itemrecieved==1){
                money += 5;
                i.drawer(0);
              }
              if (itemrecieved==-1){
                player.get(0).setHealth(playerhealth-10);
                i.drawer(-2);
              }
              if (itemrecieved == -2){
                i.drawer(-2);
              }
            }
            
          }
        }
        for (Collisions i : closet){
          if (i.collideing(player.get(0).getRect())){
            player.get(0).setHiding(i.getX(),i.getY());
          }
        }
      }
      if (c=='i'){
        for (Collisions i : drawer){
          int playerhealth = player.get(1).getHealth();
          
          if (i.collideing(player.get(1).getRect())){
            int itemrecieved = i.opendrawer();
            
            if (itemrecieved >= 3){
              inventory.add(itemrecieved);
            } else {
              if (itemrecieved==2){
                money += 10;
                i.drawer(0);
              }
              if (itemrecieved==1){
                money += 5;
                i.drawer(0);
              }
              if (itemrecieved==-1){
                player.get(1).setHealth(playerhealth-10);
                i.drawer(-2);
              }
              if (itemrecieved == -2){
                i.drawer(-2);
              }
            }
            
          }
        }
        for (Collisions i : closet){
          if (i.collideing(player.get(1).getRect())){
            player.get(1).setHiding(i.getX(),i.getY());
          }
        }
      }
        
      
    }
  }
  @Override
  public void keyTyped(KeyEvent e){
    if (e.getKeyChar() > 8 && e.getKeyChar() < 126){
      char c = e.getKeyChar();
      if (c=='a'){
        movingLeft = true;
      }
      if (c=='d'){
        movingRight = true;
      }
      if (c=='w'){
        jumping = true;
      }
      
      if (c=='h'){
        movingLeft2 = true;
      }
      if (c=='k'){
        movingRight2 = true;
      }
      if (c=='u'){
        jumping2 = true;
      }
      
      if (c=='r'){
        for (Player p : player){
          p.setY(nextY);
          p.setX(nextX);
          p.setFX(0);
          p.setFY(0);
          //health -= 5;
        }
      }
    }
    
  }
  @Override
  public void keyReleased(KeyEvent e){
    if (e.getKeyChar() > 8 && e.getKeyChar() < 126){
      char c = e.getKeyChar();
      if (c=='a'){
        movingLeft = false;
      }
      if (c=='d'){
        movingRight = false;
      }
      if (c=='w'){
        jumping = false;
      }
      
      
      if (c=='h'){
        movingLeft2 = false;
      }
      if (c=='k'){
        movingRight2 = false;
      }
      if (c=='u'){
        jumping2 = false;
      }

    }
  }
  
  public int randint(int min, int max){
    Random r = new Random();
    
    
    
    return r.nextInt(max-min)+min;
    
  }
  
  public static void main(String[] args){
    new Display();
    
  }
}
