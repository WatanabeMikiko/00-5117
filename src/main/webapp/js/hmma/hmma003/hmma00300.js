/**
 * 各表示順序設定
 */
$(function() {
	
		// アプリメニューリスト ドラッグ時イベント
		$("#sortable1, #sortable2").sortable(
				{
					connectWith: 'ul',
					placeholder: 'ui-state-highlight'
				}
		).disableSelection();

		$("#sortable1, #sortable2").bind( 
			'sortupdate', 
			function( event, ui ) {			
				var retDefault = '';
				var defaultCn = document.getElementById('sortable1').childNodes;
				
				// デフォルト表示に6アプリ以上はドロップさせない。
				if( 5 < defaultCn.length ) {
					return false;
				}
				
				for(i = 0; i < defaultCn.length; i = i +1) {
					var id = defaultCn[i].id;
					if( 0 <= id.indexOf( 'AppMenuRow', 0 ) ) {
						if( retDefault == '' ) {
							retDefault = defaultCn[i].value;
						} else {
							retDefault = retDefault + "," + defaultCn[i].value;
						}
					}
	    　}
	    
	    	var retEtc = '';
				var etcCn = document.getElementById('sortable2').childNodes;
				for(i = 0; i < etcCn.length; i = i +1) {
					var id = etcCn[i].id;
					if( 0 <= id.indexOf( 'AppMenuRow', 0 ) ) {
						if( retEtc == '' ) {
							retEtc = etcCn[i].value;
						} else {
							retEtc = retEtc + "," + etcCn[i].value;
						}
					}
	    　}
	    
	    	document.getElementById('defaultAppMenuOrder').value = retDefault;
	    	document.getElementById('etcAppMenuOrder').value = retEtc;
			}
		);
});