package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.entity.ActivityEntity
import com.example.data.entity.ReportEntity
import com.example.ui.components.AppMainTopBar
import com.example.ui.components.NotificationsBottomSheet
import com.example.ui.components.RoleSwitcherDialog
import com.example.ui.screens.ActivitiesScreen
import com.example.ui.screens.ActivityDetailDialog
import com.example.ui.screens.AddEditActivityDialog
import com.example.ui.screens.AssociationHubScreen
import com.example.ui.screens.AuthRootScreen
import com.example.ui.screens.CommunicationsScreen
import com.example.ui.screens.CreateReportDialog
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.GlobalSearchDialog
import com.example.ui.screens.ReportsScreen
import com.example.ui.theme.SleekBackground
import com.example.ui.theme.SleekBlueContainer
import com.example.ui.theme.SleekBluePrimary
import com.example.ui.theme.SleekBorderLight
import com.example.ui.theme.SleekPurpleContainer
import com.example.ui.theme.SleekTextDark
import com.example.ui.theme.SleekTextSecondary
import com.example.ui.theme.SlateLight
import com.example.ui.theme.TealDark
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealSurfaceLight
import com.example.viewmodel.AssociationViewModel
import kotlinx.coroutines.launch

sealed class NavigationTab(
    val title: String,
    val icon: ImageVector,
    val testTag: String
) {
    object Dashboard : NavigationTab("الرئيسية", Icons.Default.Dashboard, "tab_dashboard")
    object Activities : NavigationTab("الأنشطة", Icons.Default.Assignment, "tab_activities")
    object Reports : NavigationTab("التقارير", Icons.Default.Assignment, "tab_reports")
    object Communications : NavigationTab("التواصل", Icons.Default.Forum, "tab_communications")
    object Hub : NavigationTab("الجمعية", Icons.Default.AccountBalance, "tab_hub")
}

