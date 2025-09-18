package com.example.agenda_contactos

class cls_Agenda {
    private val contactos=mutableListOf<Contacto>()

    fun aggContactos(nombre:String, telefono: String){
        val nuevocontactos=Contacto(nombre, telefono)
        contactos.add(nuevocontactos)
    }
    fun mostrarcontactos(){
        if(contactos.isEmpty()){
            println("No hay ningun contacto")
        }
        else{
            println("Contactos :")
            for(i in 1..contactos.size){

                val contacto=contactos[i]
                println("${i+1}. Nombre: ${contacto.nombre}")
                println("${i+1}. Telefono: ${contacto.telefono}")
            }
        }
    }
    fun buscarcontacto(nombre:String): Contacto?{
        return contactos.find { it.nombre.equals(nombre, ignoreCase = true) }
    }

}