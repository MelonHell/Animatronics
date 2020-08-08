package ru.wbjh.playerdummies.callbacks;

public interface SkinGeneratorCallback {
  void done();
  
  default void part(String partName) {}
  
  default void partError(String partName) {}
  
  default void noSkin() {}
}
