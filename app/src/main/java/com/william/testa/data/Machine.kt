package com.william.testa.data

import com.william.testa.R

data class Machine(
    val name: String,
    val imageUrl: Int ,
   // val hourlyRate: Double,
    val available: String,
    val description: String
)
fun getMachines(): List<Machine> {
    return listOf<Machine>(
        Machine("Tracker", R.drawable.pic1, "true", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic2, "true", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic5, "true", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic3, "false", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic6, "false", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic7, "true", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic8, "true", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic4, "true", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic9, "false", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic10, "false", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic11, "false", "It is used for clearing the land"),
        Machine("Tracker", R.drawable.pic, "false", "It is used for clearing the land")

    )
}