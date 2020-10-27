/*----------------------------------------------*/
/* 初期処理									　　								*/
/*----------------------------------------------*/
/**
 * ページロード時設定・処理
 */
j$(document).ready(

	function () {
		
		// 各オブジェクトの設定
		settingObject();
		
		// 各イベントの関連付け
		settingEvent();
	}
);

/**
 * 各オブジェクトの設定
 */
function settingObject() {
	
	// アラート通知時間入力コンボボックスの設定
	window.dhx_globalImgPath="../../../img/jquery/dhtmlxCombo/";
	dhtmlXComboFromSelect("alertTime");
}