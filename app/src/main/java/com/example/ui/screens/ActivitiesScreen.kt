package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.entity.ActivityEntity
import com.example.data.entity.AttendeeEntity
import com.example.data.model.UserRole
import com.example.ui.components.CategoryChip
import com.example.ui.components.EmptyStateWidget
import com.example.ui.components.StatusBadge
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberPrimary
import com.example.ui.theme.DangerRed
import com.example.ui.theme.NavyDark
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMedium
import com.example.ui.theme.SuccessContainer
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
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TealDark
import com.example.ui.theme.TealLight
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealSurfaceLight
import com.example.ui.theme.WarningOrange

@Composable
fun ActivitiesScreen(
    activities: List<ActivityEntity>,
    userRole: UserRole,
    selectedCategory: String,
    onSelectCategory: (String) -> Unit,
    selectedStatus: String,
    onSelectStatus: (String) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onSelectActivity: (ActivityEntity) -> Unit,
    onAddActivityClick: () -> Unit,
    onEditActivityClick: (ActivityEntity) -> Unit,
    onDeleteActivityClick: (ActivityEntity) -> Unit
) {
    val categories = listOf("الكل", "تربوي", "اجتماعي", "تكويني", "ثقافي", "رياضي", "بيئي", "تنموي")
    val statuses = listOf("الكل", "قيد الإنجاز", "قيد التخطيط", "مكتمل", "مؤجل")

    Box(modifier = Modifier.fillMaxSize().testTag("activities_screen")) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("activity_search_field"),
                placeholder = { Text("ابحث عن نشاط، مشروع، مؤطر، أو موقع...", fontSize = 12.sp, color = SleekTextSecondary) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = SleekTextSecondary
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(Icons.Default.Close, contentDescription = "مسح", tint = SleekTextSecondary)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = SleekBluePrimary,
                    unfocusedBorderColor = SleekBorderLight
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Categories Filter Scroll
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { cat ->
                    CategoryChip(
                        category = cat,
                        isSelected = cat == selectedCategory,
                        onClick = { onSelectCategory(cat) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Status Filter Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                statuses.forEach { stat ->
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelectStatus(stat) }
                            .testTag("status_chip_$stat"),
                        color = if (stat == selectedStatus) SleekPurpleContainer else Color.White,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (stat == selectedStatus) SleekPurpleDark.copy(alpha = 0.2f) else SleekBorderLight
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = stat,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            fontSize = 11.sp,
                            color = if (stat == selectedStatus) SleekPurpleDark else SleekTextSecondary,
                            fontWeight = if (stat == selectedStatus) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (activities.isEmpty()) {
                EmptyStateWidget(
                    title = "لا توجد أنشطة مطابقة",
                    description = "جرب تغيير معايير البحث أو تصفية الفئات، أو أضف نشاطاً جديداً.",
                    icon = Icons.Default.Assignment,
                    actionLabel = if (userRole.canManageActivities) "إضافة نشاط جديد" else null,
                    onActionClick = onAddActivityClick
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(activities, key = { it.id }) { act ->
                        ActivityItemCard(
                            activity = act,
                            userRole = userRole,
                            onClick = { onSelectActivity(act) },
                            onEdit = { onEditActivityClick(act) },
                            onDelete = { onDeleteActivityClick(act) }
                        )
                    }
                    item {
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }
        }

        // Floating Action Button to Add Activity
        if (userRole.canManageActivities) {
            FloatingActionButton(
                onClick = onAddActivityClick,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .testTag("add_activity_fab"),
                containerColor = SleekBluePrimary,
                contentColor = Color.White,
                shape = RoundedCornerShape(18.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "إضافة نشاط جديد")
            }
        }
    }
}

@Composable
fun ActivityItemCard(
    activity: ActivityEntity,
    userRole: UserRole,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    // Calculate milestones progress
    val milestoneList = if (activity.milestonesRaw.isNotBlank()) {
        activity.milestonesRaw.split(",").mapNotNull {
            val p = it.split(":")
            if (p.size == 2) Pair(p[0], p[1] == "1") else null
        }
    } else emptyList()

    val completedMilestones = milestoneList.count { it.second }
    val totalMilestones = milestoneList.size
    val progressFloat = if (totalMilestones > 0) completedMilestones.toFloat() / totalMilestones else 0f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("activity_card_${activity.id}"),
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
            // Header: Category, Status, Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(SleekBlueContainer.copy(alpha = 0.5f))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = activity.category,
                            color = SleekBlueDark,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    StatusBadge(status = activity.status)
                }

                if (userRole.canManageActivities) {
                    Row {
                        IconButton(
                            onClick = onEdit,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "تعديل",
                                tint = SleekTextSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        IconButton(
                            onClick = onDelete,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.DeleteOutline,
                                contentDescription = "حذف",
                                tint = DangerRed.copy(alpha = 0.7f),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Title & Project
            Text(
                text = activity.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = SleekTextDark
            )
            if (activity.projectTitle.isNotBlank()) {
                Text(
                    text = "مشروع: ${activity.projectTitle}",
                    fontSize = 12.sp,
                    color = SleekBluePrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Description preview
            Text(
                text = activity.description,
                fontSize = 12.sp,
                color = SlateMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Milestones progress
            if (totalMilestones > 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "مراحل الإنجاز ($completedMilestones من $totalMilestones)",
                        fontSize = 11.sp,
                        color = SlateLight,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "${(progressFloat * 100).toInt()}%",
                        fontSize = 11.sp,
                        color = TealPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { progressFloat },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = TealPrimary,
                    trackColor = Color(0xFFF1F5F9)
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            // Info row: Location, Date, Supervisor
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = SlateLight,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = activity.location,
                        fontSize = 11.sp,
                        color = SlateMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        tint = SlateLight,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = activity.startDate,
                        fontSize = 11.sp,
                        color = SlateMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Divider(color = Color(0xFFF1F5F9))
            Spacer(modifier = Modifier.height(10.dp))

            // Footer: Attendance & Lead Supervisor
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = TealPrimary,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "المؤطر: ${activity.leadSupervisorName}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = NavyDark
                    )
                }

                Surface(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)),
                    color = SuccessContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Groups,
                            contentDescription = null,
                            tint = SuccessGreen,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${activity.actualAttendeesCount} / ${activity.targetBeneficiariesCount} مستفيد",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = SuccessGreen
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ActivityDetailDialog(
    activity: ActivityEntity,
    attendees: List<AttendeeEntity>,
    userRole: UserRole,
    onDismiss: () -> Unit,
    onToggleMilestone: (Int) -> Unit,
    onToggleAttendee: (AttendeeEntity) -> Unit,
    onAddAttendee: (name: String, role: String, phone: String) -> Unit,
    onEditActivity: () -> Unit
) {
    var showAddAttendeeSheet by remember { mutableStateOf(false) }
    var newAttendeeName by remember { mutableStateOf("") }
    var newAttendeeRole by remember { mutableStateOf("مستفيد") }
    var newAttendeePhone by remember { mutableStateOf("") }

    val milestoneList = if (activity.milestonesRaw.isNotBlank()) {
        activity.milestonesRaw.split(",").mapNotNull {
            val p = it.split(":")
            if (p.size == 2) Pair(p[0], p[1] == "1") else null
        }
    } else emptyList()

    val presentCount = attendees.count { it.isPresent }
    val absentCount = attendees.size - presentCount

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
                .testTag("activity_detail_dialog"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Top header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        StatusBadge(status = activity.status)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = activity.category,
                            color = TealPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "إغلاق")
                    }
                }

                Text(
                    text = activity.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = NavyDark
                )
                if (activity.projectTitle.isNotBlank()) {
                    Text(
                        text = "ضمن ${activity.projectTitle}",
                        fontSize = 12.sp,
                        color = SlateMedium
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        // Details block
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = activity.description,
                                    fontSize = 12.sp,
                                    color = SlateMedium
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "📍 ${activity.location}",
                                        fontSize = 11.sp,
                                        color = NavyDark,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        text = "📅 ${activity.startDate} (${activity.time})",
                                        fontSize = 11.sp,
                                        color = NavyDark,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "👤 المشرف: ${activity.leadSupervisorName}",
                                        fontSize = 11.sp,
                                        color = TealPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "💰 الميزانية: ${activity.budgetSpent.toInt()} / ${activity.budgetAllocated.toInt()} د.م",
                                        fontSize = 11.sp,
                                        color = AmberPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // Milestones Checklist
                    if (milestoneList.isNotEmpty()) {
                        item {
                            Text(
                                text = "مراحل ومهام التنفيذ الميداني:",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = NavyDark
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                milestoneList.forEachIndexed { index, (title, isDone) ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isDone) SuccessContainer else Color(0xFFF8FAFC))
                                            .clickable(enabled = userRole.canManageActivities || userRole == UserRole.SUPERVISOR) {
                                                onToggleMilestone(index)
                                            }
                                            .padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = if (isDone) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                                            contentDescription = null,
                                            tint = if (isDone) SuccessGreen else SlateLight,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = title,
                                            fontSize = 12.sp,
                                            fontWeight = if (isDone) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isDone) SuccessGreen else NavyDark
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Attendance Section
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "سجل الحضور والتأطير:",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NavyDark
                                )
                                Text(
                                    text = "الحاضرون: $presentCount | الغائبون: $absentCount",
                                    fontSize = 11.sp,
                                    color = SlateLight
                                )
                            }

                            if (userRole.canTakeAttendance || userRole.canManageActivities) {
                                TextButton(
                                    onClick = { showAddAttendeeSheet = true },
                                    modifier = Modifier.testTag("add_attendee_button")
                                ) {
                                    Icon(Icons.Default.PersonAdd, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("+ تسجيل مشارك", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        if (attendees.isEmpty()) {
                            Text(
                                text = "لا يوجد مشاركون مسجلون في لائحة هذا النشاط حتى الآن.",
                                fontSize = 11.sp,
                                color = SlateLight,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                attendees.forEach { att ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(if (att.isPresent) Color(0xFFF0FDF4) else Color(0xFFFEF2F2))
                                            .padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(
                                                modifier = Modifier
                                                    .size(28.dp)
                                                    .clip(CircleShape)
                                                    .background(if (att.isPresent) SuccessGreen else DangerRed),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = att.fullName.take(1),
                                                    color = Color.White,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Column {
                                                Text(
                                                    text = att.fullName,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = NavyDark
                                                )
                                                Text(
                                                    text = "${att.roleType} - ${att.phone}",
                                                    fontSize = 10.sp,
                                                    color = SlateLight
                                                )
                                            }
                                        }

                                        if (userRole.canTakeAttendance || userRole.canManageActivities) {
                                            Button(
                                                onClick = { onToggleAttendee(att) },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = if (att.isPresent) SuccessGreen else DangerRed.copy(alpha = 0.8f)
                                                ),
                                                shape = RoundedCornerShape(8.dp),
                                                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                                modifier = Modifier.height(28.dp)
                                            ) {
                                                Text(
                                                    text = if (att.isPresent) "حاضر (${att.checkInTime})" else "غائب (تسجيل)",
                                                    fontSize = 10.sp
                                                )
                                            }
                                        } else {
                                            Text(
                                                text = if (att.isPresent) "حاضر" else "غائب",
                                                color = if (att.isPresent) SuccessGreen else DangerRed,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Add Attendee inline box
                AnimatedVisibility(visible = showAddAttendeeSheet) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp),
                        colors = CardDefaults.cardColors(containerColor = TealSurfaceLight),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = "تسجيل مشارك / مستفيد جديد:",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = TealDark
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = newAttendeeName,
                                onValueChange = { newAttendeeName = it },
                                label = { Text("الاسم الكامل للمشارك") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = newAttendeeRole,
                                    onValueChange = { newAttendeeRole = it },
                                    label = { Text("الصفة (مستفيد، مؤطر، ضيف)") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                                OutlinedTextField(
                                    value = newAttendeePhone,
                                    onValueChange = { newAttendeePhone = it },
                                    label = { Text("الهاتف") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                TextButton(onClick = { showAddAttendeeSheet = false }) {
                                    Text("إلغاء", color = SlateMedium)
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Button(
                                    onClick = {
                                        if (newAttendeeName.isNotBlank()) {
                                            onAddAttendee(newAttendeeName.trim(), newAttendeeRole.trim(), newAttendeePhone.trim())
                                            newAttendeeName = ""
                                            newAttendeePhone = ""
                                            showAddAttendeeSheet = false
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
                                ) {
                                    Text("حفظ وتسجيل")
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (userRole.canManageActivities) {
                        OutlinedButton(
                            onClick = {
                                onDismiss()
                                onEditActivity()
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("تعديل النشاط")
                        }
                    }
                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("إغلاق")
                    }
                }
            }
        }
    }
}

@Composable
fun AddEditActivityDialog(
    activityToEdit: ActivityEntity? = null,
    onDismiss: () -> Unit,
    onSave: (ActivityEntity) -> Unit
) {
    var title by remember { mutableStateOf(activityToEdit?.title ?: "") }
    var category by remember { mutableStateOf(activityToEdit?.category ?: "تربوي") }
    var projectTitle by remember { mutableStateOf(activityToEdit?.projectTitle ?: "") }
    var description by remember { mutableStateOf(activityToEdit?.description ?: "") }
    var location by remember { mutableStateOf(activityToEdit?.location ?: "") }
    var startDate by remember { mutableStateOf(activityToEdit?.startDate ?: "2026-09-01") }
    var endDate by remember { mutableStateOf(activityToEdit?.endDate ?: "2026-09-02") }
    var time by remember { mutableStateOf(activityToEdit?.time ?: "10:00 - 17:00") }
    var status by remember { mutableStateOf(activityToEdit?.status ?: "قيد التخطيط") }
    var leadSupervisor by remember { mutableStateOf(activityToEdit?.leadSupervisorName ?: "ذ. سمير الودغيري") }
    var budgetAllocated by remember { mutableStateOf(activityToEdit?.budgetAllocated?.toInt()?.toString() ?: "5000") }
    var budgetSpent by remember { mutableStateOf(activityToEdit?.budgetSpent?.toInt()?.toString() ?: "0") }
    var targetCount by remember { mutableStateOf(activityToEdit?.targetBeneficiariesCount?.toString() ?: "40") }
    var milestones by remember { mutableStateOf(activityToEdit?.milestonesRaw ?: "حجز القاعة والترخيص:0,توفير التغذية واللوازم:0,تنفيذ البرنامج:0,التقييم والتقرير:0") }

    val categories = listOf("تربوي", "اجتماعي", "تكويني", "ثقافي", "رياضي", "بيئي", "تنموي", "خيري")
    val statuses = listOf("قيد التخطيط", "قيد الإنجاز", "مكتمل", "مؤجل")

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .testTag("add_edit_activity_dialog"),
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
                        text = if (activityToEdit == null) "إضافة نشاط أو مشروع جديد" else "تعديل بيانات النشاط",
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
                            label = { Text("عنوان النشاط *") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = projectTitle,
                            onValueChange = { projectTitle = it },
                            label = { Text("المشروع التابع له (اختياري)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        Text("فئة النشاط:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SlateMedium)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            categories.forEach { cat ->
                                CategoryChip(
                                    category = cat,
                                    isSelected = cat == category,
                                    onClick = { category = cat }
                                )
                            }
                        }
                    }

                    item {
                        Text("حالة النشاط:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SlateMedium)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            statuses.forEach { st ->
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { status = st },
                                    color = if (st == status) TealPrimary else Color(0xFFF1F5F9),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = st,
                                        color = if (st == status) Color.White else SlateMedium,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        }
                    }

                    item {
                        OutlinedTextField(
                            value = description,
                            onValueChange = { description = it },
                            label = { Text("وصف النشاط والأهداف المرجوة") },
                            minLines = 2,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = location,
                                onValueChange = { location = it },
                                label = { Text("المكان / الفضاء") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = leadSupervisor,
                                onValueChange = { leadSupervisor = it },
                                label = { Text("المؤطر المسؤول") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = startDate,
                                onValueChange = { startDate = it },
                                label = { Text("تاريخ البداية") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = time,
                                onValueChange = { time = it },
                                label = { Text("التوقيت") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = budgetAllocated,
                                onValueChange = { budgetAllocated = it },
                                label = { Text("الميزانية (د.م)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = targetCount,
                                onValueChange = { targetCount = it },
                                label = { Text("عدد المستفيدين") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    item {
                        OutlinedTextField(
                            value = milestones,
                            onValueChange = { milestones = it },
                            label = { Text("مراحل الإنجاز (العنوان:الحالة(0أو1) مفصولة بفواصل)") },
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
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("إلغاء")
                    }
                    Button(
                        onClick = {
                            if (title.isNotBlank()) {
                                val act = ActivityEntity(
                                    id = activityToEdit?.id ?: 0L,
                                    title = title.trim(),
                                    category = category,
                                    projectTitle = projectTitle.trim(),
                                    description = description.trim(),
                                    location = if (location.isBlank()) "مقر الجمعية" else location.trim(),
                                    startDate = startDate,
                                    endDate = endDate,
                                    time = time,
                                    status = status,
                                    budgetAllocated = budgetAllocated.toDoubleOrNull() ?: 0.0,
                                    budgetSpent = budgetSpent.toDoubleOrNull() ?: 0.0,
                                    leadSupervisorName = if (leadSupervisor.isBlank()) "ذ. سمير الودغيري" else leadSupervisor.trim(),
                                    targetBeneficiariesCount = targetCount.toIntOrNull() ?: 30,
                                    actualAttendeesCount = activityToEdit?.actualAttendeesCount ?: 0,
                                    milestonesRaw = milestones
                                )
                                onSave(act)
                                onDismiss()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("save_activity_button")
                    ) {
                        Text("حفظ النشاط")
                    }
                }
            }
        }
    }
}
