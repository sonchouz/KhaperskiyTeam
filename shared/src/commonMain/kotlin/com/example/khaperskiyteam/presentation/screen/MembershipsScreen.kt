package com.example.khaperskiyteam.presentation.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.khaperskiyteam.data.model.MembershipDto
import com.example.khaperskiyteam.data.repository.MembershipRepository
import com.example.khaperskiyteam.presentation.components.KTPrimaryButton
import com.example.khaperskiyteam.presentation.components.MembershipCard
import com.example.khaperskiyteam.presentation.theme.KTColors
import khaperskiyteam.shared.generated.resources.Res
import khaperskiyteam.shared.generated.resources.background
import khaperskiyteam.shared.generated.resources.logo

import org.jetbrains.compose.resources.painterResource

@Composable
fun MembershipsScreen(
    repository: MembershipRepository
) {
    var memberships by remember {
        mutableStateOf<List<MembershipDto>>(emptyList())
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var error by remember {
        mutableStateOf<String?>(null)
    }

    var selectedMembership by remember {
        mutableStateOf<MembershipDto?>(null)
    }

    var reload by remember {
        mutableStateOf(0)
    }

    LaunchedEffect(reload) {
        isLoading = true
        error = null

        repository.getMemberships()
            .onSuccess {
                memberships = it
            }
            .onFailure {
                error = it.message
                    ?: "Ошибка загрузки абонементов"
            }

        isLoading = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "АБОНЕМЕНТЫ",
            color = KTColors.White,
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = KTColors.Primary
                    )
                }
            }

            error != null -> {
                Text(
                    text = error.orEmpty(),
                    color = KTColors.Error
                )

                KTPrimaryButton(
                    text = "Повторить",
                    onClick = { reload++ }
                )
            }

            memberships.isEmpty() -> {
                Text(
                    text = "Абонементы отсутствуют",
                    color = KTColors.Muted
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {
                    items(
                        items = memberships,
                        key = { it.id }
                    ) { membership ->

                        MembershipCard(
                            name = membership.name,
                            price = formatMembershipPrice(
                                membership.price
                            ),
                            background = painterResource(
                                Res.drawable.background
                            ),
                            logo = painterResource(
                                Res.drawable.logo
                            ),
                            onClick = {
                                selectedMembership = membership
                            }
                        )
                    }
                }
            }
        }
    }

    selectedMembership?.let { membership ->

        AlertDialog(
            onDismissRequest = {
                selectedMembership = null
            },
            title = {
                Text(membership.name)
            },
            text = {
                Column(
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "Стоимость: " +
                                formatMembershipPrice(
                                    membership.price
                                )
                    )

                    Text(
                        "Количество занятий: " +
                                membership.sessionsCount
                    )

                    membership.validityDays?.let {
                        Text("Срок действия: $it дн.")
                    }

                    membership.description?.let {
                        Text(it)
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        selectedMembership = null
                    }
                ) {
                    Text("Закрыть")
                }
            }
        )
    }
}

private fun formatMembershipPrice(
    price: Double
): String {
    val value = if (price % 1.0 == 0.0) {
        price.toLong().toString()
    } else {
        price.toString().replace(".", ",")
    }

    return "$value руб."
}