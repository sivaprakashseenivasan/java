
var username=document.getElementById("user-change");
var inputname=document.getElementById("name-logii");
var inputbtn=document.getElementById("submit-btn");

inputbtn.addEventListener("click",()=>{
	username.textContent=inputname.textContent;
})

