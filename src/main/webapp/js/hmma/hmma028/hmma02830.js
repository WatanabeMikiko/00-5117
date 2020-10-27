
$(document).ready(function(){
	$("#schReservationDateStart").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"予約日（開始）",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#schReservationDateEnd").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"予約日（終了）",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
});

/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog(groupFlg,btnId){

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

	$("#schTenpoGroup").val(tenpoGroupNo);
	parent.$('#doTenpoChange').click();

}

//ページ遷移
function movePage02830( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}
