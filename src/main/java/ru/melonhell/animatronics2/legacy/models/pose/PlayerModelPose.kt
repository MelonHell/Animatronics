package ru.melonhell.animatronics2.legacy.models.pose

import org.bukkit.util.Vector

class PlayerModelPose //</editor-fold>
    : StandPose() {
    //<editor-fold defaultstate="collapsed" desc="delombok">
    var headPos: Vector? = Vector()
    var bodyPos: Vector? = Vector()
    var lLegPos: Vector? = Vector()
    var rLegPos: Vector? = Vector()
    var lArmPos: Vector? = Vector()
    var rArmPos: Vector? = Vector()
    var bodyBend = 0.0
    var lLegBend = 0.0
    var rLegBend = 0.0
    var lArmBend = 0.0
    var rArmBend = 0.0
}