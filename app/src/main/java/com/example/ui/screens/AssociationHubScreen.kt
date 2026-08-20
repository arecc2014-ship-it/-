package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AssignmentInd
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.entity.UserAccountEntity
import com.example.data.model.AssociationInfo
import com.example.data.model.UserProfile
import com.example.data.model.UserRole
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberMedium
import com.example.ui.theme.AmberPrimary
import com.example.ui.theme.DangerContainer
import com.example.ui.theme.DangerRed
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoContainer
import com.example.ui.theme.NavyDark
import com.example.ui.theme.SleekBackground
import com.example.ui.theme.SleekBlueContainer
import com.example.ui.theme.SleekBlueDark
import com.example.ui.theme.SleekBluePrimary
import com.example.ui.theme.SleekBorder
import com.example.ui.theme.SleekBorderLight
import com.example.ui.theme.SleekPurpleContainer
import com.example.ui.theme.SleekPurpleDark
import com.example.ui.theme.SleekTextDark
import com.example.ui.theme.SleekTextSecondary
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMedium
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TealDark
import com.example.ui.theme.TealLight
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealSurfaceLight
import com.example.ui.theme.WarningContainer
import com.example.ui.theme.WarningOrange
import kotlinx.coroutines.launch

@Composable
fun AssociationHubScreen(
    associationInfo: AssociationInfo,
    userProfile: UserProfile,
    userRole: UserRole,
    pendingUsers: List<UserAccountEntity> = emptyList(),
    approvedUsers: List<UserAccountEntity> = emptyList(),
    pendingUsersCount: Int = 0,
    isCloudSyncing: Boolean,
    lastBackupTime: String,
    onApproveUser: (Long, String, String) -> Unit = { _, _, _ -> },
    onRejectUser: (Long, String) -> Unit = { _, _ -> },
    onDeleteUser: (UserAccountEntity) -> Unit = {},
    onTriggerCloudSync: () -> Unit,
    onExportBackupJson: suspend () -> String,
    onImportBackupJson: (String) -> Unit,
    onOpenRoleSwitcher: () -> Unit,
    onUpdateAdminProfile: ((fullName: String, email: String, phone: String, cin: String, newPassword: String?) -> Unit)? = null,
    onUpdateAssociationInfo: ((AssociationInfo) -> Unit)? = null,
    onLogout: () -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    // 0: Members & Approvals, 1: Identity & Board, 2: Supervisor Space, 3: User Guide & FAQ, 4: Cloud Backup & Security
    var selectedSection by remember { mutableIntStateOf(0) }
    var showBadgeDialog by remember { mutableStateOf(false) }
    var showBackupJsonDialog by remember { mutableStateOf(false) }
    var backupJsonContent by remember { mutableStateOf("") }
    var showRestoreDialog by remember { mutableStateOf(false) }
    var restoreJsonInput by remember { mutableStateOf("") }

    // Admin profile edit & Association edit dialogs
    var showEditAdminDialog by remember { mutableStateOf(false) }
    var showEditAssociationDialog by remember { mutableStateOf(false) }

    // User approval / rejection dialog states
    var userToApprove by remember { mutableStateOf<UserAccountEntity?>(null) }
    var userToReject by remember { mutableStateOf<UserAccountEntity?>(null) }

    Column(modifier = Modifier.fillMaxSize().testTag("association_hub_screen")) {
        // Top Hub Tabs
        ScrollableTabRow(
            selectedTabIndex = selectedSection,
            containerColor = Color.White,
            contentColor = SleekBluePrimary,
            edgePadding = 12.dp,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedSection]),
                    color = SleekBluePrimary,
                    height = 3.dp
                )
            }
        ) {
            Tab(
                selected = selectedSection == 0,
                onClick = { selectedSection = 0 },
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("طلبات العضوية", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        if (pendingUsersCount > 0) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(WarningOrange)
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text("$pendingUsersCount", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            )
            Tab(
                selected = selectedSection == 1,
                onClick = { selectedSection = 1 },
                text = { Text("هوية الجمعية", fontWeight = FontWeight.Bold, fontSize = 11.sp) }
            )
            Tab(
                selected = selectedSection == 2,
                onClick = { selectedSection = 2 },
                text = { Text("فضاء المشرف", fontWeight = FontWeight.Bold, fontSize = 11.sp) }
            )
            Tab(
                selected = selectedSection == 3,
                onClick = { selectedSection = 3 },
                text = { Text("دليل الاستخدام", fontWeight = FontWeight.Bold, fontSize = 11.sp) }
            )
            Tab(
                selected = selectedSection == 4,
                onClick = { selectedSection = 4 },
                text = { Text("النسخ والأمان", fontWeight = FontWeight.Bold, fontSize = 11.sp) }
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (selectedSection) {
                0 -> {
                    // SECTION 0: Member Registrations & Approval Center
                    item {
                        MembersManagementSection(
                            pendingUsers = pendingUsers,
                            approvedUsers = approvedUsers,
                            userRole = userRole,
                            onApproveClick = { userToApprove = it },
                            onRejectClick = { userToReject = it },
                            onDeleteUser = onDeleteUser,
                            onLogout = onLogout
                        )
                    }
                }
                1 -> {
                    // SECTION 1: Association Identity & Board
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                        Box(
                                            modifier = Modifier
                                                .size(56.dp)
                                                .clip(CircleShape)
                                                .background(Color.White)
                                                .border(1.5.dp, Color(0xFFE2E8F0), CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Image(
                                                painter = painterResource(id = com.example.R.drawable.app_logo),
                                                contentDescription = "شعار الجمعية",
                                                modifier = Modifier
                                                    .size(50.dp)
                                                    .clip(CircleShape),
                                                contentScale = ContentScale.Fit
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column {
                                            Text(
                                                text = associationInfo.name,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = NavyDark
                                            )
                                            Text(
                                                text = associationInfo.motto,
                                                fontSize = 12.sp,
                                                color = TealPrimary,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                    }

                                    if (userRole == UserRole.ADMIN || userRole == UserRole.SECRETARY) {
                                        IconButton(
                                            onClick = { showEditAssociationDialog = true },
                                            modifier = Modifier.testTag("edit_association_info_btn")
                                        ) {
                                            Icon(Icons.Default.Edit, contentDescription = "تعديل بيانات الجمعية", tint = SleekBluePrimary)
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))
                                Divider(color = Color(0xFFF1F5F9))
                                Spacer(modifier = Modifier.height(10.dp))

                                InfoRow(icon = Icons.Default.Gavel, label = "الوضعية القانونية", value = associationInfo.registrationNumber)
                                InfoRow(icon = Icons.Default.VerifiedUser, label = "المعرف الضريبي", value = associationInfo.taxId)
                                InfoRow(icon = Icons.Default.AccountBalance, label = "الحساب البنكي", value = associationInfo.bankAccount)
                                InfoRow(icon = Icons.Default.LocationOn, label = "المقر الاجتماعي", value = associationInfo.headquarters)
                                InfoRow(icon = Icons.Default.Phone, label = "الهاتف", value = associationInfo.contactPhone)
                                InfoRow(icon = Icons.Default.Chat, label = "واتساب الجمعية (WhatsApp)", value = associationInfo.whatsappNumber)
                                InfoRow(icon = Icons.Default.Email, label = "البريد الإلكتروني", value = associationInfo.contactEmail)

                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = {
                                        val cleanNum = associationInfo.whatsappNumber.replace(Regex("[^0-9]"), "")
                                        val intlNum = if (cleanNum.startsWith("0")) "212" + cleanNum.substring(1) else cleanNum
                                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/$intlNum"))
                                        context.startActivity(intent)
                                    },
                                    modifier = Modifier.fillMaxWidth().testTag("open_whatsapp_btn"),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366))
                                ) {
                                    Icon(Icons.Default.Chat, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("مراسلة الجمعية عبر واتساب (${associationInfo.whatsappNumber})", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    // Executive Board List
                    item {
                        SectionHeader(title = "المكتب المسير وهيئة الإدارة (${associationInfo.currentMandate})")
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            associationInfo.executiveBoard.forEach { member ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    shape = RoundedCornerShape(12.dp),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(
                                                modifier = Modifier
                                                    .size(36.dp)
                                                    .clip(CircleShape)
                                                    .background(TealSurfaceLight),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = member.name.take(1),
                                                    fontWeight = FontWeight.Bold,
                                                    color = TealDark,
                                                    fontSize = 14.sp
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Column {
                                                Text(
                                                    text = member.name,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 13.sp,
                                                    color = NavyDark
                                                )
                                                Text(
                                                    text = member.roleTitle,
                                                    fontSize = 11.sp,
                                                    color = TealPrimary
                                                )
                                            }
                                        }
                                        Text(
                                            text = member.phone,
                                            fontSize = 10.sp,
                                            color = SlateLight
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Partners
                    item {
                        SectionHeader(title = "الشركاء والجهات الداعمة")
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                associationInfo.partners.forEach { partner ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("🤝", fontSize = 14.sp)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(partner, fontSize = 12.sp, color = NavyDark, fontWeight = FontWeight.Medium)
                                    }
                                }
                            }
                        }
                    }
                }

                2 -> {
                    // SECTION 2: Supervisor Space & Account Management
                    item {
                        // Admin / Supervisor Profile Management Card
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(46.dp)
                                                .clip(CircleShape)
                                                .background(SleekBlueContainer),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = SleekBluePrimary)
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = "بيانات حساب المشرف العام",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp,
                                                color = SleekTextDark
                                            )
                                            Text(
                                                text = userProfile.email,
                                                fontSize = 11.sp,
                                                color = SleekBluePrimary
                                            )
                                        }
                                    }

                                    Button(
                                        onClick = { showEditAdminDialog = true },
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = SleekBluePrimary),
                                        modifier = Modifier.testTag("edit_admin_profile_btn")
                                    ) {
                                        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("تعديل الحساب / كلمة المرور", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))
                                Divider(color = Color(0xFFF1F5F9))
                                Spacer(modifier = Modifier.height(8.dp))

                                InfoRow(icon = Icons.Default.Person, label = "الاسم الكامل", value = userProfile.fullName)
                                InfoRow(icon = Icons.Default.Phone, label = "الهاتف", value = userProfile.phone)
                                InfoRow(icon = Icons.Default.Badge, label = "البطاقة الوطنية (CIN)", value = userProfile.cin)
                                InfoRow(icon = Icons.Default.AssignmentInd, label = "الشارة الإدارية", value = userProfile.badgeNumber)
                            }
                        }
                    }

                    item {
                        // Digital Supervisor Badge Shortcut Card
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showBadgeDialog = true }
                                .testTag("digital_badge_card"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        brush = Brush.linearGradient(listOf(TealPrimary, AmberPrimary)),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .padding(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(48.dp)
                                                .clip(CircleShape)
                                                .background(Color.White),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Badge,
                                                contentDescription = null,
                                                tint = TealPrimary,
                                                modifier = Modifier.size(28.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(
                                                text = "البطاقة الرقمية للمؤطر",
                                                color = Color.White,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "${userProfile.fullName} (${userProfile.badgeNumber})",
                                                color = Color.White.copy(alpha = 0.9f),
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                    Icon(
                                        imageVector = Icons.Default.QrCode2,
                                        contentDescription = "عرض الرمز",
                                        tint = Color.White,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        SectionHeader(title = "التوجيهات والخطوات البيداغوجية للمؤطر الميداني")
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                associationInfo.supervisorGuidelines.forEachIndexed { i, g ->
                                    Row(verticalAlignment = Alignment.Top) {
                                        Box(
                                            modifier = Modifier
                                                .size(22.dp)
                                                .clip(CircleShape)
                                                .background(TealPrimary),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("${i + 1}", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(g, fontSize = 12.sp, color = NavyDark, lineHeight = 18.sp)
                                    }
                                }
                            }
                        }
                    }

                    item {
                        SectionHeader(title = "ميثاق وقواعد النظام الداخلي")
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                associationInfo.internalRules.forEach { rule ->
                                    Row(verticalAlignment = Alignment.Top) {
                                        Text("📌", fontSize = 12.sp)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(rule, fontSize = 12.sp, color = SlateMedium, lineHeight = 18.sp)
                                    }
                                }
                            }
                        }
                    }
                }

                3 -> {
                    // SECTION 3: User Guide & FAQ
                    item {
                        SectionHeader(title = "دليل الاستخدام التفاعلي الشامل")
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            GuideCard(
                                title = "1. كيفية تدبير الأنشطة والمشاريع",
                                content = "من تبويب 'الأنشطة'، يمكنك تصفية الأنشطة حسب الفئة أو الحالة. بالنقر على أي نشاط يمكنك الإطلاع على الموقع والجدولة الزمنية، متابعة مراحل الإنجاز (Milestones) وتأشير المكتمل منها، وتسجيل الحضور الميداني، والتعديل في أي وقت."
                            )
                            GuideCard(
                                title = "2. تسجيل وإدارة الحضور الفوري",
                                content = "داخل تفاصيل النشاط، اضغط على '+ تسجيل مشارك' لإضافة أي مستفيد أو مؤطر جديد. بنقرة واحدة على زر 'حاضر / غائب' يتم تدوين الحضور مع التوقيت الدقيق وتحديث إحصائيات لوحة التحكم آلياً."
                            )
                            GuideCard(
                                title = "3. إنشاء التقارير وتصديرها",
                                content = "من تبويب 'التقارير'، اضغط على زر الإضافة لإعداد تقرير نشاط أو تقرير مالي أو أدبي. يمكنك استخدام ميزة 'مشاركة التقرير' لإرسال نسخة منسقة فوراً عبر واتساب، البريد، أو حفظها."
                            )
                            GuideCard(
                                title = "4. تعديل الحساب والبيانات في أي لحظة",
                                content = "بصفتك المشرف العام، يمكنك تعديل بريدك الإلكتروني، رقم هاتفك، بطاقتك الوطنية، وكلمة المرور في أي لحظة من قسم 'فضاء المشرف'."
                            )
                            GuideCard(
                                title = "5. النسخ الاحتياطي والمزامنة السحابية",
                                content = "من قسم 'النسخ والأمان'، يمكنك الضغط على 'مزامنة سحابية فورية' أو تصدير واستيراد قاعدة البيانات كاملة كملف JSON لضمان أمان معلومات الجمعية وعدم فقدانها."
                            )
                        }
                    }

                    item {
                        SectionHeader(title = "الدعم الفني والتواصل التقني")
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = TealSurfaceLight),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.SupportAgent, contentDescription = null, tint = TealPrimary)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("مركز المساعدة والتحديثات الأمنية", fontWeight = FontWeight.Bold, color = TealDark, fontSize = 14.sp)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    "التطبيق مبرمج وفق أعلى معايير الأمان وحماية المعطيات ذات الطابع الشخصي، مع دعم تقني مستمر لفريق الجمعية.",
                                    fontSize = 12.sp,
                                    color = NavyDark
                                )
                            }
                        }
                    }
                }

                4 -> {
                    // SECTION 4: Cloud Backup & Security
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(44.dp)
                                                .clip(CircleShape)
                                                .background(TealSurfaceLight),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Default.CloudDone, contentDescription = null, tint = TealPrimary)
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text("النسخ الاحتياطي السحابي والمحلي", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyDark)
                                            Text("آخر حفظ: $lastBackupTime", fontSize = 11.sp, color = SlateLight)
                                        }
                                    }

                                    if (isCloudSyncing) {
                                        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = TealPrimary, strokeWidth = 2.dp)
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                Button(
                                    onClick = onTriggerCloudSync,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("trigger_cloud_sync_button"),
                                    colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                                    shape = RoundedCornerShape(12.dp),
                                    enabled = !isCloudSyncing
                                ) {
                                    Icon(Icons.Default.CloudSync, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(if (isCloudSyncing) "جارٍ المزامنة السحابية..." else "مزامنة سحابية فورية الآن")
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            scope.launch {
                                                backupJsonContent = onExportBackupJson()
                                                showBackupJsonDialog = true
                                            }
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("export_backup_button"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(Icons.Default.Upload, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("تصدير JSON", fontSize = 11.sp)
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            restoreJsonInput = ""
                                            showRestoreDialog = true
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("restore_backup_button"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("استرجاع نسخة", fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                    }

                    // Security & Role Permissions Management
                    item {
                        SectionHeader(title = "نظام الأمان والتحكم في الصلاحيات")
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("الصفة الحالية:", fontSize = 11.sp, color = SlateLight)
                                        Text(userRole.titleArabic, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TealDark)
                                    }
                                    Button(
                                        onClick = onOpenRoleSwitcher,
                                        colors = ButtonDefaults.buttonColors(containerColor = AmberPrimary),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Text("تبديل الدور ورمز PIN", color = NavyDark, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))
                                Divider(color = Color(0xFFF1F5F9))
                                Spacer(modifier = Modifier.height(10.dp))

                                Text("جدول الصلاحيات الممنوحة لهذه الصفة:", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyDark)
                                Spacer(modifier = Modifier.height(6.dp))

                                PermissionCheckRow("إضافة وتعديل وحذف الأنشطة والمشاريع", userRole.canManageActivities)
                                PermissionCheckRow("تسجيل وتأكيد الحضور الميداني", userRole.canTakeAttendance)
                                PermissionCheckRow("تدبير الميزانيات والمصاريف المالية", userRole.canManageFinances)
                                PermissionCheckRow("اعتماد ونشر التقارير الرسمية", userRole.canApproveReports)
                                PermissionCheckRow("إصدار وتعميم المذكرات الإدارية", userRole.canPublishAnnouncements)
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(60.dp))
            }
        }
    }

    // Digital Badge Modal
    if (showBadgeDialog) {
        DigitalSupervisorBadgeDialog(
            userProfile = userProfile,
            associationName = associationInfo.name,
            onDismiss = { showBadgeDialog = false }
        )
    }

    // Backup JSON Viewer Modal
    if (showBackupJsonDialog) {
        BackupJsonDialog(
            json = backupJsonContent,
            onDismiss = { showBackupJsonDialog = false },
            onCopy = {
                val clip = ClipData.newPlainText("Jamiyati Backup", backupJsonContent)
                (context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager).setPrimaryClip(clip)
            }
        )
    }

    // Restore Backup Modal
    if (showRestoreDialog) {
        RestoreBackupDialog(
            onDismiss = { showRestoreDialog = false },
            onRestore = { json ->
                onImportBackupJson(json)
                showRestoreDialog = false
            }
        )
    }

    // Approve User Dialog
    if (userToApprove != null) {
        ApproveUserDialog(
            user = userToApprove!!,
            onDismiss = { userToApprove = null },
            onConfirm = { assignedRole, badgeNumber ->
                onApproveUser(userToApprove!!.id, assignedRole, badgeNumber)
                userToApprove = null
            }
        )
    }

    // Reject User Dialog
    if (userToReject != null) {
        RejectUserDialog(
            user = userToReject!!,
            onDismiss = { userToReject = null },
            onConfirm = { reason ->
                onRejectUser(userToReject!!.id, reason)
                userToReject = null
            }
        )
    }

    // Edit Admin Profile Dialog
    if (showEditAdminDialog) {
        EditAdminProfileDialog(
            userProfile = userProfile,
            onDismiss = { showEditAdminDialog = false },
            onSave = { name, email, phone, cin, newPassword ->
                onUpdateAdminProfile?.invoke(name, email, phone, cin, newPassword)
                showEditAdminDialog = false
            }
        )
    }

    // Edit Association Info Dialog
    if (showEditAssociationDialog) {
        EditAssociationDialog(
            info = associationInfo,
            onDismiss = { showEditAssociationDialog = false },
            onSave = { updated ->
                onUpdateAssociationInfo?.invoke(updated)
                showEditAssociationDialog = false
            }
        )
    }
}

