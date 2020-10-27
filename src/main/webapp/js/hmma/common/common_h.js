
// ドロップダウン
function dropDown( id ){
	$(id + "Box").slideToggle();
	$(id).toggleClass("minus");
}

// アコーディオン開閉
$(function(){
	$(".accordion_body").css("display", "none");
	$(".accordion_header").hover(function() {
		$(this).parent().toggleClass('hover');
	});
	$(".accordion_header").click(function() {
		$(".accordion_body").slideToggle(360, "easeOutQuart");
		$(this).toggleClass('close');
	});
});