package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.timeline

import com.fasterxml.jackson.annotation.JsonProperty

class Timeline {
    @JsonProperty("model_part_name")
    val modelPartName: String? = null

    @JsonProperty("keyframes")
    val keyframes: Map<String, TimelineKeyframe>? = null

    @JsonProperty("parent")
    val parent: String? = null

    @JsonProperty("rot_point")
    val rotPoint: List<Int>? = null

    @JsonProperty("backfaces")
    val isBackfaces = false

    @JsonProperty("glow_texture")
    val isGlowTexture = false

    @JsonProperty("blend_mode")
    val blendMode: String? = null

    @JsonProperty("color")
    val color: String? = null

    @JsonProperty("lock_bend")
    val isLockBend = false

    @JsonProperty("rot_point_custom")
    val isRotPointCustom = false

    @JsonProperty("texture_filtering")
    val isTextureFiltering = false

    @JsonProperty("type")
    val type: String? = null

    @JsonProperty("scale_resize")
    val isScaleResize = false

    @JsonProperty("texture_blur")
    val isTextureBlur = false

    @JsonProperty("lock")
    val isLock = false

    @JsonProperty("id")
    val id: String? = null

    @JsonProperty("lq_hiding")
    val isLqHiding = false

    @JsonProperty("parent_tree_index")
    val parentTreeIndex = 0

    @JsonProperty("bleed_light")
    val isBleedLight = false

    @JsonProperty("tree_extend")
    val isTreeExtend = false

    @JsonProperty("part_of")
    val partOf: String? = null

    @JsonProperty("temp")
    val temp: String? = null

    @JsonProperty("hq_hiding")
    val isHqHiding = false

    @JsonProperty("only_render_glow")
    val isOnlyRenderGlow = false

    @JsonProperty("default_values")
    val defaultValues: Map<String, Any>? = null

    @JsonProperty("hide")
    val isHide = false

    @JsonProperty("depth")
    val depth = 0

    @JsonProperty("inherit")
    val inherit: TimelineInherit? = null

    @JsonProperty("name")
    val name: String? = null

    @JsonProperty("ssao")
    val isSsao = false

    @JsonProperty("shadows")
    val isShadows = false

    @JsonProperty("foliage_tint")
    val isFoliageTint = false

    @JsonProperty("glow")
    val isGlow = false

    @JsonProperty("fog")
    val isFog = false

    @JsonProperty("parts")
    val parts: List<String>? = null
}