@Composable
fun EditAdminProfileDialog(
    userProfile: UserProfile,
    onDismiss: () -> Unit,
    onSave: (name: String, email: String, phone: String, cin: String, newPassword: String?) -> Unit
) {
    var name by remember { mutableStateOf(userProfile.fullName) }
    var email by remember { mutableStateOf(userProfile.email) }
    var phone by remember { mutableStateOf(userProfile.phone) }
    var cin by remember { mutableStateOf(userProfile.cin) }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var validationError by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "تعديل بيانات الحساب وكلمة المرور",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SleekTextDark
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "إغلاق")
                    }
                }

                Text(
                    text = "يمكنك تحديث البريد الإلكتروني، رقم الهاتف، أو تعيين كلمة مرور جديدة لحسابك في أي وقت.",
                    fontSize = 11.sp,
                    color = SleekTextSecondary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                if (validationError != null) {
                    Text(
                        text = validationError!!,
                        color = DangerRed,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("الاسم الكامل") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("edit_admin_name_input")
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("البريد الإلكتروني") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("edit_admin_email_input")
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("رقم الهاتف") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("edit_admin_phone_input")
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = cin,
                    onValueChange = { cin = it },
                    label = { Text("رقم البطاقة الوطنية (CIN)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("edit_admin_cin_input")
                )

                Spacer(modifier = Modifier.height(14.dp))
                Divider(color = Color(0xFFF1F5F9))
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "تغيير كلمة المرور (اختياري)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = SleekBluePrimary
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = newPassword,
                    onValueChange = { newPassword = it },
                    label = { Text("كلمة المرور الجديدة (اتركه فارغاً للإبقاء على الحالية)") },
                    placeholder = { Text("مثال: 123456") },
                    singleLine = true,
                    visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { showPassword = !showPassword }) {
                            Icon(if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility, contentDescription = null)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().testTag("edit_admin_new_pass_input")
                )

                if (newPassword.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = { Text("تأكيد كلمة المرور الجديدة") },
                        singleLine = true,
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth().testTag("edit_admin_confirm_pass_input")
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("إلغاء")
                    }

                    Button(
                        onClick = {
                            if (name.isBlank() || email.isBlank() || phone.isBlank()) {
                                validationError = "يرجى تعبئة الاسم والبريد الإلكتروني والهاتف."
                                return@Button
                            }
                            if (newPassword.isNotBlank() && newPassword != confirmPassword) {
                                validationError = "كلمة المرور وتأكيدها غير متطابقين."
                                return@Button
                            }
                            onSave(name, email, phone, cin, if (newPassword.isNotBlank()) newPassword else null)
                        },
                        modifier = Modifier.weight(1f).testTag("save_admin_profile_btn"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SleekBluePrimary)
                    ) {
                        Text("حفظ التعديلات", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun EditAssociationDialog(
    info: AssociationInfo,
    onDismiss: () -> Unit,
    onSave: (AssociationInfo) -> Unit
) {
    var name by remember { mutableStateOf(info.name) }
    var motto by remember { mutableStateOf(info.motto) }
    var regNum by remember { mutableStateOf(info.registrationNumber) }
    var taxId by remember { mutableStateOf(info.taxId) }
    var bankAccount by remember { mutableStateOf(info.bankAccount) }
    var headquarters by remember { mutableStateOf(info.headquarters) }
    var phone by remember { mutableStateOf(info.contactPhone) }
    var whatsapp by remember { mutableStateOf(info.whatsappNumber) }
    var email by remember { mutableStateOf(info.contactEmail) }
    var website by remember { mutableStateOf(info.website) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "تعديل هوية ومعلومات الجمعية",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SleekTextDark
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "إغلاق")
                    }
                }

                Text(
                    text = "تعديل المعطيات القانونية وبطاقة التواصل الخاصة بجمعية النجاح.",
                    fontSize = 11.sp,
                    color = SleekTextSecondary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("اسم الجمعية الرسمي") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = motto,
                    onValueChange = { motto = it },
                    label = { Text("شعار الجمعية") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = regNum,
                    onValueChange = { regNum = it },
                    label = { Text("الوضعية القانونية ورقم الإيداع") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = taxId,
                    onValueChange = { taxId = it },
                    label = { Text("المعرف الضريبي (IF / ICE)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = bankAccount,
                    onValueChange = { bankAccount = it },
                    label = { Text("الحساب البنكي (RIB)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = headquarters,
                    onValueChange = { headquarters = it },
                    label = { Text("المقر الاجتماعي") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("هواتف التواصل") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = whatsapp,
                    onValueChange = { whatsapp = it },
                    label = { Text("رقم واتساب الجمعية (WhatsApp)") },
                    placeholder = { Text("مثال: 0656230718") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("البريد الإلكتروني للجمعية") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = website,
                    onValueChange = { website = it },
                    label = { Text("الموقع الإلكتروني") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("إلغاء")
                    }

                    Button(
                        onClick = {
                            val updated = info.copy(
                                name = name.trim(),
                                motto = motto.trim(),
                                registrationNumber = regNum.trim(),
                                taxId = taxId.trim(),
                                bankAccount = bankAccount.trim(),
                                headquarters = headquarters.trim(),
                                contactPhone = phone.trim(),
                                whatsappNumber = whatsapp.trim(),
                                contactEmail = email.trim(),
                                website = website.trim()
                            )
                            onSave(updated)
                        },
                        modifier = Modifier.weight(1f).testTag("save_association_info_btn"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SleekBluePrimary)
                    ) {
                        Text("حفظ التعديلات", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = SlateLight, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "$label: ", fontSize = 11.sp, color = SlateLight)
        Text(text = value, fontSize = 11.sp, color = NavyDark, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun PermissionCheckRow(title: String, isAllowed: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(if (isAllowed) "✅" else "❌", fontSize = 11.sp)
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            fontSize = 11.sp,
            color = if (isAllowed) NavyDark else SlateLight,
            fontWeight = if (isAllowed) FontWeight.Medium else FontWeight.Normal
        )
    }
}

@Composable
private fun GuideCard(title: String, content: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TealDark)
            Spacer(modifier = Modifier.height(4.dp))
            Text(content, fontSize = 12.sp, color = SlateMedium, lineHeight = 18.sp)
        }
    }
}

@Composable
fun DigitalSupervisorBadgeDialog(
    userProfile: UserProfile,
    associationName: String,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("digital_badge_dialog"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Badge with Association Logo
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(TealPrimary)
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Image(
                            painter = painterResource(id = com.example.R.drawable.app_logo),
                            contentDescription = "شعار الجمعية",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .padding(2.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(horizontalAlignment = Alignment.Start) {
                            Text(associationName, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Text("بطاقة الاعتماد والتأطير الرقمية", color = AmberMedium, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Avatar / Photo Placeholder
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(TealSurfaceLight)
                        .border(3.dp, AmberPrimary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Badge, contentDescription = null, tint = TealPrimary, modifier = Modifier.size(44.dp))
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(userProfile.fullName, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = NavyDark)
                Text(userProfile.role.titleArabic, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = TealPrimary)
                Text(userProfile.assignedDepartment, fontSize = 11.sp, color = SlateLight)

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("رقم الشارة:", fontSize = 11.sp, color = SlateLight)
                            Text(userProfile.badgeNumber, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NavyDark)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("رقم البطاقة الوطنية (CIN):", fontSize = 11.sp, color = SlateLight)
                            Text(userProfile.cin, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NavyDark)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("الهاتف:", fontSize = 11.sp, color = SlateLight)
                            Text(userProfile.phone, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NavyDark)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("تاريخ الانخراط:", fontSize = 11.sp, color = SlateLight)
                            Text(userProfile.joinDate, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NavyDark)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Simulated QR Code
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF0F172A))
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.QrCode2, contentDescription = "QR Code", tint = Color.White, modifier = Modifier.fillMaxSize())
                }

                Text("رمز التحقق الرسمي من الاعتماد", fontSize = 10.sp, color = SlateLight, modifier = Modifier.padding(top = 4.dp))

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("إغلاق")
                }
            }
        }
    }
}

@Composable
fun BackupJsonDialog(
    json: String,
    onDismiss: () -> Unit,
    onCopy: () -> Unit
) {
    var copied by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("backup_json_dialog"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("تصدير النسخة الاحتياطية (JSON)", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = NavyDark)
                Spacer(modifier = Modifier.height(8.dp))
                Text("تحتوي هذه النسخة على كامل الأنشطة، التقارير، والمذكرات بصيغة مشفرة.", fontSize = 11.sp, color = SlateLight)
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = json,
                    onValueChange = {},
                    readOnly = true,
                    minLines = 6,
                    maxLines = 10,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = {
                            onCopy()
                            copied = true
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (copied) "تم النسخ!" else "نسخ النص", fontSize = 11.sp)
                    }
                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("تم")
                    }
                }
            }
        }
    }
}

@Composable
fun RestoreBackupDialog(
    onDismiss: () -> Unit,
    onRestore: (String) -> Unit
) {
    var input by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("restore_backup_dialog"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("استرجاع نسخة احتياطية", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = NavyDark)
                Spacer(modifier = Modifier.height(6.dp))
                Text("الصق محتوى ملف النسخة الاحتياطية (JSON) هنا لاستعادة البيانات:", fontSize = 11.sp, color = SlateLight)
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    placeholder = { Text("ألصق نص الـ JSON هنا...", fontSize = 11.sp) },
                    minLines = 5,
                    maxLines = 8,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                        Text("إلغاء")
                    }
                    Button(
                        onClick = {
                            if (input.isNotBlank()) {
                                onRestore(input)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("استرجاع الآن")
                    }
                }
            }
        }
    }
}

@Composable
fun MembersManagementSection(
    pendingUsers: List<UserAccountEntity>,
    approvedUsers: List<UserAccountEntity>,
    userRole: UserRole,
    onApproveClick: (UserAccountEntity) -> Unit,
    onRejectClick: (UserAccountEntity) -> Unit,
    onDeleteUser: (UserAccountEntity) -> Unit,
    onLogout: () -> Unit
) {
    var subTab by remember { mutableIntStateOf(0) } // 0: Pending, 1: Approved

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Management Header Banner
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(SleekBlueContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.HowToReg, contentDescription = null, tint = SleekBluePrimary)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "مركز تدبير العضوية والمصادقة",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekTextDark
                            )
                            Text(
                                text = "الموافقة على طلبات التسجيل واعتماد صفات الأعضاء",
                                fontSize = 11.sp,
                                color = SleekTextSecondary
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = onLogout,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = DangerRed),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DangerContainer)
                    ) {
                        Icon(Icons.Default.ExitToApp, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("خروج", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Sub-filter tabs (Pending vs Approved)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SleekBackground)
                        .padding(4.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { subTab = 0 },
                        color = if (subTab == 0) SleekBluePrimary else Color.Transparent,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "طلبات قيد المراجعة",
                                fontSize = 12.sp,
                                fontWeight = if (subTab == 0) FontWeight.Bold else FontWeight.Normal,
                                color = if (subTab == 0) Color.White else SleekTextDark
                            )
                            if (pendingUsers.isNotEmpty()) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(if (subTab == 0) Color.White else WarningOrange)
                                        .padding(horizontal = 6.dp, vertical = 1.dp)
                                ) {
                                    Text(
                                        text = "${pendingUsers.size}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (subTab == 0) SleekBluePrimary else Color.White
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { subTab = 1 },
                        color = if (subTab == 1) SleekBluePrimary else Color.Transparent,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "الأعضاء المعتمدون (${approvedUsers.size})",
                                fontSize = 12.sp,
                                fontWeight = if (subTab == 1) FontWeight.Bold else FontWeight.Normal,
                                color = if (subTab == 1) Color.White else SleekTextDark
                            )
                        }
                    }
                }
            }
        }

        if (subTab == 0) {
            // PENDING REQUESTS
            if (pendingUsers.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(40.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("لا توجد أي طلبات تسجيل معلقة", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SleekTextDark)
                        Text("تمت مراجعة والبت في كافة طلبات الانضمام للجمعية بنجاح.", fontSize = 11.sp, color = SleekTextSecondary, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            } else {
                pendingUsers.forEach { user ->
                    PendingUserItemCard(
                        user = user,
                        onApprove = { onApproveClick(user) },
                        onReject = { onRejectClick(user) }
                    )
                }
            }
        } else {
            // APPROVED MEMBERS
            if (approvedUsers.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Box(modifier = Modifier.padding(24.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("لا يوجد أعضاء مسجلون حالياً", fontSize = 12.sp, color = SleekTextSecondary)
                    }
                }
            } else {
                approvedUsers.forEach { member ->
                    ApprovedMemberItemCard(
                        member = member,
                        onDelete = { onDeleteUser(member) }
                    )
                }
            }
        }
    }
}

