package ru.melonhell.animatronics2.core.config.data.main.skinUploader

import ru.melonhell.animatronics2.core.config.data.other.ProxyConf

data class SkinUploaderSectionMineskin(
    var accounts: List<MineskinAccount> = listOf(MineskinAccount())
) : SkinUploaderSection() {
    data class MineskinAccount(
        var apiKey: String? = null,
        var proxy: ProxyConf? = null
    )
}