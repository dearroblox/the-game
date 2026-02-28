import java.util.*;
import java.awt.*;

public class Darkpixel {
  private int x, y, d;
  
  public Darkpixel(int a, int b, int c){
    x = a;
    y = b;
    d = c;
  }
  
  public boolean collides(Rectangle a){
    return a.intersects(new Rectangle(x,y,10,10));
  }
  
  
  
  
  

  public void draw(Graphics g){
    g.setColor(new Color(0,0,0,d));
    g.fillRect(x, y, 10, 10);
  }
}