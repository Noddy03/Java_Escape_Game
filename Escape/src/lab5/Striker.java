package lab5;

import javafx.scene.paint.Color;

public class Striker extends Enemy {
  int dir;
            
  public Striker() {
    setColor(Color.BLUE);
    setRadius(BASE_RADIUS);
    dir = pickRandomDirection();
  }

  @Override
  public void nextPosition() {  
    setDirection(dir);
  }
}
