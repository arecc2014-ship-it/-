package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.entity.UserAccountEntity
import com.example.ui.theme.DangerContainer
import com.example.ui.theme.DangerRed
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoContainer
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
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningContainer
import com.example.ui.theme.WarningOrange
import com.example.viewmodel.AssociationViewModel
import com.example.viewmodel.LoginResult

enum class AuthMode {
    LOGIN,
    REGISTER,
    PENDING_STATUS
}

@Composable
fun AuthRootScreen(
    viewModel: AssociationViewModel
) {
    val loginState by viewModel.loginState.collectAsState()
    var authMode by remember { mutableStateOf(AuthMode.LOGIN) }
    var pendingUser by remember { mutableStateOf<UserAccountEntity?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    when (val state = loginState) {
        is LoginResult.PendingApproval -> {
            authMode = AuthMode.PENDING_STATUS
            pendingUser = state.user
        }
        is LoginResult.Error -> {
            errorMessage = state.message
        }
        is LoginResult.Rejected -> {
            errorMessage = "تم رفض طلب التسجيل: ${state.reason}"
        }
        else -> {}
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SleekBackground)
    ) {
        when (authMode) {
            AuthMode.LOGIN -> {
                LoginContent(
                    isLoading = loginState is LoginResult.Loading,
                    errorMessage = errorMessage,
                    onLogin = { identifier, password ->
                        errorMessage = null
                        viewModel.login(identifier, password)
                    },
                    onQuickAdmin = {
                        errorMessage = null
                        viewModel.quickLoginAsAdmin()
                    },
                    onNavigateToRegister = {
                        errorMessage = null
                        viewModel.resetLoginState()
                        authMode = AuthMode.REGISTER
                    }
                )
            }
            AuthMode.REGISTER -> {
                RegisterContent(
                    onRegister = { fullName, email, phone, cin, password, role, dept, bio ->
                        errorMessage = null
                        viewModel.registerNewAccount(
                            fullName = fullName,
                            email = email,
                            phone = phone,
                            cin = cin,
                            passwordInput = password,
                            requestedRole = role,
                            department = dept,
                            motivation = bio,
                            onSuccess = { newUser ->
                                pendingUser = newUser
                                authMode = AuthMode.PENDING_STATUS
                            },
                            onError = { err ->
                                errorMessage = err
                            }
                        )
                    },
                    onBackToLogin = {
                        errorMessage = null
                        viewModel.resetLoginState()
                        authMode = AuthMode.LOGIN
                    }
                )
            }
            AuthMode.PENDING_STATUS -> {
                pendingUser?.let { user ->
                    PendingApprovalContent(
                        user = user,
                        onRefreshStatus = {
                            viewModel.checkUserRegistrationStatus(user.id) { updated ->
                                if (updated != null) {
                                    pendingUser = updated
                                    if (updated.status == "APPROVED") {
                                        viewModel.setUserSession(updated)
                                    }
                                }
                            }
                        },
                        onLogout = {
                            viewModel.logout()
                            pendingUser = null
                            authMode = AuthMode.LOGIN
                        }
                    )
                } ?: run {
                    authMode = AuthMode.LOGIN
                }
            }
        }
    }
}

