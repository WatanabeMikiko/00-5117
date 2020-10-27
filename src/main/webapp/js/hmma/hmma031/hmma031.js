/**
 * 小口精算-仕分科目メンテ画面の一覧のINDEXを取得→削除処理をCall
 * @param journalTypeDtoIndex
 */
function linkJournalTypeDelRow( journalTypeDtoIndex ){
	var str1 = "includeChildBody:hmma03103Form:journalTypeDtoItems:";
 	var index=journalTypeDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}

/**
 * 小口精算-取引先名メンテ画面の一覧のINDEXを取得→削除処理をCall
 * @param merchantTypeDtoIndex
 */
function linkMerchantTypeDelRow( merchantTypeDtoIndex ){
	var str1 = "includeChildBody:hmma03104Form:merchantTypeDtoItems:";
 	var index=merchantTypeDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}

/**
 * 小口精算-摘要項目メンテ画面の一覧のINDEXを取得→削除処理をCall
 * @param remarksTypeDtoIndex
 */
function linkRemarksTypeDelRow( remarksTypeDtoIndex ){
	var str1 = "includeChildBody:hmma03105Form:remarksTypeDtoItems:";
 	var index=remarksTypeDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}

/**
 * PDFの表示
 */
function printEnqPDF()
{
		var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
		if (pdfPrintFlg == "true") {
				document.getElementById('pdfPrintFlg').value = false;
    		var hmDataUrl = document.getElementById('hmDataUrl').value;
    		var tmpFolder = document.getElementById('tmpPdfFolder').value;
				window.open(hmDataUrl + "cashbook/" + tmpFolder + "/cashbook.pdf?t=" + getStrHHMMSS());
		}
}

/**
 * ページ遷移
 */
function movePage031(
	appId, btnId, page, clkPrevBlockFlg, clkPrevFlg,
	clkNextFlg, clkNextBlockFlg, clkLastFlg, lastPageNum ){

	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevBlockFlg' + appId ).value = clkPrevBlockFlg;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkNextBlockFlg' + appId ).value = clkNextBlockFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}
