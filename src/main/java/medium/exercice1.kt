package medium

/**
 * Crie um sistema para gerenciar o inventário de um jogador.
 * O inventário deve armazenar itens, e o sistema deve ser capaz de filtrar itens por tipo (ex: poções, armas)
 * e calcular o valor total dos bens.
 */

fun main() {


}

data class Item(
    val nome: String,
    val tipo: String,
    val valor: Double
)

class Invetory(private val listItens: MutableList<Item> = mutableListOf<Item>()){

    fun addItem(item: Item){

    }

    fun listItens(tipo: String){

    }

    fun calculateTotalValue(){

    }
}