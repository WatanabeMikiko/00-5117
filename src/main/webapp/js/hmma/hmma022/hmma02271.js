if(typeof jQuery != 'undefined'){
	$(document).ready(function(){
		if($('#calendarOpenFlag').size() == 0) return;
		if($('#calendarOpenFlag').val() == 'true'){
			$('#calendarDropdown').addClass('dropdownNormal dropdownNormal_open');
			$('#calendarOpenCloseContainer').css('display', '');
			$('#calendarOpenClose').html('カレンダーを閉じる');
		}
	});
}

//カレンダー開閉
function calendarOpenClose(){
	if(document.getElementById("calendarOpenCloseContainer").style.display == "none"){
		document.getElementById("calendarDropdown").className = "dropdownNormal dropdownNormal_open";
		document.getElementById("calendarOpenCloseContainer").style.display = "";
		$('#calendarOpenClose').html('カレンダーを閉じる');
		if($('#calendarOpenFlag').size() > 0) $('#calendarOpenFlag').val(true);
	}else{
		document.getElementById("calendarDropdown").className = "dropdownNormal dropdownNormal_close";
		document.getElementById("calendarOpenCloseContainer").style.display = "none";
		$('#calendarOpenClose').html('カレンダーを開く');
		if($('#calendarOpenFlag').size() > 0) $('#calendarOpenFlag').val(false);
	}
}

//月間カレンダー選択時処理
function selectMonthlyCalendar(year,month){
	document.getElementById('year').value = year;
	document.getElementById('month').value = month;
	linkSubmit("doSelectMonthlyCalendar");
}
