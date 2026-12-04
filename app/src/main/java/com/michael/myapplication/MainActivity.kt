package com.michael.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {

    private val contact = Contact(
        name = "John",
        surname = "Grey",
        familyName = "Vladimirovich",
        imageRes = null,
        isFavorite = true,
        phone = "89998887766",
        address = "ul.Big Boulevard, d.36, kv.89",
        email = "BigGrey@mail.ru"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ContactColumn(contact)
        }
    }

    @Composable
    @Preview(name = "portrait", showSystemUi = true)
    private fun preveiw() {
        ContactColumn(contact)
    }

    @Composable
    private fun makeImage(id: Int?, name: String, familyName: String) {

        if (id != null) {
            Image(
                modifier = Modifier.size(100.dp, 100.dp),
                alignment = Alignment.Center,
                painter = painterResource(id),
                contentDescription = null,
            )
        } else {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.circle),
                    alignment = Alignment.Center,
                    contentDescription = null,
                )
                Text(
                    text = "${name.firstOrNull()}${familyName.firstOrNull()}"
                )
            }
        }

    }

    @Composable
    fun ContactColumn(contact: Contact) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .weight(0.25F),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                makeImage(contact.imageRes, contact.name, contact.familyName)
                Text(
                    text = "${contact.name} ${contact.surname.orEmpty()}",
                    fontSize = 20.sp,
                    lineHeight = 21.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                )
                Row {
                    Text(
                        text = contact.familyName,
                        fontSize = 20.sp,
                        lineHeight = 21.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                    )
                    if (contact.isFavorite) {
                        Image(
                            painter = painterResource(id = android.R.drawable.star_big_on),
                            alignment = Alignment.Center,
                            contentDescription = null,
                        )
                    }
                }

            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .weight(0.75F)
                    .background(Color.White),
            ) {

                InfoRow(getString(R.string.phone), contact.phone)
                Spacer(Modifier.height(15.dp))
                InfoRow(getString(R.string.address), contact.address)
                Spacer(Modifier.height(15.dp))
                if (contact.email != null) {
                    InfoRow(getString(R.string.email), contact.email)
                }

            }
        }

    }


    @Composable
    private fun InfoRow(label: String, value: String) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically,

        ) {
            Text(
                text = label,
                modifier = Modifier.width(72.dp)
                    .weight(1f),
                fontSize = 12.sp,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.End,

            )
            Text(
                text = value,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp),
                fontSize = 12.sp,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Start,
            )
        }
    }

}