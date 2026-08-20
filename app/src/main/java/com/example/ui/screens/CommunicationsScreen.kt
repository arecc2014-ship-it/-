package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.entity.AnnouncementEntity
import com.example.data.entity.MessageEntity
import com.example.data.model.UserRole
import com.example.ui.components.EmptyStateWidget
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberPrimary
import com.example.ui.theme.DangerContainer
import com.example.ui.theme.DangerRed
import com.example.ui.theme.NavyDark
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMedium
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TealDark
import com.example.ui.theme.TealLight
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealSurfaceLight
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CommunicationsScreen(
    announcements: List<AnnouncementEntity>,
    messages: List<MessageEntity>,
    selectedChannel: String,
    onSelectChannel: (String) -> Unit,
    userRole: UserRole,
    currentUserName: String,
    onSendMessage: (String) -> Unit,
    onPublishAnnouncement: (title: String, type: String, content: String, target: String, isUrgent: Boolean) -> Unit,
    onDeleteAnnouncement: (AnnouncementEntity) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0: Announcements, 1: Chat Channels
    var showCreateAnnouncementDialog by remember { mutableStateOf(false) }

    val channels = listOf("عام", "فضاء المؤطرين", "المكتب المسير", "صندوق المقترحات")

    Box(modifier = Modifier.fillMaxSize().testTag("communications_screen")) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Tab Selector: Announcements vs Group Channels
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.White,
                contentColor = TealPrimary,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = TealPrimary,
                        height = 3.dp
                    )
                }
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Campaign, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("سبورة المذكرات والإعلانات", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Forum, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("النقاش الداخلي والمقترحات", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                )
            }

            if (selectedTab == 0) {
                // Announcements Board View
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (announcements.isEmpty()) {
                        item {
                            EmptyStateWidget(
                                title = "لا توجد مذكرات حالياً",
                                description = "ستظهر هنا كافة القرارات والمراسلات الصادرة عن المكتب المسير.",
                                icon = Icons.Default.Campaign,
                                actionLabel = if (userRole.canPublishAnnouncements) "+ نشر مذكرة إدارية" else null,
                                onActionClick = { showCreateAnnouncementDialog = true }
                            )
                        }
                    } else {
                        items(announcements, key = { it.id }) { item ->
                            AnnouncementCard(
                                item = item,
                                canDelete = userRole.canPublishAnnouncements,
                                onDelete = { onDeleteAnnouncement(item) }
                            )
                        }
                    }
                    item {
                        Spacer(modifier = Modifier.height(70.dp))
                    }
                }
            } else {
                // Interactive Discussion Channels View
                Column(modifier = Modifier.fillMaxSize()) {
                    // Channel Chips
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        channels.forEach { ch ->
                            val isSel = ch == selectedChannel
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onSelectChannel(ch) },
                                color = if (isSel) TealPrimary else Color(0xFFF1F5F9),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(
                                    text = ch,
                                    color = if (isSel) Color.White else SlateMedium,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    // Messages List
                    val listState = rememberLazyListState()
                    LaunchedEffect(messages.size) {
                        if (messages.isNotEmpty()) {
                            listState.animateScrollToItem(messages.size - 1)
                        }
                    }

                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (messages.isEmpty()) {
                            item {
                                EmptyStateWidget(
                                    title = "لا توجد رسائل بعد في قناة: $selectedChannel",
                                    description = "ابدأ النقاش أو أرسل استفسارك وملاحظاتك الآن.",
                                    icon = Icons.Default.Chat
                                )
                            }
                        } else {
                            items(messages, key = { it.id }) { msg ->
                                val isMe = msg.senderName == currentUserName
                                MessageBubble(message = msg, isMe = isMe)
                            }
                        }
                    }

                    // Composer Box
                    var messageInput by remember { mutableStateOf("") }
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        shadowElevation = 8.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = messageInput,
                                onValueChange = { messageInput = it },
                                placeholder = { Text("اكتب رسالتك أو مقترحك هنا...", fontSize = 12.sp) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("message_input_field"),
                                maxLines = 3,
                                shape = RoundedCornerShape(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            IconButton(
                                onClick = {
                                    if (messageInput.isNotBlank()) {
                                        onSendMessage(messageInput)
                                        messageInput = ""
                                    }
                                },
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(TealPrimary)
                                    .testTag("send_message_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Send,
                                    contentDescription = "إرسال",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // FAB for publishing announcement
        if (selectedTab == 0 && userRole.canPublishAnnouncements) {
            FloatingActionButton(
                onClick = { showCreateAnnouncementDialog = true },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .testTag("add_announcement_fab"),
                containerColor = TealPrimary,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "نشر مذكرة")
            }
        }
    }

    if (showCreateAnnouncementDialog) {
        CreateAnnouncementDialog(
            onDismiss = { showCreateAnnouncementDialog = false },
            onPublish = { t, typ, c, tgt, urg ->
                onPublishAnnouncement(t, typ, c, tgt, urg)
                showCreateAnnouncementDialog = false
            }
        )
    }
}

@Composable
fun AnnouncementCard(
    item: AnnouncementEntity,
    canDelete: Boolean,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("announcement_card_${item.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (item.isUrgent) Color(0xFFFFF7ED) else Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (item.isUrgent) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(DangerRed)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("عاجل ومهم", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(TealSurfaceLight)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(item.type, color = TealDark, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = item.dateString,
                        fontSize = 11.sp,
                        color = SlateLight
                    )
                    if (canDelete) {
                        IconButton(onClick = onDelete, modifier = Modifier.size(24.dp)) {
                            Icon(Icons.Default.DeleteOutline, contentDescription = "حذف", tint = DangerRed, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = NavyDark
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = item.content,
                fontSize = 12.sp,
                color = SlateMedium,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "صادر عن: ${item.authorName}",
                    fontSize = 11.sp,
                    color = TealPrimary,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "الموجه إليهم: ${item.targetAudience}",
                    fontSize = 10.sp,
                    color = SlateLight
                )
            }
        }
    }
}

@Composable
fun MessageBubble(
    message: MessageEntity,
    isMe: Boolean
) {
    val timeFormatted = remember(message.timestamp) {
        SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(message.timestamp))
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (isMe) Alignment.End else Alignment.Start
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
        ) {
            Text(
                text = message.senderName,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = if (isMe) TealPrimary else NavyDark
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "(${message.senderRole})",
                fontSize = 10.sp,
                color = SlateLight
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Card(
            colors = CardDefaults.cardColors(
                containerColor = if (isMe) TealPrimary else Color.White
            ),
            shape = RoundedCornerShape(
                topStart = 14.dp,
                topEnd = 14.dp,
                bottomStart = if (isMe) 14.dp else 2.dp,
                bottomEnd = if (isMe) 2.dp else 14.dp
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                Text(
                    text = message.messageText,
                    color = if (isMe) Color.White else NavyDark,
                    fontSize = 12.sp
                )
                Text(
                    text = timeFormatted,
                    color = if (isMe) Color.White.copy(alpha = 0.7f) else SlateLight,
                    fontSize = 9.sp,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

@Composable
fun CreateAnnouncementDialog(
    onDismiss: () -> Unit,
    onPublish: (title: String, type: String, content: String, target: String, isUrgent: Boolean) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("مذكرة إدارية") }
    var target by remember { mutableStateOf("الجميع") }
    var content by remember { mutableStateOf("") }
    var isUrgent by remember { mutableStateOf(false) }

    val types = listOf("مذكرة إدارية", "دعوة اجتماع", "إعلان عام", "تنبيه تنظيمي")
    val targets = listOf("الجميع", "المكتب المسير فقط", "المؤطرون فقط")

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .testTag("create_announcement_dialog"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "نشر مذكرة أو إعلان جديد",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = NavyDark
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "إغلاق")
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("الموضوع / العنوان *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("نوع المذكرة:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = SlateMedium)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    types.forEach { t ->
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { type = t },
                            color = if (t == type) TealPrimary else Color(0xFFF1F5F9),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(t, color = if (t == type) Color.White else SlateMedium, fontSize = 10.sp, modifier = Modifier.padding(6.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text("الفئة المستهدفة:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = SlateMedium)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    targets.forEach { tg ->
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { target = tg },
                            color = if (tg == target) TealPrimary else Color(0xFFF1F5F9),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(tg, color = if (tg == target) Color.White else SlateMedium, fontSize = 10.sp, modifier = Modifier.padding(6.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("نص المذكرة / البلاغ *") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isUrgent, onCheckedChange = { isUrgent = it })
                    Text("تمييز كمذكرة عاجلة ومهمة", fontSize = 12.sp, color = if (isUrgent) DangerRed else NavyDark)
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                        Text("إلغاء")
                    }
                    Button(
                        onClick = {
                            if (title.isNotBlank() && content.isNotBlank()) {
                                onPublish(title.trim(), type, content.trim(), target, isUrgent)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("نشر وتعميم")
                    }
                }
            }
        }
    }
}
