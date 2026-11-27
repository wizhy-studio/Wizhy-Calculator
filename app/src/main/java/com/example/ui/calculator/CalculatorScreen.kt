package com.example.ui.calculator

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Backspace
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.CalculatorKeyButton
import com.example.ui.components.KeyVariant
import com.example.ui.components.WizhyGlassCard
import com.example.ui.components.WizhyScreenHeader
import com.example.ui.theme.WizhyDimens
import kotlinx.coroutines.launch

@Composable
fun CalculatorScreen(
  viewModel: CalculatorViewModel,
  modifier: Modifier = Modifier,
) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  val clipboardManager = LocalClipboardManager.current
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  fun copyResult() {
    val text = viewModel.getCopyableResult()
    clipboardManager.setText(AnnotatedString(text))
    scope.launch {
      snackbarHostState.currentSnackbarData?.dismiss()
      snackbarHostState.showSnackbar("Copied: $text")
    }
  }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.background,
    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
  ) { innerPadding ->
    BoxWithConstraints(
      modifier = Modifier.fillMaxSize().padding(innerPadding).padding(WizhyDimens.SpaceLg),
    ) {
      val isWideLayout = maxWidth >= 600.dp || maxHeight < 520.dp

      if (isWideLayout) {
        Row(
          modifier = Modifier.fillMaxSize(),
          horizontalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceLg),
        ) {
          Column(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween,
          ) {
            CalculatorTopHeader()
            CalculatorDisplayCard(state = state, onCopyClick = ::copyResult)
          }
          Column(
            modifier = Modifier.weight(1.15f).fillMaxHeight(),
            verticalArrangement = Arrangement.Bottom,
          ) {
            CalculatorKeypad(viewModel = viewModel)
          }
        }
      } else {
        Column(
          modifier = Modifier.fillMaxSize(),
          verticalArrangement = Arrangement.spacedBy(WizhyDimens.SpaceMd),
        ) {
          CalculatorTopHeader()
          CalculatorDisplayCard(
            state = state,
            onCopyClick = ::copyResult,
            modifier = Modifier.weight(1f, fill = false),
          )
          Spacer(modifier = Modifier.weight(1f))
          CalculatorKeypad(viewModel = viewModel)
        }
      }
    }
  }
}

@Composable
private fun CalculatorTopHeader() {
  WizhyScreenHeader(
    title = "Wizhy Calculator",
    subtitle = "Basic Mode",
    trailingContent = {
      AssistChip(
        onClick = {},
        label = { Text("DEG", style = MaterialTheme.typography.labelMedium) },
      )
    },
  )
}

@Composable
private fun CalculatorDisplayCard(
  state: CalculatorUiState,
  onCopyClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  WizhyGlassCard(modifier = modifier.fillMaxWidth()) {
    Column(modifier = Modifier.fillMaxWidth()) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onCopyClick,
          modifier = Modifier.semantics { contentDescription = "Copy result" },
        ) {
          Icon(
            imageVector = Icons.Outlined.ContentCopy,
            contentDescription = "Copy result",
            tint = MaterialTheme.colorScheme.primary,
          )
        }
        Text(
          text = state.expression.ifBlank { " " },
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.End,
          maxLines = 1,
          modifier = Modifier.weight(1f).horizontalScroll(rememberScrollState()),
        )
      }

      Spacer(modifier = Modifier.height(WizhyDimens.SpaceSm))

      Text(
        text = state.resultDisplay,
        style = MaterialTheme.typography.displayLarge,
        color = MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.End,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
      )

      if (state.errorMessage != null) {
        Spacer(modifier = Modifier.height(WizhyDimens.SpaceXs))
        Text(
          text = state.errorMessage,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.error,
          textAlign = TextAlign.End,
          modifier = Modifier.fillMaxWidth(),
        )
      }
    }
  }
}

