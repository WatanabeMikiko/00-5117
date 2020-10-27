var submitcount = 1;
function doubleSubmitChk() {
	if (submitcount > 0) {
		return false;
	} else {
		submitcount++;
		return true;
	}
}
$(document).ready(function(){
	submitcount = 0;
});

/* btn */
$(function() {
	$( '.btn' )
	.bind( 'touchstart', function(){
	$( this ).addClass( 'active' );
	}).bind( 'touchend', function(){
	$( this ).removeClass( 'active' );
	});
});


/* a */
$(function() {
	$( '.tap' )
	.bind( 'touchstart', function(){
	$( this ).addClass( 'opa30' );
	}).bind( 'touchend', function(){
	$( this ).removeClass( 'opa30' );
	});
});


/* alert */
$(function () {
	$("#allMessages").hide();
	$("#allMessages").find("span").css("display", "block");
	$("#allMessages").slideDown(500);
});
$(function () {
	if($(".alert2_r").length > 0){
		$("#alertTitle").hide();
		$("#alertTitle").find("span").css("display", "block");
		$("#alertTitle").slideDown(500);
	}
});
$(function () {
	$("#kyaBirthdayMessage").hide();
	$("#kyaBirthdayMessage").find("span").css("display", "block");
	$("#kyaBirthdayMessage").slideDown(500);
});
$(function () {
	$("#messages").hide();
	$("#messages").find("span").css("display", "block");
	$("#messages").slideDown(500);
});




















