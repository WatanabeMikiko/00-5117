

//カレンダー
$(document).ready(function(){

	// 日付入力Datepickerの設定
  $('#scOpenDateIns').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin : ['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });

});






// 店舗リスト選択時処理
var changeMontjly = function(myform){
	document.getElementById('selectOffice').value = document.getElementById('office').value;
	document.getElementById('doChangeOffice').click();
}

function openTenpoGroupDialog(groupFlg,formName){

	// callback関数で参照する為、グローバル変数に格納。
	formNamePub = formName;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#tenpoGroupModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });

}

/**
 * 店舗グループ選択モーダル処理後のcallback関数
 * @param tenpoGroupNo
 * @param tenpoGroupKbn
 * @param tenpoGroupClass
 * @param tenpoGroupName
 */
function callBackTenpoGroupDialog(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName) {

	$("#schTenpoGroup").val( tenpoGroupNo );
	changeCondition( formNamePub );
}

// 検索条件選択時処理
function changeCondition(myform) {
	document.getElementById('listSelected').value = true;
	document.getElementById('doChangeOffice').click();
}


var changeTantouList = function() {

	//Ajaxレスポンス
	function hmma_hmma021_hmma02148Page_ajaxChangeTantouList(res){
		var length = res.length ;
		var sameGoodsWork_select = document.getElementById("scTantouItems") ;

		while(sameGoodsWork_select.lastChild) {
			sameGoodsWork_select.removeChild(sameGoodsWork_select.lastChild);
		}

		sameGoodsWork_select.options[0] = new Option("選択してください", "");
		for(var i=0 ; i < length ; i++) {
			sameGoodsWork_select.options[i+1] = new Option(res[i].label, res[i].value);
		}
	}

	var p = {"ajaxCompanyCd":document.getElementById('ajaxCompanyCd').value,"ajaxOfficeCd":document.getElementById('ajaxOfficeCd').value,"ajaxReservationDate":document.getElementById('scOpenDateIns').value};

	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma021_hmma02148Page_ajaxChangeTantouList, p);
}

