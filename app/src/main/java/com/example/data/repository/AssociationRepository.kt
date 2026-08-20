package com.example.data.repository

import com.example.data.dao.ActivityDao
import com.example.data.dao.AnnouncementDao
import com.example.data.dao.AttendeeDao
import com.example.data.dao.MessageDao
import com.example.data.dao.NotificationDao
import com.example.data.dao.ReportDao
import com.example.data.dao.UserDao
import com.example.data.entity.ActivityEntity
import com.example.data.entity.AnnouncementEntity
import com.example.data.entity.AttendeeEntity
import com.example.data.entity.MessageEntity
import com.example.data.entity.NotificationEntity
import com.example.data.entity.ReportEntity
import com.example.data.entity.UserAccountEntity
import com.example.data.model.AssociationInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class AssociationDashboardStats(
    val totalActivities: Int = 0,
    val inProgressActivities: Int = 0,
    val completedActivities: Int = 0,
    val plannedActivities: Int = 0,
    val totalBeneficiariesTarget: Int = 0,
    val totalActualAttendees: Int = 0,
    val totalBudgetAllocated: Double = 0.0,
    val totalBudgetSpent: Double = 0.0,
    val totalReportsCount: Int = 0,
    val activeSupervisorsCount: Int = 12,
    val completionPercentage: Int = 0,
    val budgetExecutionPercentage: Int = 0
)

data class GlobalSearchResult(
    val activities: List<ActivityEntity> = emptyList(),
    val reports: List<ReportEntity> = emptyList(),
    val announcements: List<AnnouncementEntity> = emptyList()
)

