package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.timeline;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class Timeline {
    @SerializedName("model_part_name")
    private String modelPartName;
    @SerializedName("keyframes")
    private Map<String, TimelineKeyframe> keyframes;
    @SerializedName("parent")
    private String parent;
    @SerializedName("rot_point")
    private List<Integer> rotPoint;
    @SerializedName("backfaces")
    private boolean backfaces;
    @SerializedName("glow_texture")
    private boolean glowTexture;
    @SerializedName("blend_mode")
    private String blendMode;
    @SerializedName("color")
    private String color;
    @SerializedName("lock_bend")
    private boolean lockBend;
    @SerializedName("rot_point_custom")
    private boolean rotPointCustom;
    @SerializedName("texture_filtering")
    private boolean textureFiltering;
    @SerializedName("type")
    private String type;
    @SerializedName("scale_resize")
    private boolean scaleResize;
    @SerializedName("texture_blur")
    private boolean textureBlur;
    @SerializedName("lock")
    private boolean lock;
    @SerializedName("id")
    private String id;
    @SerializedName("lq_hiding")
    private boolean lqHiding;
    @SerializedName("parent_tree_index")
    private int parentTreeIndex;
    @SerializedName("bleed_light")
    private boolean bleedLight;
    @SerializedName("tree_extend")
    private boolean treeExtend;
    @SerializedName("part_of")
    private String partOf;
    @SerializedName("temp")
    private String temp;
    @SerializedName("hq_hiding")
    private boolean hqHiding;
    @SerializedName("only_render_glow")
    private boolean onlyRenderGlow;
    @SerializedName("default_values")
    private Map<String, Object> defaultValues;
    @SerializedName("hide")
    private boolean hide;
    @SerializedName("depth")
    private int depth;
    @SerializedName("inherit")
    private TimelineInherit inherit;
    @SerializedName("name")
    private String name;
    @SerializedName("ssao")
    private boolean ssao;
    @SerializedName("shadows")
    private boolean shadows;
    @SerializedName("foliage_tint")
    private boolean foliageTint;
    @SerializedName("glow")
    private boolean glow;
    @SerializedName("fog")
    private boolean fog;
    @SerializedName("parts")
    private List<String> parts;
}