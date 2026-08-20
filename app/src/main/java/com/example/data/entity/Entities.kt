package com.example.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activities")
data class ActivityEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String, // تربوي، اجتماعي، رياضي، ثقافي، تكويني، تنموي، بيئي، خيري
    val projectTitle: String,
    val description: String,
    val location: String,
    val startDate: String,
    val endDate: String,
    val time: String,
    val status: String, // قيد التخطيط، قيد الإنجاز، مكتمل، مؤجل
    val budgetAllocated: Double,
    val budgetSpent: Double,
    val leadSupervisorName: String,
    val targetBeneficiariesCount: Int,
    val actualAttendeesCount: Int = 0,
    val milestonesRaw: String = "", // Comma-separated or serialized milestones: "العثور على القاعة:1,توفير اللوازم:1,افتتاح الدورة:0"
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "attendees")
data class AttendeeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val activityId: Long,
    val fullName: String,
    val roleType: String, // مستفيد، مؤطر، ضيف، متطوع
    val phone: String,
    val isPresent: Boolean = false,
    val notes: String = "",
    val checkInTime: String = ""
)

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val reportType: String, // تقرير نشاط، تقرير مالي، تقرير أدبي، تقرير دوري تقييمي
    val period: String, // شهري، فصلي، سنوي، خاص
    val authorName: String,
    val authorRole: String,
    val content: String,
    val financialSummary: String,
    val recommendations: String,
    val status: String = "معتمد", // مسودة، قيد المراجعة، معتمد، منشور
    val dateString: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "announcements")
data class AnnouncementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val type: String, // مذكرة إدارية، دعوة اجتماع، إعلان عام، تنبيه عاجل
    val content: String,
    val authorName: String,
    val targetAudience: String, // للجميع، المكتب المسير فقط، المؤطرون فقط
    val isUrgent: Boolean = false,
    val dateString: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val senderName: String,
    val senderRole: String,
    val messageText: String,
    val channel: String, // عام، فضاء المؤطرين، المكتب المسير، صندوق المقترحات
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val body: String,
    val type: String, // نشاط، تقرير، مذكرة، نظام
    val isRead: Boolean = false,
    val timeAgo: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "users")
data class UserAccountEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fullName: String,
    val email: String,
    val phone: String,
    val cin: String,
    val password: String,
    val requestedRole: String = "مؤطر تربوي", // مؤطر تربوي، عضو منخرط، متطوع، مسير إداري
    val approvedRole: String = "MEMBER", // ADMIN, SECRETARY, TREASURER, SUPERVISOR, MEMBER
    val status: String = "PENDING", // PENDING, APPROVED, REJECTED
    val badgeNumber: String = "",
    val department: String = "لجنة الأنشطة والتخييم",
    val registrationDate: String,
    val approvalDate: String = "",
    val approvedBy: String = "",
    val rejectionReason: String = "",
    val motivationOrBio: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

