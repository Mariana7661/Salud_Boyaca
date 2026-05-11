<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<fmt:setLocale value="${sessionScope.lang != null ? sessionScope.lang : 'es'}" />
<fmt:setBundle basename="messages" />

<!DOCTYPE html>
<html lang="${sessionScope.lang != null ? sessionScope.lang : 'es'}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><fmt:message key="otp.title" /></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/saludboyaca.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
    <div class="login-wrapper">
        <div class="otp-card" style="max-width: 420px; width: 100%;">
            <div class="otp-header">
                <i class="fas fa-shield-alt"></i> <fmt:message key="otp.title" />
            </div>
            <div class="otp-body">
                <p style="text-align: center; margin-bottom: 1rem; color: #555;">
                    <fmt:message key="otp.instruction" />
                </p>
                <p style="text-align: center; margin-bottom: 1.5rem; font-weight: 600; color: var(--color-primario);">
                    adm***@saludboyaca.gov.co
                </p>

                <c:if test="${not empty error}">
                    <p style="color: var(--color-rojo); text-align: center; margin-bottom: 1rem; font-weight: 500;">
                        ${error}
                    </p>
                </c:if>

                <form action="verificar-otp" method="POST">
                    <div class="form-group">
                        <input type="text" name="codigo" class="form-control otp-input" maxlength="6" placeholder="000000" required autofocus>
                    </div>
                    
                    <div class="otp-timer" id="otpTimer">5:00</div>
                    
                    <button type="submit" class="btn-saludboyaca" style="width: 100%; padding: 1rem; font-size: 1.1rem; background-color: var(--color-morado);">
                        <fmt:message key="otp.button" />
                    </button>
                </form>
                
                <div class="login-links">
                    <a href="#" id="resendLink"><fmt:message key="otp.resend" /></a>
                </div>
            </div>
        </div>
    </div>

    <script>
        let timeLeft = 300;
        const timerElement = document.getElementById('otpTimer');
        const resendLink = document.getElementById('resendLink');

        function updateTimer() {
            const minutes = Math.floor(timeLeft / 60);
            const seconds = timeLeft % 60;
            timerElement.textContent = `${minutes}:${seconds.toString().padStart(2, '0')}`;
            
            if (timeLeft < 60) {
                timerElement.classList.add('warning');
            }
            
            if (timeLeft > 0) {
                timeLeft--;
                setTimeout(updateTimer, 1000);
            }
        }

        updateTimer();
    </script>
</body>
</html>
