package com.kilauwash.membership.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kilauwash.membership.ui.components.AppTopBar
import com.kilauwash.membership.ui.theme.KilauBlue
import com.kilauwash.membership.ui.viewmodel.MembershipViewModel
import com.kilauwash.membership.util.rememberQrBitmap

@Composable
fun MemberCardScreen(viewModel: MembershipViewModel, onBack: () -> Unit) {
    val member by viewModel.member.collectAsState()

    Scaffold(topBar = { AppTopBar("My Membership Card", onBack = onBack) }) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = KilauBlue),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("KILAU WASH MEMBER", color = Color.White, fontWeight = FontWeight.Bold)

                    Text(
                        member?.name?.uppercase() ?: "-",
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    Text(
                        "ID : ${member?.memberNumber ?: "-"}",
                        color = Color.White.copy(alpha = 0.9f)
                    )
                    Text(
                        "Status : ${member?.status ?: "-"}",
                        color = Color.White.copy(alpha = 0.9f),
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    // QR Code dari nomor member
                    val qr = rememberQrBitmap(member?.memberNumber ?: "KILAUWASH")
                    Box(
                        modifier = Modifier
                            .padding(vertical = 20.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White)
                            .padding(12.dp)
                    ) {
                        if (qr != null) {
                            Image(
                                bitmap = qr,
                                contentDescription = "QR Member",
                                modifier = Modifier.size(180.dp)
                            )
                        }
                    }

                    Text("POINTS", color = Color.White.copy(alpha = 0.9f))
                    Text(
                        "${member?.totalPoints ?: 0}",
                        color = Color.White,
                        style = MaterialTheme.typography.headlineLarge
                    )
                }
            }
        }
    }
}
