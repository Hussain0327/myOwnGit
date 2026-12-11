package objects;

import java.util.Objects;

public final class GitBlob extends GitObject {

  private final byte[] data;

  public GitBlob(byte[] data) {
    this.data = Objects.requireNonNull(data).clone();
  }

  @Override
  public ObjectType getType() {
    return ObjectType.BLOB;
  }

  @Override
  public byte[] serialize() {
    return data.clone();
  }
}
