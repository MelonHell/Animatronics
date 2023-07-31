package ru.melonhell.animatronics.core.config.data.main.skinUploader

import ru.melonhell.skinlib.skinUploader.impl.MineskinUploader.MineskinAccount

data class SkinUploaderSectionMineskin(
    var accounts: List<MineskinAccount> = listOf(MineskinAccount())
) : SkinUploaderSection()