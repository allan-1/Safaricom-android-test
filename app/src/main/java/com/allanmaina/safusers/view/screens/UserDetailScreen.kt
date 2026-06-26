package com.allanmaina.safusers.view.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.allanmaina.safusers.domain.model.User
import com.allanmaina.safusers.viewmodel.UserDetailViewModel
import com.allanmaina.safusers.ui.theme.PremiumGold
import com.allanmaina.safusers.ui.theme.VerifiedGreen
import com.allanmaina.safusers.viewmodel.UserDetailUiState
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailScreen(
    userId: String,
    onBack: () -> Unit,
    viewModel: UserDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                ),
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)) {
            when (val state = uiState) {
                is UserDetailUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is UserDetailUiState.NotFound -> {
                    Text(
                        "User not found.",
                        modifier = Modifier.align(Alignment.Center),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
                is UserDetailUiState.Error -> {
                    Text(
                        state.message,
                        modifier = Modifier.align(Alignment.Center).padding(24.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                    )
                }
                is UserDetailUiState.Success -> {
                    UserDetailContent(user = state.user)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun UserDetailContent(user: User) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        // ── Header ───────────────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AsyncImage(
                model = user.avatarUrl,
                contentDescription = "Avatar of ${user.fullName}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(96.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )
            Spacer(Modifier.height(12.dp))
            Text(user.fullName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("@${user.username}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (user.verified) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Default.Verified, contentDescription = null, tint = VerifiedGreen, modifier = Modifier.size(16.dp))
                        Text("Verified", style = MaterialTheme.typography.labelSmall, color = VerifiedGreen)
                    }
                }
                if (user.premium) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = PremiumGold, modifier = Modifier.size(16.dp))
                        Text("Premium", style = MaterialTheme.typography.labelSmall, color = PremiumGold)
                    }
                }
            }
        }

        HorizontalDivider()

        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // ── Biography ────────────────────────────────────────────────────
            user.bio?.let {
                DetailSection(title = "Biography") {
                    Text(it, style = MaterialTheme.typography.bodyMedium, lineHeight = MaterialTheme.typography.bodyMedium.lineHeight)
                }
            }

            // ── Contact ──────────────────────────────────────────────────────
            DetailSection(title = "Contact") {
                DetailRow("Email", user.email)
                DetailRow("Phone", user.phone)
            }

            // ── Personal ─────────────────────────────────────────────────────
            DetailSection(title = "Personal") {
                DetailRow("Gender", user.gender.replaceFirstChar { it.uppercase() })
                DetailRow("Age", "${user.age}")
                DetailRow("Birth Date", user.birthDate)
            }

            // ── Address ──────────────────────────────────────────────────────
            DetailSection(title = "Address") {
                DetailRow("Street", user.street)
                DetailRow("City", user.city)
                DetailRow("State", user.state)
                DetailRow("Postal Code", user.postalCode)
                DetailRow("Country", user.country)
            }

            // ── Account ──────────────────────────────────────────────────────
            DetailSection(title = "Account") {
                DetailRow("Balance", formatCurrency(user.balance, user.currency))
                DetailRow("Currency", user.currency)
                DetailRow("Subscription", user.subscriptionTier.replaceFirstChar { it.uppercase() })
                DetailRow("Login Count", "${user.loginCount}")
                DetailRow("Failed Logins", "${user.failedAttempts}")
                DetailRow("Referral Code", user.referralCode)
                user.referredBy?.let { DetailRow("Referred By", it) }
                DetailRow("Member Since", user.createdAt.take(10))
                user.updatedAt?.let { DetailRow("Last Updated", it.take(10)) }
            }

            // ── Scores ───────────────────────────────────────────────────────
            DetailSection(title = "Scores") {
                ScoreBar("Activity", user.scoreActivity)
                ScoreBar("Engagement", user.scoreEngagement)
                ScoreBar("Reliability", user.scoreReliability)
                ScoreBar("Trust", user.scoreTrust)
            }

            // ── Preferences ──────────────────────────────────────────────────
            DetailSection(title = "Preferences") {
                DetailRow("Language", user.language.uppercase())
                DetailRow("Theme", user.theme.replaceFirstChar { it.uppercase() })
                DetailRow("Timezone", user.timezone)
                Spacer(Modifier.height(4.dp))
                Text("Notifications", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                BooleanRow("Email", user.notifyEmail)
                BooleanRow("Push", user.notifyPush)
                BooleanRow("SMS", user.notifySms)
                BooleanRow("In-App", user.notifyInApp)
                Spacer(Modifier.height(4.dp))
                Text("Privacy", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                BooleanRow("Profile Visible", user.profileVisible)
                BooleanRow("Show Email", user.showEmail)
                BooleanRow("Show Phone", user.showPhone)
                BooleanRow("Allow Indexing", user.allowIndexing)
            }

            // ── Tags ─────────────────────────────────────────────────────────
            if (user.tags.isNotEmpty()) {
                DetailSection(title = "Tags") {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        user.tags.forEach { tag ->
                            SuggestionChip(
                                onClick = {},
                                label = { Text(tag, style = MaterialTheme.typography.labelSmall) },
                                colors = SuggestionChipDefaults.suggestionChipColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                ),
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun DetailSection(
    title: String,
    content: @Composable () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(12.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            content()
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String?) {
    if (value.isNullOrBlank()) return
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            modifier = Modifier.weight(0.4f),
        )
        Text(
            value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(0.6f),
            textAlign = TextAlign.End,
        )
    }
}

@Composable
private fun BooleanRow(label: String, value: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        Icon(
            if (value) Icons.Default.CheckCircle else Icons.Default.AccountCircle,
            contentDescription = if (value) "Enabled" else "Disabled",
            tint = if (value) VerifiedGreen else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
private fun ScoreBar(label: String, value: Double) {
    val progress = (value / 100.0).toFloat().coerceIn(0f, 1f)
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Text(String.format("%.1f", value), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
        }
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(50)),
            color = when {
                progress > 0.7f -> VerifiedGreen
                progress > 0.4f -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.error
            },
        )
    }
}

private fun formatCurrency(amount: Double, currencyCode: String): String {
    return try {
        val currency = Currency.getInstance(currencyCode)
        val fmt = NumberFormat.getCurrencyInstance(Locale.getDefault())
        fmt.currency = currency
        fmt.format(amount)
    } catch (e: Exception) {
        "$currencyCode ${String.format("%.2f", amount)}"
    }
}
