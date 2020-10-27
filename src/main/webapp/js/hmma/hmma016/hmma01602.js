/**
 * ready
 */
$(document).ready(function(){

	// 一覧内でのメールのインデックスをセッションに保持する。
  saveReadingMailIndex();

	setDirectAccessUrlHmma01602();
	if( ( 0 <= navigator.userAgent.indexOf( "Safari", 0 )	|| 0 <= navigator.userAgent.indexOf( "safari", 0 ) )
			&& ( 0 > navigator.userAgent.indexOf( "Chrome", 0 )	&& 0 > navigator.userAgent.indexOf( "chrome", 0 ) ) ) {
		replaceHmma01602();
	}

//	// iframeの縦幅をコンテンツのサイズに合わせる
//	$('iframe').load(function(){
//    if (typeof $(this).attr('height') == 'undefined') {
//      $(this).height(this.contentWindow.document.documentElement.scrollHeight+10);
//    }
//    $(this).height(this.contentWindow.document.documentElement.scrollHeight+10);
//  });
//  $('iframe').triggerHandler('load');

});

/**
 * 一覧内でのメールのインデックスをセッションに保持する。
 */
function saveReadingMailIndex() {

	// Ajaxレスポンス
	function hmma_hmma016_hmma01602Page_ajaxSetListSelectIdx() {

	}

  // サーバロジックをコール
  var param = {
  	"selMailDataIndexAjaxParam":$("#selMailDataIndex").val(),
  	"pageLimit01600AjaxParam":$("#pageLimit01600").val() };
  Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01602Page_ajaxSetListSelectIdx, param );
}

function setDirectAccessUrlHmma01602() {

	var date = new Date();

	var directAccessUrl =
		$('#viewUrlStr').val() + 'hmma/hmma016/hmma01602.html' +
//		'https://login.power-k.jp/hm-hmma1/view/hmma/hmma016/hmma01602.html' +
		'?mdNo=' + $('#mdNo').val() +
//		'&mailDataAllCnt=' +$('#mailDataAllCnt').val() +
//		'&selMailDataIndex=' +$('#selMailDataIndex').val() +
		'&selMpaNo=' +$('#selMpaNo').val() +
		'&selMpfNo=' +$('#selMpfNo').val() +
//		'&selMpfRowIdx=' +$('#selMpfRowIdx').val() +
//		'&selMpfColIdx=' +$('#selMpfColIdx').val() +
//		'&mailDataUpdDate=' +$('#mailDataUpdDate').val() +
//		'&dispHtmlMail=' +$('#dispHtmlMail').val() +
		'&smdFlg=' +$('#smdFlg').val() +
//		'&errorMsgNo=' +$('#errorMsgNo').val() +
//		'&pageLimit01600=' +$('#pageLimit01600').val() +
//		'&pageNum01600=' +$('#pageNum01600').val() +
		'&nowDateTime=' + date.getFullYear() + (date.getMonth() + 1) + date.getDate() + date.getHours() + date.getMinutes() + date.getSeconds() + date.getMilliseconds() +
		"&directAccessFlg=true";

	$("#directAccessUrl").val( directAccessUrl );

}

/**
 * [戻る]対策の為のreplace処理
 * #safariでのみ実行する。
 */
function replaceHmma01602() {

	if( 0 > navigator.userAgent.indexOf( "Safari", 0 )
			&& 0 > navigator.userAgent.indexOf( "safari", 0 ) ) {
			return;
	}
	if( 0 <= navigator.userAgent.indexOf( "Chrome", 0 )
			&& 0 <= navigator.userAgent.indexOf( "chrome", 0 ) ) {
		return;
	}

	if( window.name != "reloadFlag" ) {
		window.name = "reloadFlag";
		// 10/02/05 ootsubo param 追加
		location.replace(
			$('#viewUrlStr').val() + 'hmma/hmma016/hmma01602.html' +
			'?mdNo=' + $('#mdNo').val() +
			'&mailDataAllCnt=' +$('#mailDataAllCnt').val() +
			'&selMailDataIndex=' +$('#selMailDataIndex').val() +
			'&selMpaNo=' +$('#selMpaNo').val() +
			'&selMpfNo=' +$('#selMpfNo').val() +
			'&selMpfRowIdx=' +$('#selMpfRowIdx').val() +
			'&selMpfColIdx=' +$('#selMpfColIdx').val() +
			'&mailDataUpdDate=' +$('#mailDataUpdDate').val() +
			'&dispHtmlMail=' +$('#dispHtmlMail').val() +
			'&smdFlg=' +$('#smdFlg').val() +
			'&errorMsgNo=' +$('#errorMsgNo').val() +
			'&pageLimit01600=' +$('#pageLimit01600').val() +
			'&pageNum01600=' +$('#pageNum01600').val() +
			'&nowDateTime=' + date.getFullYear() + (date.getMonth() + 1) + date.getDate() + date.getHours() + date.getMinutes() + date.getSeconds() + date.getMilliseconds()
		 );
	} else {
		window.name = "";
	}
}