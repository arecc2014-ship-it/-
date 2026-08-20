package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

enum class UserRole(
    val titleArabic: String,
    val descriptionArabic: String,
    val defaultPin: String = "1234",
    val canManageActivities: Boolean,
    val canManageFinances: Boolean,
    val canPublishAnnouncements: Boolean,
    val canApproveReports: Boolean,
    val canManageMembers: Boolean,
    val canTakeAttendance: Boolean
) {
    ADMIN(
        titleArabic = "رئيس الجمعية / المشرف العام",
        descriptionArabic = "صلاحيات كاملة للتحكم في كافة الأنشطة، الميزانيات، التقارير والمستخدمين",
        defaultPin = "1111",
        canManageActivities = true,
        canManageFinances = true,
        canPublishAnnouncements = true,
        canApproveReports = true,
        canManageMembers = true,
        canTakeAttendance = true
    ),
    SECRETARY(
        titleArabic = "الكاتب العام",
        descriptionArabic = "إدارة المحاضر، التقارير الأدبية، التراخيص والمراسلات الإدارية",
        defaultPin = "2222",
        canManageActivities = true,
        canManageFinances = false,
        canPublishAnnouncements = true,
        canApproveReports = true,
        canManageMembers = true,
        canTakeAttendance = true
    ),
    TREASURER(
        titleArabic = "أمين المال",
        descriptionArabic = "تدبير الميزانيات، تتبع المصاريف، الفواتير والتقارير المالية",
        defaultPin = "3333",
        canManageActivities = false,
        canManageFinances = true,
        canPublishAnnouncements = true,
        canApproveReports = true,
        canManageMembers = false,
        canTakeAttendance = false
    ),
    SUPERVISOR(
        titleArabic = "مؤطر / منسق نشاط",
        descriptionArabic = "إدارة الأنشطة الموكلة، تسجيل الحضور، ومتابعة مراحل الإنجاز وإعداد التقارير",
        defaultPin = "4444",
        canManageActivities = true,
        canManageFinances = false,
        canPublishAnnouncements = false,
        canApproveReports = false,
        canManageMembers = false,
        canTakeAttendance = true
    ),
    MEMBER(
        titleArabic = "عضو / مستفيد",
        descriptionArabic = "الإطلاع على الأنشطة والمشاريع، التفاعل وطرح المقترحات والتواصل",
        defaultPin = "5555",
        canManageActivities = false,
        canManageFinances = false,
        canPublishAnnouncements = false,
        canApproveReports = false,
        canManageMembers = false,
        canTakeAttendance = false
    );

    val icon: ImageVector
        get() = when (this) {
            ADMIN -> Icons.Default.AdminPanelSettings
            SECRETARY -> Icons.Default.Assignment
            TREASURER -> Icons.Default.MonetizationOn
            SUPERVISOR -> Icons.Default.Badge
            MEMBER -> Icons.Default.Person
        }
}

data class UserProfile(
    val id: String = "USR-001",
    val fullName: String = "ذ. أحمد بنسليمان",
    val role: UserRole = UserRole.ADMIN,
    val phone: String = "+212 6 61 23 45 67",
    val email: String = "ahmed.president@jamiyati.ma",
    val cin: String = "AB123456",
    val badgeNumber: String = "JAM-2026-088",
    val assignedDepartment: String = "المكتب المسير - الإدارة العامة",
    val joinDate: String = "15/01/2021"
)

data class MilestoneItem(
    val id: String,
    val title: String,
    var isDone: Boolean = false,
    val dueDate: String = ""
)

data class ExecutiveBoardMember(
    val name: String,
    val roleTitle: String,
    val phone: String,
    val email: String
)

