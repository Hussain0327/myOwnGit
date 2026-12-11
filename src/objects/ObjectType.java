package objects;

public enum ObjectType {
  BLOB("blob"),
  TREE("tree"),
  COMMIT("commit"),
  TAG("tag");

  private final String value;

  ObjectType(String value) {
    this.value = value;
  }

  @Override
  public String toString() {
    return value;
  }
}
