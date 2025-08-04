package com.example.gestorinventario

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.materialIcon
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.toString

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InventarioVista()
        }
    }
}


@Preview(showBackground = true)
@Composable
fun InventarioVista(){
    val context = LocalContext.current
    val inventario=remember { ProductManager(context) }

    var name by remember {mutableStateOf("")}
    var brand by remember {mutableStateOf("")}
    var price by remember {mutableStateOf("")}
    var stock by remember {mutableStateOf("")}

    var productos by remember {mutableStateOf(inventario.productos.toList())}

    fun actualizarLista(){
        productos=inventario.productos.toList()
    }

    Column(
        modifier=Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement= Arrangement.spacedBy(16.dp),
        horizontalAlignment= Alignment.CenterHorizontally
    ){
        TextField(
            value=name,
            onValueChange = {name=it},
            label={Text("Nombre")},
            placeholder={Text("Nombre del producto:")},
            //keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier=Modifier.fillMaxWidth()
        )

        TextField(
            value=brand,
            onValueChange = {brand=it},
            label={Text("Marca")},
            placeholder = {Text("Marca del producto")},
            //keyboardOptions = KeyboardOptions(keyboardType =  KeyboardType.Number),
            modifier=Modifier.fillMaxWidth()
        )

        TextField(
            value=price,
            onValueChange = {price = it},
            label={Text("Precio")},
            placeholder={Text("Precio del producto")},
            keyboardOptions= KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier=Modifier.fillMaxWidth()
        )

        TextField(
            value=stock,
            onValueChange={stock=it},
            label={Text("Stock")},
            placeholder={Text("Stock del producto")},
            keyboardOptions= KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier=Modifier.fillMaxWidth()
        )

        Button(onClick = {
            if (name.isNotBlank() && brand.isNotBlank() && price.isNotBlank() && stock.isNotBlank()){
                inventario.agregarProducto(Product(name,brand,price.toDouble(),stock.toInt()))
                name=""
                brand=""
                price=""
                stock=""
                actualizarLista()
            }
        }){
            Text("Guardar")
        }

        HorizontalDivider(thickness = 2.dp,color=Color.Black)

        Text("Inventario")

        LazyColumn (modifier=Modifier.fillMaxSize()){
            items(productos){producto ->
                Column(
                    modifier=Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray)
                        .padding(8.dp)
                ){
                    Text(text=producto.name,style= MaterialTheme.typography.titleMedium)
                    Text(text="Marca:${producto.brand} - Precio(Bs):${producto.price} - Stock:${producto.stock}")
                    //Text(text="${producto.price}")
                    //Text(text="${producto.stock}")

                    Row{
                        IconButton(onClick = {
                            name=producto.name
                            brand=producto.brand
                            price=producto.price.toString()
                            stock=producto.stock.toString()
                            inventario.borrarProducto(producto.name)
                            actualizarLista()
                        }) {
                            Icon(
                                painter=painterResource(id=R.drawable.baseline_mode_edit_24),
                                contentDescription = "Editar"
                            )
                        }

                        IconButton(onClick = {
                            inventario.borrarProducto(producto.name)
                            actualizarLista()
                        }) {
                            Icon(
                                painter=painterResource(id=R.drawable.baseline_delete_24),
                                contentDescription = "Eliminar"
                            )
                        }

                    }
                    HorizontalDivider(modifier= Modifier.padding(vertical = 4.dp),thickness=2.dp,color=Color.Black)
                }
            }
        }
    }
}