data class AssociationInfo(
    val name: String = "جمعية النجاح للتربية والثقافة والتخييم",
    val motto: String = "تربية رائدة.. ثقافة أصيلة.. تخييم هادف ومواطنة فاعلة",
    val registrationNumber: String = "وصل إيداع نهائي رقم: ARECC/2014 - عمالة الرباط",
    val taxId: String = "IF: 34982170 | ICE: 002384910000034",
    val bankAccount: String = "RIB: 011 780 0000 1234567890 23 (البنك الشعبي)",
    val establishmentDate: String = "12 أكتوبر 2014",
    val headquarters: String = "شارع الحسن الثاني، فضاء الأمل والشباب، الرباط، المغرب",
    val contactPhone: String = "+212 6 56 23 07 18 / +212 5 37 88 99 00",
    val whatsappNumber: String = "0656230718",
    val contactEmail: String = "ARECC2014@gmail.com",
    val website: String = "www.arecc-association.ma",
    val currentMandate: String = "2024 - 2027",
    val executiveBoard: List<ExecutiveBoardMember> = listOf(
        ExecutiveBoardMember("ذ. رئيس الجمعية (المشرف العام)", "رئيس الجمعية", "+212 661 234567", "president@arecc.ma"),
        ExecutiveBoardMember("الأستاذة مريم الفاسي", "نائبة الرئيس", "+212 662 345678", "vice.president@arecc.ma"),
        ExecutiveBoardMember("ذ. رشيد العمراني", "الكاتب العام", "+212 663 456789", "secretary@arecc.ma"),
        ExecutiveBoardMember("الأستاذة فاطمة الزهراء البقالي", "نائبة الكاتب العام", "+212 664 567890", "deputy.secretary@arecc.ma"),
        ExecutiveBoardMember("ذ. كريم المنصوري", "أمين المال", "+212 665 678901", "treasurer@arecc.ma"),
        ExecutiveBoardMember("ذ. حمزة التازي", "نائب أمين المال", "+212 666 789012", "deputy.treasurer@arecc.ma"),
        ExecutiveBoardMember("ذ. سمير الودغيري", "مستشار مكلف بأنشطة التأطير والتخييم", "+212 667 890123", "camping@arecc.ma"),
        ExecutiveBoardMember("الأستاذة حنان العلمي", "مستشارة مكلفة بالتواصل والإعلام", "+212 668 901234", "media@arecc.ma")
    ),
    val partners: List<String> = listOf(
        "وزارة الشباب والثقافة والتواصل - قطاع الشباب",
        "الجامعة الوطنية للتخييم",
        "المبادرة الوطنية للتنمية البشرية (INDH)",
        "مجلس جهة الرباط سلا القنيطرة",
        "مؤسسة محمد الخامس للتضامن"
    ),
    val internalRules: List<String> = listOf(
        "الالتزام بأهداف جمعية النجاح ورسالتها التربوية والتثقيفية والتخييمية والتحلي بروح العمل التطوعي والمسؤولية.",
        "احترام قرارات المكتب المسير وتنسيق جميع الأنشطة وفق الجدولة السنوية المعتمدة والتراخيص الرسمية.",
        "تأمين سلامة جميع الأطفال والشباب والمستفيدين والحفاظ على ممتلكات الجمعية ومعدات التخييم.",
        "الالتزام بالشفافية المالية وتقديم الفواتير والتقارير في الآجال المحددة (أقل من 48 ساعة بعد النشاط).",
        "حفظ سرية البيانات الشخصية للأعضاء والمستفيدين والمؤطرين وفق القوانين الجاري بها العمل."
    ),
    val supervisorGuidelines: List<String> = listOf(
        "قبل النشاط أو المخيم: التأكد من سلامة الفضاء، لائحة المستفيدين والمؤطرين، المواد اللوجستيكية، والملف الصحي.",
        "أثناء النشاط أو المخيم: الالتزام بالبرنامج الزمني، توثيق الورشات، تدوين الملاحظات وتفعيل ميثاق السلامة والانضباط.",
        "بعد النشاط: تقييم تفاعل المستفيدين، حصر المصاريف، ورفع تقرير النشاط للكاتب العام عبر التطبيق."
    )
)

