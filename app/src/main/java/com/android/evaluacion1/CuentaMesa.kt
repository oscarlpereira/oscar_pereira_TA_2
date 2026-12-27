package com.android.evaluacion1

class CuentaMesa (val mesa: Int){
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    fun agregarItem (itemMenu: ItemMenu, cantidad: Int) {
        agregarItem(ItemMesa(itemMenu,cantidad))
    }
    fun agregarItem(itemMesa: ItemMesa){
        _items.add(itemMesa)
    }
    fun calcularTotalSinPropina() :Int =
        _items.sumOf { it.calcularSubtotal() }
    fun calcularPropina (): Int =
        if (aceptaPropina) calcularTotalSinPropina() * 10 / 100 else 0

    fun calcularTotalConPropina (): Int =
        calcularTotalSinPropina() + calcularPropina()
    }

