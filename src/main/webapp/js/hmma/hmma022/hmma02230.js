//カレンダー
$(document).ready(function(){

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

});

//来店時期にカレンダーを追加
function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#comingStoreStart').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
  $('#comingStoreEnd').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
}

//アフターフォローメール配信リストへ追加
function addAfterFollowMailSendTemp(idx, kokyakuCd)
{
	//Ajaxレスポンス
	function hmma_hmma022_hmma02230Page_ajaxAddAfterFollowMailSendTemp(res){
		$("#afterFollowMailSendCount").val(res);
	}

	var chk = $("[id*='" + idx + ":kyaCheck']").attr("checked");

	if (chk == false) $("#allchk").attr("checked", false);
	
	//パラメータ設定
	var p = {"chk":chk, "kokyakuCd":kokyakuCd};
	//テンポラリ配信リストに1件追加
	Kumu.Ajax.executeTeedaAjax(hmma_hmma022_hmma02230Page_ajaxAddAfterFollowMailSendTemp, p);
}

//アフターフォローメール配信数が0件の場合、メッセージを表示
function checkAfterFollowMailSendTemp(methodId)
{
 	if ($("#afterFollowMailSendCount").val() == 0) 
		if (!window.confirm('顧客が選択されていません。このまま進めますか？')) return false;
	linkSubmit(methodId);
}