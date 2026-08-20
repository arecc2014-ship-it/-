package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Chat
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.entity.ActivityEntity
import com.example.data.entity.AnnouncementEntity
import com.example.data.model.UserRole
import com.example.data.repository.AssociationDashboardStats
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatMetricCard
import com.example.ui.components.StatusBadge
import com.example.ui.theme.AmberMedium
import com.example.ui.theme.AmberPrimary
import com.example.ui.theme.DangerRed
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.NavyDark
import com.example.ui.theme.SleekBackground
import com.example.ui.theme.SleekBlueContainer
import com.example.ui.theme.SleekBlueDark
import com.example.ui.theme.SleekBluePrimary
import com.example.ui.theme.SleekBorderLight
import com.example.ui.theme.SleekPurpleContainer
import com.example.ui.theme.SleekPurpleDark
import com.example.ui.theme.SleekTextDark
import com.example.ui.theme.SleekTextSecondary
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMedium
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TealDark
import com.example.ui.theme.TealLight
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealSurfaceLight

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardScreen(
    stats: AssociationDashboardStats,
    activities: List<ActivityEntity>,
    announcements: List<AnnouncementEntity>,
    userRole: UserRole,
    onNavigateToActivities: () -> Unit,
    onNavigateToReports: () -> Unit,
    onNavigateToComms: () -> Unit,
    onSelectActivity: (ActivityEntity) -> Unit,
    onAddNewActivity: () -> Unit
) {
    val nextActivity = activities.firstOrNull { it.status != "مكتمل" }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .testTag("dashboard_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(4.dp))
            // Sleek Interface Hero Progress Overview Card (bg-[#D1E1FF] with #001D49 text)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("hero_overview_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = SleekBlueContainer),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "سير العمل والإنجاز اللحظي",
                                color = SleekBlueDark.copy(alpha = 0.8f),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${stats.completionPercentage}%",
                                color = SleekBlueDark,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = (-0.5).sp
                            )
                            Text(
                                text = "+12% عن الشهر الماضي • موسم 2026",
                                color = SleekBlueDark.copy(alpha = 0.85f),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        // Circular Progress Indicator inside Hero
                        Box(
                            modifier = Modifier.size(72.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                progress = { 1f },
                                modifier = Modifier.fillMaxSize(),
                                color = Color.White.copy(alpha = 0.6f),
                                strokeWidth = 7.dp
                            )
                            CircularProgressIndicator(
                                progress = { (stats.completionPercentage / 100f).coerceIn(0.05f, 1f) },
                                modifier = Modifier.fillMaxSize(),
                                color = SleekBluePrimary,
                                strokeWidth = 7.dp,
                                strokeCap = StrokeCap.Round
                            )
                            Icon(
                                imageVector = Icons.Default.TrendingUp,
                                contentDescription = null,
                                tint = SleekBlueDark,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Sleek Mini Stats row
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White.copy(alpha = 0.65f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            HeroMiniStat(
                                label = "المشاريع والأنشطة",
                                value = "${stats.totalActivities}",
                                subtitle = "${stats.inProgressActivities} قيد التنفيذ"
                            )
                            HeroMiniStat(
                                label = "المستفيدون",
                                value = "${stats.totalBeneficiariesTarget}",
                                subtitle = "${stats.totalActualAttendees} حضور فعلي"
                            )
                            HeroMiniStat(
                                label = "الميزانية المصروفة",
                                value = "${stats.totalBudgetSpent.toInt()} د.م",
                                subtitle = "من ${stats.totalBudgetAllocated.toInt()} د.م"
                            )
                        }
                    }
                }
            }
        }

        // Live Metric Cards Grid
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                SectionHeader(
                    title = "المؤشرات الإحصائية العامة",
                    subtitle = "بيانات تفصيلية ومحدثة آلياً"
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatMetricCard(
                        title = "الأنشطة النشطة",
                        value = "${stats.inProgressActivities}",
                        subtitle = "من إجمالي ${stats.totalActivities} نشاط",
                        icon = Icons.Default.TrendingUp,
                        accentColor = SleekBluePrimary,
                        modifier = Modifier.weight(1f)
                    )
                    StatMetricCard(
                        title = "الأنشطة المكتملة",
                        value = "${stats.completedActivities}",
                        subtitle = "تم توثيقها بالكامل",
                        icon = Icons.Default.CheckCircle,
                        accentColor = SuccessGreen,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatMetricCard(
                        title = "هيئة التأطير",
                        value = "${stats.activeSupervisorsCount}",
                        subtitle = "مؤطر معتمد بالجمعية",
                        icon = Icons.Default.Groups,
                        accentColor = SleekPurpleDark,
                        modifier = Modifier.weight(1f)
                    )
                    StatMetricCard(
                        title = "التقارير المعتمدة",
                        value = "${stats.totalReportsCount}",
                        subtitle = "أدبية، مالية ونوعية",
                        icon = Icons.Default.Assignment,
                        accentColor = AmberPrimary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Next Upcoming Activity Banner
        if (nextActivity != null) {
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    SectionHeader(
                        title = "النشاط القادم الأقرب",
                        subtitle = "جاهز للمتابعة والتأطير الميداني",
                        actionText = "عرض التفاصيل",
                        onActionClick = { onSelectActivity(nextActivity) }
                    )

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectActivity(nextActivity) }
                            .testTag("next_activity_card"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                StatusBadge(status = nextActivity.status)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.CalendarMonth,
                                        contentDescription = null,
                                        tint = SleekBluePrimary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = nextActivity.startDate,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SleekTextDark
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = nextActivity.title,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekTextDark
                            )
                            Text(
                                text = nextActivity.projectTitle,
                                fontSize = 12.sp,
                                color = SleekBluePrimary,
                                fontWeight = FontWeight.SemiBold
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = SleekTextSecondary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = nextActivity.location,
                                        fontSize = 11.sp,
                                        color = SlateMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        tint = SleekTextSecondary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "المشرف: ${nextActivity.leadSupervisorName}",
                                        fontSize = 11.sp,
                                        color = SlateMedium
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                Button(
                                    onClick = { onSelectActivity(nextActivity) },
                                    colors = ButtonDefaults.buttonColors(containerColor = SleekBluePrimary),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("سجل الحضور والمراحل", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quick Shortcuts Row
        item {
            val context = LocalContext.current
            Column(modifier = Modifier.fillMaxWidth()) {
                SectionHeader(title = "إجراءات واختصارات سريعة")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuickActionCard(
                        title = "إضافة نشاط",
                        icon = Icons.Default.AddCircleOutline,
                        color = SleekBluePrimary,
                        modifier = Modifier.weight(1f),
                        onClick = onAddNewActivity
                    )
                    QuickActionCard(
                        title = "التقارير",
                        icon = Icons.Default.Assignment,
                        color = InfoBlue,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToReports
                    )
                    QuickActionCard(
                        title = "المذكرات",
                        icon = Icons.Default.Campaign,
                        color = AmberPrimary,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToComms
                    )
                    QuickActionCard(
                        title = "واتساب الجمعية",
                        icon = Icons.Default.Chat,
                        color = Color(0xFF25D366),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/212656230718"))
                            context.startActivity(intent)
                        }
                    )
                }
            }
        }

        // Recent Official Announcements
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                SectionHeader(
                    title = "آخر المذكرات والإعلانات الإدارية",
                    actionText = "سبورة الإعلانات",
                    onActionClick = onNavigateToComms
                )

                if (announcements.isEmpty()) {
                    Text(
                        text = "لا توجد مذكرات جديدة حالياً.",
                        fontSize = 12.sp,
                        color = SleekTextSecondary
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        announcements.take(2).forEach { item ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (item.isUrgent) Color(0xFFFFF7ED) else Color.White
                                ),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (item.isUrgent) Color(0xFFFFEDD5) else SleekBorderLight
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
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
                                                    Text("عاجل", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                                }
                                                Spacer(modifier = Modifier.width(6.dp))
                                            }
                                            Text(
                                                text = item.type,
                                                fontSize = 11.sp,
                                                color = if (item.isUrgent) DangerRed else SleekBluePrimary,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Text(
                                            text = item.dateString,
                                            fontSize = 11.sp,
                                            color = SleekTextSecondary
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = item.title,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SleekTextDark
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = item.content,
                                        fontSize = 12.sp,
                                        color = SlateMedium,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun HeroMiniStat(
    label: String,
    value: String,
    subtitle: String
) {
    Column {
        Text(
            text = label,
            color = SleekBlueDark.copy(alpha = 0.7f),
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            color = SleekBlueDark,
            fontSize = 15.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = subtitle,
            color = SleekBluePrimary,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = SleekTextDark
            )
        }
    }
}
