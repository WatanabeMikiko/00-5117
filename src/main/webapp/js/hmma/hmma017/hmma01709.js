
var setReservationDivHeight = function(){
	$('#reservationDiv').css('max-height',0);
	var leftHeight = 0;
	var rightHeight = 0;
	$('#leftTableTd').children().each(function(){
		leftHeight += $(this).outerHeight({margin: true});
	});
	$('#rightTableTd').children().each(function(){
		rightHeight += $(this).outerHeight({margin: true});
	});
	var reservationHeight = rightHeight - leftHeight;
	$('#reservationDiv').css('max-height',reservationHeight);
};

$(window).load(setReservationDivHeight);
$(window).resize(setReservationDivHeight);
