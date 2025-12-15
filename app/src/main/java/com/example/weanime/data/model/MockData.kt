package com.example.weanime.data.model

import com.example.weanime.R

object MockData {

    val elemList = listOf(
        Elem(
            id = 1,
            title = "Naruto",
            description = "Un joven ninja marginado que sueña con convertirse en Hokage.",
            imageRes = R.drawable.naruto
        ),
        Elem(
            id = 2,
            title = "One Piece",
            description = "La aventura de Luffy y su tripulación en busca del One Piece.",
            imageRes = R.drawable.onepiece
        ),
        Elem(
            id = 3,
            title = "Attack on Titan",
            description = "La humanidad lucha por sobrevivir tras enormes muros.",
            imageRes = R.drawable.attackontitan
        ),
        Elem(
            id = 4,
            title = "Demon Slayer",
            description = "Tanjiro combate demonios para salvar a su hermana Nezuko.",
            imageRes = R.drawable.kimetsu
        ),
        Elem(
            id = 5,
            title = "My Hero Academia",
            description = "En un mundo con superpoderes, Izuku sueña con ser héroe.",
            imageRes = R.drawable.myheroacademia
        ),
        Elem(
            id = 6,
            title = "Jujutsu Kaisen",
            description = "Hechiceros luchan contra maldiciones nacidas del odio humano.",
            imageRes = R.drawable.jujutsukaisen
        ),
        Elem(
            id = 7,
            title = "Death Note",
            description = "Un cuaderno mortal capaz de matar a cualquiera cuyo nombre se escriba en él.",
            imageRes = R.drawable.deathnote
        ),
        Elem(
            id = 8,
            title = "Fullmetal Alchemist",
            description = "Dos hermanos alquimistas buscan la Piedra Filosofal.",
            imageRes = R.drawable.fullmetal
        ),
        Elem(
            id = 9,
            title = "Tokyo Ghoul",
            description = "Un estudiante se ve atrapado entre humanos y ghouls.",
            imageRes = R.drawable.tokyioghuol
        ),
        Elem(
            id = 10,
            title = "Chainsaw Man",
            description = "Denji lucha contra demonios usando una motosierra.",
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
