package com.saviour.liquidglass

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material.icons.filled.Image as ImageIcon
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContent { LiquidGlassApp() }
 }
}

@Composable
private fun LiquidGlassApp() {
 var wallpaper by remember { mutableStateOf<Uri?>(null) }
 var subject by remember { mutableStateOf<Uri?>(null) }
 var studio by remember { mutableStateOf(false) }
 var date by remember { mutableStateOf(true) }
 var notifications by remember { mutableStateOf(true) }
 var battery by remember { mutableStateOf(true) }
 var media by remember { mutableStateOf(true) }
 var scale by remember { mutableFloatStateOf(1f) }
 var clockFigureHeight by remember { mutableFloatStateOf(788f) }
 var clockWidth by remember { mutableFloatStateOf(52f) }
 var clockWeight by remember { mutableFloatStateOf(300f) }
 var spacing by remember { mutableFloatStateOf(0f) }
 var panelHeight by remember { mutableFloatStateOf(1f) }
 var privacy by remember { mutableStateOf("Hide message") }
 var now by remember { mutableStateOf(LocalDateTime.now()) }
 val wallpaperPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { wallpaper = it }
 val subjectPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { subject = it }
 LaunchedEffect(Unit) { while (true) { now = LocalDateTime.now(); delay(1000) } }

 MaterialTheme(colorScheme = darkColorScheme(background = Color(0xFF090D18), surface = Color(0xFF151C2B))) {
  Box(Modifier.fillMaxSize().background(Color(0xFF090D18))) {
   LockPreview(wallpaper, subject, date, notifications, battery, media, scale, clockFigureHeight, clockWidth, clockWeight, spacing, panelHeight, now)
   Row(Modifier.align(Alignment.TopEnd).padding(18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    GlassIconButton(Icons.Default.ImageIcon, "Choose wallpaper") { wallpaperPicker.launch("image/*") }
    GlassIconButton(Icons.Default.Tune, "Customise") { studio = !studio }
   }
   if (studio) {
    StudioPanel(
     Modifier.align(Alignment.BottomCenter), date, { date = it }, notifications, { notifications = it },
     battery, { battery = it }, media, { media = it }, scale, { scale = it }, clockFigureHeight, { clockFigureHeight = it }, clockWidth, { clockWidth = it }, clockWeight, { clockWeight = it }, spacing, { spacing = it },
     panelHeight, { panelHeight = it }, privacy, { privacy = it },
     { wallpaperPicker.launch("image/*") }, { subjectPicker.launch("image/*") }, { studio = false }
    )
   }
   Text("PREVIEW • NOT THE SYSTEM LOCK SCREEN",
    Modifier.align(Alignment.BottomCenter).padding(bottom = if (studio) 0.dp else 12.dp),
    color = Color.White.copy(alpha = .55f), fontSize = 9.sp, letterSpacing = 1.5.sp)
  }
 }
}

@Composable
@OptIn(ExperimentalTextApi::class)
private fun LockPreview(
 wallpaper: Uri?, subject: Uri?, showDate: Boolean, showNotifications: Boolean,
 showBattery: Boolean, showMedia: Boolean, scale: Float, clockFigureHeight: Float, clockWidth: Float, clockWeight: Float, spacing: Float, panelHeight: Float, now: LocalDateTime
) {
 val context = LocalContext.current
 val clockFont = remember(clockFigureHeight, clockWidth, clockWeight) {
  FontFamily(Font(R.font.robotoflex, weight = FontWeight(clockWeight.toInt()), variationSettings = FontVariation.Settings(
   FontVariation.Setting("wdth", clockWidth),
   FontVariation.Setting("YTFI", clockFigureHeight),
   FontVariation.Setting("opsz", 72f)
  )))
 }
 Box(Modifier.fillMaxSize()) {
  if (wallpaper != null) {
   AsyncImage(wallpaper, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
   Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = .28f)))
  } else {
   Box(Modifier.fillMaxSize().background(Brush.linearGradient(
    listOf(Color(0xFF152B46), Color(0xFF101629), Color(0xFF050811)))))
   Box(Modifier.fillMaxWidth().height(420.dp).align(Alignment.TopCenter)
    .background(Brush.radialGradient(listOf(Color(0xFF567FA2).copy(alpha = .55f), Color.Transparent))))
  }
  Column(Modifier.fillMaxWidth().align(Alignment.TopCenter).padding(top = 86.dp),
   horizontalAlignment = Alignment.CenterHorizontally) {
   if (showDate) Text(now.format(DateTimeFormatter.ofPattern("EEEE, d MMMM")),
    color = Color.White.copy(alpha = .88f), fontSize = 15.sp)
   Text(now.format(DateTimeFormatter.ofPattern("HH:mm")), color = Color.White,
    fontSize = (88 * scale).sp, fontWeight = FontWeight(clockWeight.toInt()), letterSpacing = spacing.sp,
    lineHeight = (92 * scale).sp, textAlign = TextAlign.Center,
    fontFamily = clockFont)
  }
  if (subject != null) AsyncImage(subject, "Foreground subject",
   Modifier.fillMaxWidth(.86f).height(370.dp).align(Alignment.Center).padding(top = 30.dp),
   contentScale = ContentScale.Fit)
  Column(Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(horizontal = 18.dp, vertical = 52.dp),
   verticalArrangement = Arrangement.spacedBy(12.dp)) {
   if (showNotifications) GlassPanel(Modifier.fillMaxWidth().height((76 * panelHeight).dp)) {
    Column(Modifier.padding(15.dp)) {
     Text("NOTIFICATIONS", color = Color.White.copy(alpha = .65f), fontSize = 9.sp, letterSpacing = 1.6.sp)
     Spacer(Modifier.height(7.dp))
     Text("Notification preview", color = Color.White, fontSize = 13.sp)
     Text("Live notification access is a later integration milestone",
      color = Color.White.copy(alpha = .55f), fontSize = 10.sp)
    }
   }
   Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
    if (showMedia) GlassPanel(Modifier.weight(1f).height(66.dp)) {
     Column(Modifier.padding(12.dp)) {
      Text("NOW PLAYING", color = Color.White.copy(alpha = .6f), fontSize = 9.sp)
      Text("Media controls — integration pending", color = Color.White, fontSize = 10.sp)
     }
    }
    if (showBattery) GlassPanel(Modifier.width(92.dp).height(66.dp)) {
     Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center) {
      Text("BATTERY", color = Color.White.copy(alpha = .6f), fontSize = 9.sp)
      Text("—%", color = Color.White, fontSize = 19.sp)
     }
    }
   }
   Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
    GlassIconButton(Icons.Default.FlashlightOn, "Flashlight") { Toast.makeText(context, "Torch control is scheduled for the device-integration milestone.", Toast.LENGTH_SHORT).show() }
    Box(Modifier.width(110.dp).height(5.dp).clip(CircleShape).background(Color.White.copy(alpha = .75f)))
    GlassIconButton(Icons.Default.CameraAlt, "Camera shortcut") {
     runCatching { context.startActivity(Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)) }
      .onFailure { Toast.makeText(context, "No camera app is available.", Toast.LENGTH_SHORT).show() }
    }
   }
  }
 }
}

