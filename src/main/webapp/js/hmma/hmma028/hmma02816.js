$(document).ready(function(){

	//スクロール位置の移動
	$("#scrollView").scrollTop($("#scrollYVal").val());
	//エラーフラグ初期化
	$("#alertMessageFlg").val("false");
});



function scrollSaveSubmit(btnId){

	//スクロール位置の保存
	$("#scrollYVal").val($("#scrollView").scrollTop());

	linkSubmit(btnId);
}
