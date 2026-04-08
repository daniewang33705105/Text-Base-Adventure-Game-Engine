package model.holder;

import java.util.ArrayList;
import java.util.List;

import model.elements.IElements;

public class AbstractItemHolder implements IHolder<IElements> {

  private List<IElements> itemlist = new ArrayList<>();
  private int weightLimit;
  private int usage = 0;

  public AbstractItemHolder(int weightLimit) {
    this.weightLimit = weightLimit;
  }

  /**
   * Check if the bag have enough storage.
   * if true add the item in to the storage list.
   * @param item item
   */
  @Override
  public boolean addItem(IElements item) {
    if (this.weightLimit < this.usage + item.getWeight()) {
      return false;
    }

    itemlist.add(item);
    this.usage = this.usage + item.getWeight();
    return true;

  }

  /**
   * Check if the item is in the holder.
   * if true remove and return the item.
   * @param name item
   */
  public boolean removeItem(String name) {

    boolean remove = false;
    if (itemlist == null || itemlist.isEmpty()) {
      return false;
    }
    for (IElements item : itemlist) {
      if (item != null && item.getName() != null
              && item.getName().equalsIgnoreCase(name)) {
        usage -= item.getWeight();
        itemlist.remove(item);
        remove = true;
        return remove;
      }
    }
    return remove;
  }

  /**
   * Check if the item is in the holder.
   * @return Item object
   */
  public List<IElements> getItem() {
    return this.itemlist;
  }

  public int getWeightLimit() {
    return this.weightLimit;
  }

  public int getUsage() {
    return this.usage;
  }

  /**
   * to String method.
   * @return Inventory status
   */
  @Override
  public String toString() {
    String result = "";

    for (IElements exist: this.itemlist) {
      result = result + "\nName: " + exist.getName()
              + "\nDescription: " + exist.getDescription();
    }

    return result;
  }
}