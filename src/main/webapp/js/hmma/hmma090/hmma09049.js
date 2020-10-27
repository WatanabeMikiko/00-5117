$(document).ready(function(){

		//編集権限無し
		if ($("#lMServiceFuncEdit").val() != "true") {

			//$("#edit_div").addClass("non_admin");
			$("input[type='radio']").attr("disabled", "true" );
			$("input[type='checkbox']").attr("disabled", "true" );
			$("input[type='text']").attr("disabled", "true" );
			$("input[type='text']").attr("disabled", "true" );
			$("select").attr("disabled", "true" );

			$("#doSetPsmKaiinrecruitKbnLink").css('display', 'none');

		}

});

/**
 * 会員募集クリック
 */
function pkkClick(idx){
	var preId = "includeChildBody:hmma09049Form:posSystemManageItems:" + idx + ":";
	if(document.getElementById(preId + "psmKaiinRecruitKbn").checked){
		document.getElementById(preId + "psmKaiinRecruitKbn").checked = true;
		document.getElementById(preId + "doHmma09054").disabled = false;
//		document.getElementById(preId + "psmLiveMembersQrKbn").disabled = false;
		document.getElementsByName("doHmma09054Link")[idx].className = "btn_s btn_4c_s";
//		document.getElementsByName("psmLiveMembersQrKbnCode")[idx].className = "ml2";
	} else {
		document.getElementById(preId + "psmKaiinRecruitKbn").checked = false;
		document.getElementById(preId + "doHmma09054").disabled = true;
//		document.getElementById(preId + "psmLiveMembersQrKbn").disabled = true;
		document.getElementsByName("doHmma09054Link")[idx].className = "btn_s btn_4c_s_disabled";
//		document.getElementsByName("psmLiveMembersQrKbnCode")[idx].className = "ml2 disabled";
	}
}