@Composable
fun MainApp(
    viewModel: AssociationViewModel = viewModel()
) {
    // Provide Right-To-Left Layout Direction for Arabic Interface
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        val currentUserAccount by viewModel.currentUserAccount.collectAsState()

        if (currentUserAccount == null) {
            // Authentication & Registration Gate with Admin Approval Flow
            AuthRootScreen(viewModel = viewModel)
        } else {
            // Authenticated Main Application Interface
            val userRole by viewModel.activeRole.collectAsState()
            val userProfile by viewModel.userProfile.collectAsState()
            val associationInfo by viewModel.associationInfo.collectAsState()
            val dashboardStats by viewModel.dashboardStats.collectAsState()
            val filteredActivities by viewModel.filteredActivities.collectAsState()
            val allActivities by viewModel.allActivities.collectAsState()
            val allReports by viewModel.allReports.collectAsState()
            val allAnnouncements by viewModel.allAnnouncements.collectAsState()
            val channelMessages by viewModel.channelMessages.collectAsState()
            val notifications by viewModel.notifications.collectAsState()
            val unreadNotificationsCount by viewModel.unreadNotificationsCount.collectAsState()
            val selectedCategory by viewModel.selectedCategory.collectAsState()
            val selectedStatus by viewModel.selectedStatus.collectAsState()
            val searchQuery by viewModel.searchQuery.collectAsState()
            val selectedChannel by viewModel.selectedChannel.collectAsState()
            val isCloudSyncing by viewModel.isCloudSyncing.collectAsState()
            val lastBackupTime by viewModel.lastBackupTime.collectAsState()

            val pendingUsers by viewModel.pendingUsers.collectAsState(initial = emptyList())
            val approvedUsers by viewModel.approvedUsers.collectAsState(initial = emptyList())
            val pendingUsersCount by viewModel.pendingUsersCount.collectAsState(initial = 0)

            var currentTabIndex by remember { mutableIntStateOf(0) }
            val tabs = listOf(
                NavigationTab.Dashboard,
                NavigationTab.Activities,
                NavigationTab.Reports,
                NavigationTab.Communications,
                NavigationTab.Hub
            )

            val snackbarHostState = remember { SnackbarHostState() }
            val scope = rememberCoroutineScope()

            // Dialog states
            var showRoleSwitcherDialog by remember { mutableStateOf(false) }
            var showNotificationsSheet by remember { mutableStateOf(false) }
            var showGlobalSearchDialog by remember { mutableStateOf(false) }
            var selectedActivityForDetail by remember { mutableStateOf<ActivityEntity?>(null) }
            var activityToEdit by remember { mutableStateOf<ActivityEntity?>(null) }
            var showAddActivityDialog by remember { mutableStateOf(false) }
            var showCreateReportDialog by remember { mutableStateOf(false) }

            // Selected activity attendees flow
            val selectedActivityAttendees = selectedActivityForDetail?.let {
                viewModel.getAttendeesForActivity(it.id).collectAsState(initial = emptyList()).value
            } ?: emptyList()

            Scaffold(
                topBar = {
                    AppMainTopBar(
                        appName = associationInfo.name,
                        activeRole = userRole,
                        unreadNotifications = unreadNotificationsCount,
                        onRoleClick = { showRoleSwitcherDialog = true },
                        onSearchClick = { showGlobalSearchDialog = true },
                        onNotificationsClick = { showNotificationsSheet = true }
                    )
                },
                bottomBar = {
                    Surface(
                        color = Color.White,
                        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                        shadowElevation = 6.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight)
                    ) {
                        NavigationBar(
                            containerColor = Color.White,
                            tonalElevation = 0.dp
                        ) {
                            tabs.forEachIndexed { index, tab ->
                                val isSelected = currentTabIndex == index
                                NavigationBarItem(
                                    selected = isSelected,
                                    onClick = { currentTabIndex = index },
                                    icon = {
                                        Icon(
                                            imageVector = tab.icon,
                                            contentDescription = tab.title,
                                            tint = if (isSelected) SleekBluePrimary else SleekTextSecondary
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = tab.title,
                                            fontSize = 11.sp,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isSelected) SleekBluePrimary else SleekTextSecondary
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        indicatorColor = SleekPurpleContainer,
                                        selectedIconColor = SleekBluePrimary,
                                        selectedTextColor = SleekBluePrimary,
                                        unselectedIconColor = SleekTextSecondary,
                                        unselectedTextColor = SleekTextSecondary
                                    ),
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }
                },
                containerColor = SleekBackground,
                snackbarHost = { SnackbarHost(snackbarHostState) }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(SleekBackground)
                        .padding(innerPadding)
                ) {
                    when (currentTabIndex) {
                        0 -> DashboardScreen(
                            stats = dashboardStats,
                            activities = allActivities,
                            announcements = allAnnouncements,
                            userRole = userRole,
                            onNavigateToActivities = { currentTabIndex = 1 },
                            onNavigateToReports = { currentTabIndex = 2 },
                            onNavigateToComms = { currentTabIndex = 3 },
                            onSelectActivity = { selectedActivityForDetail = it },
                            onAddNewActivity = { showAddActivityDialog = true }
                        )
                        1 -> ActivitiesScreen(
                            activities = filteredActivities,
                            userRole = userRole,
                            selectedCategory = selectedCategory,
                            onSelectCategory = { viewModel.setCategoryFilter(it) },
                            selectedStatus = selectedStatus,
                            onSelectStatus = { viewModel.setStatusFilter(it) },
                            searchQuery = searchQuery,
                            onSearchQueryChange = { viewModel.setSearchQuery(it) },
                            onSelectActivity = { selectedActivityForDetail = it },
                            onAddActivityClick = {
                                activityToEdit = null
                                showAddActivityDialog = true
                            },
                            onEditActivityClick = {
                                activityToEdit = it
                                showAddActivityDialog = true
                            },
                            onDeleteActivityClick = {
                                viewModel.deleteActivity(it)
                                scope.launch { snackbarHostState.showSnackbar("تم حذف النشاط بنجاح") }
                            }
                        )
                        2 -> ReportsScreen(
                            reports = allReports,
                            stats = dashboardStats,
                            userRole = userRole,
                            onAddReportClick = { showCreateReportDialog = true },
                            onDeleteReportClick = {
                                viewModel.deleteReport(it)
                                scope.launch { snackbarHostState.showSnackbar("تم حذف التقرير") }
                            }
                        )
                        3 -> CommunicationsScreen(
                            announcements = allAnnouncements,
                            messages = channelMessages,
                            selectedChannel = selectedChannel,
                            onSelectChannel = { viewModel.setSelectedChannel(it) },
                            userRole = userRole,
                            currentUserName = userProfile.fullName,
                            onSendMessage = { text ->
                                viewModel.sendMessage(text)
                            },
                            onPublishAnnouncement = { t, typ, c, tgt, urg ->
                                viewModel.publishAnnouncement(t, typ, c, tgt, urg)
                                scope.launch { snackbarHostState.showSnackbar("تم نشر المذكرة وتعميمها بنجاح") }
                            },
                            onDeleteAnnouncement = {
                                viewModel.deleteAnnouncement(it)
                                scope.launch { snackbarHostState.showSnackbar("تم حذف المذكرة") }
                            }
                        )
                        4 -> AssociationHubScreen(
                            associationInfo = associationInfo,
                            userProfile = userProfile,
                            userRole = userRole,
                            pendingUsers = pendingUsers,
                            approvedUsers = approvedUsers,
                            pendingUsersCount = pendingUsersCount,
                            isCloudSyncing = isCloudSyncing,
                            lastBackupTime = lastBackupTime,
                            onApproveUser = { id, role, badge ->
                                viewModel.approveRegistration(id, role, badge)
                                scope.launch { snackbarHostState.showSnackbar("تمت الموافقة واعتماد عضوية المستخدم بنجاح") }
                            },
                            onRejectUser = { id, reason ->
                                viewModel.rejectRegistration(id, reason)
                                scope.launch { snackbarHostState.showSnackbar("تم رفض الطلب وتحديث الحالة") }
                            },
                            onDeleteUser = { user ->
                                viewModel.deleteUser(user)
                                scope.launch { snackbarHostState.showSnackbar("تم حذف المستخدم") }
                            },
                            onTriggerCloudSync = {
                                viewModel.syncToCloudBackup()
                                scope.launch { snackbarHostState.showSnackbar("تمت المزامنة السحابية بنجاح وحفظ كافة السجلات") }
                            },
                            onExportBackupJson = {
                                viewModel.exportDatabaseBackup()
                            },
                            onImportBackupJson = { json ->
                                viewModel.importDatabaseBackup(json)
                                scope.launch { snackbarHostState.showSnackbar("تم استرجاع قاعدة البيانات وتحديث السجلات بنجاح") }
                            },
                            onOpenRoleSwitcher = { showRoleSwitcherDialog = true },
                            onUpdateAdminProfile = { name, email, phone, cin, newPassword ->
                                viewModel.updateAdminProfile(name, email, phone, cin, newPassword)
                                scope.launch { snackbarHostState.showSnackbar("تم حفظ وتحديث بيانات حساب المشرف بنجاح") }
                            },
                            onUpdateAssociationInfo = { updatedInfo ->
                                viewModel.updateAssociationInfo(updatedInfo)
                                scope.launch { snackbarHostState.showSnackbar("تم تحديث بطاقة الجمعية ومعلومات التواصل بنجاح") }
                            },
                            onLogout = {
                                viewModel.logout()
                            }
                        )
                    }
                }
            }

            // Role Switcher Dialog
            if (showRoleSwitcherDialog) {
                RoleSwitcherDialog(
                    currentRole = userRole,
                    onDismiss = { showRoleSwitcherDialog = false },
                    onSelectRole = { newRole ->
                        viewModel.switchRole(newRole)
                        scope.launch { snackbarHostState.showSnackbar("تم التبديل بنجاح إلى: ${newRole.titleArabic}") }
                    }
                )
            }

            // Notifications Bottom Sheet
            if (showNotificationsSheet) {
                NotificationsBottomSheet(
                    notifications = notifications,
                    onDismiss = { showNotificationsSheet = false },
                    onMarkAllRead = {
                        viewModel.markAllNotificationsRead()
                        scope.launch { snackbarHostState.showSnackbar("تم تحديد كافة الإشعارات كمقروءة") }
                    }
                )
            }

            // Global Search Dialog
            if (showGlobalSearchDialog) {
                GlobalSearchDialog(
                    allActivities = allActivities,
                    allReports = allReports,
                    allAnnouncements = allAnnouncements,
                    onDismiss = { showGlobalSearchDialog = false },
                    onSelectActivity = { act ->
                        selectedActivityForDetail = act
                    }
                )
            }

            // Activity Detail & Attendance Dialog
            if (selectedActivityForDetail != null) {
                ActivityDetailDialog(
                    activity = selectedActivityForDetail!!,
                    attendees = selectedActivityAttendees,
                    userRole = userRole,
                    onDismiss = { selectedActivityForDetail = null },
                    onToggleMilestone = { index ->
                        viewModel.toggleMilestone(selectedActivityForDetail!!, index)
                    },
                    onToggleAttendee = { att ->
                        viewModel.toggleAttendeePresence(att, selectedActivityForDetail!!.id)
                    },
                    onAddAttendee = { name, role, phone ->
                        viewModel.addAttendee(selectedActivityForDetail!!.id, name, role, phone)
                        scope.launch { snackbarHostState.showSnackbar("تم تسجيل $name في لائحة النشاط") }
                    },
                    onEditActivity = {
                        activityToEdit = selectedActivityForDetail
                        showAddActivityDialog = true
                    }
                )
            }

            // Add / Edit Activity Dialog
            if (showAddActivityDialog) {
                AddEditActivityDialog(
                    activityToEdit = activityToEdit,
                    onDismiss = {
                        showAddActivityDialog = false
                        activityToEdit = null
                    },
                    onSave = { savedAct ->
                        viewModel.saveActivity(savedAct)
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                if (activityToEdit == null) "تمت إضافة النشاط بنجاح" else "تم تحديث بيانات النشاط"
                            )
                        }
                    }
                )
            }

            // Create Report Dialog
            if (showCreateReportDialog) {
                CreateReportDialog(
                    userRole = userRole,
                    authorName = userProfile.fullName,
                    onDismiss = { showCreateReportDialog = false },
                    onSave = { rep ->
                        viewModel.saveReport(rep)
                        scope.launch { snackbarHostState.showSnackbar("تم حفظ واعتماد التقرير بنجاح") }
                    }
                )
            }
        }
    }
}

