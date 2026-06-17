package com.kilauwash.membership.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalCarWash
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kilauwash.membership.data.model.VehicleType
import com.kilauwash.membership.data.model.WashCatalog
import com.kilauwash.membership.data.model.WashType
import com.kilauwash.membership.ui.components.AppTopBar
import com.kilauwash.membership.ui.components.PrimaryButton
import com.kilauwash.membership.ui.theme.CardSoft
import com.kilauwash.membership.ui.theme.Gold
import com.kilauwash.membership.ui.theme.KilauBlue
import com.kilauwash.membership.ui.viewmodel.MembershipViewModel
import com.kilauwash.membership.util.toRupiah

@Composable
fun AddTransactionScreen(
    viewModel: MembershipViewModel,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var vehicle by remember { mutableStateOf(VehicleType.MOTOR) }
    var washType by remember { mutableStateOf(WashType.BASIC) }
    var showSuccess by remember { mutableStateOf(false) }
    var earnedPoints by remember { mutableStateOf(0) }

    val service = WashCatalog.resolve(vehicle, washType)

    Scaffold(topBar = { AppTopBar("Pilih Layanan", onBack = onBack) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
        ) {
            // 1. Pilih kendaraan
            Text("Jenis Kendaraan", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SelectableOption(
                    title = "Motor",
                    icon = Icons.Filled.TwoWheeler,
                    selected = vehicle == VehicleType.MOTOR,
                    modifier = Modifier.weight(1f)
                ) { vehicle = VehicleType.MOTOR }
                SelectableOption(
                    title = "Mobil",
                    icon = Icons.Filled.DirectionsCar,
                    selected = vehicle == VehicleType.MOBIL,
                    modifier = Modifier.weight(1f)
                ) { vehicle = VehicleType.MOBIL }
            }

            Spacer(Modifier.height(24.dp))

            Text("Jenis Layanan", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            SelectableRow(
                title = "Cuci Biasa",
                subtitle = "Cuci standar luar kendaraan",
                icon = Icons.Filled.LocalCarWash,
                selected = washType == WashType.BASIC
            ) { washType = WashType.BASIC }
            Spacer(Modifier.height(10.dp))
            SelectableRow(
                title = "Cuci + Detailing",
                subtitle = "Cuci lengkap plus detailing interior & eksterior",
                icon = Icons.Filled.AutoAwesome,
                selected = washType == WashType.DETAILING
            ) { washType = WashType.DETAILING }

            Spacer(Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CardSoft)
            ) {
                Column(Modifier.padding(20.dp)) {
                    SummaryRow("Layanan", service.name)
                    Spacer(Modifier.height(8.dp))
                    SummaryRow("Harga", service.price.toRupiah())
                    Spacer(Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Stars, contentDescription = null, tint = Gold)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Poin didapat: ${service.points}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = KilauBlue
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Info, contentDescription = null, tint = KilauBlue)
                Spacer(Modifier.width(6.dp))
                Text("Setiap Rp1.000 = 1 Poin", style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(Modifier.height(28.dp))
            PrimaryButton(text = "Simpan Transaksi") {
                viewModel.addTransaction(service.price, service.name) { points ->
                    earnedPoints = points
                    showSuccess = true
                }
            }
        }
    }

    if (showSuccess) {
        AlertDialog(
            onDismissRequest = { },
            icon = {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = KilauBlue)
            },
            title = { Text("Transaksi Berhasil!", fontWeight = FontWeight.Bold) },
            text = { Text("Anda mendapatkan +$earnedPoints poin. Poin telah tersimpan.") },
            confirmButton = {
                TextButton(onClick = {
                    showSuccess = false
                    onSaved()
                }) { Text("OK") }
            }
        )
    }
}

/** Kartu opsi vertikal (ikon di atas judul) untuk pilihan kendaraan. */
@Composable
private fun SelectableOption(
    title: String,
    icon: ImageVector,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) CardSoft else Color.White
        ),
        border = if (selected) BorderStroke(2.dp, KilauBlue) else null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = if (selected) KilauBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(36.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                title,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = if (selected) KilauBlue else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

/** Baris opsi horizontal (ikon, judul, subjudul) untuk jenis layanan. */
@Composable
private fun SelectableRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) CardSoft else Color.White
        ),
        border = if (selected) BorderStroke(2.dp, KilauBlue) else null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = if (selected) KilauBlue else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    title,
                    fontWeight = FontWeight.SemiBold,
                    color = if (selected) KilauBlue else MaterialTheme.colorScheme.onSurface
                )
                Text(subtitle, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text(value, fontWeight = FontWeight.SemiBold)
    }
}
