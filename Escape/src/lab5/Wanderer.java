package lab5;

import javafx.scene.paint.Color;

public class Wanderer extends Enemy {
  static final int ITERATIONS = 5; 
  int dir;
  int count;
  
  public Wanderer() {
    setColor(Color.DARKBLUE);
    setRadius(BASE_RADIUS);
    resetDirection();
  }
  
  private void resetDirection() {
    count = ITERATIONS;
    dir = pickRandomDirection();
  }
  
  @Override
  public void nextPosition() {
    if(count>0)       
      count--;
    else 
      resetDirection();
    setDirection(dir);
  }
}
