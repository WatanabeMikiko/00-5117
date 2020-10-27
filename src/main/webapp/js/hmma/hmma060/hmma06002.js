/*
 * 数値0埋め用のスクリプト
 * ※teeda @NumberConverterを使うと数値 + 文字列入力時に文字列が削除される挙動となるため使用しない
 * m.kayahara
 */
$(function() {
    // オンロード時
    $.each($(".timeInputText"), function() {
    	setZeroPadding(this);
    });
     
    // フォーカス時
    $(".timeInputText").focus(function() {
		// DoNothing;
    });
     
    // フォーカスアウト時
    $(".timeInputText").blur(function() {
    	setZeroPadding(this);
    });
});

/*
 * 0埋めを行う
 */
function setZeroPadding( target ) {
	var value  = $(target).val();
	// 空の場合は0埋めしない
	if( value === "" ) {
		return;
	}
	
	var result = ('00' + value).slice(-2);
	$(target).val(result);
}

