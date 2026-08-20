package com.example.ui.screens

import android.content.Context
import android.content.Intent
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.entity.ReportEntity
import com.example.data.model.UserRole
import com.example.data.repository.AssociationDashboardStats
import com.example.ui.components.EmptyStateWidget
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberPrimary
import com.example.ui.theme.DangerRed
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoContainer
import com.example.ui.theme.NavyDark
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMedium
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TealDark
import com.example.ui.theme.TealLight
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealSurfaceLight

@Composable
fun ReportsScreen(
    reports: List<ReportEntity>,
    stats: AssociationDashboardStats,
    userRole: UserRole,
    onAddReportClick: () -> Unit,
    onDeleteReportClick: (ReportEntity) -> Unit
) {
    val context = LocalContext.current
    var selectedTypeFilter by remember { mutableStateOf("الكل") }
    var viewingReport by remember { mutableStateOf<ReportEntity?>(null) }
    var showCreateReportDialog by remember { mutableStateOf(false) }

    val reportTypes = listOf("الكل", "تقرير أدبي", "تقرير مالي", "تقرير نشاط", "تقرير دوري تقييمي")
    val filteredReports = if (selectedTypeFilter == "الكل") reports else reports.filter { it.reportType == selectedTypeFilter }

    Box(modifier = Modifier.fillMaxSize().testTag("reports_screen")) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(4.dp))
                // Financial & Reports Summary Banner
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "الحصيلة المالية والتقارير الدورية",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = NavyDark
                            )
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(TealSurfaceLight)
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "${reports.size} تقرير معتمد",
                                    fontSize = 11.sp,
                                    color = TealPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Card(
                                modifier = Modifier.weight(1f),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FDF4)),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text("إجمالي الميزانية المرصودة", fontSize = 10.sp, color = SuccessGreen)
                                    Text(
                                        "${stats.totalBudgetAllocated.toInt()} د.م",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SuccessGreen
                                    )
                                }
                            }
                            Card(
                                modifier = Modifier.weight(1f),
                                colors = CardDefaults.cardColors(containerColor = AmberContainer),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text("إجمالي المصاريف المنجزة", fontSize = 10.sp, color = AmberPrimary)
                                    Text(
                                        "${stats.totalBudgetSpent.toInt()} د.م",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = AmberPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Filter Tabs
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    reportTypes.forEach { type ->
                        val isSel = type == selectedTypeFilter
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { selectedTypeFilter = type },
                            color = if (isSel) TealPrimary else Color(0xFFF1F5F9),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = type,
                                color = if (isSel) Color.White else SlateMedium,
                                fontSize = 11.sp,
                                fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }

            if (filteredReports.isEmpty()) {
                item {
                    EmptyStateWidget(
                        title = "لا توجد تقارير في هذا القسم",
                        description = "يمكنك إنشاء تقرير نشاط أو تقرير مالي أو أدبي بالضغط على زر الإضافة.",
                        icon = Icons.Default.Description,
                        actionLabel = if (userRole.canApproveReports || userRole == UserRole.SUPERVISOR) "+ إنشاء تقرير جديد" else null,
                        onActionClick = onAddReportClick
                    )
                }
            } else {
                items(filteredReports, key = { it.id }) { report ->
                    ReportCardItem(
                        report = report,
                        userRole = userRole,
                        onView = { viewingReport = report },
                        onShare = { shareReportAsText(context, report) },
                        onDelete = { onDeleteReportClick(report) }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Add Report FAB
        if (userRole.canApproveReports || userRole == UserRole.SUPERVISOR || userRole == UserRole.SECRETARY || userRole == UserRole.TREASURER) {
            FloatingActionButton(
                onClick = onAddReportClick,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .testTag("add_report_fab"),
                containerColor = TealPrimary,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "إضافة تقرير")
            }
        }
    }

    // View Report Modal
    if (viewingReport != null) {
        ReportPreviewDialog(
            report = viewingReport!!,
            onDismiss = { viewingReport = null },
            onShare = { shareReportAsText(context, viewingReport!!) }
        )
    }
}

@Composable
fun ReportCardItem(
    report: ReportEntity,
    userRole: UserRole,
    onView: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit
) {
    val typeColor = when (report.reportType) {
        "تقرير مالي" -> AmberPrimary
        "تقرير أدبي" -> InfoBlue
        "تقرير نشاط" -> SuccessGreen
        else -> TealPrimary
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onView() }
            .testTag("report_card_${report.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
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
                            .clip(RoundedCornerShape(8.dp))
                            .background(typeColor.copy(alpha = 0.15f))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = report.reportType,
                            color = typeColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(SuccessContainer)
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = report.status,
                            color = SuccessGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onShare, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.Share, contentDescription = "مشاركة", tint = SlateLight, modifier = Modifier.size(16.dp))
                    }
                    if (userRole.canApproveReports) {
                        IconButton(onClick = onDelete, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Default.DeleteOutline, contentDescription = "حذف", tint = DangerRed.copy(alpha = 0.7f), modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = report.title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = NavyDark
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = report.content,
                fontSize = 12.sp,
                color = SlateMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(10.dp))
            Divider(color = Color(0xFFF1F5F9))
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = SlateLight,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = report.authorName,
                        fontSize = 11.sp,
                        color = SlateMedium
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        tint = SlateLight,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = report.dateString,
                        fontSize = 11.sp,
                        color = SlateLight
                    )
                }
            }
        }
    }
}

