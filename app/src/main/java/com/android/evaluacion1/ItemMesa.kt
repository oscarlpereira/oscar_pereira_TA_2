package com.android.evaluacion1

class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) {
    fun calcularSubtotal(): Int = itemMenu.precio * cantidad
}
