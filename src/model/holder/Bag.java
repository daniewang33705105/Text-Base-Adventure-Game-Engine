package model.holder;

import model.elements.IElements;

public class Bag extends AbstractItemHolder {

  /**
   * Bag Constructor.
   * @param weightLimit
   */
  public Bag(int weightLimit) {
    super(weightLimit);
  }

  public boolean checkUsage(IElements item) {
    if (super.getWeightLimit() < super.getUsage() + item.getWeight()) {
      return false;
    }
    return true;
  }

}