@Composable
fun ReportPreviewDialog(
    report: ReportEntity,
    onDismiss: () -> Unit,
    onShare: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .testTag("report_preview_dialog"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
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
                    Text(
                        text = "معاينة التقرير الرسمي",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = NavyDark
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "إغلاق")
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = report.title,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NavyDark
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "النوع: ${report.reportType} (${report.period})",
                                        fontSize = 11.sp,
                                        color = TealPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "التاريخ: ${report.dateString}",
                                        fontSize = 11.sp,
                                        color = SlateMedium
                                    )
                                }
                                Text(
                                    text = "المعد: ${report.authorName}",
                                    fontSize = 11.sp,
                                    color = SlateLight
                                )
                            }
                        }
                    }

                    item {
                        Text(
                            text = "مضمون التقرير والحصيلة:",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = NavyDark
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = report.content,
                            fontSize = 12.sp,
                            color = SlateMedium,
                            lineHeight = 18.sp
                        )
                    }

                    if (report.financialSummary.isNotBlank()) {
                        item {
                            Text(
                                text = "الملخص المالي:",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = NavyDark
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = AmberContainer),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = report.financialSummary,
                                    fontSize = 12.sp,
                                    color = NavyDark,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }

                    if (report.recommendations.isNotBlank()) {
                        item {
                            Text(
                                text = "التوصيات والملاحظات المستقبلية:",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = NavyDark
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = report.recommendations,
                                fontSize = 12.sp,
                                color = SlateMedium,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onShare,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("مشاركة التقرير")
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
fun CreateReportDialog(
    userRole: UserRole,
    authorName: String,
    onDismiss: () -> Unit,
    onSave: (ReportEntity) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var reportType by remember { mutableStateOf("تقرير نشاط") }
    var period by remember { mutableStateOf("شهري") }
    var content by remember { mutableStateOf("") }
    var financialSummary by remember { mutableStateOf("") }
    var recommendations by remember { mutableStateOf("") }
    var dateString by remember { mutableStateOf("2026-08-20") }

    val types = listOf("تقرير نشاط", "تقرير أدبي", "تقرير مالي", "تقرير دوري تقييمي")
    val periods = listOf("شهري", "فصلي", "سنوي", "خاص")

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .testTag("create_report_dialog"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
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
                    Text(
                        text = "إعداد تقرير دوري جديد",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = NavyDark
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "إغلاق")
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        OutlinedTextField(
                            value = title,
                            onValueChange = { title = it },
                            label = { Text("عنوان التقرير *") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        Text("نوع التقرير:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SlateMedium)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            types.forEach { t ->
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { reportType = t },
                                    color = if (t == reportType) TealPrimary else Color(0xFFF1F5F9),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = t,
                                        color = if (t == reportType) Color.White else SlateMedium,
                                        fontSize = 10.sp,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        OutlinedTextField(
                            value = content,
                            onValueChange = { content = it },
                            label = { Text("مضمون التقرير وحصيلة الإنجازات *") },
                            minLines = 3,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = financialSummary,
                            onValueChange = { financialSummary = it },
                            label = { Text("الملخص المالي والمصاريف (إن وجد)") },
                            minLines = 2,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = recommendations,
                            onValueChange = { recommendations = it },
                            label = { Text("الملاحظات والتوصيات المستقبلية") },
                            minLines = 2,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                        Text("إلغاء")
                    }
                    Button(
                        onClick = {
                            if (title.isNotBlank() && content.isNotBlank()) {
                                val rep = ReportEntity(
                                    title = title.trim(),
                                    reportType = reportType,
                                    period = period,
                                    authorName = authorName,
                                    authorRole = userRole.titleArabic,
                                    content = content.trim(),
                                    financialSummary = financialSummary.trim(),
                                    recommendations = recommendations.trim(),
                                    dateString = dateString,
                                    status = "معتمد"
                                )
                                onSave(rep)
                                onDismiss()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        modifier = Modifier.weight(1f).testTag("save_report_button")
                    ) {
                        Text("حفظ التقرير")
                    }
                }
            }
        }
    }
}

private fun shareReportAsText(context: Context, report: ReportEntity) {
    val shareBody = """
        📑 ${report.title}
        ━━━━━━━━━━━━━━━━━━━━
        📌 النوع: ${report.reportType} (${report.period})
        👤 المعد: ${report.authorName} (${report.authorRole})
        📅 التاريخ: ${report.dateString}
        
        📝 مضمون وحصيلة التقرير:
        ${report.content}
        
        💰 الحصيلة المالية:
        ${if (report.financialSummary.isNotBlank()) report.financialSummary else "لا توجد تفاصيل مالية خاصة."}
        
        💡 التوصيات:
        ${if (report.recommendations.isNotBlank()) report.recommendations else "الاستمرار وفق الخطة المعتمدة."}
        
        — صادر عن تطبيق جمعيتي لتدبير الأنشطة والجمعيات —
    """.trimIndent()

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, report.title)
        putExtra(Intent.EXTRA_TEXT, shareBody)
    }
    context.startActivity(Intent.createChooser(intent, "مشاركة التقرير عبر:"))
}
