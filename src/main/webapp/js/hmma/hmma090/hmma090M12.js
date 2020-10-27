$(document).ready(function(){


	//編集権限無し
	if ($("#lMServiceFuncEdit").val() != "true") {

		$("#doEditLink").css('display', 'none');
		$("#doCopyLink").css('display', 'none');
		$("#doDelLink").css('display', 'none');

	}

});
