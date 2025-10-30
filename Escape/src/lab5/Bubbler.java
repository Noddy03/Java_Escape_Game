package lab5;

import java.util.Random;
import javafx.scene.paint.Color;

public class Bubbler extends Wanderer {
  static final int PROB = 10;
  static final double GROWTH = 0.2;

  public Bubbler() {
    super();
    color = Color.LIGHTBLUE;
  }

  @Override
  public void nextPosition() {
    int probability = new Random().nextInt(PROB);
    if (probability == 0) {
      radius = radius * (1 + GROWTH);
    }
    super.nextPosition(); 
  }
  
  
  
}