@Composable
private fun CalculatorKeypad(
  viewModel: CalculatorViewModel,
  modifier: Modifier = Modifier,
) {
  val keyGap = WizhyDimens.SpaceSm
  Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(keyGap),
  ) {
    // Utility strip: (, ), Backspace
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(keyGap),
    ) {
      CalculatorKeyButton(
        label = "(",
        onClick = { viewModel.onParenthesis("(") },
        variant = KeyVariant.UTILITY,
        contentDescriptionText = "Open parenthesis",
        modifier = Modifier.weight(1f),
      )
      CalculatorKeyButton(
        label = ")",
        onClick = { viewModel.onParenthesis(")") },
        variant = KeyVariant.UTILITY,
        contentDescriptionText = "Close parenthesis",
        modifier = Modifier.weight(1f),
      )
      CalculatorKeyButton(
        label = "±",
        onClick = viewModel::onToggleSign,
        variant = KeyVariant.UTILITY,
        contentDescriptionText = "Toggle sign",
        modifier = Modifier.weight(1f),
      )
      CalculatorKeyButton(
        label = "⌫",
        onClick = viewModel::onBackspace,
        variant = KeyVariant.UTILITY,
        contentDescriptionText = "Backspace",
        modifier = Modifier.weight(1f),
      )
    }

    // Row 1: AC, %, ÷
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(keyGap),
    ) {
      CalculatorKeyButton(
        label = "AC",
        onClick = viewModel::onClear,
        variant = KeyVariant.UTILITY,
        contentDescriptionText = "All clear",
        modifier = Modifier.weight(2f),
      )
      CalculatorKeyButton(
        label = "%",
        onClick = viewModel::onPercent,
        variant = KeyVariant.UTILITY,
        contentDescriptionText = "Percent",
        modifier = Modifier.weight(1f),
      )
      CalculatorKeyButton(
        label = "÷",
        onClick = { viewModel.onOperator("÷") },
        variant = KeyVariant.OPERATOR,
        contentDescriptionText = "Divide",
        modifier = Modifier.weight(1f),
      )
    }

    // Row 2: 7 8 9 ×
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(keyGap),
    ) {
      listOf("7", "8", "9").forEach { d ->
        CalculatorKeyButton(
          label = d,
          onClick = { viewModel.onDigit(d) },
          variant = KeyVariant.NUMBER,
          modifier = Modifier.weight(1f),
        )
      }
      CalculatorKeyButton(
        label = "×",
        onClick = { viewModel.onOperator("×") },
        variant = KeyVariant.OPERATOR,
        contentDescriptionText = "Multiply",
        modifier = Modifier.weight(1f),
      )
    }

    // Row 3: 4 5 6 −
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(keyGap),
    ) {
      listOf("4", "5", "6").forEach { d ->
        CalculatorKeyButton(
          label = d,
          onClick = { viewModel.onDigit(d) },
          variant = KeyVariant.NUMBER,
          modifier = Modifier.weight(1f),
        )
      }
      CalculatorKeyButton(
        label = "−",
        onClick = { viewModel.onOperator("−") },
        variant = KeyVariant.OPERATOR,
        contentDescriptionText = "Subtract",
        modifier = Modifier.weight(1f),
      )
    }

    // Row 4: 1 2 3 +
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(keyGap),
    ) {
      listOf("1", "2", "3").forEach { d ->
        CalculatorKeyButton(
          label = d,
          onClick = { viewModel.onDigit(d) },
          variant = KeyVariant.NUMBER,
          modifier = Modifier.weight(1f),
        )
      }
      CalculatorKeyButton(
        label = "+",
        onClick = { viewModel.onOperator("+") },
        variant = KeyVariant.OPERATOR,
        contentDescriptionText = "Add",
        modifier = Modifier.weight(1f),
      )
    }

    // Row 5: 0 (wide), ., =
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(keyGap),
    ) {
      CalculatorKeyButton(
        label = "0",
        onClick = { viewModel.onDigit("0") },
        variant = KeyVariant.NUMBER,
        modifier = Modifier.weight(2f),
      )
      CalculatorKeyButton(
        label = ".",
        onClick = viewModel::onDecimal,
        variant = KeyVariant.NUMBER,
        contentDescriptionText = "Decimal point",
        modifier = Modifier.weight(1f),
      )
      CalculatorKeyButton(
        label = "=",
        onClick = viewModel::onEquals,
        variant = KeyVariant.EQUALS,
        contentDescriptionText = "Equals",
        modifier = Modifier.weight(1f),
      )
    }
  }
}
