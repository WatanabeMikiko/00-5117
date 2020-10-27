$(document).ready(function(){
	// 日付入力Datepickerの設定
	$('#startDate02260').datepicker({
		showOn: 'button',
		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly: true,
		buttonText:"開始年月日",
		dateFormat: 'yy/mm/dd',
		showMonthAfterYear: true,
		dayNamesMin:['日','月','火','水','木','金','土'],
		monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
	var mySt = new superTable("jissekiTable", {
		fixedCols : 3,
		headerRows : 1,
		onStart : function () {
			//高さ設定
			var height;
			//画面の高さ取得
			if(window.innerHeight){
				height = window.innerHeight;
			}else if(document.documentElement && document.documentElement.clientHeight){
				height = document.documentElement.clientHeight;
			}else if(document.body && document.body.clientHeight){
				height = document.body.clientHeight;
			}

			//ヘッダーと表以外の高さを引く（表はデフォルトで高さ0となっているためmainContainerの高さを引けばよい）
			height -= (document.getElementById("mainContainer").offsetHeight - document.getElementById("jissekiContainer").offsetHeight);

			//500ピクセルを下回る場合、500ピクセルか表の高さ+20の小さい方を指定する
			if(height < 500){
				if(document.getElementById("jissekiTable").offsetHeight < 480){
					height = document.getElementById("jissekiTable").offsetHeight + 20;
				}else{
					height = 500;
				}
			}

			//containerの高さをピクセル指定で設定する
			document.getElementById("jissekiContainer").style.height = height + "px";

			//containerの幅をピクセル指定で設定する（mainContainerの幅を設定）
			document.getElementById("jissekiContainer").style.width = document.getElementById("mainContainer").offsetWidth + "px";

		}
	});
});

/**
 * 初来店者ウィンドウを開く
 */
function openFirstVisitorsDialog(officeCd, firstVisitDate){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02263を参照する。
	html = '<a id="close02266" style="display:none;">close</a><iframe width="380px" height="660px" src="../hmma022/hmma02266.html?officeCd=' + officeCd + '&fvDate=' + firstVisitDate + '" frameborder="0"/>';
	$("#firstVisitorsModal").html( html );

	// 来客・未来客モーダル設定
	$('#firstVisitorsModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close02266",
        closeClick : false
    });

}

/**
 * 来客・未来客ウィンドウを開く
 */
function openContinueVisitorsDialog(officeCd, firstVisitDate, continueVisitDate){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02263を参照する。
	html = '<a id="close02263" style="display:none;">close</a><iframe width="380px" height="660px" src="../hmma022/hmma02263.html?officeCd=' + officeCd + '&fvDate=' + firstVisitDate + '&cvDate=' + continueVisitDate + '" frameborder="0"/>';
	$("#continueVisitorsModal").html( html );

	// 来客・未来客モーダル設定
	$('#continueVisitorsModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close02263",
        closeClick : false
    });

}

/**
 * PDFの表示
 */
function printPDF()
{
		var pdfPrintFlg = $("#pdfPrintFlg").val();
		if (pdfPrintFlg == "true") {
    		var hmDataUrl = $("#hmDataUrl").val();
    		var tmpFolder = $("#tmpFolder").val();
    		window.open(hmDataUrl + "sales_total/" + tmpFolder + "/expdata.pdf");
		}
		$("#pdfPrintFlg").val("false");
}
