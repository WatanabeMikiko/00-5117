$(document).ready(function(){
	if($("#calendarDropdown").length){
		monthCalendarRefresh();
	}
});

function prevYear(){
	var dispIndex = new Number(document.getElementById("calendarDispIndex").value);
	if(dispIndex > 0){
		dispIndex -= 1;
		document.getElementById("calendarDispIndex").value = dispIndex;
		monthCalendarRefresh();
	}
}

function nextYear(){
	var dispIndex = new Number(document.getElementById("calendarDispIndex").value);
	var monthlyList = document.getElementById("monthCalendarCenter").children;
	if(dispIndex < (monthlyList.length - 5)){
		dispIndex += 1;
		document.getElementById("calendarDispIndex").value = dispIndex;
		monthCalendarRefresh();
	}
}

function monthCalendarRefresh(){
	var monthlyList = document.getElementById("monthCalendarCenter").children;
	var dispIndex = new Number(document.getElementById("calendarDispIndex").value);

	for(index = 0 ; index < monthlyList.length ; index++){
		if(index < dispIndex){
			monthlyList[index].style.display = "none";
		}else if(index >= dispIndex + 5){
			monthlyList[index].style.display = "none";
		}else if(index == dispIndex){
			monthlyList[index].className = "monthCalendarBox borderCancel";
			monthlyList[index].style.display = "";
		}else{
			monthlyList[index].className = "monthCalendarBox";
			monthlyList[index].style.display = "";
		}
	}
}
