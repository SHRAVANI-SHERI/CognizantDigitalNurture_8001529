/* Welcome Message */

console.log(
"Welcome to the Community Portal"
);

window.onload = function(){

alert("Page Loaded Successfully");

/* Local Storage */

let saved =
localStorage.getItem(
"preferredEvent"
);

if(saved){

eventSelect.value = saved;

}

}

/* Form Submit */

document.getElementById("eventForm")
.addEventListener("submit", function(e){

e.preventDefault();

alert("Registration Successful");

/* Reset Form */

document.getElementById("eventForm")
.reset();

/* Reset Character Count */

document.getElementById("charCount")
.innerHTML =
"Characters : 0";

/* Clear Fee */

document.getElementById("fee")
.innerHTML = "";

});

/* Phone Validation */

function validatePhone(){

let phone =
document.getElementById("phone")
.value;

if(phone.length != 10){

alert(
"Phone number must be 10 digits"
);

}

}

/* Event Fee */

function showFee(value){

if(value == "Music"){

document.getElementById("fee")
.innerHTML =
"Fee : 100";

}

else if(value == "Sports"){

document.getElementById("fee")
.innerHTML =
"Fee : 200";

}

}

/* Character Count */

function countChars(){

let text =
document.getElementById("feedback")
.value;

document.getElementById("charCount")
.innerHTML =
"Characters : " + text.length;

}

/* Image Enlarge */

let currentImage = null;

function enlargeImage(img){

if(currentImage){

currentImage.style.width =
"220px";

}

img.style.width = "420px";

currentImage = img;

}

/* Video */

function videoReady(){

document.getElementById(
"videoMessage"
).innerHTML =

"Video loaded successfully!";

}

/* Local Storage */

let eventSelect =
document.getElementById(
"eventType"
);

eventSelect.addEventListener(
"change",

function(){

localStorage.setItem(
"preferredEvent",
this.value
);

});

/* Clear Preferences */

function clearPrefs(){

localStorage.clear();

sessionStorage.clear();

alert("Preferences Cleared");

}

/* Geolocation */

function findLocation(){

navigator.geolocation
.getCurrentPosition(

success,
error,

{
enableHighAccuracy:true,
timeout:5000
}

);

}

function success(position){

document.getElementById(
"location"
).innerHTML =

"Latitude : " +

position.coords.latitude +

"<br>Longitude : " +

position.coords.longitude;

}

function error(error){

alert(
"Unable to fetch location"
);

console.log(error);

}

/* Dark Mode */

function toggleMode(){

document.body.classList.toggle(
"dark"
);

}