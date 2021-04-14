
$(document).ready(function(){
	initDateTimePicker();

	//エラーフラグ初期化
	$("#alertMessageFlg").val("false");

	$(".inputText.hm02804InputTime.timepicker").timepickerCustomize(5,true,undefined,undefined,false);

});

//メインフォームの名称を取得する
function getFormName() {
	return '#hmma02817Form';
}