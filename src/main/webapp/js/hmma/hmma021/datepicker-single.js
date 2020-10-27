//カレンダー
$(document).ready(function(){
	var minDate = "";
	if(document.getElementById("selMinDate") != null){
		minDate = document.getElementById("selMinDate").value;
	}
	
	// 日付入力Datepickerの設定
	$('#calendarContainer').datepicker({
		defaultDate:document.getElementById("kijyunDate").value,
		dateFormat:'yy/mm/dd',
		showMonthAfterYear:true,
		dayNamesMin:['日','月','火','水','木','金','土'],
		monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月'],
		maxDate:document.getElementById("selMaxDate").value,
		minDate:minDate,
		beforeShowDay:function(date){
			if(Date.parse(document.getElementById("kijyunDate").value) == Date.parse(date)){
				return [true,"calendarCheck"];
			}
			return [true,""];
		},
		onSelect:function(date) {
			document.getElementById("kijyunDate").value = date;
			document.getElementById('calendarSelected').value = true;
			$("form[id^='hmma021']").get(0).submit();
		}
	});

});
