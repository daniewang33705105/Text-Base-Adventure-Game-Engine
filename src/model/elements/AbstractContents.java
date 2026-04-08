package model.elements;

import model.game.ItemData;

/**
 * Set up attributes and implement element interface.
 */
abstract class AbstractContents implements IElements {

  private String name;
  private String description;
  private String picture;

  /**
   * Set up value of name and description in the constructor.
   * @param name name of item
   * @param description description of item
   */
  public AbstractContents(String name, String description, String picture) {
    if (name == null || name.isEmpty()) {
      this.name = "Default Name";
    } else {
      this.name = name;
    }
    if (description == null || description.isEmpty()) {
      this.description = "Description Not Available";
    } else {
      this.description = description;
    }
    if (picture == null || picture.isEmpty()) {
      this.picture = "Picture Not Available";
    } else {
      this.picture = picture;
    }
  }

  /**
   * Set up value of name and description if null or empty.
   * @param data item data type
   */

  public void Item(ItemData data) {
    if (data.getName() == null || data.getName().isEmpty()) {
      this.name = "Default Name";
    }
    if (data.getDescription() == null || data.getDescription().isEmpty()) {
      this.description = "Description Not Available";
    }
    if (data.getPicture() == null || data.getPicture().isEmpty()) {
      this.picture = "Picture does not exist";
    }
  }

  /**
   * Getter method for description of item.
   * @return description
   */
  @Override
  public String getDescription() {
    return description;
  }


  /**
   * Getter method for name of the item.
   * @return name
   */
  @Override
  public String getName() {
    return name;
  }

  /**
   * Getter method for the file name of the item's picture.
   *
   * @return item picture file name
   */
  public String getPicture() {
    return picture;
  }
}

