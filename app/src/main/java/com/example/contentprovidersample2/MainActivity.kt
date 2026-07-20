package com.example.contentprovidersample2

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import com.example.contentprovidersample2.ui.theme.ContentProviderSample2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContentProviderSample2Theme {
                UserProviderTestScreen(
                    onReadUsersClick = {
                        readusersFromContentProviderSample1()
                    },
                )
            }
        }
    }

    private fun readusersFromContentProviderSample1() {
        val usersUri = Uri.parse(
            "content://com.example.contentprovicersample1.provider/users/1"
        )

        val cursor = contentResolver.query(
            usersUri,
            null,
            null,
            null,
            null,
        )

        if (cursor == null) {
            Log.d(TAG, "Cursorがnullでした")
        }

        cursor.use {
            if (it == null) return
            val idColumnIndex =
                it.getColumnIndexOrThrow("id")
            val nameColumnIndex =
                it.getColumnIndexOrThrow("name")
            val emailColumnIndex =
                it.getColumnIndexOrThrow("email")

            while (it.moveToNext()) {
                val id = it.getLong(idColumnIndex)
                val name = it.getString(nameColumnIndex)
                val email = it.getString(emailColumnIndex)
                Log.d(TAG, "id=$id, name=$name, email=$email")
            }
        }
    }

    companion object {
        private const val TAG = "APPBUserProvider"
    }
}

@Composable
private fun UserProviderTestScreen(
    onReadUsersClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "App Aのユーザーを取得します",
        )

        Button(
            modifier = Modifier.padding(top = 16.dp),
            onClick = onReadUsersClick,
        ) {
            Text(text = "ユーザーを取得")
        }
    }
}