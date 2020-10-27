/**
 * 各表示順序設定
 */
$(function() {
		
		// メールアカウントリスト ドラッグ時イベント
		$("#sortableMpa1, #sortableMpa2").sortable(
				{
					connectWith: 'ul',
					placeholder: 'ui-state-highlight'
				}
		).disableSelection();

		$("#sortableMpa1, #sortableMpa2").bind( 
			'sortupdate', 
			function( event, ui ) {			
				var retDefault = '';
				var defaultCn = document.getElementById('sortableMpa1').childNodes;
				
				// デフォルト表示に5アプリ以上はドロップさせない。
				if( 4 < defaultCn.length ) {
					return false;
				}
				
				for(i = 0; i < defaultCn.length; i = i +1) {
					var id = defaultCn[i].id;
					if( 0 <= id.indexOf( 'MpaRow', 0 ) ) {
						if( retDefault == '' ) {
							retDefault = defaultCn[i].value;
						} else {
							retDefault = retDefault + "," + defaultCn[i].value;
						}
					}
	    　}
	    
	    	var retEtc = '';
				var etcCn = document.getElementById('sortableMpa2').childNodes;
				for(i = 0; i < etcCn.length; i = i +1) {
					var id = etcCn[i].id;
					if( 0 <= id.indexOf( 'MpaRow', 0 ) ) {
						if( retEtc == '' ) {
							retEtc = etcCn[i].value;
						} else {
							retEtc = retEtc + "," + etcCn[i].value;
						}
					}
	    　}
	    
	    	document.getElementById('defaultMpaOrder').value = retDefault;
	    	document.getElementById('etcMpaOrder').value = retEtc;
			}
		);
});