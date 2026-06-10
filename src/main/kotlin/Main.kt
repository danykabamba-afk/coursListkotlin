package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //list simple
val list = listOf("dany ", "alin ", "samy" , "chansy", "lamama", "dav", "mira", 8, 9, 10)
    println(list)
    //List modifiable
    val nom=mutableListOf("chansy","dany","lg")
    println(nom)
    // ajout
    nom.add("samy")
    println("apres ajout de samy ")
    println(nom)
    //supprimer
    nom.remove("lg")
    println("apres supp de lg ")
    //map cles + valeur

    val map=mapOf("nom" to "chansy",
        "ville" to "kinshasa",
        "numero " to "243829453237")
    println(map)
    println(map["numero"])
    //listcard
    val listsansdoublons =setOf("1","3","3","4","3","6","3","3","3")
    println(listsansdoublons)
    val patien =mapOf("nom" to "chansy","ville" to "kinshasa","numero" to "243829453237")
    val patien2= mapOf("nom" to "dany","ville" to "kinshasa","numero" to "243829453265")
    val patien3= mapOf("nom" to "samy","ville" to "kinshasa","numero" to "243829454565")
    val listrpatien=mutableListOf(patien)
    listrpatien.add(patien2)
    listrpatien.add(patien3)
    println(listrpatien)
    println("affichage by foreach")
    // forceach utilisation it represente l objet qui apple la fonction
    listrpatien.forEach { println(it) }
    //affichage numero
    listrpatien.forEach { println(it["numero"]) }
    //null et elvis operateur
    var email: String? = null
    val taille=email?:println("ce texte est vide ")
    //list avec data class
    var produits:Produits= Produits(1,"mayo",50000.0)
    val lisProduit=mutableListOf<Produits>()
    lisProduit.add(produits)
    produits= Produits(2,"soya",20000.0)
    lisProduit.add(produits)
    lisProduit.forEach{println(it)}


}