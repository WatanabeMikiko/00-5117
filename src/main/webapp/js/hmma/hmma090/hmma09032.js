

//カレンダー
$(document).ready(function(){


    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

		//編集権限無し
		if ($("#lMServiceFuncEdit").val() != "true") {

			//$("#edit_div").addClass("non_admin");
			$("input[type='radio']").attr("disabled", "true" );
			$("input[type='checkbox']").attr("disabled", "true" );
			$("input[type='text']").attr("disabled", "true" );
			$("input[type='text']").attr("disabled", "true" );
			$("select").attr("disabled", "true" );

			$("#add_data").css('display', 'none');
			$("#doUpdateLink").css('display', 'none');
			$("#del_col").css('display', 'none');

    	$("a[name='seatCountDelLink']").css('display', 'none');

		}

});



function settingJqueryDatePicker() {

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
}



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



/**
 * 更新処理
 */
function linkSeatCountUpdRow( seatCountIndex ){
	var str1 = "includeChildBody:hmma09032Form:seatCountItems:";
	var index=seatCountIndex;

	document.getElementById(str1+index+":doUpdate").click();
}

/**
 * 削除処理
 */
function linkSeatCountDelRow( seatCountIndex ){
	var str1 = "includeChildBody:hmma09032Form:seatCountItems:";
	var index=seatCountIndex;

	document.getElementById(str1+index+":doDelete").click();
}


