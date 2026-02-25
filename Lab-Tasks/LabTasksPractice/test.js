// for dark mood 
document.body.style.backgroundColor="hsl(0,0%,15%)"

// for changing name for example hello user to actual user name 
const username="rana"
const welcomemsg=document.getElementById("welcome-msg")

welcomemsg.textContent += username ===""? `guest` : username