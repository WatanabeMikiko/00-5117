/**
 * ページロード時設定・処理
 */
j$(document).ready(
	function () {
		
		// [-]リンクのclickイベントに関数toggleContent()を関連付け。
		j$('a.closeEl').bind('click', toggleContent);
		
		// 削除リンクのclickイベントに関数deleteGadget()を関連付け。
		j$('a.deleteEl').bind('click', deleteGadget);
		
		j$('div.groupWrapper').Sortable(
			{
				accept: 'groupItem',
				helperclass: 'sortHelper',
				activeclass : 	'sortableactive',
				hoverclass : 	'sortablehover',
				handle: 'div.itemHeader',
				tolerance: 'pointer',
				
				// ガジェットが移動されたとき
				onChange : function(ser)
				{
					// このタイミングでajaxにより、ガジェットの位置情報を記録する。
					serialize();
				},
				// ガジェットの移動が開始されたとき（ドラッグ時）
				onStart : function()
				{
					j$.iAutoscroller.start(this, document.getElementsByTagName('body'));
				},
				// ガジェットの移動が終了されたとき（ドロップ時）
				onStop : function()
				{
					j$.iAutoscroller.stop();
				}
			}
		);
		
		// 現在日時表示
		getClock();
	}
);

/**
 * 現在の時刻をリアルタイムで取得
 */
function getClock() {

	// 年月日時分秒取得
	var weeks = new Array("日","月","火","水","木","金","土");
  var today = new Date();
  var year = today.getFullYear();
  var month = today.getMonth() + 1;
  var day = today.getDate();
  var week = today.getDay();
  var hour = today.getHours();
  var min = today.getMinutes();
  var sec = today.getSeconds();
  
  // 0埋め
  if( hour < 10 ) {
    hour = "0" + hour;
  }
  if( min < 10 ) {
    min = "0" + min;
  }
  if( sec < 10 ) {
    sec = "0" + sec;
  }
  document.getElementById('clock').innerHTML = year + "年" + month + "月" + day + "日" + "(" + weeks[week] + ")&nbsp;" + hour + "時" + min + "分" + sec + "秒";
  setTimeout( "getClock();",500 );
}

/**
 * toggleの処理
 */
var toggleContent = function(e) {
	var targetContent = j$('div.itemContent', this.parentNode.parentNode);
	if (targetContent.css('display') == 'none') {
		targetContent.slideDown(300); // 引数はスライドの速度
		j$(this).html('[-]');
	} else {
		targetContent.slideUp(300); // 引数はスライドの速度
		j$(this).html('[+]');
	}
	return false;
};

/**
 * ガジェット削除処理
 */
var deleteGadget = function(e) {
	
	//Ajaxレスポンス
	function hmma_hmma050_hmma05000Page_ajaxDeleteGadgetDispInfo( res ) {
		
		// 戻った際は特別何もしない。
	}

	var gadgetId = this.parentNode.parentNode.id;
		// 画面上から削除（hideしているだけ）
	j$('#' + gadgetId).hide();
	
	//パラメータ設定
	var param = { "delTargetGadgetCd":gadgetId };
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma050_hmma05000Page_ajaxDeleteGadgetDispInfo, param );
  
	return;
};

/**
 * ガジェットの表示位置登録処理
 */
function serialize(s) {
	serial = j$.SortSerialize(s);
	settingGadget( serial.hash )
};

/**
 *	ガジェットの位置情報を登録する
 */
var settingGadget = function( dispInfo ) {
	
	//Ajaxレスポンス
	function hmma_hmma050_hmma05000Page_ajaxUpdGadgetDispInfo() {
		
		// 戻った際は特別何もしない。
	}
	
	//パラメータ設定
  var param = { "dispInfo":dispInfo };
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma050_hmma05000Page_ajaxUpdGadgetDispInfo, param );
	  
}
