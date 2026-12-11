package objects;

public abstract class GitObject {

  public abstract ObjectType getType();

  public abstract byte[] serialize();
}
