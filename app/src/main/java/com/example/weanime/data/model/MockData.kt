package com.example.weanime.data.model

import com.example.weanime.R

object MockData {

    val elemList = listOf(
        Elem(
            id = 1,
            titleRes = R.string.naruto_title,
            descriptionRes = R.string.naruto_desc,
            imageRes = R.drawable.naruto
        ),
        Elem(
            id = 2,
            titleRes = R.string.one_piece_title,
            descriptionRes = R.string.one_piece_desc,
            imageRes = R.drawable.onepiece
        ),
        Elem(
            id = 3,
            titleRes = R.string.aot_title,
            descriptionRes = R.string.aot_desc,
            imageRes = R.drawable.attackontitan
        ),
        Elem(
            id = 4,
            titleRes = R.string.demon_slayer_title,
            descriptionRes = R.string.demon_slayer_desc,
            imageRes = R.drawable.kimetsu
        ),
        Elem(
            id = 5,
            titleRes = R.string.my_hero_title,
            descriptionRes = R.string.my_hero_desc,
            imageRes = R.drawable.myheroacademia
        ),
        Elem(
            id = 6,
            titleRes = R.string.jujutsu_title,
            descriptionRes = R.string.jujutsu_desc,
            imageRes = R.drawable.jujutsukaisen
        ),
        Elem(
            id = 7,
            titleRes = R.string.death_note_title,
            descriptionRes = R.string.death_note_desc,
            imageRes = R.drawable.deathnote
        ),
        Elem(
            id = 8,
            titleRes = R.string.fullmetal_title,
            descriptionRes = R.string.fullmetal_desc,
            imageRes = R.drawable.fullmetal
        ),
        Elem(
            id = 9,
            titleRes = R.string.tokyo_ghoul_title,
            descriptionRes = R.string.tokyo_ghoul_desc,
            imageRes = R.drawable.tokyioghuol
        ),
        Elem(
            id = 10,
            titleRes = R.string.chainsaw_title,
            descriptionRes = R.string.chainsaw_desc,
            imageRes = R.drawable.chainsaw
        )
    )

    val commentsByElem = mapOf(
        1 to listOf(
            Comment(1, "HinataFan", "Naruto tiene una evolución brutal."),
            Comment(2, "Konoha99", "El arco de Pain es increíble."),
            Comment(3, "OtakuPro", "Muy inspirador.")
        ),
        2 to listOf(
            Comment(4, "PirataX", "One Piece es eterno."),
            Comment(5, "ZoroFan", "La tripulación es lo mejor."),
            Comment(6, "SunnyGo", "Cada arco mejora al anterior.")
        ),
        3 to listOf(
            Comment(7, "WallMaria", "Oscura y muy intensa."),
            Comment(8, "TitanSlayer", "Historia muy bien construida.")
        ),
        4 to listOf(
            Comment(9, "NezukoCute", "La animación es preciosa."),
            Comment(10, "Hashira", "Los combates son espectaculares.")
        )
    )
}
