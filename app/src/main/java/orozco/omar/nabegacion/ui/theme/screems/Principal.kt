package orozco.omar.nabegacion.ui.theme.screems

import ads_mobile_sdk.h4
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController


@Composable
fun PantallaPrincipal(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button({
            navController.navigate("detail")
        }) {
            Text(
            text = "ir a detalle",
            //style = MaterialTheme.typography.headlineLarge
        )}

    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPrincipalPreviw(/*navController: NavController*/) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button({
           // navController.navigate("detail")
        }) {
            Text(
                text = "ir a detalle",
                //style = MaterialTheme.typography.headlineLarge
            )}

    }
}
