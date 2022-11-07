package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.timeline

import com.google.gson.annotations.SerializedName

class Timeline {
    //<editor-fold defaultstate="collapsed" desc="delombok">
    @SerializedName("model_part_name")
    val modelPartName: String? = null

    @SerializedName("keyframes")
    val keyframes: Map<String, TimelineKeyframe>? = null

    @SerializedName("parent")
    val parent: String? = null

    @SerializedName("rot_point")
    val rotPoint: List<Int>? = null

    @SerializedName("backfaces")
    val isBackfaces = false

    @SerializedName("glow_texture")
    val isGlowTexture = false

    @SerializedName("blend_mode")
    val blendMode: String? = null

    @SerializedName("color")
    val color: String? = null

    @SerializedName("lock_bend")
    val isLockBend = false

    @SerializedName("rot_point_custom")
    val isRotPointCustom = false

    @SerializedName("texture_filtering")
    val isTextureFiltering = false

    @SerializedName("type")
    val type: String? = null

    @SerializedName("scale_resize")
    val isScaleResize = false

    @SerializedName("texture_blur")
    val isTextureBlur = false

    @SerializedName("lock")
    val isLock = false

    @SerializedName("id")
    val id: String? = null

    @SerializedName("lq_hiding")
    val isLqHiding = false

    @SerializedName("parent_tree_index")
    val parentTreeIndex = 0

    @SerializedName("bleed_light")
    val isBleedLight = false

    @SerializedName("tree_extend")
    val isTreeExtend = false

    @SerializedName("part_of")
    val partOf: String? = null

    @SerializedName("temp")
    val temp: String? = null

    @SerializedName("hq_hiding")
    val isHqHiding = false

    @SerializedName("only_render_glow")
    val isOnlyRenderGlow = false

    @SerializedName("default_values")
    val defaultValues: Map<String, Any>? = null

    @SerializedName("hide")
    val isHide = false

    @SerializedName("depth")
    val depth = 0

    @SerializedName("inherit")
    val inherit: TimelineInherit? = null

    @SerializedName("name")
    val name: String? = null

    @SerializedName("ssao")
    val isSsao = false

    @SerializedName("shadows")
    val isShadows = false

    @SerializedName("foliage_tint")
    val isFoliageTint = false

    @SerializedName("glow")
    val isGlow = false

    @SerializedName("fog")
    val isFog = false

    //</editor-fold>
    @SerializedName("parts")
    val parts: List<String>? = null
}