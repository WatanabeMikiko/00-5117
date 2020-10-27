/**
 * ポップアップ表示
 */
function popup(obj,id,i) {
	var msg = document.getElementById("includeChildBody:hmma05300Form:shiftItems:" + i + ":siNote").value;
	if( hm_validator_required( msg ) == true ){
		j$("#msgNote").html(msg);
		var elm = document.getElementById(id);
	  elm.style.display='block';
	  elm.style.position='absolute';
	  /* ポップアップの横軸を設定 */
	  elm.style.left = obj.offsetLeft + "px";
	  /* ポップアップの縦軸を設定 */
	  elm.style.top = obj.offsetTop + "px";
	}
}
/**
 * ポップアップ非表示
 */
function popdown(id) {
    document.getElementById(id).style.display='none';
}
/**
 * ページロード時設定・処理
 */
j$(document).ready(
	function () {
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