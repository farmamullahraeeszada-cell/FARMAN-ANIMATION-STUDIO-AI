package com.farman.animationstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val Ink = Color(0xFF111326)
private val Purple = Color(0xFF8065F5)
private val Blue = Color(0xFF35B9E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StudioApp() }
    }
}

@Composable
fun StudioApp() {
    var page by remember { mutableStateOf("خانه") }
    var characterName by remember { mutableStateOf("شخصیت من") }
    var story by remember { mutableStateOf("") }
    var saved by remember { mutableStateOf(false) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Purple, secondary = Blue, background = Ink)) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Color(0xFF1B1D35)) {
                listOf("خانه", "شخصیت", "داستان", "پروژه‌ها").forEach { item ->
                    NavigationBarItem(selected = page == item, onClick = { page = item },
                        icon = { Text(when(item) {"خانه"->"⌂";"شخصیت"->"♙";"داستان"->"✎";else->"▣"}, fontSize=20.sp) },
                        label = { Text(item) })
                }
            }
        }) { padding ->
            LazyColumn(Modifier.fillMaxSize().padding(padding).padding(18.dp), verticalArrangement=Arrangement.spacedBy(14.dp)) {
                item {
                    Text("FARMAN", color=Blue, fontSize=13.sp, fontWeight=FontWeight.Bold)
                    Text("ANIMATION STUDIO AI", color=Color.White, fontSize=23.sp, fontWeight=FontWeight.ExtraBold)
                    Text("استودیوی ساخت انیمیشن", color=Color.LightGray)
                }
                when(page) {
                    "خانه" -> {
                        item { StudioCard("ساخت انیمیشن جدید", "از شخصیت و داستان تا صحنه‌سازی") { page="داستان" } }
                        item { StudioCard("ساخت شخصیت", "طراحی اولیه شخصیت کارتونی") { page="شخصیت" } }
                        item { StudioCard("دستیار هوش مصنوعی", "برای اتصال آنلاین در مرحله بعد آماده می‌شود") { page="داستان" } }
                        item { StudioCard("پروژه‌های من", "ذخیره و ادامه کار روی پروژه‌ها") { page="پروژه‌ها" } }
                    }
                    "شخصیت" -> {
                        item { Text("استودیوی شخصیت", color=Color.White, fontSize=20.sp, fontWeight=FontWeight.Bold) }
                        item { CharacterPreview() }
                        item { OutlinedTextField(characterName, { characterName=it; saved=false }, label={Text("نام شخصیت")}, modifier=Modifier.fillMaxWidth()) }
                        item { Text("پیش‌نمایش اولیه کارتونی", color=Color.LightGray) }
                        item { Button(onClick={saved=true}, modifier=Modifier.fillMaxWidth()) { Text("ذخیره مشخصات شخصیت") } }
                        if(saved) item { Text("مشخصات در حافظه همین نشست ثبت شد. ذخیره دائمی پروژه در مرحله بعد اضافه می‌شود.", color=Blue) }
                    }
                    "داستان" -> {
                        item { Text("داستان‌نویس", color=Color.White, fontSize=20.sp, fontWeight=FontWeight.Bold) }
                        item { OutlinedTextField(story, {story=it}, label={Text("ایده انیمیشن را به دری یا فارسی بنویس")}, minLines=5, modifier=Modifier.fillMaxWidth()) }
                        item { Button(onClick={page="پیش‌نمایش"}, modifier=Modifier.fillMaxWidth()) { Text("ساخت طرح صحنه محلی") } }
                        item { Text("توجه: این نسخه هنوز به ChatGPT یا مدل آنلاین وصل نیست؛ برای اتصال امن، سرور و مجوز API لازم است.", color=Color(0xFFFFD27A), fontSize=12.sp) }
                    }
                    "پروژه‌ها" -> item { Text("پروژه‌ها در نسخه پایه", color=Color.White, fontSize=20.sp) }
                    "پیش‌نمایش" -> {
                        item { Text("طرح صحنه", color=Color.White, fontSize=20.sp) }
                        item { Text(if(story.isBlank()) "هنوز داستانی وارد نشده." else story, color=Color.LightGray) }
                        item { CharacterPreview() }
                    }
                }
                item { Spacer(Modifier.height(12.dp)); Text("༒𝑓𝑎𝑟𝑚𝑎𝑛𝑢𝑙𝑙𝑎ℎ 𖣘 𝑟𝑎𝑒𝑒𝑠 𝑧𝑎𝑑𝑎༒  •  تیم 804 🎖️", color=Color.Gray, fontSize=11.sp) }
            }
        }
    }
}

@Composable
fun StudioCard(title:String, subtitle:String, action:()->Unit) {
    Card(onClick=action, colors=CardDefaults.cardColors(containerColor=Color(0xFF222541)), shape=RoundedCornerShape(18.dp), modifier=Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp)) {
            Text(title, color=Color.White, fontSize=17.sp, fontWeight=FontWeight.Bold)
            Text(subtitle, color=Color.LightGray, fontSize=12.sp)
        }
    }
}

@Composable
fun CharacterPreview() {
    var blink by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { while(true) { delay(650); blink=!blink; delay(1800) } }
    Canvas(Modifier.fillMaxWidth().height(210.dp).background(Color(0xFF292B4A), RoundedCornerShape(18.dp))) {
        val cx=size.width/2
        drawCircle(Color(0xFFFFD2AE), 55f, Offset(cx,75f))
        drawCircle(Color(0xFF30243A), 56f, Offset(cx,55f))
        drawCircle(Color(0xFFFFD2AE), 49f, Offset(cx,82f))
        drawCircle(Color(0xFF30243A), 9f, Offset(cx-18,78f))
        drawCircle(Color(0xFF30243A), 9f, Offset(cx+18,78f))
        if(blink) {
            drawLine(Color(0xFF30243A), Offset(cx-25,78f), Offset(cx-11,78f), 4f)
            drawLine(Color(0xFF30243A), Offset(cx+11,78f), Offset(cx+25,78f), 4f)
        }
        drawArc(Color(0xFF9E4354), 10f, 160f, false, Offset(cx-14,91f), androidx.compose.ui.geometry.Size(28f,15f), style=androidx.compose.ui.graphics.drawscope.Stroke(3f))
        drawRoundRect(Color(0xFF8065F5), Offset(cx-48,135f), androidx.compose.ui.geometry.Size(96f,95f), androidx.compose.ui.geometry.CornerRadius(24f))
    }
}
