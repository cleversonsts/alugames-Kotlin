package org.example

class Jogo {
    var titulo = ""
    var capa = ""
    val descricao = ""

    // metodo ToString para conversão de texto
    override fun toString(): String {
        return "Meu Jogo:\n" +
                "Titulo: $titulo \n" +
                "Capa: $capa \n" +
                "Descrição: $descricao \n"
    }


}