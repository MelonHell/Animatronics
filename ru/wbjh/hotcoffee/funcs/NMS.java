package ru.wbjh.hotcoffee.funcs;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.lang.reflect.Method;
import net.minecraft.server.v1_15_R1.Entity;
import net.minecraft.server.v1_15_R1.MojangsonParser;
import net.minecraft.server.v1_15_R1.NBTTagCompound;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftEntity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;

public class NMS {
  public static void armorStandBlockAllSlots(ArmorStand stand) {
    try {
      NBTTagCompound n = MojangsonParser.parse("{DisabledSlots: 2039583}");
      NBTTagCompound nbt = getEntityNBT(stand);
      nbt.a(n);
      setEntityNBT((Entity)stand, nbt);
    } catch (CommandSyntaxException commandSyntaxException) {}
  }
  
  public static <T extends Entity> NBTTagCompound getEntityNBT(T entity) {
    NBTTagCompound compound = new NBTTagCompound();
    if (!(entity instanceof Entity))
      return null; 
    Entity nms = ((CraftEntity)entity).getHandle();
    Class<? extends Object> clazz = (Class)nms.getClass();
    Method[] methods = clazz.getMethods();
    for (Method method : methods) {
      if (method.getName() == "b" && (method
        .getParameterTypes()).length == 1 && method
        .getParameterTypes()[0] == NBTTagCompound.class)
        try {
          method.setAccessible(true);
          method.invoke(nms, new Object[] { compound });
        } catch (Exception e) {
          e.printStackTrace();
        }  
    } 
    return compound;
  }
  
  public static void setEntityNBT(Entity e, NBTTagCompound n) {
    CraftEntity craft = (CraftEntity)e;
    Entity nms = craft.getHandle();
    Class<?> entityClass = nms.getClass();
    Method[] methods = entityClass.getMethods();
    for (Method method : methods) {
      if (method.getName() == "a" && (method
        .getParameterTypes()).length == 1 && method
        .getParameterTypes()[0] == NBTTagCompound.class)
        try {
          method.setAccessible(true);
          method.invoke(nms, new Object[] { n });
        } catch (Exception ex) {
          ex.printStackTrace();
        }  
    } 
    craft.setHandle(nms);
  }
}
