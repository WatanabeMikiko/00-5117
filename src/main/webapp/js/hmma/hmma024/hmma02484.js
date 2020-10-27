//ページ遷移
function movePage024(
	appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){

	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}
/**
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){
	
	document.getElementById("selectSalesKbnTab02484").value = selectTab;
	
	linkSubmit("doSerch");
	
}

/**
 * 新コースチケット利用額合計を新商品金額に設定
 */
function sumAvailablePriceNew(idx) {
	var idNew = "input[id^='includeChildBody:hmma02484Form:goodsGoodsPriceNewItems:" + idx + ":courseTicketsAvailablePriceNewItems:'][id$=':availablePriceNew']";
	var idOld = "span[id^='includeChildBody:hmma02484Form:goodsGoodsPriceNewItems:" + idx + ":courseTicketsAvailablePriceNewItems:'][id$=':availablePriceOld']";
	var sumval = 0;
	var sumflg = false;
	var num = 0;
	for (var i = 0; i < $(idNew).length; i++) {
		if ($(idNew).eq(i).val()!="") {
			num = parseInt($(idNew).eq(i).val().split(',').join('').trim());
		} else {
			num = parseInt($(idOld).eq(i).html().split(',').join('').trim());
		}
		if (num!="" && !isNaN(num)) {
			sumval += eval(num);
			sumflg = true;
		}
	}
	if (!sumflg) sumval = "";
	$("span[id$='goodsGoodsPriceNewItems:" + idx + ":goodsPriceNew'").html(sumval);
}

/**
 * 新金額分配率合計を新商品金額に設定
 */
function sumMoneyDivisionNew(idx) {
	var idNew = "input[id^='includeChildBody:hmma02484Form:goodsGoodsPriceNewItems:" + idx + ":processDetailsMoneyDivisionNewItems:'][id$=':moneyDivisionNew']";
	var idOld = "span[id^='includeChildBody:hmma02484Form:goodsGoodsPriceNewItems:" + idx + ":processDetailsMoneyDivisionNewItems:'][id$=':moneyDivisionOld']";
	var sumval = 0;
	var sumflg = false;
	var num = 0;
	for (var i = 0; i < $(idNew).length; i++) {
		if ($(idNew).eq(i).val()!="") {
			num = parseInt($(idNew).eq(i).val().split(',').join('').trim());
		} else {
			num = parseInt($(idOld).eq(i).html().split(',').join('').trim());
		}
		if (num!="" && !isNaN(num)) {
			sumval += eval(num);
			sumflg = true;
		}
	}
	if (!sumflg) sumval = "";
	$("input[id$='goodsGoodsPriceNewItems:" + idx + ":goodsPriceNew'").val(sumval);
}

/**
 * 保存確認アラート
 */
function saveAlert(){
	if ($('#moveAlertFlg').val() == "true") {
		if(window.confirm("設定が保存されてません。よろしいですか？")){
			$('#moveAlertFlg').val("false");
			return true;
		} else {
			return false;
		}
	}
	return true;
}

/**
 * ページ遷移アラートフラグ設定
 */
function setMoveAlertFlg(){
	$('#moveAlertFlg').val("true");
}

//PDFの表示
function printEnqPDF()
{
		var pdfPrintFlg = $('#pdfPrintFlg').val();
		if (pdfPrintFlg == "true") {
				$('#pdfPrintFlg').val(false);
    		var hmDataUrl = $('#hmDataUrl').val();
    		var tmpFolder = $('#tmpFolder').val();
				window.open(hmDataUrl + "goods_list/" + tmpFolder + "/goods_list.pdf?t=" + getStrHHMMSS());
		}
}

