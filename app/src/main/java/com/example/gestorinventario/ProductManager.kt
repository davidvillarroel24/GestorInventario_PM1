package com.example.gestorinventario

import android.content.Context
import androidx.compose.foundation.interaction.HoverInteraction
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter


class ProductManager(private val context: Context) {
    private val archivoCSV = "inventario.csv"
    var productos = mutableListOf<Product>()

    init{
        cargarProduct()
    }

    fun agregarProducto(product:Product){
        productos.add(product)
        guardarProducto()
    }

    fun borrarProducto(name:String): Boolean{
        val eliminado=productos.removeIf { it.name.equals(name,true) }
        if(eliminado) guardarProducto()
        return eliminado
    }

    fun editarProducto(nameAntiguo: String,newProduct:Product): Boolean{
        val index=productos.indexOfFirst { it.name.equals(nameAntiguo,true)}
        if (index>=0){
            productos[index]=newProduct
            guardarProducto()
            return true
            }
        return false
    }

    private fun guardarProducto(){
        try{
            val output= OutputStreamWriter(context.openFileOutput(archivoCSV, Context.MODE_PRIVATE))
            for (product in productos){
                output.write("${product.name},${product.brand},${product.price},${product.stock}\n")
            }
            output.close()
        } catch (e: Exception){
            e.printStackTrace()
        }
    }

    private fun cargarProduct(){
        productos.clear()
        try{
            val input = BufferedReader(InputStreamReader(context.openFileInput(archivoCSV)))
            var line:String?
            while (input.readLine().also{line=it} != null){
                val parts=line!!.split(",")
                if (parts.size==4){
                    val name=parts[0]
                    val brand=parts[1]
                    val price=parts[2].toDoubleOrNull()
                    val stock=parts[3].toIntOrNull()
                    if (price !=null){
                        if (stock != null){
                            productos.add(Product(name,brand,price,stock))
                        }
                    }
                }
            }
            input.close()
        } catch(e: Exception){
            e.printStackTrace()
        }
    }
}