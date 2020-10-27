
$(document).ready(function(){
	initDateTimePicker();

	//エラーフラグ初期化
	$("#alertMessageFlg").val("false");
});

//メインフォームの名称を取得する
function getFormName() {
	return '#hmma02817Form';
}