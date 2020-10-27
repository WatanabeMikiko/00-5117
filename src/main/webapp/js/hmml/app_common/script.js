/* scrollTop */
$(document).ready(function() {
	$(".goshoptop").click(function(){
		$('body,html').animate({
		scrollTop: 0
		}, 500);
		return false;
	});
});



/* accordion */
$(document).ready(function() {
	$(".title_normal_acc").on("click", function() {
		$(this).next().slideToggle();
		$(this).toggleClass("close");
	});

	$(".acczone").on("click", function() {
		$(this).next().slideToggle();
		$(this).toggleClass("open");
	});
});



