import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Display extends BaseFrame{
  //back is the play button image
  private ArrayList<Image> drawers = new ArrayList<Image>();
  private Image instructions;

  private ArrayList<Image> entitiesisplay = new ArrayList<Image>();
  private ArrayList<Image> entityeffects = new ArrayList<Image>();

  private Image[] items = {null,null,null,loadImage("item_bandaid.png"),loadImage("item_flashlight.png"),loadImage("item_gun.png"),loadImage("item_boot.png")};
  private Image movingblock = loadImage("moving_block.png");


  private Image[] lays = {loadImage("doritos_idle.png"),loadImage("walking_doritos_1.png"),loadImage("walking_doritos_2.png")};
  private int layswalkcylce = 0;

  private Image[] doritos = {loadImage("Idle_lays.png"),loadImage("walking_lays_1.png"),loadImage("walking_lays_2.png")};
  private int doritoswalkcylce = 0;
  private Sound hitsound = new Sound("hitsound.wav");

  private ArrayList<Player> player = new ArrayList<Player>();
  private ArrayList<Entity> entities = new ArrayList<Entity>();
  
  
  private int timeuntilnextitem = 0;
  
  private ArrayList<Integer> inventory = new ArrayList<Integer>();
  Font fnt = new Font("Comic Sans MS", Font.BOLD, 24);
  
  private boolean movingLeft,movingRight,jumping;
  private boolean movingLeft2, movingRight2, jumping2;
  private boolean showE, showI = false;

  private Image[] keys = {loadImage("E_key.png"),loadImage("I_key.png")};
  private Image coin = loadImage("coin.png");

  private int showEx = 0;
  private int showIx = 0;
  private int showEy = 0;
  private int showIy = 0;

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

  private String screen = "game";

  private int showtimothy = 0;
  
  
  //Initializer
  public Display(){
    super("Hash Table Example 2", 1600,1000);
    
    player.add(new Player(400,400,50,125));
    player.add(new Player(400,400,50,125));
    
    
    instructions = loadImage("instructions.png");
    
    
    
    drawers.add(loadImage("broken_drawer_closed.png"));
    drawers.add(loadImage("broken_drawer_opened.png"));
    drawers.add(loadImage("regular_drawer_closed.png"));
    drawers.add(loadImage("regular_drawer_opened.png"));
    
    //entitiedisplay,entityeffects
    entitiesisplay.add(loadImage("angler.png"));

    entityeffects.add(loadImage("static.PNG"));

    Sound ambience = new Sound("SFX_3.wav");

    ambience.loop();

    loadLevel(2, 50, null);
    openLevel();

  }
  
  //setCollisions
  
  //level loading
  public void loadLevel(double levelno, int darken, Entity newEntity){
    level = new ArrayList<Collisions>();
    nextdrawer = new ArrayList<Collisions>();
    nextcloset = new ArrayList<Collisions>();
    darkness = new ArrayList<Darkpixel>();
    if (newEntity != null){
      entities.add(newEntity);
    }

    if (levelno == 0){
      level.add(new Collisions(0,900,1600,100));
      
      nextdrawer.add(new Collisions(600,825-15,90,90));
      nextdrawer.get(0).drawer(randint(-1,6));
      
      nextcloset.add(new Collisions(750,900-150,75,150));
      
      nextdrawer.add(new Collisions(900,825-15,90,90));
      nextdrawer.get(1).drawer(randint(-1,6));  
      
      nextbackground = loadImage("background_0.png");
    
      nextexit = new Collisions(1550,800,50,100);
      nextX = 0;
      nextY = 700;
    }
    else if (levelno == 1){
      level.add(new Collisions(0,900,1600,100));
      
      nextdrawer.add(new Collisions(800,825-15,90,90));
      nextdrawer.get(0).drawer(randint(-1,6));
      
      nextcloset.add(new Collisions(240,900-150,75,150));
      
      nextdrawer.add(new Collisions(900,825-15,90,90));
      nextdrawer.get(1).drawer(randint(-1,6));  
      
      nextbackground = loadImage("background_0.png");
    
      nextexit = new Collisions(1550,800,50,100);
      nextX = 0;
      nextY = 720;
    }
    else if (levelno == 2){
      nextbackground = loadImage("background_2.png");
      
      level.add(new Collisions(0,900,200,100));
      level.add(new Collisions(650,900,950,100));
      
      nextdrawer.add(new Collisions(100,810,90,90));
      nextdrawer.get(0).drawer(randint(-1,6));
      
      nextdrawer.add(new Collisions(1200,810,90,90));
      nextdrawer.get(1).drawer(randint(-1,6));
      
      nextcloset.add(new Collisions(800,900-150,75,150));
      
      Collisions movingblock = new Collisions(200,900,75,50);
      movingblock.moving(200, 900, 600, 900, 100);
      level.add(movingblock);
      nextX = 0;
      nextY = 725;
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
      nextdrawer.get(0).drawer(randint(-1,6));
      
      nextcloset.add(new Collisions(1300,900-150,75,150));
    
      nextexit = new Collisions(1550,800,50,100);
      nextX = 0;
      nextY = 725;
    }
    else if (levelno == 4){
      nextbackground = loadImage("background_4.png");
      level.add(new Collisions(0,300,300,100));
      level.add(new Collisions(300,600,300,700));
      level.add(new Collisions(800,900,1000,700));
      nextexit = new Collisions(1550,800,50,100);
      
      nextX = 200;
      nextY = 125;
    }
    else if (levelno >= 5){
      level.add(new Collisions(0,900,1600,100));
      
      
      nextbackground = loadImage("background_5.png");
    
      nextexit = new Collisions(1550,800,50,100);
      nextX = 0;
      nextY = 720;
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
  public void respawn(){
    for (Player p : player){
      if (p.getHealth() > 0){
        p.setCollisions(level);
        p.setX(nextX);
        p.setY(nextY);
        p.setFX(0);
        p.setFY(0);
      }
      else {
        p.setX(-500);
        p.setFX(0);
        p.setFY(0);
      }
    }
  }
  public void respawn(int a){
    Player p = player.get(a);
    
    if (p.getHealth() > 0){
      p.setCollisions(level);
      p.setX(nextX);
      p.setY(nextY);
      p.setFX(0);
      p.setFY(0);
    }
    else {
      p.setX(-500);
      p.setFX(0);
      p.setFY(0);
    }
    
  }
  public void openLevel(){
    collisions = level;
    background = nextbackground;
    respawn();
    exit = nextexit;
    
    closet = nextcloset;
    drawer = nextdrawer;
    
    dark = darkness;
    

    
  }
  public void picklevel(){
    
    int dark = 80;
    Entity newEntity = null;
    
    
    
    int seed = randint(0,25);
    
    if (levelno == 11){
      dark = 225;
      Sound music = new Sound("SFX_2.wav");
      music.play();
    }
    if (levelno >= 12 && seed >= 20){
      dark = 225;
    }
    if ((seed >= 20 && levelno >= 7) || levelno == 2){
      newEntity = new Entity(-3000,800,0);
    }
    if ((levelno % 2 == 0) && levelno != 0){
      loadLevel(6,dark,null);
    }
    
    
    
    
    loadLevel(randint(0,5),dark,newEntity);
    //loadLevel(4,dark,false,0);
  }


  @Override
  public void move(){
    timeuntilnextitem -= 1;
    if (screen.equals("game")){
      player.get(0).move(movingLeft, movingRight, jumping);
      player.get(1).move(movingLeft2, movingRight2, jumping2);

      if (movingLeft || movingRight){
        layswalkcylce += 1;
      } else {
        layswalkcylce = 0;
      }
      if (movingLeft2 || movingRight2){
        doritoswalkcylce += 1;
      } else {
        doritoswalkcylce = 0;
      }
      if (player.get(1).getY() > 1050){
        player.get(1).setHealth(player.get(1).getHealth()-50);
        hitsound.play();
        respawn(1);
      }
      if (player.get(0).getY() > 1050){
        player.get(0).setHealth(player.get(0).getHealth()-50);
        hitsound.play();
        respawn(0);
      }
      
      int index = 0;
      showE = false;
      showI = false;


      index = 0;
      for (Player p : player){


        for (Collisions c : closet){
          if (c.collideing(p.getRect())){
            if (index == 0){
              showE = true;
              showEx = c.getX()+c.getWidth()/2-25;
              showEy = c.getY()-c.getHeight()/2;
            }
            if (index == 1){
              showI = true;
              showIx = c.getX()+c.getWidth()/2-25;
              showIy = c.getY()-c.getHeight()/2;
            }
          }
        }
        for (Collisions d : drawer){
          if (d.collideing(p.getRect())){
            if (index == 0){
              showE = true;
              showEx = d.getX()+d.getWidth()/2-25;
              showEy = d.getY()-d.getHeight()/2;
            }
            if (index == 1){
              showI = true;
              showIx = d.getX()+d.getWidth()/2-25;
              showIy = d.getY()-d.getHeight()/2;
            }
          }
        }
        index++;

        if (p.getItem() == 3){
          if (mb == 1){
            p.setHealth(p.getHealth()+25);
            p.replaceItem(0);
          }
        }
        if (p.getItem() == 6){
          if (mb == 1){
            p.increaseSpeed(2);
            p.replaceItem(0);
          }
        }
      }


      for (Collisions blocks : collisions){
        blocks.move();
      }
      for (Entity e : entities){
        e.move();
        for (Player p : player){
          if (e.collides(p.getRect()) && !p.hiding()){
            if (p.getItem() == 5){
              e.setWidth(6000);
              p.replaceItem(0);
              Sound gunshot = new Sound("gunshot.wav");
              gunshot.play();
            } else {
              p.setHealth(p.getHealth()-250);
              p.setX(-250);
              p.setY(-500);
            }
          }
        }
      }

      if ((exit.collideing(player.get(0).getRect()) || exit.collideing(player.get(1).getRect())) && (player.get(1).hiding() == false && player.get(0).hiding() == false)){
        picklevel();
        openLevel();
        showtimothy = -1;
        levelno+=1;
        for (Entity e : entities){
          if (e.getType() == 0){
            e.setWidth(e.getWidth()-1600);
          }
        }

      }
      index = 0;
      for (Entity e : entities){
        if (e.getWidth() > 5000 && e.getType() == 0){
          entities.remove(index);
          break;
        }
        index++;
      }
      showtimothy -= 1;
    }
  }
  @Override
  public void draw(Graphics g){
    if (screen.equals("game")){
      g.drawImage(background,0,0,1600,1000,this);
      //draws walls and blocks TBR
      if (collisions != null){
        for (Collisions rectangles: collisions){
          if (rectangles.ismoving()){
            g.drawImage(movingblock,rectangles.getX(),rectangles.getY(),rectangles.getWidth(),rectangles.getHeight(),null);
          }
        }
      }
      //Draws drawers
      if (drawer != null){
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
      }
      //Draws Closets
      if (closet != null){
        for (Collisions rectangles: closet){
          rectangles.draw(g, new Color(250,175,100));
          g.drawImage(loadImage("safe_locker.png"),rectangles.getX(),rectangles.getY(),rectangles.getWidth(),rectangles.getHeight(),null);
        }
      }
      //Draws exit
      exit.draw(g, new Color(100,100,100));
      
      int index = 0;
      g.setColor(new Color(0,100,255,35));
      g.fillRect(0,0,1600,1000);
      
      Rectangle flashlighthitbox = new Rectangle(0,0,0,0);

      for (Player p : player){
        Image[] assetset = null;
        int walkcycleindex = 0;
        if (index == 0){
          assetset = lays;
          walkcycleindex = layswalkcylce;
        } else {
          assetset = doritos;
          walkcycleindex = doritoswalkcylce;
        }

        if (p.hiding() == false){
          if (walkcycleindex > 0){
            int frameIndex = 0;

            if ((walkcycleindex)%20 > 10){
              frameIndex = 0;
            } else {
              frameIndex = 1;
            }
            g.drawImage(assetset[frameIndex+1], p.getX(), p.getY(), 50, 125, this);
          }
          else {
            g.drawImage(assetset[0],p.getX(),p.getY(),50,125,this);
          }
        }
        

        index++;


        if (p.getItem() != 0){
          int helditem = p.getItem();
          g.drawImage(items[helditem],p.getX()+p.getWidth(),p.getY()+50,50,40,null);
          
          if (p.getItem() == 4){
            flashlighthitbox = new Rectangle(p.getX(),p.getY(),400,150);
          }
        }
        if (showtimothy>1){
          g.drawImage(loadImage("TIMOTHY.png"),0,0,null);
        }

      }
      
      for (Entity e : entities){
        if (e.getType() == 0){
          e.draw(g,entityeffects.get(0),entitiesisplay.get(0));
          if (e.getWidth() < 75){
            g.drawImage(loadImage("static.png"),0,0,null);
          }
          if ( e.getWidth() > 150 && e.getWidth() < 200){
            g.drawImage(loadImage("static.png"),0,0,null);
          }
          if ( e.getWidth() > 225 && e.getWidth() < 250){
            g.drawImage(loadImage("static.png"),0,0,null);
          }
          g.fillOval(e.getX(), e.getY(), 200, 200);
          g.drawImage(loadImage("angler.png"),e.getX()+getWidth(),800,200,200,null);
        }
        
      }
      

      index = 0;
      for (Integer i : inventory){
        
        int inventorysize = inventory.size();
        
        g.setColor(new Color(0,0,0));
        g.fillRect(500-inventorysize*75+index*75,50,75,75);


        g.drawImage(items[i],500-inventorysize*75+index*75,50,75,75,null);

        

        index++;

        
      }
      

      index = 0;
      //Healthbar
      for (Player p : player){
        if (p.getHealth() >= 0 && p.getHealth() <= 255){
          g.setColor(new Color(0,0,0));
          g.fillRect(1200,50+index*100,255,50);
          
          g.setColor(new Color(255-p.getHealth(),p.getHealth(),0));
          
          g.fillRect(1200,50+index*100,p.getHealth(),50);
          

        }
        index++;
      }
      for (Darkpixel i : dark){
        if (!i.collides(flashlighthitbox)){
          i.draw(g);
        }
      }
      //Above screen elements
      fnt = new Font("Comic Sans MS", Font.BOLD, 24);
      g.setColor(new Color(255,255,255));
      g.setFont(fnt);
      g.drawString(""+money, 100, 50);
      g.drawImage(coin,0,25,50,50,null);


      if (showI){
        g.drawImage(keys[1],showIx,showIy,40,40,this);
      }
      if (levelno == 0){
        g.drawImage(instructions, 50,600,this);
      }
      if (showE){
      g.drawImage(keys[0],showEx,showEy,40,40,this);
    }
    }
    if (screen.equals("menu")){

    }
  }
  
  

  //Inputs
  @Override
  public void keyPressed(KeyEvent e){
   if (e.getKeyChar() > 8 && e.getKeyChar() < 126){
      char c = e.getKeyChar();
      if (c=='e'){
        for (Collisions i : drawer){
          int playerhealth = player.get(0).getHealth();
          
          if (i.collideing(player.get(0).getRect())){
            Sound music = new Sound("opening_stuff.wav");
            music.play();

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
                player.get(0).setHealth(playerhealth-20);
                i.drawer(-2);
                hitsound.play();
                showtimothy = 60;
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
            Sound music = new Sound("opening_stuff.wav");
            music.play();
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
                player.get(1).setHealth(playerhealth-20);
                hitsound.play();
                showtimothy = 60;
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
      
      int index = 0;
      for (Integer i : inventory){
        
        int inventorysize = inventory.size();

        Rectangle inventoryslot = new Rectangle(500-inventorysize*75+index*75,50,75,75);

        if (inventoryslot.intersects(new Rectangle(mx,my,1,1))){
          if (mb == 1 && c == 'e' && timeuntilnextitem < 0){
            player.get(0).replaceItem(i);
            inventory.remove(i);
            timeuntilnextitem = 100;
          }
          else if (mb == 1 && c == 'i' && timeuntilnextitem < 0){
            player.get(1).replaceItem(i);
            inventory.remove(i);
            timeuntilnextitem = 100;
          }
        }
        
        index++;
        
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
        respawn();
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
