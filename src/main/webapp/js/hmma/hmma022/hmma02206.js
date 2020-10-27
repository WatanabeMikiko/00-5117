/**
* 日付選択部分のカレンダー
*/
$("#selMonth").ready(function(){
	// 日付入力カレンダーの設定
	$("#selMonth").monthCalendar({
		minDate:$("#firstMonth").val(),
		maxDate:$("#lastMonth").val(),
		dateFormat:"yyyy年M月",
		btnImage:"../../../img/hmma/icon/calendar_s.png",
		btnTitle:"分析終了月"
	});
});
