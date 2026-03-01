import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;



public class Player {
  private int x,y,width,height;
  private double forceX, forceY;
  private ArrayList<Collisions> collisions;
  private boolean jumping = false;
  
  private int speedcap = 7;
  
  private int health = 255;
  
  
  private boolean hiding = false;
  private int itemequipped = 0;
  private Collisions moving = new Collisions(0,0,1,1);
  
  public int getItem(){
    return itemequipped;
  }
  public void replaceItem(int a){
    itemequipped = a;
  }
  
  public Player(int a, int b, int c, int d) {
    x = a;
    y = b;
    width = c;
    height = d;
    forceX = 0;
    forceY = 0;
  }

  public void increaseSpeed(int a){
    speedcap += a;
  }
  
  public Rectangle getRect(){
    return new Rectangle(x,y,width,height);
  }
  
  public boolean hiding(){
    return hiding;
  }
  
  public void setHealth(int a){
    health = a;
  }
  public int getHealth(){
    return health;
  }
  
  public void setY(int a){
    y = a;
  }
  public void setX(int a){
    x = a;
  }
  
  public void setFX(int a){
    forceX = a;
  }
  public void setFY(int b){
    forceY = b;
  }
  public void addFX(int a){
    forceX += a;
  }
  public void addFY(int b){
    forceY += b;
  }
  
  public int getX(){
    return x;
  }
  public int getY(){
    return y;
  }
  public int getWidth(){
    return width;
  }
  public int getHeight(){
    return height;
  }
  
  public Rectangle hitbox(){
    return new Rectangle(x,y,width,height);
  }
  
  public void setCollisions(ArrayList<Collisions> a){
    collisions = a;
  }
  public void setHiding(int a, int b){
    x = a;
    y = b;
    hiding = !hiding;
  }
  
  public void move(boolean left, boolean right, boolean jump){
    if (!hiding){
      if (jump){
        if (!jumping){
          forceY -= 11;
          jumping = true;
        }
      }
      if (right && forceX < speedcap){
        forceX += 2;
        if (0 > forceX){
          forceX += 2;
        }
      }
      if (left && forceX > -speedcap){
        forceX -= 2;
        if (forceX > 0){
          forceX -= 2;
        }
      }
      
      
      
      if (forceX > 0){
        forceX -= 1;
      }
      if (0 > forceX){
        forceX += 1;
      }
      
      x += forceX+moving.getFX();
      y += forceY+1;
      forceY += 1;
      
      
      
      for (Collisions i : collisions){
        boolean touching = i.collideing(new Rectangle(x, y, width, height));
        
        boolean touchingbottom = new Rectangle(x,y,width,height).intersects(i.getX(),i.getY()+25,i.getWidth(),i.getHeight()-25);
        
        
        
        if (touchingbottom){
          int topleft = x;
          int topright = x+width;
          
          if (i.getX()+forceX*2 > x+width){
            x = i.getX()-width;
          }
          else {
            x = i.getX()+i.getWidth();
          }
        }
        else if (touching && i.getY() <= y+height){
          forceY = i.getFY();
          y = i.getY()-height;
          jumping = false;
          moving = i;
        }
        
      }
    }

  }
  
  public void draw(Graphics g, Color c){
    if (!hiding){
      g.setColor(c);
      g.fillRect(x, y, width, height);
    }
  }
  public void draw(Graphics g){
    if (!hiding){
      g.setColor(new Color(255,0,0,230));
      g.fillRect(x, y, width, height);
    }
  }

  
  
  
  
}