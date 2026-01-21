<%@include file="includes/header.jsp" %>
<div class="container" style="display:flex; justify-content:center; align-items:center; min-height:60vh;">
    <div style="background:white; padding:40px; border-radius:12px; text-align:center; box-shadow:0 10px 25px rgba(0,0,0,0.1); max-width: 700px;">
        
        <h2 style="margin-bottom: 20px;">Scan to Pay</h2>
        
        <div style="display: flex; gap: 20px; justify-content: center; margin-bottom: 25px; flex-wrap: wrap;">
            
            <div style="text-align: center;">
                <img src="${pageContext.request.contextPath}/assets/images/duitnow.png" 
                     alt="DuitNow" 
                     style="width: 200px; height: auto; border-radius: 8px; border: 1px solid #eee;">
                <p style="font-size: 0.9rem; color: #888; margin-top: 5px;">DuitNow</p>
            </div>

            <div style="text-align: center;">
                <img src="${pageContext.request.contextPath}/assets/images/tng.png" 
                     alt="TnG eWallet" 
                     style="width: 200px; height: auto; border-radius: 8px; border: 1px solid #eee;">
                <p style="font-size: 0.9rem; color: #888; margin-top: 5px;">TnG eWallet</p>
            </div>
            
        </div>
        <p style="color:#666; margin-bottom:30px;">Pay with DuitNow OR TnG eWallet</p>
        
        <a href="cart?action=checkout" class="btn-checkout" style="text-decoration:none; padding:15px 40px; display:inline-block;">
            I HAVE PAID
        </a>
    </div>
</div>
<%@include file="includes/footer.jsp" %>