package com.example.a30dasdeconceptosdepython

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a30dasdeconceptosdepython.data.Concepto
import com.example.a30dasdeconceptosdepython.data.DatosConceptos
import com.example.a30dasdeconceptosdepython.ui.theme.TreintaDiasDeConceptosDePythonTheme
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Alignment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.clickable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.height
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.Dp
import com.example.a30dasdeconceptosdepython.ui.theme.CustomBlue


// Aquí definimos la clase principal de nuestra app
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TreintaDiasDeConceptosDePythonTheme {
                // Aquí llamamos a la pantalla principal de nuestra app
                ListaConceptosApp(conceptos = DatosConceptos.conceptos)
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TreintaDiasDeConceptosDePythonTheme {
        Greeting("Android")
    }
}

// Aquí definimos la función de la pantalla principal
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaConceptosApp(conceptos: List<Concepto>) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "30 Conceptos de Python") },
                // Configura los colores de la barra superior
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = CustomBlue
                )
            )
        }
    ) { innerPadding ->
        // Aquí usamos un LazyColumn para mostrar la lista de conceptos
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Aquí usamos itemsIndexed para obtener tanto el índice como el concepto
            itemsIndexed(conceptos) { index, concepto ->
                val cardElevation = if (index == 0) {
                    8.dp
                } else {
                    2.dp
                }

                // Aquí llamamos a la función para cada concepto
                ConceptoItem(
                    concepto = concepto,
                    numeroDia = index + 1,
                    cardElevation = cardElevation
                )
            }
        }
    }
}

// Aquí definimos el componente para cada concepto
@Composable
fun ConceptoItem(
    concepto: Concepto,
    numeroDia: Int,
    modifier: Modifier = Modifier,
    cardElevation: Dp
) {
    var expanded by remember { mutableStateOf(false) }

    // Determina el color del contenedor de la tarjeta
    val containerColor = if (numeroDia % 2 == 0) {
        MaterialTheme.colorScheme.surfaceVariant
    } else {
        MaterialTheme.colorScheme.surface
    }

    // Aquí usamos Card para crear la tarjeta
    Card(
        modifier = modifier.padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = cardElevation),
        colors = CardDefaults.cardColors(
            containerColor = containerColor
        )
    )
    {
        // Aquí usamos Column para organizar el contenido de la tarjeta
        Column(
            modifier = Modifier
                .padding(16.dp)
                .clickable { expanded = !expanded }
        ) {
            // Aquí usamos Text para mostrar el número del día
            Text(
                text = stringResource(id = R.string.dia_n, numeroDia),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.secondary
            )
            // Aquí usamos Text para mostrar el título del concepto
            Text(
                text = stringResource(id = concepto.titleRes),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 4.dp),
                color = MaterialTheme.colorScheme.onSurface
            )

            // Aquí usamos Image para mostrar la imagen del concepto
            Image(
                painter = painterResource(id = concepto.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .height(150.dp)
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally),
                contentScale = ContentScale.Fit
            )

            // Animacion de la descripcion del concepto
            AnimatedVisibility(
                visible = expanded,
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                // Aquí usamos Text para mostrar la descripción del concepto
                Text(
                    text = stringResource(id = concepto.descriptionRes),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // Indicador de "Toca para ver más..."
            AnimatedVisibility(
                visible = !expanded,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Text(
                    text = "Toca para ver más...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}