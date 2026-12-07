package com.example.flagers.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flagers.utils.isNetworkAvailable

@Composable
fun HomeScreen(
    onClassicClick: () -> Unit,
    onRushClick: () -> Unit,
    onDailyClick: () -> Unit,
    onLeaderboardClick: () -> Unit
) {
    val context = LocalContext.current
    var showNoInternetDialog by remember { mutableStateOf(false) }

    if (showNoInternetDialog) {
        AlertDialog(
            onDismissRequest = { showNoInternetDialog = false },
            title = {
                Text(
                    text = "No internet connection",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text("Daily mode and Leaderboards require an active internet connection. Please connect to the network and try again.")
            },
            confirmButton = {
                Button(
                    onClick = { showNoInternetDialog = false },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("OK")
                }
            },
            shape = RoundedCornerShape(20.dp)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "FLAGERS",
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 2.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(48.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MenuButton(
                text = "Classic Mode",
                subtext = "5 Tries with progressive hints",
                icon = Icons.Default.PlayArrow,
                onClick = onClassicClick
            )

            MenuButton(
                text = "Rush Mode",
                subtext = "60s speed run & time bonuses",
                icon = Icons.Default.Bolt,
                onClick = onRushClick
            )

            MenuButton(
                text = "Daily Challenge",
                subtext = "One unique flag every day",
                icon = Icons.Default.DateRange,
                onClick = {
                    if (isNetworkAvailable(context)) {
                        onDailyClick()
                    } else {
                        showNoInternetDialog = true
                    }
                }
            )

            MenuButton(
                text = "Leaderboard",
                subtext = "Check top global players",
                icon = Icons.AutoMirrored.Filled.List,
                isOutlined = true,
                onClick = {
                    if (isNetworkAvailable(context)) {
                        onLeaderboardClick()
                    } else {
                        showNoInternetDialog = true
                    }
                }
            )
        }
    }
}

@Composable
private fun MenuButton(
    text: String,
    subtext: String,
    icon: ImageVector,
    isOutlined: Boolean = false,
    onClick: () -> Unit
) {
    if (isOutlined) {
        OutlinedButton(
            onClick = onClick,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = subtext,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    } else {
        Button(
            onClick = onClick,
            shape = RoundedCornerShape(20.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = subtext,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}
