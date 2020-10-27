//カレンダー
$(document).ready(function(){
	// 日付入力Datepickerの設定
	$('#calendarContainer').datepicker({
		defaultDate:document.getElementById("kijyunDateStart").value,
		dateFormat:'yy/mm/dd',
		showMonthAfterYear:true,
		dayNamesMin:['日','月','火','水','木','金','土'],
		monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月'],
		maxDate:document.getElementById("kijyunDateEnd").value,
		beforeShowDay:function(date){
			if(Date.parse(document.getElementById("kijyunDateStart").value) <= date && date <= Date.parse(document.getElementById("kijyunDateEnd").value)){
				return [true,"calendarCheck"];
			}
			return [true,""];
		},
		onSelect:function(date) {
			document.getElementById("kijyunDateStart").value = date;
			document.getElementById('calendarSelected').value = true;
			$("form[id^='hmma060']").get(0).submit();
		}
	});

	// 日付入力Datepickerの設定
	$('#calendarContainerEnd').datepicker({
		defaultDate:document.getElementById("kijyunDateEnd").value,
		dateFormat:'yy/mm/dd',
		showMonthAfterYear:true,
		dayNamesMin:['日','月','火','水','木','金','土'],
		monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月'],
		minDate:document.getElementById("kijyunDateStart").value,
		maxDate:document.getElementById("selMaxDate").value,
		beforeShowDay:function(date){
			if(Date.parse(document.getElementById("kijyunDateStart").value) <= date && date <= Date.parse(document.getElementById("kijyunDateEnd").value)){
				return [true,"calendarCheck"];
			}
			return [true,""];
		},
		onSelect:function(date) {
			document.getElementById("kijyunDateEnd").value = date;
			document.getElementById('calendarSelected').value = true;
			$("form[id^='hmma060']").get(0).submit();
		}
	});

});
