package lab5;

import static lab5.Escape.STEP;
import java.util.Random;

public abstract class Enemy extends Ball {
  public void setDirection(int dir) {
    switch (dir) {
      case 0: setPosition(x + STEP, y); break;
      case 1: setPosition(x - STEP, y); break;
      case 2: setPosition(x + STEP, y + STEP); break;
      case 3: setPosition(x - STEP, y + STEP); break;
      case 4: setPosition(x, y + STEP); break;
      case 5: setPosition(x, y - STEP); break;
      case 6: setPosition(x + STEP, y - STEP); break;
      case 7: setPosition(x - STEP, y - STEP); break;
    }
  }
  
  public int pickRandomDirection() {
    return new Random().nextInt(8);
  }
  
  public abstract void nextPosition();
}
