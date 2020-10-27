/* hmml01102.html */

/* btn */
$(function() {
	$( '.actv_WOMAN' )
	.bind( 'touchstart', function(){
	$( '.btn_WOMAN' ).addClass( 'active_Sex' );
	}).bind( 'touchend', function(){
	$( '.btn_WOMAN' ).removeClass( 'active_Sex' );
	});

	$( '.actv_MAN' )
	.bind( 'touchstart', function(){
	$( '.btn_MAN' ).addClass( 'active_Sex' );
	}).bind( 'touchend', function(){
	$( '.btn_MAN' ).removeClass( 'active_Sex' );
	});
});

