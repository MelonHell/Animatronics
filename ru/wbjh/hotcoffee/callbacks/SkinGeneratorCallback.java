package ru.wbjh.hotcoffee.callbacks;

public interface SkinGeneratorCallback {
  void done();
  
  default void part(String partName, int n, int max) {}
}
