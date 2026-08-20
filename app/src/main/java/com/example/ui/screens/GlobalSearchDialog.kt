package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.entity.ActivityEntity
import com.example.data.entity.AnnouncementEntity
import com.example.data.entity.ReportEntity
import com.example.ui.components.EmptyStateWidget
import com.example.ui.theme.AmberPrimary
import com.example.ui.theme.NavyDark
import com.example.ui.theme.SlateLight
import com.example.ui.theme.SlateMedium
import com.example.ui.theme.TealDark
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealSurfaceLight

@Composable
fun GlobalSearchDialog(
    allActivities: List<ActivityEntity>,
    allReports: List<ReportEntity>,
    allAnnouncements: List<AnnouncementEntity>,
    onDismiss: () -> Unit,
    onSelectActivity: (ActivityEntity) -> Unit
) {
    var query by remember { mutableStateOf("") }

    val matchedActivities = remember(query, allActivities) {
        if (query.isBlank()) emptyList()
        else allActivities.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.description.contains(query, ignoreCase = true) ||
            it.projectTitle.contains(query, ignoreCase = true) ||
            it.leadSupervisorName.contains(query, ignoreCase = true) ||
            it.location.contains(query, ignoreCase = true) ||
            it.category.contains(query, ignoreCase = true)
        }
    }

    val matchedReports = remember(query, allReports) {
        if (query.isBlank()) emptyList()
        else allReports.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.content.contains(query, ignoreCase = true) ||
            it.authorName.contains(query, ignoreCase = true) ||
            it.reportType.contains(query, ignoreCase = true)
        }
    }

    val matchedAnnouncements = remember(query, allAnnouncements) {
        if (query.isBlank()) emptyList()
        else allAnnouncements.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.content.contains(query, ignoreCase = true) ||
            it.type.contains(query, ignoreCase = true)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .testTag("global_search_dialog"),
            shape = RoundedCornerShape(20.dp),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Search header bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        placeholder = { Text("بحث عام في الأنشطة، المشاريع، التقارير والمذكرات...") },
                        leadingIcon = {
                            Icon(Icons.Default.Search, contentDescription = null, tint = TealPrimary)
                        },
                        trailingIcon = {
                            if (query.isNotEmpty()) {
                                IconButton(onClick = { query = "" }) {
                                    Icon(Icons.Default.Close, contentDescription = "مسح")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "إغلاق")
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                if (query.isBlank()) {
                    EmptyStateWidget(
                        title = "نظام البحث الشامل المتقدم",
                        description = "اكتب كلمة البحث للوصول الفوري لأي وثيقة، نشاط، مشروع، مؤطر أو تقرير.",
                        icon = Icons.Default.Search
                    )
                } else if (matchedActivities.isEmpty() && matchedReports.isEmpty() && matchedAnnouncements.isEmpty()) {
                    EmptyStateWidget(
                        title = "لا توجد نتائج لـ \"$query\"",
                        description = "تأكد من كتابة الكلمات المفتاحية بشكل صحيح وجرب مجدداً.",
                        icon = Icons.Default.Search
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Matched Activities
                        if (matchedActivities.isNotEmpty()) {
                            item {
                                Text(
                                    text = "الأنشطة والمشاريع (${matchedActivities.size})",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = TealDark
                                )
                            }
                            items(matchedActivities) { act ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            onDismiss()
                                            onSelectActivity(act)
                                        },
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Assignment, contentDescription = null, tint = TealPrimary, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(act.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NavyDark)
                                            Text("${act.category} • ${act.startDate} • المشرف: ${act.leadSupervisorName}", fontSize = 11.sp, color = SlateLight)
                                        }
                                    }
                                }
                            }
                        }

                        // Matched Reports
                        if (matchedReports.isNotEmpty()) {
                            item {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "التقارير الدورية والمالية (${matchedReports.size})",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = TealDark
                                )
                            }
                            items(matchedReports) { rep ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Description, contentDescription = null, tint = AmberPrimary, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(rep.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NavyDark)
                                            Text("${rep.reportType} • ${rep.authorName} • ${rep.dateString}", fontSize = 11.sp, color = SlateLight)
                                        }
                                    }
                                }
                            }
                        }

                        // Matched Announcements
                        if (matchedAnnouncements.isNotEmpty()) {
                            item {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "المذكرات والإعلانات (${matchedAnnouncements.size})",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = TealDark
                                )
                            }
                            items(matchedAnnouncements) { ann ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Campaign, contentDescription = null, tint = TealPrimary, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(ann.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NavyDark)
                                            Text("${ann.type} • صادر عن: ${ann.authorName} • ${ann.dateString}", fontSize = 11.sp, color = SlateLight)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
