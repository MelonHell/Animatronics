package ru.wbjh.playerdummies.objects;

public class SkinPartInfo {
  public int x_top;
  
  public int y_top;
  
  public int x_bottom;
  
  public int y_bottom;
  
  public int x_right;
  
  public int y_right;
  
  public int x_front;
  
  public int y_front;
  
  public int x_left;
  
  public int y_left;
  
  public int x_back;
  
  public int y_back;
  
  public SkinPartInfo(int set_x_top, int set_y_top, int set_x_bottom, int set_y_bottom, int set_x_right, int set_y_right, int set_x_front, int set_y_front, int set_x_left, int set_y_left, int set_x_back, int set_y_back) {
    this.x_top = set_x_top;
    this.y_top = set_y_top;
    this.x_bottom = set_x_bottom;
    this.y_bottom = set_y_bottom;
    this.x_right = set_x_right;
    this.y_right = set_y_right;
    this.x_front = set_x_front;
    this.y_front = set_y_front;
    this.x_left = set_x_left;
    this.y_left = set_y_left;
    this.x_back = set_x_back;
    this.y_back = set_y_back;
  }
  
  public SkinPartInfo(int set_x_long, int set_y_long, int set_x_top, int set_y_top, int set_x_bottom, int set_y_bottom) {
    this.x_top = set_x_top;
    this.y_top = set_y_top;
    this.x_bottom = set_x_bottom;
    this.y_bottom = set_y_bottom;
    this.x_right = set_x_long;
    this.x_front = set_x_long + 4;
    this.x_left = set_x_long + 8;
    this.x_back = set_x_long + 12;
    this.y_right = set_y_long;
    this.y_front = set_y_long;
    this.y_left = set_y_long;
    this.y_back = set_y_long;
  }
  
  public SkinPartInfo(SkinPartInfo spi, int add_x, int add_y) {
    if ((((spi.x_top == 0) ? 1 : 0) & ((spi.y_top == 0) ? 1 : 0)) != 0) {
      this.x_top = 0;
      this.y_top = 0;
    } else {
      spi.x_top += add_x;
      spi.y_top += add_y;
    } 
    if ((((spi.x_bottom == 0) ? 1 : 0) & ((spi.y_bottom == 0) ? 1 : 0)) != 0) {
      this.x_bottom = 0;
      this.y_bottom = 0;
    } else {
      spi.x_bottom += add_x;
      spi.y_bottom += add_y;
    } 
    if ((((spi.x_right == 0) ? 1 : 0) & ((spi.y_right == 0) ? 1 : 0)) != 0) {
      this.x_right = 0;
      this.y_right = 0;
    } else {
      spi.x_right += add_x;
      spi.y_right += add_y;
    } 
    if ((((spi.x_front == 0) ? 1 : 0) & ((spi.y_front == 0) ? 1 : 0)) != 0) {
      this.x_front = 0;
      this.y_front = 0;
    } else {
      spi.x_front += add_x;
      spi.y_front += add_y;
    } 
    if ((((spi.x_left == 0) ? 1 : 0) & ((spi.y_left == 0) ? 1 : 0)) != 0) {
      this.x_left = 0;
      this.y_left = 0;
    } else {
      spi.x_left += add_x;
      spi.y_left += add_y;
    } 
    if ((((spi.x_back == 0) ? 1 : 0) & ((spi.y_back == 0) ? 1 : 0)) != 0) {
      this.x_back = 0;
      this.y_back = 0;
    } else {
      spi.x_back += add_x;
      spi.y_back += add_y;
    } 
  }
  
