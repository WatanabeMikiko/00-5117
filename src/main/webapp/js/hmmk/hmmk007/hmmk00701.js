/**
 * ready
 */
$(document).ready(function(){
	$('#redirectCompanyCd').val(window.opener.$('#companyCd').val());
	$('#redirectPctTitle').val(window.opener.$('#mcTitle').val());
	$('#redirectPctWariSyu').val(window.opener.$('input[name="includeChildBody:hmma09055Form:mcWariSyu"]:checked').val());
	$('#redirectGdsName').val(window.opener.$('#gdsGoodsName-2').val());
	$('#redirectPctDiscountKbn').val(window.opener.$('input[name="includeChildBody:hmma09055Form:mcDiscountKbn"]:checked').val());
	if (!isNaN(window.opener.$('#mcDiscountPrice').val()) && window.opener.$('#mcDiscountPrice').val().length < 7) 
		$('#redirectPctDiscountPrice').val(window.opener.$('#mcDiscountPrice').val());
	if (!isNaN(window.opener.$('#mcDiscountPercent').val())
		&& window.opener.$('#mcDiscountPercent').val() >= 0 && window.opener.$('#mcDiscountPercent').val() <= 100 ) 
		$('#redirectPctDiscountPercent').val(window.opener.$('#mcDiscountPercent').val());
	$('#redirectPctLimitFlg').val(window.opener.$('input[name="includeChildBody:hmma09055Form:mcLimitFlg"]:checked').val());
	if (DateCheck(window.opener.$('#mcLimitDate').val())) 
		$('#redirectPctLimitDate').val(window.opener.$('#mcLimitDate').val());
	window.opener.tinyMCE.get('mcTextHtml').save();
	$('#redirectMcTextHtml').val(window.opener.tinyMCE.get('mcTextHtml').getContent());
	$('#redirectMcTextHtml').val(window.opener.$('#mcTextHtml').val());
	$('#doHmmk00700').click();
});

function DateCheck(v) {
	// YYYY/MM/DD形式チェック(年は数字4桁,月は01～12,日は01～31)
	if(!v.match(/^([0-9]{4})\/(0[1-9]|1[012])\/(0[1-9]|[12][0-9]|3[01])$/)) return false;
	var sYear = v.split("/")[0] - 0;
	var sMonth = v.split("/")[1] - 1; // Javascriptは、0-11で表現
	var sDay = v.split("/")[2] - 0;
	var oDate = new Date(Date.parse(v));
	if(oDate.getFullYear() == sYear && oDate.getMonth() == sMonth && oDate.getDate() == sDay) {
		return true;
	} else {
		return false;
	}
}