@Composable
private fun GlassPanel(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
 Column(modifier.clip(RoundedCornerShape(25.dp)).background(Color.White.copy(alpha = .13f))
  .border(1.dp, Color.White.copy(alpha = .25f), RoundedCornerShape(25.dp)), content = content)
}

@Composable
private fun GlassIconButton(
 icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit
) {
 FilledIconButton(onClick = onClick, colors = IconButtonDefaults.filledIconButtonColors(
  containerColor = Color.White.copy(alpha = .16f), contentColor = Color.White), modifier = Modifier.size(48.dp)) {
  Icon(icon, contentDescription = label)
 }
}

@Composable
private fun StudioPanel(
 modifier: Modifier, date: Boolean, onDate: (Boolean) -> Unit,
 notifications: Boolean, onNotifications: (Boolean) -> Unit,
 battery: Boolean, onBattery: (Boolean) -> Unit, media: Boolean, onMedia: (Boolean) -> Unit,
 scale: Float, onScale: (Float) -> Unit, clockFigureHeight: Float, onClockFigureHeight: (Float) -> Unit,
 clockWidth: Float, onClockWidth: (Float) -> Unit, clockWeight: Float, onClockWeight: (Float) -> Unit,
 spacing: Float, onSpacing: (Float) -> Unit,
 height: Float, onHeight: (Float) -> Unit, privacy: String, onPrivacy: (String) -> Unit,
 onWallpaper: () -> Unit, onSubject: () -> Unit, onClose: () -> Unit
) {
 Surface(modifier.fillMaxWidth().fillMaxHeight(.62f), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
  color = Color(0xF0182030), tonalElevation = 8.dp) {
  Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp)) {
   Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
    Text("Customisation Studio", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
    TextButton(onClick = onClose) { Text("Done", color = Color.White) }
   }
   Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    OutlinedButton(onClick = onWallpaper) { Text("Wallpaper") }
    OutlinedButton(onClick = onSubject) { Text("Foreground subject") }
   }
   StudioToggle("Date", date, onDate)
   StudioToggle("Notifications panel", notifications, onNotifications)
   StudioToggle("Battery widget", battery, onBattery)
   StudioToggle("Media widget", media, onMedia)
   Text("Notification privacy", color = Color.White, modifier = Modifier.padding(top = 8.dp))
   Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
    listOf("Full content", "Hide message", "Count only").forEach { option ->
     FilterChip(selected = privacy == option, onClick = { onPrivacy(option) }, label = { Text(option, fontSize = 10.sp) })
    }
   }
   SliderSetting("Clock size (overall)", scale, .65f, 1.35f, onScale)
   SliderSetting("Digit height (true font axis)", clockFigureHeight, 560f, 788f, onClockFigureHeight)
   SliderSetting("Digit width", clockWidth, 25f, 151f, onClockWidth)
   SliderSetting("Digit weight", clockWeight, 100f, 1000f, onClockWeight)
   SliderSetting("Clock letter spacing", spacing, -2f, 8f, onSpacing)
   SliderSetting("Glass panel height", height, .65f, 1.5f, onHeight)
   Text("Additional Android controls will be integrated in later milestones.",
    color = Color.White.copy(alpha = .55f), fontSize = 11.sp)
  }
 }
}

@Composable
private fun StudioToggle(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
  Text(label, color = Color.White, fontSize = 14.sp)
  Switch(checked, onChange)
 }
}

@Composable
private fun SliderSetting(label: String, value: Float, min: Float, max: Float, onChange: (Float) -> Unit) {
 Column {
  Text("$label  ${"%.2f".format(value)}", color = Color.White, fontSize = 13.sp)
  Slider(value, onChange, valueRange = min..max)
 }
}
