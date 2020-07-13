package ru.wbjh.playerdummies.funcs;

import de.tr7zw.nbtapi.NBTEntity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;

public class NBT {
  public static void armorStandBlockAllSlots(ArmorStand stand) {
    NBTEntity nbtent = new NBTEntity((Entity)stand);
    nbtent.setInteger("DisabledSlots", Integer.valueOf(2039583));
  }
}
