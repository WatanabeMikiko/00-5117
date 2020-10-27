$(document).ready(function(){
	periodCalendarRefresh();
});

function prevPeriod(){
	var dispIndex = new Number(document.getElementById("calendarDispIndex").value);
	if(dispIndex > 0){
		dispIndex -= 1;
		document.getElementById("calendarDispIndex").value = dispIndex;
		periodCalendarRefresh();
	}
}

function nextPeriod(){
	var dispIndex = new Number(document.getElementById("calendarDispIndex").value);
	var monthlyList = document.getElementById("monthCalendarCenter").children;
	if(dispIndex < (monthlyList.length - 3)){
		dispIndex += 1;
		document.getElementById("calendarDispIndex").value = dispIndex;
		periodCalendarRefresh();
	}
}

function periodCalendarRefresh(){
	var periodList = document.getElementById("monthCalendarCenter").children;
	var dispIndex = new Number(document.getElementById("calendarDispIndex").value);

	for(index = 0 ; index < periodList.length ; index++){
		if(index < dispIndex){
			periodList[index].style.display = "none";
		}else if(index >= dispIndex + 3){
			periodList[index].style.display = "none";
		}else if(index == dispIndex){
			periodList[index].className = "periodCalendarBox borderCancel";
			periodList[index].style.display = "";
		}else{
			periodList[index].className = "periodCalendarBox";
			periodList[index].style.display = "";
		}
	}
}
