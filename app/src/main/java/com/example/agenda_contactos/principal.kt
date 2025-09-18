package com.example.agenda_contactos

fun main(){
    val agenda=cls_Agenda()
    var opcion:String?

    do {
        println("Elige una opcion:")
        println("1.-Añadir contacto")
        println("2.- Mostrar todos los contactos")
        println("3.- Buscar contactos")
        println("".trimMargin())

        opcion = readLine()
        when (opcion) {
            "1" -> {
                println("Ingrese el nombre del contacto: ")
                val nombre = readLine()?.trim() ?: ""
                println("Ingrese el numero del contacto: ")
                val telefono = readLine()?.trim() ?: ""
                if (nombre.isNotEmpty() && telefono.isNotEmpty()) {
                    agenda.aggContactos(nombre, telefono)
                }
            }

            "2" -> {
                agenda.mostrarcontactos()
            }

            "3" -> {
                println("Ingresa el nombre deseado a buscar:")
                val nombrebuscado = readLine()?.trim() ?:""
                val contacto = agenda.buscarcontacto(nombrebuscado)
            }

            "4" -> {
                println("Saliendo... ")

            }
        }
    }while (opcion != "4")
}