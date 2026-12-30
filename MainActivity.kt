package com.ushatel.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*

private val Navy = Color(0xFF081321)
private val Panel = Color(0xFF101F31)
private val Gold = Color(0xFFD6AE55)
private val Muted = Color(0xFF9AA8B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UshatelApp() }
    }
}

@Composable fun UshatelApp() {
    var loggedIn by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var connected by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Singapore") }
    MaterialTheme(colorScheme = darkColorScheme(primary = Gold, background = Navy, surface = Panel)) {
        Surface(Modifier.fillMaxSize(), color = Navy) {
            if (!loggedIn) LoginScreen(username, { username = it }, password, { password = it }) { loggedIn = true }
            else Dashboard(username.ifBlank { "Customer" }, selected, { selected = it }, connected, { connected = !connected }, { loggedIn = false })
        }
    }
}

@Composable fun BrandHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().padding(top = 30.dp, bottom = 26.dp)) {
        Box(Modifier.size(104.dp).border(2.dp, Gold, CircleShape).padding(5.dp).background(Color(0xFF17263A), CircleShape), contentAlignment = Alignment.Center) {
            Text("U", color = Gold, fontSize = 48.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(12.dp))
        Text("USHATEL LIMITED", color = Gold, fontSize = 22.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
        Text("SECURE VPN CONNECTION", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
    }
}

@Composable fun LoginScreen(user: String, onUser: (String)->Unit, pass: String, onPass: (String)->Unit, onLogin: ()->Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 26.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        BrandHeader()
        Text("Welcome Back", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.SemiBold)
        Text("Sign in to your VPN account", color = Muted, fontSize = 14.sp, modifier = Modifier.padding(top = 6.dp, bottom = 26.dp))
        OutlinedTextField(value = user, onValueChange = onUser, label = { Text("Username") }, leadingIcon = { Icon(Icons.Default.Person, null) }, singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), colors = fieldColors())
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(value = pass, onValueChange = onPass, label = { Text("Password") }, leadingIcon = { Icon(Icons.Default.Lock, null) }, singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), colors = fieldColors(), visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation())
        Spacer(Modifier.height(22.dp))
        Button(onClick = onLogin, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Navy)) { Text("LOGIN", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
        Text("Demo UI only — live account authentication will be connected to the VPN panel API.", color = Muted, fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 22.dp))
    }
}

@Composable fun fieldColors() = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold, unfocusedBorderColor = Color(0xFF405166), focusedLabelColor = Gold, cursorColor = Gold, focusedTextColor = Color.White, unfocusedTextColor = Color.White)

@Composable fun Dashboard(user: String, server: String, onServer: (String)->Unit, connected: Boolean, onToggle: ()->Unit, onLogout: ()->Unit) {
    var expanded by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(Modifier.size(48.dp).border(1.5.dp, Gold, CircleShape), contentAlignment = Alignment.Center) { Text("U", color = Gold, fontWeight = FontWeight.Bold, fontSize = 24.sp) }
            Column(Modifier.weight(1f).padding(start = 12.dp)) { Text("USHATEL LIMITED", color = Gold, fontWeight = FontWeight.Bold, fontSize = 16.sp); Text("VPN DASHBOARD", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp) }
            IconButton(onClick = onLogout) { Icon(Icons.Default.Logout, "Logout", tint = Muted) }
        }
        Spacer(Modifier.height(30.dp))
        Text("Hello, $user", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.SemiBold)
        Text("Your secure connection at a glance", color = Muted, fontSize = 13.sp, modifier = Modifier.padding(top = 5.dp))
        Spacer(Modifier.height(24.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("CONNECTION STATUS", color = Muted, fontSize = 11.sp, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(8.dp))
                Text(if (connected) "CONNECTED" else "DISCONNECTED", color = if (connected) Color(0xFF55D69E) else Gold, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(20.dp))
                Box(Modifier.size(164.dp).border(2.dp, if (connected) Color(0xFF55D69E) else Gold, CircleShape).padding(10.dp).background(if (connected) Color(0xFF173B35) else Color(0xFF263247), CircleShape), contentAlignment = Alignment.Center) {
                    Icon(if (connected) Icons.Default.Shield else Icons.Default.PowerSettingsNew, null, tint = if (connected) Color(0xFF55D69E) else Gold, modifier = Modifier.size(66.dp))
                }
                Spacer(Modifier.height(20.dp))
                Button(onClick = onToggle, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Navy)) { Text(if (connected) "DISCONNECT" else "CONNECT", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
                Text("Connection control will be enabled after OpenVPN engine integration.", color = Muted, fontSize = 10.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 12.dp))
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("VPN SERVER", color = Muted, fontSize = 11.sp, letterSpacing = 1.4.sp)
        Spacer(Modifier.height(8.dp))
        Box {
            OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(13.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)) { Icon(Icons.Default.Public, null, tint = Gold); Spacer(Modifier.width(10.dp)); Text(server, modifier = Modifier.weight(1f)); Icon(Icons.Default.ExpandMore, null) }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) { listOf("Singapore", "Hong Kong", "United Kingdom", "United States").forEach { DropdownMenuItem(text = { Text(it) }, onClick = { onServer(it); expanded = false }) } }
        }
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InfoCard("ACCOUNT", "Demo", Icons.Default.AccountCircle, Modifier.weight(1f))
            InfoCard("EXPIRY", "Not connected", Icons.Default.Event, Modifier.weight(1f))
        }
    }
}

@Composable fun InfoCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(14.dp)) { Column(Modifier.padding(14.dp)) { Icon(icon, null, tint = Gold); Spacer(Modifier.height(10.dp)); Text(title, color = Muted, fontSize = 10.sp); Text(value, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp) } }
}
