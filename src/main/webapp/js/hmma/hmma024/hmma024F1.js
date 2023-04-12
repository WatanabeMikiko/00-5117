
$(document).ready(function() {
	//自動的に日を変更
	onChangeRegDate();

	if ($("#isEditPage").val() == 1) {
		$("#registDate").datepicker('disable');
		$("#updateDate").datepicker('disable');
	}

	//ステータスによって退会日
	isEnablePauseDate();
});


Date.prototype.addDays = function(days) {
	this.setDate(this.getDate() + parseInt(days));
	return this;
};

//自動的に日を変更
function onChangeRegDate() {

	var usageDate = document.getElementById("usageStartDate").value;
	var salesDate = document.getElementById("salesPostingDate").value;
	var deadlineDate = document.getElementById("deadline").value;
	var endDate;
	var maxDays;
	var year, month, date;

	if (usageDate != "") {

		if (deadlineDate != null && deadlineDate != "") {

			endDate = new Date(document.getElementById("usageStartDate").value);
			endDate.setMonth(endDate.getMonth());
			maxDays = lastday(endDate.getYear(), endDate.getMonth());

			endDate.setDate(maxDays < deadlineDate ? maxDays : deadlineDate);

			year = endDate.getFullYear();
			month = endDate.getMonth() + 1;
			month = month >=10 ? month : "0" + month;

			date = endDate.getDate();
			date = date >=10 ? date : "0" + date;

			document.getElementById("dateOfExpire").value = year + "/" + month + "/" + date;
		} else {
			document.getElementById("dateOfExpire").value = "";
		}

		if (salesDate != null && salesDate != "" && document.getElementById("dateOfNextSalesRecord").value == '' ) {

			endDate = new Date(document.getElementById("usageStartDate").value);
			endDate.setMonth(endDate.getMonth());
			maxDays = lastday(endDate.getYear(), endDate.getMonth()-1);
			month = endDate.getMonth()
			date=maxDays < salesDate ? maxDays : salesDate;
        	
			if(endDate.getMonth() == 0){
				endDate.setMonth(endDate.getMonth());
			    endDate.setFullYear(endDate.getFullYear() - 1);
				month = 12;
			} 

			year = endDate.getFullYear();
			month = month >=10 ? month : "0" + month;
			date = date >=10 ? date : "0" + date;

			document.getElementById("dateOfNextSalesRecord").value = year + "/" + month + "/" + date;
	
		}

	}  else {
		document.getElementById("dateOfExpire").value = "";
	}
}

//自動的に日を変更
var lastday = function(y, m) {

	return new Date(y, m + 1, 0).getDate();
}

function isEnablePauseDate() {
	var statusVal = $("#status").val();
	//	createDatePickerById("#pausePeriod");
	if (statusVal == 2) {
		$("#pausePeriod").css('background-color', '#ffffff');
		$("#pausePeriod").attr('disabled', false);
		$("#pausePeriod").datepicker('enable');

		$("#dateOfResignation").attr('disabled', true);
		$("#dateOfResignation").css('background-color', '#DEDEDE');
		$("#dateOfResignation").datepicker('disable');
		$("#dateOfResignation").val(null);
	} else if (statusVal == 3) {
		$("#pausePeriod").val(null);
		$("#pausePeriod").datepicker('disable');
		$("#pausePeriod").attr('disabled', true);
		$("#pausePeriod").css('background-color', '#DEDEDE');

		$("#dateOfResignation").attr('disabled', false);
		$("#dateOfResignation").css('background-color', '#ffffff');
		$("#dateOfResignation").datepicker('enable');
	} else {
		$("#pausePeriod").val(null);
		$("#pausePeriod").datepicker('disable');
		$("#pausePeriod").attr('disabled', true);
		$("#pausePeriod").css('background-color', '#DEDEDE');

		$("#dateOfResignation").val(null);
		$("#dateOfResignation").attr('disabled', true);
		$("#dateOfResignation").css('background-color', '#DEDEDE');
		$("#dateOfResignation").datepicker('disable');
	}
}

//顧客検索
function openKokyakuList024F1(){

	// 他のモーダルの内容を破棄する。
	$("#ticketsGoodsListModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="../hmma000/hmma00013.html?newwindow=true&schKokyakuOfficeCd=' + $("#officeCd").val() + '" frameborder="0" scrolling="no" />';
	$("#kokyakuListModal").html( html );

	// モーダル設定
	$('#kokyakuListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

//売上店舗変更
function changeOfficeCd024F1(){
	$("#kokyakuCd").val(null);
	$("#kyaName").html(null);
	$("#publicKaiinNo").html(null);
	$("#kaiinNo").html(null);
	$("#kokyakuDsp").css("display", "none");
	$("#noKokyakuDsp").css("display", "block");
	linkSubmit('doSelectOffice');
}