  public static SkinPartInfo spiByLimbName(String limbName, int w, int h, int d, boolean is_hat) {
    if (!is_hat) {
      switch (limbName) {
        case "head":
          return new SkinPartInfo((8 + w * 4) * h, d * 4 * h, (16 + w * 4) * (1 - h), d * 4 * (1 - h), d * 4 * (1 - w), (12 - h * 4) * (1 - w), (8 + w * 4) * d, (12 - h * 4) * d, (20 - d * 4) * w, (12 - h * 4) * w, (28 - w * 4) * (1 - d), (12 - h * 4) * (1 - d));
        case "body":
          return new SkinPartInfo((20 + w * 4) * ((h == 2) ? 1 : 0), 16 * ((h == 2) ? 1 : 0), (28 + w * 4) * ((h == 0) ? 1 : 0), 16 * ((h == 0) ? 1 : 0), 16 * (1 - w), (28 - h * 4) * (1 - w), 20 + w * 4, 28 - h * 4, 36 * w, (28 - h * 4) * w, 32 - w * 4, 28 - h * 4);
        case "leftLeg":
          return new SkinPartInfo(16, 60 - h * 4, 20 * ((h == 2) ? 1 : 0), 48 * ((h == 2) ? 1 : 0), 24 * ((h == 0) ? 1 : 0), 48 * ((h == 0) ? 1 : 0));
        case "rightLeg":
          return new SkinPartInfo(0, 28 - h * 4, 4 * ((h == 2) ? 1 : 0), 16 * ((h == 2) ? 1 : 0), 8 * ((h == 0) ? 1 : 0), 16 * ((h == 0) ? 1 : 0));
        case "leftArm":
          return new SkinPartInfo(32, 60 - h * 4, 36 * ((h == 2) ? 1 : 0), 48 * ((h == 2) ? 1 : 0), 40 * ((h == 0) ? 1 : 0), 48 * ((h == 0) ? 1 : 0));
        case "rightArm":
          return new SkinPartInfo(40, 28 - h * 4, 44 * ((h == 2) ? 1 : 0), 16 * ((h == 2) ? 1 : 0), 48 * ((h == 0) ? 1 : 0), 16 * ((h == 0) ? 1 : 0));
      } 
    } else {
      SkinPartInfo spi_head;
      switch (limbName) {
        case "head":
          spi_head = new SkinPartInfo((8 + w * 4) * h, d * 4 * h, (16 + w * 4) * (1 - h), d * 4 * (1 - h), d * 4 * (1 - w), (12 - h * 4) * (1 - w), (8 + w * 4) * d, (12 - h * 4) * d, (20 - d * 4) * w, (12 - h * 4) * w, (28 - w * 4) * (1 - d), (12 - h * 4) * (1 - d));
          return new SkinPartInfo(spi_head, 32, 0);
        case "body":
          spi_head = new SkinPartInfo((20 + w * 4) * ((h == 2) ? 1 : 0), 16 * ((h == 2) ? 1 : 0), (28 + w * 4) * ((h == 0) ? 1 : 0), 16 * ((h == 0) ? 1 : 0), 16 * (1 - w), (28 - h * 4) * (1 - w), 20 + w * 4, 28 - h * 4, 36 * w, (28 - h * 4) * w, 32 - w * 4, 28 - h * 4);
          return new SkinPartInfo(spi_head, 0, 16);
        case "leftLeg":
          spi_head = new SkinPartInfo(16, 60 - h * 4, 20 * ((h == 2) ? 1 : 0), 48 * ((h == 2) ? 1 : 0), 24 * ((h == 0) ? 1 : 0), 48 * ((h == 0) ? 1 : 0));
          return new SkinPartInfo(spi_head, -16, 0);
        case "rightLeg":
          spi_head = new SkinPartInfo(0, 28 - h * 4, 4 * ((h == 2) ? 1 : 0), 16 * ((h == 2) ? 1 : 0), 8 * ((h == 0) ? 1 : 0), 16 * ((h == 0) ? 1 : 0));
          return new SkinPartInfo(spi_head, 0, 16);
        case "leftArm":
          spi_head = new SkinPartInfo(32, 60 - h * 4, 36 * ((h == 2) ? 1 : 0), 48 * ((h == 2) ? 1 : 0), 40 * ((h == 0) ? 1 : 0), 48 * ((h == 0) ? 1 : 0));
          return new SkinPartInfo(spi_head, 16, 0);
        case "rightArm":
          spi_head = new SkinPartInfo(40, 28 - h * 4, 44 * ((h == 2) ? 1 : 0), 16 * ((h == 2) ? 1 : 0), 48 * ((h == 0) ? 1 : 0), 16 * ((h == 0) ? 1 : 0));
          return new SkinPartInfo(spi_head, 0, 16);
      } 
    } 
    return null;
  }
}
