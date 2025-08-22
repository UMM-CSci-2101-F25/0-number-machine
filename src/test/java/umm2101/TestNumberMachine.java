package umm2101;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class TestNumberMachine {
  
  @DisplayName("Test sum")
  @Disabled 
  @Test
  public void testSum() {
    /********* Test Sum *********/
    NumberMachine mac1 = new NumberMachine();
    assertEquals(8, mac1.getSum());
  }

  @DisplayName("Test product")
  @Test
  public void testProduct() {
    /********* Test Product *********/
    NumberMachine mac1 = new NumberMachine();
    assertEquals(15, mac1.getProduct());
  }
  
  // TODO #2 (for an E): Write tests to capture the behavior that is currently only exercised in Lab0Main.java's main method
}
