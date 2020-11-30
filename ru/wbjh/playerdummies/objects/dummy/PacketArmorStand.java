package ru.wbjh.playerdummies.objects.dummy;

import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.v1_16_R3.EntityArmorStand;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_16_R3.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_16_R3.Vector3f;
import net.minecraft.server.v1_16_R3.World;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;

public class PacketArmorStand {
  public EntityArmorStand stand1;
  
  public EntityArmorStand stand2;
  
  boolean isFirst = true;
  
  PacketPlayOutSpawnEntityLiving packetSpawn1;
  
  PacketPlayOutEntityMetadata packetData1;
  
  PacketPlayOutEntityDestroy packetDestroy1;
  
  PacketPlayOutEntityEquipment packetEquipment1;
  
  PacketPlayOutSpawnEntityLiving packetSpawn2;
  
  PacketPlayOutEntityMetadata packetData2;
  
  PacketPlayOutEntityDestroy packetDestroy2;
  
  PacketPlayOutEntityEquipment packetEquipment2;
  
  private void sendPacket(Packet packet) {
    Bukkit.getOnlinePlayers().forEach(player -> (((CraftPlayer)player).getHandle()).playerConnection.sendPacket(packet));
  }
  
  private void sendPacket(Packet packet, Location location) {
    Bukkit.getOnlinePlayers().forEach(player -> {
          if (player.getLocation().getWorld().equals(location.getWorld()) && player.getLocation().distance(location) < 32.0D)
            (((CraftPlayer)player).getHandle()).playerConnection.sendPacket(packet); 
        });
  }
  
  private EntityArmorStand create(Location loc) {
    EntityArmorStand newStand = new EntityArmorStand(EntityTypes.ARMOR_STAND, (World)((CraftWorld)loc.getWorld()).getHandle());
    newStand.setLocation(loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
    newStand.setArms(true);
    newStand.setSilent(true);
    newStand.setNoGravity(true);
    newStand.setInvisible(true);
    newStand.disabledSlots = 2039583;
    return newStand;
  }
  
  public PacketArmorStand(Location loc) {
    this.stand1 = create(loc);
    this.stand2 = create(loc);
    this.packetSpawn1 = new PacketPlayOutSpawnEntityLiving((EntityLiving)this.stand1);
    this.packetData1 = new PacketPlayOutEntityMetadata(this.stand1.getId(), this.stand1.getDataWatcher(), false);
    this.packetDestroy1 = new PacketPlayOutEntityDestroy(new int[] { this.stand1.getId() });
    this.packetSpawn2 = new PacketPlayOutSpawnEntityLiving((EntityLiving)this.stand2);
    this.packetData2 = new PacketPlayOutEntityMetadata(this.stand2.getId(), this.stand2.getDataWatcher(), false);
    this.packetDestroy2 = new PacketPlayOutEntityDestroy(new int[] { this.stand2.getId() });
    sendPacket((Packet)this.packetSpawn1, loc);
    sendPacket((Packet)this.packetData1, loc);
    sendPacket((Packet)this.packetSpawn2, loc);
    sendPacket((Packet)this.packetData2, loc);
  }
  
  public void setArmPose(EulerAngle angle) {
    this.stand1.setRightArmPose(new Vector3f((float)Math.toDegrees(angle.getX()), (float)Math.toDegrees(angle.getY()), (float)Math.toDegrees(angle.getZ())));
    this.stand2.setRightArmPose(new Vector3f((float)Math.toDegrees(angle.getX()), (float)Math.toDegrees(angle.getY()), (float)Math.toDegrees(angle.getZ())));
  }
  
  public void setHeadPose(EulerAngle angle) {
    this.stand1.setHeadPose(new Vector3f((float)Math.toDegrees(angle.getX()), (float)Math.toDegrees(angle.getY()), (float)Math.toDegrees(angle.getZ())));
    this.stand2.setHeadPose(new Vector3f((float)Math.toDegrees(angle.getX()), (float)Math.toDegrees(angle.getY()), (float)Math.toDegrees(angle.getZ())));
  }
  
  public void setItem(EnumItemSlot slot, ItemStack itemStack) {
    List<Pair<EnumItemSlot, ItemStack>> equipmentList = new ArrayList<>();
    equipmentList.add(new Pair(slot, CraftItemStack.asNMSCopy(itemStack)));
    this.packetEquipment1 = new PacketPlayOutEntityEquipment(this.stand1.getId(), equipmentList);
    this.packetEquipment2 = new PacketPlayOutEntityEquipment(this.stand2.getId(), equipmentList);
  }
  
  public void teleport(Location loc) {
    if (this.isFirst) {
      sendPacket((Packet)this.packetEquipment2, loc);
      this.stand1.setLocation(loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
      this.packetSpawn1 = new PacketPlayOutSpawnEntityLiving((EntityLiving)this.stand1);
      sendPacket((Packet)this.packetSpawn1, loc);
      this.packetData1 = new PacketPlayOutEntityMetadata(this.stand1.getId(), this.stand1.getDataWatcher(), true);
      sendPacket((Packet)this.packetData1, loc);
    } else {
      sendPacket((Packet)this.packetEquipment1, loc);
      this.stand2.setLocation(loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
      this.packetSpawn2 = new PacketPlayOutSpawnEntityLiving((EntityLiving)this.stand2);
      sendPacket((Packet)this.packetSpawn2, loc);
      this.packetData2 = new PacketPlayOutEntityMetadata(this.stand2.getId(), this.stand2.getDataWatcher(), true);
      sendPacket((Packet)this.packetData2, loc);
    } 
    this.isFirst = !this.isFirst;
  }
  
  public void remove() {
    sendPacket((Packet)this.packetDestroy1);
    sendPacket((Packet)this.packetDestroy2);
  }
}
