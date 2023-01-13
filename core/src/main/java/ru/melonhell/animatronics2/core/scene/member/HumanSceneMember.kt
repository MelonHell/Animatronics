package ru.melonhell.animatronics2.core.scene.member

import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin

interface HumanSceneMember : SceneMember {
    val skin: Skin?
}