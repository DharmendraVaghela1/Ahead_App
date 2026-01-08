package com.example.ahead.model

data class NavigationResponse(
    val result: NavigationResult,
    val session_id: String
)

data class NavigationResult(
    val title: String,
    val user_photo: String,
    val cover_photo: String,
    val wallet_amount: String,
    val wallet_url: String,
    val menus: List<MenuItem>,
    val notification_count: Int,
    val friend_req_count: Int,
    val message_count: Int,
    val loggedin_user_id: Int
)

data class MenuItem(
    val type: Int,
    val module: String? = null,
    val label: String,
    val icon: String,
    val url: String,
    val `class`: String
)

sealed class DrawerItem {
    data class Header(val title: String) : DrawerItem()
    data class Menu(val item: MenuItem) : DrawerItem()
    data class SeeMore(val isExpanded: Boolean) : DrawerItem()
}