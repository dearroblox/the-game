import java.util.*;
import java.awt.*;

public class Collisions {
  private int x, y, width, height;
  
  
  //DRAWERS
  private boolean container = false;
  private int containing = 0;
  
  
  
  //MOVING BLOCKS
  private boolean moving = false;
  private int x1, y1; //Starting point
  private int x2, y2; //Ending point
  private int fX, fY = 0;
  private int tickSpeed;
  private boolean goingforwards = false;
  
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
  
  public int getFX(){
    return fX;
  }
  public int getFY(){
    return fY;
  }
  public int getCont(){
    return containing;
  }
  
  public void drawer(int a){
    containing = a;
    container = true;
  }
  public int opendrawer(){
    int contained = containing;
    containing = 0;
    
    
    return contained;
  }
  
  public void moving(int a, int b, int c, int d, int e){
    moving = true;
    x1 = a;
    y1 = b;
    x2 = c;
    y2 = d;
    tickSpeed = e;
    goingforwards = true;
  }
  public void move(){
    if (moving){
      int dx = 0;
      int dy = 0;
      if (goingforwards){
        dx = (x2-x1);
        dy = (y2-y1);
      }
      else {
        dx = (x1-x2);
        dy = (y1-y2);
      }
      
      fX = dx/tickSpeed;
      fY = dy/tickSpeed;
      
      if (x2 == x && y2 == y){
        goingforwards = false;
      }
      if (x == x1 && y == y2){
        goingforwards = true;
      }
      
      x += fX;
      y += fY;
    }
  }
  public Collisions(int a, int b, int c, int d) {
    x = a;
    y = b;
    width = c;
    height = d;
  }
  
  public ArrayList<Integer> getAll(){
    ArrayList<Integer> stats = new ArrayList<Integer>();
    
    stats.add(x);
    stats.add(y);
    stats.add(width);
    stats.add(height);
    
    return stats;
  }
  
  public boolean collideing(Rectangle a){
    Rectangle hitbox = new Rectangle(x,y,width,height);
    
    if (hitbox.intersects(a)){
      return true;
    }
    return false;
  }
  
  
  public void draw(Graphics g, Color c){
    g.setColor(c);
    g.fillRect(x, y, width, height);
  }
  public void draw(Graphics g){
    g.setColor(new Color(100,0,0));
    g.fillRect(x, y, width, height);
  }
  public void draw(Graphics g, ArrayList<Image> draw){
    if (container){
      if (containing == 0){
        g.drawImage(draw.get(2), x,y,null);
      }
      if (containing == -1){
        g.drawImage(draw.get(1), x,y,null);
      }
      if (containing == -2){
        g.drawImage(draw.get(0), x,y,null);
      }
      else {
        g.drawImage(draw.get(3), x,y,null);
      }
    }
  }
}