@Composable
fun LoginContent(
    isLoading: Boolean,
    errorMessage: String?,
    onLogin: (String, String) -> Unit,
    onQuickAdmin: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    var identifier by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Logo with Badge
        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(2.dp, SleekBlueContainer, CircleShape)
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = com.example.R.drawable.app_logo),
                contentDescription = "شعار جمعية النجاح",
                modifier = Modifier.fillMaxSize().clip(CircleShape),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "جمعية النجاح للتربية والثقافة والتخييم",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = SleekTextDark,
            textAlign = TextAlign.Center
        )
        Text(
            text = "A.R.E.C.C - المنظومة الرقمية للتدبير والتأطير",
            fontSize = 12.sp,
            color = SleekBluePrimary,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Main Login Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp)
            ) {
                Text(
                    text = "تسجيل الدخول",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = SleekTextDark
                )
                Text(
                    text = "أدخل بيانات حسابك المعتمد للدخول إلى الفضاء الرقمي",
                    fontSize = 12.sp,
                    color = SleekTextSecondary,
                    modifier = Modifier.padding(top = 2.dp, bottom = 18.dp)
                )

                if (!errorMessage.isNullOrBlank()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(DangerContainer)
                            .padding(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, contentDescription = null, tint = DangerRed, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(errorMessage, color = DangerRed, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                }

                // Identifier input
                OutlinedTextField(
                    value = identifier,
                    onValueChange = { identifier = it },
                    label = { Text("البريد الإلكتروني / رقم الهاتف / CIN", fontSize = 12.sp) },
                    placeholder = { Text("أدخل بريدك الإلكتروني أو المعرف", fontSize = 11.sp, color = SleekTextSecondary) },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = SleekBluePrimary) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("login_identifier_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SleekBackground,
                        unfocusedContainerColor = SleekBackground,
                        focusedBorderColor = SleekBluePrimary,
                        unfocusedBorderColor = SleekBorder
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Password input
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("كلمة المرور", fontSize = 12.sp) },
                    placeholder = { Text("••••••••", fontSize = 11.sp) },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = SleekBluePrimary) },
                    trailingIcon = {
                        IconButton(onClick = { showPassword = !showPassword }) {
                            Icon(
                                if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = null,
                                tint = SleekTextSecondary
                            )
                        }
                    },
                    visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("login_password_input"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SleekBackground,
                        unfocusedContainerColor = SleekBackground,
                        focusedBorderColor = SleekBluePrimary,
                        unfocusedBorderColor = SleekBorder
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Submit Button
                Button(
                    onClick = { onLogin(identifier, password) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("login_submit_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SleekBluePrimary),
                    enabled = !isLoading
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                    } else {
                        Text("تسجيل الدخول", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Registration Prompter Box
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SleekBlueContainer.copy(alpha = 0.35f)),
            border = androidx.compose.foundation.BorderStroke(1.dp, SleekBlueContainer)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "ليس لديك حساب معتمد بعد؟",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = SleekBlueDark
                )
                Text(
                    text = "قدّم طلب انضمام وتسجيل جديد، وسيتم تفعيل حسابك فور مراجعته والموافقة عليه من طرف إدارة الجمعية.",
                    fontSize = 11.sp,
                    color = SleekTextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                )
                Button(
                    onClick = onNavigateToRegister,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("navigate_to_register_btn"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SleekBlueDark)
                ) {
                    Icon(Icons.Default.Badge, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("طلب تسجيل حساب جديد (عضو / مؤطر)", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun RegisterContent(
    onRegister: (String, String, String, String, String, String, String, String) -> Unit,
    onBackToLogin: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var cin by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var requestedRole by remember { mutableStateOf("مؤطر تربوي وتخييم") }
    var department by remember { mutableStateOf("لجنة التأطير والتخييم") }
    var motivation by remember { mutableStateOf("") }
    var localError by remember { mutableStateOf<String?>(null) }
    var showPassword by remember { mutableStateOf(false) }

    val roleOptions = listOf(
        "مؤطر تربوي وتخييم",
        "عضو جمعية منخرط",
        "متطوع في الأنشطة",
        "مسير إداري / مساعد"
    )

    val deptOptions = listOf(
        "لجنة التأطير والتخييم",
        "لجنة الأنشطة الثقافية والتربوية",
        "لجنة العمل الاجتماعي والتضامن",
        "لجنة التواصل والإعلام"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackToLogin) {
                Icon(Icons.Default.Refresh, contentDescription = "رجوع", tint = SleekBluePrimary)
            }
            Spacer(modifier = Modifier.width(4.dp))
            Column {
                Text(
                    text = "طلب تسجيل حساب جديد",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = SleekTextDark
                )
                Text(
                    text = "جمعية النجاح للتربية والثقافة والتخييم",
                    fontSize = 11.sp,
                    color = SleekBluePrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Important Mandate Info Notice
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = InfoContainer),
            border = androidx.compose.foundation.BorderStroke(1.dp, InfoBlue.copy(alpha = 0.3f))
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(Icons.Default.Info, contentDescription = null, tint = InfoBlue, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "ملاحظة هامة: وفقاً لميثاق جمعية النجاح، يتم تسجيل طلبك في المنظومة ويبقى في حالة «قيد المراجعة» حتى تقوم إدارة الجمعية بالتحقق من الهوية والموافقة على اعتماد الحساب.",
                    fontSize = 11.sp,
                    color = Color(0xFF0C4A6E),
                    lineHeight = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (localError != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(DangerContainer)
                    .padding(12.dp)
            ) {
                Text(localError!!, color = DangerRed, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Form Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                // Full Name
                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = { Text("الاسم الكامل *", fontSize = 12.sp) },
                    placeholder = { Text("مثال: ذ. ياسين المرابط", fontSize = 11.sp) },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = SleekBluePrimary) },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().testTag("register_fullname_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Phone & CIN Row
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("رقم الهاتف *", fontSize = 12.sp) },
                        placeholder = { Text("06XXXXXXXX", fontSize = 11.sp) },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = SleekBluePrimary) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).testTag("register_phone_input")
                    )
                    OutlinedTextField(
                        value = cin,
                        onValueChange = { cin = it },
                        label = { Text("رقم البطاقة (CIN) *", fontSize = 12.sp) },
                        placeholder = { Text("BK123456", fontSize = 11.sp) },
                        leadingIcon = { Icon(Icons.Default.Badge, contentDescription = null, tint = SleekBluePrimary) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).testTag("register_cin_input")
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Email
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("البريد الإلكتروني", fontSize = 12.sp) },
                    placeholder = { Text("yassine@example.com", fontSize = 11.sp) },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = SleekBluePrimary) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().testTag("register_email_input")
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Requested Role
                Text("الصفة المطلوبة في الجمعية:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SleekTextDark)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    roleOptions.take(2).forEach { role ->
                        val isSelected = requestedRole == role
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { requestedRole = role },
                            color = if (isSelected) SleekBluePrimary else SleekBackground,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) SleekBluePrimary else SleekBorder
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = role,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center,
                                color = if (isSelected) Color.White else SleekTextDark,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    roleOptions.drop(2).forEach { role ->
                        val isSelected = requestedRole == role
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { requestedRole = role },
                            color = if (isSelected) SleekBluePrimary else SleekBackground,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) SleekBluePrimary else SleekBorder
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = role,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center,
                                color = if (isSelected) Color.White else SleekTextDark,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Passwords
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("كلمة المرور *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = SleekBluePrimary) },
                    visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { showPassword = !showPassword }) {
                            Icon(if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility, contentDescription = null)
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().testTag("register_password_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("تأكيد كلمة المرور *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = SleekBluePrimary) },
                    visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().testTag("register_confirm_password_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Motivation / Bio
                OutlinedTextField(
                    value = motivation,
                    onValueChange = { motivation = it },
                    label = { Text("نبذة عن الخبرة أو دافع الانضمام", fontSize = 12.sp) },
                    placeholder = { Text("مثال: حاصل على دبلوم مدرب مخيمات، تجربة في التأطير المسرحي والتنشيط...", fontSize = 11.sp) },
                    maxLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().testTag("register_motivation_input")
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Submit Button
                Button(
                    onClick = {
                        if (fullName.isBlank() || phone.isBlank() || cin.isBlank() || password.isBlank()) {
                            localError = "يرجى تعبئة كافة الحقول الإلزامية المؤشر عليها بنجمة (*)"
                            return@Button
                        }
                        if (password != confirmPassword) {
                            localError = "كلمتا المرور غير متطابقتين!"
                            return@Button
                        }
                        localError = null
                        onRegister(
                            fullName,
                            email,
                            phone,
                            cin,
                            password,
                            requestedRole,
                            department,
                            motivation
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("submit_registration_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SleekBluePrimary)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("إرسال طلب التسجيل إلى الإدارة", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = onBackToLogin) {
            Text("لديك حساب بالفعل؟ تسجيل الدخول", color = SleekBluePrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun PendingApprovalContent(
    user: UserAccountEntity,
    onRefreshStatus: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Hourglass Icon with Pulsing Effect Container
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(WarningContainer)
                .border(2.dp, WarningOrange.copy(alpha = 0.5f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.HourglassEmpty,
                contentDescription = "قيد المراجعة",
                tint = WarningOrange,
                modifier = Modifier.size(52.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "طلبك قيد المراجعة والموافقة",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = SleekTextDark,
            textAlign = TextAlign.Center
        )
        Text(
            text = "جمعية النجاح للتربية والثقافة والتخييم",
            fontSize = 13.sp,
            color = SleekBluePrimary,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Info Summary Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorderLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                    Text("حالة الطلب:", fontSize = 12.sp, color = SleekTextSecondary)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(WarningContainer)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text("في انتظار موافقة الإدارة ⏳", color = WarningOrange, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Divider(color = SleekBorderLight)
                Spacer(modifier = Modifier.height(14.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("الاسم الكامل:", fontSize = 12.sp, color = SleekTextSecondary)
                    Text(user.fullName, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SleekTextDark)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("الصفة المطلوبة:", fontSize = 12.sp, color = SleekTextSecondary)
                    Text(user.requestedRole, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SleekBluePrimary)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("رقم البطاقة (CIN):", fontSize = 12.sp, color = SleekTextSecondary)
                    Text(user.cin, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = SleekTextDark)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("تاريخ إرسال الطلب:", fontSize = 12.sp, color = SleekTextSecondary)
                    Text(user.registrationDate, fontSize = 12.sp, color = SleekTextDark)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SleekBackground)
                        .padding(12.dp)
                ) {
                    Text(
                        text = "مرحباً بك! تم تسجيل طلبك بنجاح في قاعدة بيانات الجمعية، وهو معروض حالياً على أنظار المكتب المسير للتحقق والمصادقة وتعيين صلاحياتك.",
                        fontSize = 11.sp,
                        color = SleekTextSecondary,
                        lineHeight = 16.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Refresh Status Button
        Button(
            onClick = onRefreshStatus,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("refresh_approval_status_btn"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SleekBluePrimary)
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("تحقق من حالة الموافقة الآن", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .testTag("pending_logout_btn"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = SleekTextSecondary),
            border = androidx.compose.foundation.BorderStroke(1.dp, SleekBorder)
        ) {
            Text("تسجيل الخروج والعودة لاحقاً", fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Contact Admin Info
        Text(
            text = "للاستفسار أو تسريع التفعيل: ARECC2014@gmail.com | 0661234567",
            fontSize = 11.sp,
            color = SleekTextSecondary,
            textAlign = TextAlign.Center
        )
    }
}
