/**
 * ready
 */
$(document).ready(function(){
	
	// 一覧に戻り遷移した際に参照していたメールの件名表示色を変更する。
	editColorReadingMail();
});

/**
 * リスト版一覧に戻り遷移した際に
 * 参照していたメールの件名表示色を変更する。
 */
function editColorReadingMail() {
	
	// Ajaxレスポンス
	function hmma_hmma016_hmma01604Page_ajaxGetListSelectIdx( res ) {
		
		// ブラウザの戻るによって一覧を再表示した際、閲覧していたメールの件名の表示色を変更する。
		if( res != null ) {
			$(".listItemsSubject" + res).addClass( "nowPreview" );
		}
	}
	
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01604Page_ajaxGetListSelectIdx );
}
