//チケット利用の切替
var changeUsedKbn = function(idx) {

	var usedKbn;

	if($('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-1]').size() > 0){

		usedKbn = $('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-1]').val();
	} else {

		usedKbn = $('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-2]').val();
	}

	if (usedKbn == "0") {

		//済に変更
		usedKbn = "1";


		$('[name=detailsrow:' + idx + '] p.ticketState').removeClass("ticketOn");
		$('[name=detailsrow:' + idx + '] p.ticketState').removeClass("ticketOff");
		$('[name=detailsrow:' + idx + '] p.ticketState').addClass("ticketOff");
		$('[name=detailsrow:' + idx + '] p.ticketState').html("使用済み");
		$('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbnImg]').attr("src", "../../../img/hmma/icon/bis_man.png");

    if($('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-1]').size() > 0){

			$('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-1]').val(usedKbn);
    } else {

			$('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-2]').val(usedKbn);
    }

	} else {

		//未
		usedKbn = "0";

		$('[name=detailsrow:' + idx + '] p.ticketState').removeClass("ticketOff");
		$('[name=detailsrow:' + idx + '] p.ticketState').removeClass("ticketOn");
		$('[name=detailsrow:' + idx + '] p.ticketState' ).addClass("ticketOn");
		$('[name=detailsrow:' + idx + '] p.ticketState').html("未使用");
		$('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbnImg]').attr("src", "../../../img/hmma/icon/bis_women.png");

    if($('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-1]').size() > 0){

			$('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-1]').val(usedKbn);
    } else {

			$('[id=includeChildBody:hmma02476Form:salesCourseTicketsDetailsItems:' + idx + ':usedKbn-2]').val(usedKbn);
    }
	}


}

