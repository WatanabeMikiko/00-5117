
$(document).ready(function(){

	//編集権限無し
	if ($("#lMServiceFuncEdit").val() != "true") {
		$("input[type='checkbox']").attr("disabled", "true" );
	}

});

/**
 * デジタル診察券プレビューウインドウの呼び出し
 */
var callHmml02090 = function(root, companyCd, prcImgUrl) {

	var w		=425;
	var h		=270;
	var winName = "";
	var Width   = "width="   + w;
	var Height  = ",height=" + h;
	var Left    = ",left="   + ((screen.width - w) / 2);
	var Top     = ",top="    + ((screen.height- h) / 2);
	var Option = "status=0,scrollbars=0,resizable=1,toolbar=0,menubar=0,location=0,";
	var features = Option + Width + Height + Left + Top;
	var winName =
		window.open(root + "view/hmml/hmml020/hmml02090.html" +
			"?newwindow=true&companyCd=" + companyCd + "&patientRegistrationCardImgUrl=" + prcImgUrl,
			winName,features);

	if (window.focus) {
		winName.focus();
	}
}
