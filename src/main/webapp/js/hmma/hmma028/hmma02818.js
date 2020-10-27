
$(document).ready(function(){

	$("#kyaNameSei").attr("hint",$("#kyaNameSeiHint").val());
	$("#kyaFurigana").attr("hint",$("#kyaFuriganaHint").val());

	$(".jq-placeholder").ahPlaceholder({
		placeholderColor : "#c6c7be",
		placeholderAttr  : "hint",
		likeApple        : false
	});

});