@Composable
fun PendingUserItemCard(
    user: UserAccountEntity,
    onApprove: () -> Unit,
    onReject: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, WarningOrange.copy(alpha = 0.3f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(WarningContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = user.fullName.take(1),
                            fontWeight = FontWeight.Bold,
                            color = WarningOrange,
                            fontSize = 16.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = user.fullName,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = SleekTextDark
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "الصفة المطلوبة: ",
                                fontSize = 11.sp,
                                color = SleekTextSecondary
                            )
                            Text(
                                text = user.requestedRole,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekBluePrimary
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(WarningContainer)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "طلب جديد ⏳",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = WarningOrange
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Divider(color = SleekBorderLight)
            Spacer(modifier = Modifier.height(10.dp))

            // Details grid
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("رقم البطاقة (CIN):", fontSize = 10.sp, color = SleekTextSecondary)
                    Text(user.cin, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = SleekTextDark)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("الهاتف:", fontSize = 10.sp, color = SleekTextSecondary)
                    Text(user.phone, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = SleekTextDark)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("تاريخ التسجيل:", fontSize = 10.sp, color = SleekTextSecondary)
                    Text(user.registrationDate, fontSize = 11.sp, color = SleekTextDark)
                }
            }

            if (user.motivationOrBio.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(SleekBackground)
                        .padding(8.dp)
                ) {
                    Text(
                        text = "الخبرة والدافع: ${user.motivationOrBio}",
                        fontSize = 11.sp,
                        color = SleekTextDark,
                        lineHeight = 15.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onReject,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = DangerRed),
                    border = androidx.compose.foundation.BorderStroke(1.dp, DangerContainer)
                ) {
                    Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("رفض الطلب", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }

                Button(
                    onClick = onApprove,
                    modifier = Modifier.weight(1.4f),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("موافقة واعتماد العضوية", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun ApprovedMemberItemCard(
    member: UserAccountEntity,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(SleekBlueContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = member.fullName.take(1),
                        fontWeight = FontWeight.Bold,
                        color = SleekBlueDark,
                        fontSize = 15.sp
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = member.fullName,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = SleekTextDark
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(
                                    when (member.approvedRole) {
                                        "ADMIN" -> DangerContainer
                                        "SUPERVISOR" -> SleekPurpleContainer
                                        else -> SuccessContainer
                                    }
                                )
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = when (member.approvedRole) {
                                    "ADMIN" -> "إدارة"
                                    "SUPERVISOR" -> "مؤطر"
                                    "TREASURER" -> "أمين المال"
                                    "SECRETARY" -> "كاتب عام"
                                    else -> "عضو معتمد"
                                },
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = when (member.approvedRole) {
                                    "ADMIN" -> DangerRed
                                    "SUPERVISOR" -> SleekPurpleDark
                                    else -> SuccessGreen
                                }
                            )
                        }
                    }
                    Text(
                        text = "البطاقة: ${member.badgeNumber.ifBlank { member.cin }} • ${member.phone}",
                        fontSize = 11.sp,
                        color = SleekTextSecondary
                    )
                }
            }

            if (member.approvedRole != "ADMIN") {
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "حذف", tint = SleekTextSecondary, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
fun ApproveUserDialog(
    user: UserAccountEntity,
    onDismiss: () -> Unit,
    onConfirm: (role: String, badgeNumber: String) -> Unit
) {
    var assignedRole by remember { mutableStateOf("SUPERVISOR") }
    var badgeNumber by remember { mutableStateOf("ARECC-${user.cin.takeLast(4)}") }

    val roleOptions = listOf(
        "SUPERVISOR" to "مؤطر تربوي وتخييم",
        "MEMBER" to "عضو منخرط رسمي",
        "SECRETARY" to "الكاتب العام / مساعد",
        "TREASURER" to "أمين المال / محاسب",
        "ADMIN" to "مسير إداري (مشرف)"
    )

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "المصادقة على طلب الانضمام",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = SleekTextDark
                )
                Text(
                    text = "العضو: ${user.fullName} (${user.cin})",
                    fontSize = 12.sp,
                    color = SleekBluePrimary,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 2.dp, bottom = 14.dp)
                )

                Text("اختر الصلاحية والصفة الرسمية المعتمدة:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = SleekTextDark)
                Spacer(modifier = Modifier.height(6.dp))

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    roleOptions.forEach { (code, title) ->
                        val isSelected = assignedRole == code
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { assignedRole = code },
                            color = if (isSelected) SleekBluePrimary else SleekBackground,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = title,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                fontSize = 11.sp,
                                color = if (isSelected) Color.White else SleekTextDark,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = badgeNumber,
                    onValueChange = { badgeNumber = it },
                    label = { Text("رقم الشارة أو بطاقة العضوية", fontSize = 11.sp) },
                    placeholder = { Text("ARECC-2026-...", fontSize = 11.sp) },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                        Text("إلغاء")
                    }
                    Button(
                        onClick = { onConfirm(assignedRole, badgeNumber) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                    ) {
                        Text("تأكيد الاعتماد", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun RejectUserDialog(
    user: UserAccountEntity,
    onDismiss: () -> Unit,
    onConfirm: (reason: String) -> Unit
) {
    var reason by remember { mutableStateOf("الطلب غير مستوف للشروط أو المعلومات ناقصة.") }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "رفض طلب التسجيل",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = DangerRed
                )
                Text(
                    text = "طلب العضو: ${user.fullName}",
                    fontSize = 12.sp,
                    color = SleekTextSecondary,
                    modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
                )

                OutlinedTextField(
                    value = reason,
                    onValueChange = { reason = it },
                    label = { Text("سبب الرفض (سيظهر للمستخدم)", fontSize = 11.sp) },
                    minLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                        Text("إلغاء")
                    }
                    Button(
                        onClick = { onConfirm(reason) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = DangerRed)
                    ) {
                        Text("تأكيد الرفض", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

