$(document).ready(function(){

	//検索条件のオープン
	if ($("#searchOpenFlg").val() == "true") {

		$(".reflectionacc .accordionbox").css('display','block');
		$(".reflectionacc h4").toggleClass('minus');
	}


});
