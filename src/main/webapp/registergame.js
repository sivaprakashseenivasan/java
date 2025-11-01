/**
 * 
 */

/* visible /hidden */
var lgbtn=document.getElementById("loginidd");
var mainreg=document.getElementById("reg-id");

var rgbtn=document.getElementById("register-link");
var subregi=document.getElementById("login-link");

var loginbtn=document.getElementById("login-idd");
var registerbtn=document.getElementById("register-idd");

var registerpath=document.getElementById("register-path");

lgbtn.addEventListener("click",()=>{
	event.preventDefault();
    mainreg.style.display="block";
    loginbtn.style.display="block";
	registerbtn.style.display="none";
})

rgbtn.addEventListener("click",()=>{
    registerbtn.style.display="block";
    loginbtn.style.display="none";
    
})

subregi.addEventListener("click",()=>{
    loginbtn.style.display="block";
    registerbtn.style.display="none";
})

/*close tab*/ 
var closebtn=document.getElementById("close-btn-close");
closebtn.addEventListener("click",()=>{
    mainreg.style.display="none";
    registerbtn.style.display="none";
	loginbtn.style.display="none";
})


