package com.example.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        ActivityEntity::class,
        AttendeeEntity::class,
        ReportEntity::class,
        AnnouncementEntity::class,
        MessageEntity::class,
        NotificationEntity::class,
        UserAccountEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun activityDao(): ActivityDao
    abstract fun attendeeDao(): AttendeeDao
    abstract fun reportDao(): ReportDao
    abstract fun announcementDao(): AnnouncementDao
    abstract fun messageDao(): MessageDao
    abstract fun notificationDao(): NotificationDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "jamiyati_database.db"
                )
                    .addCallback(AppDatabaseCallback(scope))
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class AppDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateInitialData(database)
                }
            }
        }

        private suspend fun populateInitialData(db: AppDatabase) {
            // Seed Activities
            val activities = listOf(
                ActivityEntity(
                    id = 1,
                    title = "دورة تدريبية في مهارات التأطير والتنشيط التربوي",
                    category = "تكويني",
                    projectTitle = "مشروع شباب رائد 2026",
                    description = "ورشة تطبيقية مكثفة لفائدة المؤطرين الجدد حول بيداغوجيا اللعب، تدبير النزاعات، وإعداد الجذاذات التربوية الميدانية.",
                    location = "المركز السوسيو-ثقافي الأمل، الرباط",
                    startDate = "2026-08-25",
                    endDate = "2026-08-26",
                    time = "09:30 - 16:30",
                    status = "قيد الإنجاز",
                    budgetAllocated = 4500.0,
                    budgetSpent = 3200.0,
                    leadSupervisorName = "ذ. سمير الودغيري",
                    targetBeneficiariesCount = 35,
                    actualAttendeesCount = 31,
                    milestonesRaw = "تأكيد حجز القاعة:1,طباعة الدلائل التكوينية:1,توفير وجبات الاستراحة:1,توزيع شهادات المشاركة:0"
                ),
                ActivityEntity(
                    id = 2,
                    title = "القافلة التضامنية والطبية لدعم الأسر المعوزة",
                    category = "اجتماعي",
                    projectTitle = "مبادرة دفء وأمل",
                    description = "توزيع قفف غذائية، أغطية وملابس شتوية، مع إجراء فحوصات طبية عامة وتوزيع أدوية بالمناطق الجبلية المجاورة.",
                    location = "جماعة وادي البور - إقليم الحوز",
                    startDate = "2026-08-10",
                    endDate = "2026-08-12",
                    time = "08:00 - 18:00",
                    status = "مكتمل",
                    budgetAllocated = 18000.0,
                    budgetSpent = 17450.0,
                    leadSupervisorName = "الأستاذة مريم الفاسي",
                    targetBeneficiariesCount = 200,
                    actualAttendeesCount = 224,
                    milestonesRaw = "جمع التبرعات العينية:1,تنسيق التراخيص مع السلطات:1,شحن المساعدات عبر الشاحنات:1,توزيع القفف والفحوصات:1,رفع التقرير الختامي:1"
                ),
                ActivityEntity(
                    id = 3,
                    title = "المخيم الربيعي السنوي للطفولة والإبداع",
                    category = "تربوي",
                    projectTitle = "أجيال الغد المشرق",
                    description = "مخيم صيفي/ربيعي يضم ورشات روبوتيكس، مسرح، خرجات استكشافية، وأنشطة تنمية الذات تحت إشراف طاقم مؤطرين معتمدين.",
                    location = "مركز التخييم رأس الماء - إفران",
                    startDate = "2026-09-05",
                    endDate = "2026-09-12",
                    time = "مستمر (7 أيام)",
                    status = "قيد التخطيط",
                    budgetAllocated = 32000.0,
                    budgetSpent = 6500.0,
                    leadSupervisorName = "ذ. رشيد العمراني",
                    targetBeneficiariesCount = 80,
                    actualAttendeesCount = 0,
                    milestonesRaw = "تسجيل الأطفال المشاركين:1,معاينة مركز الإيواء:1,الحصول على رخصة التخييم الوزارية:0,تجهيز حقائب المؤطرين:0"
                ),
                ActivityEntity(
                    id = 4,
                    title = "الملتقى الثقافي والمسرحي للشباب",
                    category = "ثقافي",
                    projectTitle = "مسرح الحي للتعبير والابتكار",
                    description = "عروض مسرحية هادفة تعالج قضايا التربية الإيجابية والمواطنة بمشاركة فرق شبابية من مختلف أحياء المدينة.",
                    location = "مسرح المنصور - يعقوب المنصور",
                    startDate = "2026-08-28",
                    endDate = "2026-08-29",
                    time = "18:00 - 21:00",
                    status = "قيد الإنجاز",
                    budgetAllocated = 8000.0,
                    budgetSpent = 4100.0,
                    leadSupervisorName = "الأستاذة حنان العلمي",
                    targetBeneficiariesCount = 150,
                    actualAttendeesCount = 135,
                    milestonesRaw = "اختيار النصوص المسرحية:1,التدريبات والسينوغرافيا:1,طباعة الملصقات والدعوات:1,حفل الاختتام وتوزيع الجوائز:0"
                ),
                ActivityEntity(
                    id = 5,
                    title = "حملة الحي الأخضر للتشجير وإعادة التدوير",
                    category = "بيئي",
                    projectTitle = "بيئتي مسؤوليتي",
                    description = "غرس 100 شجرة وتزيين الحدائق العمومية المجاورة للمدارس الابتدائية مع ورشات تحسيسية للأطفال.",
                    location = "حي النهضة واليوسفية - الرباط",
                    startDate = "2026-07-20",
                    endDate = "2026-07-20",
                    time = "09:00 - 14:00",
                    status = "مكتمل",
                    budgetAllocated = 2500.0,
                    budgetSpent = 2400.0,
                    leadSupervisorName = "ذ. كريم المنصوري",
                    targetBeneficiariesCount = 60,
                    actualAttendeesCount = 75,
                    milestonesRaw = "شراء الشتلات وأدوات البستنة:1,التنسيق مع الجماعة الحضرية:1,إشراك شباب الحي في الغرس:1,سقي وصيانة المساحات:1"
                )
            )
            db.activityDao().insertAll(activities)

            // Seed Attendees for Activity 1
            val attendees = listOf(
                AttendeeEntity(activityId = 1, fullName = "ياسين بنجلون", roleType = "مؤطر متدرب", phone = "+212 611 223344", isPresent = true, checkInTime = "09:15"),
                AttendeeEntity(activityId = 1, fullName = "زينب المرابط", roleType = "مؤطرة متدربة", phone = "+212 622 334455", isPresent = true, checkInTime = "09:20"),
                AttendeeEntity(activityId = 1, fullName = "عمر الكتاني", roleType = "مؤطر", phone = "+212 633 445566", isPresent = true, checkInTime = "09:25"),
                AttendeeEntity(activityId = 1, fullName = "سكينة العلمي", roleType = "مؤطرة", phone = "+212 644 556677", isPresent = false, notes = "غياب مبرر بشهادة"),
                AttendeeEntity(activityId = 1, fullName = "أمين الفيلالي", roleType = "مؤطر متدرب", phone = "+212 655 667788", isPresent = true, checkInTime = "09:30"),
                AttendeeEntity(activityId = 1, fullName = "هاجر الصنهاجي", roleType = "منسقة ورشة", phone = "+212 666 778899", isPresent = true, checkInTime = "09:10")
            )
            db.attendeeDao().insertAll(attendees)

            // Seed Reports
            val reports = listOf(
                ReportEntity(
                    id = 1,
                    title = "التقرير الأدبي السنوي الشامل لموسم 2025/2026",
                    reportType = "تقرير أدبي",
                    period = "سنوي",
                    authorName = "ذ. رشيد العمراني (الكاتب العام)",
                    authorRole = "الكاتب العام",
                    content = "عرفت الجمعية خلال هذا الموسم دينامية استثنائية تمثلت في تنفيذ 28 نشاطاً متنوعاً استفاد منها أكثر من 1450 شخصاً، مع تعزيز الشراكات المؤسساتية وإطلاق برنامج تكوين 45 مؤطراً شاباً.",
                    financialSummary = "نسبة إنجاز المخطط السنوي بلغت 92%، مع الحفاظ على التوازن المالي وتوسيع قاعدة المستفيدين.",
                    recommendations = "1. توسيع شبكة الفروع المحلية.\n2. إحداث منصة رقمية للأرشفة.\n3. الرفع من المنح المخصصة للتأطير الميداني.",
                    status = "معتمد",
                    dateString = "2026-08-15"
                ),
                ReportEntity(
                    id = 2,
                    title = "التقرير المالي لحصيلة الربع الثاني 2026",
                    reportType = "تقرير مالي",
                    period = "فصلي",
                    authorName = "ذ. كريم المنصوري (أمين المال)",
                    authorRole = "أمين المال",
                    content = "حصر شامل لجميع المداخيل (منح الشركاء، اشتراكات الأعضاء، تبرعات) والمصاريف (كراء المقر، لوجستيك الأنشطة، التأمين، التنقلات).",
                    financialSummary = "إجمالي المداخيل: 145,000 درهم | إجمالي المصاريف: 98,650 درهم | الرصيد البنكي الحالي: 46,350 درهم.",
                    recommendations = "تسوية الفواتير المعلقة للأنشطة الصيفية وتخصيص احتياطي طوارئ 15% للمخيم المقبل.",
                    status = "معتمد",
                    dateString = "2026-07-30"
                ),
                ReportEntity(
                    id = 3,
                    title = "تقرير نشاط القافلة التضامنية لجماعة وادي البور",
                    reportType = "تقرير نشاط",
                    period = "خاص",
                    authorName = "الأستاذة مريم الفاسي",
                    authorRole = "نائبة الرئيس",
                    content = "تم بنجاح تنظيم القافلة بمشاركة 18 متطوعاً و4 أطباء، تم خلالها فحص 224 مواطناً وتوزيع 200 قفة مؤونة و350 غطاء شتوي وسط إشادة كبيرة من الساكنة والسلطات المحلية.",
                    financialSummary = "الميزانية المصروفة: 17,450 درهم من أصل 18,000 درهم مرصودة.",
                    recommendations = "برمجة قافلة ثانية للمتابعة الطبية قبل حلول فصل الشتاء القادم.",
                    status = "معتمد",
                    dateString = "2026-08-14"
                )
            )
            db.reportDao().insertAll(reports)

            // Seed Announcements
            val announcements = listOf(
                AnnouncementEntity(
                    id = 1,
                    title = "مذكرة إدارية: عقد الاجتماع التنسيقي للجمع العام العادي",
                    type = "مذكرة إدارية",
                    content = "ينهي رئيس الجمعية إلى كافة أعضاء المكتب المسير واللجان الوظيفية أنه تقرر عقد الاجتماع التحضيري يوم السبت القادم بمقر الجمعية على الساعة 16:00 لمناقشة جدول الأعمال والمصادقة على التقريرين الأدبي والمالي.",
                    authorName = "الرئاسة والكتابة العامة",
                    targetAudience = "المكتب المسير فقط",
                    isUrgent = true,
                    dateString = "2026-08-19"
                ),
                AnnouncementEntity(
                    id = 2,
                    title = "إعلان: فتح باب التسجيل في المخيم الربيعي 2026",
                    type = "إعلان عام",
                    content = "تعلن إدارة الجمعية عن انطلاق مرحلة تسجيل الأطفال واليافعين الراغبين في الاستفادة من المخيم التربوي بإفران. المرجو من المؤطرين تعميم المطبوع وجمع الملفات الصحية.",
                    authorName = "لجنة التخييم والأنشطة التربوية",
                    targetAudience = "الجميع",
                    isUrgent = false,
                    dateString = "2026-08-18"
                ),
                AnnouncementEntity(
                    id = 3,
                    title = "تذكير للمؤطرين: تسليم جذاذات الورشات وبطائق التقييم",
                    type = "دعوة اجتماع",
                    content = "يُرجى من كافة الإخوة المؤطرين المشرفين على الورشات الصيفية موافاة الكاتب العام ببطاقات التقييم وسجلات الحضور عبر التطبيق قبل نهاية الأسبوع الجاري.",
                    authorName = "الكتابة العامة",
                    targetAudience = "المؤطرون فقط",
                    isUrgent = false,
                    dateString = "2026-08-16"
                )
            )
            db.announcementDao().insertAll(announcements)

            // Seed Messages
            val messages = listOf(
                MessageEntity(
                    senderName = "ذ. أحمد بنسليمان",
                    senderRole = "رئيس الجمعية",
                    messageText = "السلام عليكم ورحمة الله، مرحباً بجميع أعضاء المكتب والمؤطرين الأفاضل في الفضاء التواصلي الموحد للجمعية.",
                    channel = "عام",
                    timestamp = System.currentTimeMillis() - 7200000
                ),
                MessageEntity(
                    senderName = "الأستاذة مريم الفاسي",
                    senderRole = "نائبة الرئيس",
                    messageText = "وعليكم السلام، نبارك للجميع نجاح القافلة التضامنية الأخيرة، الشكر موصول لكل الطاقم المتطوع.",
                    channel = "عام",
                    timestamp = System.currentTimeMillis() - 3600000
                ),
                MessageEntity(
                    senderName = "ذ. سمير الودغيري",
                    senderRole = "مؤطر تربوي",
                    messageText = "تم إعداد قاعة التكوين بنجاح وجاهزون لاستقبال المؤطرين المتدربين يوم السبت إن شاء الله.",
                    channel = "فضاء المؤطرين",
                    timestamp = System.currentTimeMillis() - 1800000
                ),
                MessageEntity(
                    senderName = "ذ. كريم المنصوري",
                    senderRole = "أمين المال",
                    messageText = "تم تحويل المستحقات الخاصة بتأمين الأنشطة ووصل التأكيد متوفر بالكتابة العامة.",
                    channel = "المكتب المسير",
                    timestamp = System.currentTimeMillis() - 900000
                )
            )
            db.messageDao().insertAll(messages)

            // Seed Notifications
            val notifications = listOf(
                NotificationEntity(
                    title = "مذكرة إدارية عاجلة",
                    body = "تم نشر دعوة لحضور الاجتماع التحضيري للجمع العام يوم السبت.",
                    type = "مذكرة",
                    timeAgo = "منذ ساعتين"
                ),
                NotificationEntity(
                    title = "اكتمال تقرير النشاط",
                    body = "تمت المصادقة على التقرير الأدبي والمالي للقافلة التضامنية.",
                    type = "تقرير",
                    timeAgo = "منذ 5 ساعات"
                ),
                NotificationEntity(
                    title = "تحديث نشاط قادم",
                    body = "نشاط الدورة التكوينية للمؤطرين يبدأ خلال 5 أيام.",
                    type = "نشاط",
                    timeAgo = "أمس"
                )
            )
            db.notificationDao().insertAll(notifications)

            // Seed Users (Admin, Approved Supervisor, Pending Registrations)
            val users = listOf(
                UserAccountEntity(
                    id = 1,
                    fullName = "إدارة جمعية النجاح (المشرف العام)",
                    email = "arecc2014@gmail.com",
                    phone = "0661234567",
                    cin = "ARECC2014",
                    password = "123456",
                    requestedRole = "المشرف العام / رئيس الجمعية",
                    approvedRole = "ADMIN",
                    status = "APPROVED",
                    badgeNumber = "ARECC-ADM-01",
                    department = "المكتب المسير - الرئاسة",
                    registrationDate = "2024-01-10",
                    approvalDate = "2024-01-10",
                    approvedBy = "النظام المؤسساتي",
                    motivationOrBio = "إدارة وتسيير أنشطة ومشاريع جمعية النجاح للتربية والثقافة والتخييم وتعديل كافة البيانات والمعلومات في أي لحظة."
                ),
                UserAccountEntity(
                    id = 2,
                    fullName = "ذ. سمير الودغيري",
                    email = "samir.supervisor@arecc.ma",
                    phone = "0667890123",
                    cin = "AE554433",
                    password = "123",
                    requestedRole = "مؤطر تربوي",
                    approvedRole = "SUPERVISOR",
                    status = "APPROVED",
                    badgeNumber = "ARECC-SUP-01",
                    department = "لجنة الأنشطة والتخييم",
                    registrationDate = "2025-03-15",
                    approvalDate = "2025-03-16",
                    approvedBy = "إدارة الجمعية",
                    motivationOrBio = "مؤطر معتمد، خبرة 6 سنوات في المخيمات الصيفية والتربية الإيجابية."
                ),
                UserAccountEntity(
                    id = 3,
                    fullName = "ياسين المرابط",
                    email = "yassine.morabit@gmail.com",
                    phone = "0678901234",
                    cin = "BK789456",
                    password = "123",
                    requestedRole = "مؤطر تربوي وتخييم",
                    approvedRole = "MEMBER",
                    status = "PENDING",
                    badgeNumber = "",
                    department = "لجنة التأطير والتخييم",
                    registrationDate = "2026-08-19",
                    approvalDate = "",
                    approvedBy = "",
                    motivationOrBio = "حاصل على دبلوم مدرب مخيمات صيفية من وزارة الشباب، أرغب في تأطير الأنشطة والورشات التربوية بجمعية النجاح."
                ),
                UserAccountEntity(
                    id = 4,
                    fullName = "سلمى بنجلون",
                    email = "salma.benjelloun@gmail.com",
                    phone = "0654321987",
                    cin = "CD654321",
                    password = "123",
                    requestedRole = "عضوة متطوعة",
                    approvedRole = "MEMBER",
                    status = "PENDING",
                    badgeNumber = "",
                    department = "لجنة العمل الاجتماعي",
                    registrationDate = "2026-08-20",
                    approvalDate = "",
                    approvedBy = "",
                    motivationOrBio = "طالبة في علم الاجتماع، أود المشاركة في القوافل التضامنية والتكافل المجتمعي والتنظيم الثقافي."
                )
            )
            db.userDao().insertAll(users)
        }
    }
}

