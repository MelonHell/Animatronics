package ru.wbjh.hotcoffee.objects;

import ru.wbjh.hotcoffee.callbacks.NumberCallback;

public class WaitNumberData {
  public NumberCallback callback;
  
  public int slot;
  
  public int max;
  
  public WaitNumberData(int slot, int max, NumberCallback callback) {
    this.callback = callback;
    this.slot = slot;
    this.max = max;
  }
}
