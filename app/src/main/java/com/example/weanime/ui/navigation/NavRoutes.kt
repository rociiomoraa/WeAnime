package com.example.weanime.ui.navigation

object NavRoutes {

    const val ELEM_LIST = "elem_list"

    const val DETAIL_ITEM = "detail_item/{id}"
    const val DETAIL_FAV = "detail_fav/{id}"

    const val FAVORITES = "favorites"
    const val PROFILE = "profile"
    const val ABOUT = "about"

    fun detailItem(id: Int) = "detail_item/$id"
    fun detailFav(id: Int) = "detail_fav/$id"
}



