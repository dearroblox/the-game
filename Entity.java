import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Entity{
  private int x, y, width, height;
  private int entitytype;
  private String entityEffect;
  private String entityDrawing;
  private int tick = 0;

  public Entity(int a, int b, int type){
    x = a;
    y = b;
    
    if (type == 0){
      width = 0;
      height = 200;
      entitytype = 0;
      entityEffect = "static.png";
      entityDrawing = "engler.png";
    }
    
  }

  public int getType(){
    return entitytype;
  }
  
  public boolean collides(Rectangle a){
    return a.intersects(new Rectangle(x,y,width,height));
  }
  
  
  
  public void move(){
    if (entitytype == 0){
      width += 20;
    }
    tick++;
  }

  public int getWidth(){
    return width;
  }
  public void setWidth(int a){
    width = a;
  }
  public int getX(){
    return x;
  }
  public int getY(){
    return y;
  }
  public void setX(int a){
    x = a;
  }
  
  public void draw(Graphics g, Image effect, Image entityimage){
    if (entitytype == 0){
      

      g.setColor(new Color(width/5000*200,width/5000*200,width/5000*200));
      g.fillRect(x,y,width,height);
      

      g.drawImage(entityimage, x+width-200, y,200,200, null);
    }
  }

}