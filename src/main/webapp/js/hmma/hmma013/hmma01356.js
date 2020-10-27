/**
 * ready
 */
$(document).ready(function(){

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();
  	// 20110222 shimajiri 
  	// PDFファイルの表示
  	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
    if (pdfPrintFlg == "true") {
			newWindow('hmma01357.html');
		}
		// フラグの初期化
		document.getElementById('pdfPrintFlg').value = "false";
});



/**
 * 日付時刻の入力オブジェクトの設定
 */
function settingJqueryDatePicker() {
	
	// 日付入力Datepickerの設定
  $('#etoCreateDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"作成日",
      dateFormat: 'yy/mm/dd', 
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}

//PDFの表示
function printEnqPDF()
{
		var pdfDeleteFlg = document.getElementById('pdfDeleteFlg').value;
		
		if (pdfDeleteFlg == "true") {
    		var hmDataUrl = document.getElementById('hmDataUrl').value;
    		var tmpFolder = document.getElementById('tmpFolder').value;
				window.open(hmDataUrl + "enq_total/" + tmpFolder + "/enq_total.pdf");
//				document.getElementById("doPdfDelete").click();
		}
}

function newWindow(htmlFile)
{
	var strVar = "";
	strVar = "etoTitle=" + encodeURI(document.getElementById("etoTitle").value);
	strVar = strVar + "&etoCreateDate=" + encodeURI(document.getElementById("etoCreateDate").value);
	strVar = strVar + "&etoCreator=" + encodeURI(document.getElementById("etoCreator").value);

	window.open(htmlFile + "?" + strVar  ,"","");

}