class AssociationRepository(
    private val activityDao: ActivityDao,
    private val attendeeDao: AttendeeDao,
    private val reportDao: ReportDao,
    private val announcementDao: AnnouncementDao,
    private val messageDao: MessageDao,
    private val notificationDao: NotificationDao,
    private val userDao: UserDao
) {
    val associationInfo = AssociationInfo()

    val allActivities: Flow<List<ActivityEntity>> = activityDao.getAllActivities()
    val allReports: Flow<List<ReportEntity>> = reportDao.getAllReports()
    val allAnnouncements: Flow<List<AnnouncementEntity>> = announcementDao.getAllAnnouncements()
    val allNotifications: Flow<List<NotificationEntity>> = notificationDao.getAllNotifications()
    val unreadNotificationsCount: Flow<Int> = notificationDao.getUnreadCount()

    // Users and Registration Approval Flows
    val allUsers: Flow<List<UserAccountEntity>> = userDao.getAllUsers()
    val pendingUsers: Flow<List<UserAccountEntity>> = userDao.getPendingUsers()
    val approvedUsers: Flow<List<UserAccountEntity>> = userDao.getApprovedUsers()
    val pendingUsersCount: Flow<Int> = userDao.getPendingCount()

    suspend fun findUserByIdentifier(identifier: String): UserAccountEntity? =
        userDao.findUserByIdentifier(identifier)

    suspend fun getUserById(id: Long): UserAccountEntity? =
        userDao.getUserById(id)

    suspend fun registerNewUser(
        fullName: String,
        email: String,
        phone: String,
        cin: String,
        password: String,
        requestedRole: String,
        department: String = "لجنة الأنشطة والتخييم",
        motivation: String = ""
    ): Long {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val newUser = UserAccountEntity(
            fullName = fullName.trim(),
            email = email.trim().lowercase(Locale.ROOT),
            phone = phone.trim(),
            cin = cin.trim().uppercase(Locale.ROOT),
            password = password.trim(),
            requestedRole = requestedRole,
            approvedRole = "MEMBER",
            status = "PENDING", // By default all new registrations must be approved by admin
            department = department,
            registrationDate = dateFormat.format(Date()),
            motivationOrBio = motivation.trim()
        )
        val id = userDao.insertUser(newUser)

        // Generate an administrative notification for the incoming registration
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
        notificationDao.insertNotification(
            NotificationEntity(
                title = "طلب تسجيل جديد للمراجعة",
                body = "سجل $fullName ($requestedRole) طلباً للانضمام إلى التطبيق وهو في انتظار موافقة الإدارة.",
                type = "نظام",
                timeAgo = "اليوم ${timeFormat.format(Date())}"
            )
        )
        return id
    }

    suspend fun approveUserRegistration(
        userId: Long,
        role: String,
        badgeNumber: String,
        adminName: String
    ) {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        userDao.approveUser(
            id = userId,
            status = "APPROVED",
            role = role,
            date = dateFormat.format(Date()),
            adminName = adminName,
            badge = badgeNumber
        )
    }

    suspend fun rejectUserRegistration(userId: Long, reason: String) {
        userDao.rejectUser(userId, reason)
    }

    suspend fun deleteUserAccount(user: UserAccountEntity) {
        userDao.deleteUser(user)
    }

    suspend fun updateUserAccount(user: UserAccountEntity) {
        userDao.updateUser(user)
    }

    suspend fun saveUserAccount(user: UserAccountEntity) {
        userDao.insertUser(user)
    }


    fun getAttendeesForActivity(activityId: Long): Flow<List<AttendeeEntity>> =
        attendeeDao.getAttendeesByActivity(activityId)

    fun getMessagesForChannel(channel: String): Flow<List<MessageEntity>> =
        messageDao.getMessagesByChannel(channel)

    val dashboardStats: Flow<AssociationDashboardStats> =
        combine(allActivities, allReports) { activities, reports ->
            val total = activities.size
            val completed = activities.count { it.status == "مكتمل" }
            val inProgress = activities.count { it.status == "قيد الإنجاز" }
            val planned = activities.count { it.status == "قيد التخطيط" }
            val targetBeneficiaries = activities.sumOf { it.targetBeneficiariesCount }
            val actualAttendees = activities.sumOf { it.actualAttendeesCount }
            val totalAllocated = activities.sumOf { it.budgetAllocated }
            val totalSpent = activities.sumOf { it.budgetSpent }
            val compPercent = if (total > 0) ((completed.toDouble() / total) * 100).toInt() else 0
            val budgetPercent = if (totalAllocated > 0) ((totalSpent / totalAllocated) * 100).toInt() else 0

            AssociationDashboardStats(
                totalActivities = total,
                inProgressActivities = inProgress,
                completedActivities = completed,
                plannedActivities = planned,
                totalBeneficiariesTarget = targetBeneficiaries,
                totalActualAttendees = actualAttendees,
                totalBudgetAllocated = totalAllocated,
                totalBudgetSpent = totalSpent,
                totalReportsCount = reports.size,
                activeSupervisorsCount = 14,
                completionPercentage = compPercent,
                budgetExecutionPercentage = budgetPercent
            )
        }

    // Activity Operations
    suspend fun saveActivity(activity: ActivityEntity): Long {
        return if (activity.id == 0L) {
            val newId = activityDao.insertActivity(activity)
            notificationDao.insertNotification(
                NotificationEntity(
                    title = "نشاط جديد: ${activity.title}",
                    body = "تمت إضافة نشاط جديد تحت إشراف ${activity.leadSupervisorName}",
                    type = "نشاط",
                    timeAgo = "الآن"
                )
            )
            newId
        } else {
            activityDao.updateActivity(activity)
            activity.id
        }
    }

    suspend fun deleteActivity(activity: ActivityEntity) {
        activityDao.deleteActivity(activity)
    }

    // Attendee Operations
    suspend fun saveAttendee(attendee: AttendeeEntity) {
        if (attendee.id == 0L) {
            attendeeDao.insertAttendee(attendee)
        } else {
            attendeeDao.updateAttendee(attendee)
        }
    }

    suspend fun toggleAttendance(attendee: AttendeeEntity) {
        val newStatus = !attendee.isPresent
        val currentTime = if (newStatus) {
            SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        } else ""
        attendeeDao.updateAttendanceStatus(attendee.id, newStatus, currentTime)
    }

    // Report Operations
    suspend fun saveReport(report: ReportEntity): Long {
        return if (report.id == 0L) {
            val newId = reportDao.insertReport(report)
            notificationDao.insertNotification(
                NotificationEntity(
                    title = "تقرير جديد: ${report.title}",
                    body = "تم إصدار تقرير من طرف ${report.authorName}",
                    type = "تقرير",
                    timeAgo = "الآن"
                )
            )
            newId
        } else {
            reportDao.updateReport(report)
            report.id
        }
    }

    suspend fun deleteReport(report: ReportEntity) {
        reportDao.deleteReport(report)
    }

    // Announcement Operations
    suspend fun saveAnnouncement(announcement: AnnouncementEntity): Long {
        val newId = announcementDao.insertAnnouncement(announcement)
        notificationDao.insertNotification(
            NotificationEntity(
                title = if (announcement.isUrgent) "🚨 تنبيه إداري عاجل" else "إعلان جديد: ${announcement.title}",
                body = announcement.content.take(60) + "...",
                type = "مذكرة",
                timeAgo = "الآن"
            )
        )
        return newId
    }

    suspend fun deleteAnnouncement(announcement: AnnouncementEntity) {
        announcementDao.deleteAnnouncement(announcement)
    }

    // Message Operations
    suspend fun sendMessage(senderName: String, senderRole: String, text: String, channel: String) {
        messageDao.insertMessage(
            MessageEntity(
                senderName = senderName,
                senderRole = senderRole,
                messageText = text,
                channel = channel,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    // Notification Operations
    suspend fun markNotificationsRead() {
        notificationDao.markAllAsRead()
    }

    // Advanced Global Search
    fun searchAll(query: String): Flow<GlobalSearchResult> {
        return combine(
            activityDao.searchActivities(query),
            reportDao.searchReports(query),
            allAnnouncements
        ) { acts, reps, anns ->
            val filteredAnns = if (query.isBlank()) anns else anns.filter {
                it.title.contains(query, ignoreCase = true) || it.content.contains(query, ignoreCase = true)
            }
            GlobalSearchResult(
                activities = acts,
                reports = reps,
                announcements = filteredAnns
            )
        }
    }

    // Export complete Database to JSON backup
    suspend fun exportBackupJson(activities: List<ActivityEntity>, reports: List<ReportEntity>, announcements: List<AnnouncementEntity>): String {
        val root = JSONObject()
        root.put("appName", "جمعيتي - Jamiyati")
        root.put("version", "1.0")
        root.put("exportDate", SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date()))
        root.put("association", associationInfo.name)

        val actsArray = JSONArray()
        activities.forEach { a ->
            val obj = JSONObject()
            obj.put("title", a.title)
            obj.put("category", a.category)
            obj.put("projectTitle", a.projectTitle)
            obj.put("description", a.description)
            obj.put("location", a.location)
            obj.put("startDate", a.startDate)
            obj.put("endDate", a.endDate)
            obj.put("time", a.time)
            obj.put("status", a.status)
            obj.put("budgetAllocated", a.budgetAllocated)
            obj.put("budgetSpent", a.budgetSpent)
            obj.put("leadSupervisorName", a.leadSupervisorName)
            obj.put("targetBeneficiariesCount", a.targetBeneficiariesCount)
            obj.put("actualAttendeesCount", a.actualAttendeesCount)
            obj.put("milestonesRaw", a.milestonesRaw)
            actsArray.put(obj)
        }
        root.put("activities", actsArray)

        val repsArray = JSONArray()
        reports.forEach { r ->
            val obj = JSONObject()
            obj.put("title", r.title)
            obj.put("reportType", r.reportType)
            obj.put("period", r.period)
            obj.put("authorName", r.authorName)
            obj.put("authorRole", r.authorRole)
            obj.put("content", r.content)
            obj.put("financialSummary", r.financialSummary)
            obj.put("recommendations", r.recommendations)
            obj.put("dateString", r.dateString)
            repsArray.put(obj)
        }
        root.put("reports", repsArray)

        val annsArray = JSONArray()
        announcements.forEach { an ->
            val obj = JSONObject()
            obj.put("title", an.title)
            obj.put("type", an.type)
            obj.put("content", an.content)
            obj.put("authorName", an.authorName)
            obj.put("targetAudience", an.targetAudience)
            obj.put("isUrgent", an.isUrgent)
            obj.put("dateString", an.dateString)
            annsArray.put(obj)
        }
        root.put("announcements", annsArray)

        return root.toString(2)
    }

    // Restore Database from JSON
    suspend fun importBackupJson(jsonString: String): Boolean {
        return try {
            val root = JSONObject(jsonString)
            val actsArray = root.optJSONArray("activities")
            if (actsArray != null) {
                val list = mutableListOf<ActivityEntity>()
                for (i in 0 until actsArray.length()) {
                    val obj = actsArray.getJSONObject(i)
                    list.add(
                        ActivityEntity(
                            title = obj.getString("title"),
                            category = obj.optString("category", "تربوي"),
                            projectTitle = obj.optString("projectTitle", ""),
                            description = obj.optString("description", ""),
                            location = obj.optString("location", ""),
                            startDate = obj.optString("startDate", ""),
                            endDate = obj.optString("endDate", ""),
                            time = obj.optString("time", ""),
                            status = obj.optString("status", "قيد التخطيط"),
                            budgetAllocated = obj.optDouble("budgetAllocated", 0.0),
                            budgetSpent = obj.optDouble("budgetSpent", 0.0),
                            leadSupervisorName = obj.optString("leadSupervisorName", ""),
                            targetBeneficiariesCount = obj.optInt("targetBeneficiariesCount", 0),
                            actualAttendeesCount = obj.optInt("actualAttendeesCount", 0),
                            milestonesRaw = obj.optString("milestonesRaw", "")
                        )
                    )
                }
                activityDao.insertAll(list)
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
