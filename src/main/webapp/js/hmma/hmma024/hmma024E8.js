window.onload = function() {

	$("input[name$='usedDate']").each(function(i){
		setUsedKbn(i, false);
	});

}


//チケット利用の切替
var changeUsedKbn = function(idx) {

	if ($('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedKbn]').val() == "0") {

		//済に変更
		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedKbn]').val("1");

	} else {

		//未
		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedKbn]').val("0");

	}
	setUsedKbn(idx, true);
}

//チケット利用の状態変更
var setUsedKbn = function(idx, defaultDateFlg) {

	if ($('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedKbn]').val() == "1") {

		$('[name=detailsrow:' + idx + '] p.ticketState').removeClass("ticketOn");
		$('[name=detailsrow:' + idx + '] p.ticketState').removeClass("ticketOff");
		$('[name=detailsrow:' + idx + '] p.ticketState').addClass("ticketOff");
		$('[name=detailsrow:' + idx + '] p.ticketState').html("使用済");
		//$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedKbnImg]').attr("src", "../../../img/hmma/icon/bis_man.png");

		if (defaultDateFlg) {
			$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedDate]').val(getSysDate());
		}
		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedDate]').attr("disabled", false);
		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedDate]').datepicker( "option", "showOn","button");
		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedDate]').removeClass("disabled");

	} else {

		$('[name=detailsrow:' + idx + '] p.ticketState').removeClass("ticketOff");
		$('[name=detailsrow:' + idx + '] p.ticketState').removeClass("ticketOn");
		$('[name=detailsrow:' + idx + '] p.ticketState' ).addClass("ticketOn");
		$('[name=detailsrow:' + idx + '] p.ticketState').html("未使用");
		//$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedKbnImg]').attr("src", "../../../img/hmma/icon/bis_women.png");

		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedDate]').val("");
		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedDate]').attr("disabled", true);
		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedDate]').datepicker( "option", "showOn", "off");
		$('[id=includeChildBody:hmma024E8Form:salesMonthlyMembershipFeeTicketsItems:' + idx + ':usedDate]').addClass("disabled");

	}
}


var getSysDate = function() {
    var date = new Date();
    var year = date.getFullYear();
    var month = date.getMonth() + 1;
    var day = date.getDate();
    if ( month < 10 ) {
    month = '0' + month;
    }
    if ( day < 10 ) {
    day = '0' + day;
    }
    var str = year + '/' + month + '/' + day;
    return str;
}

