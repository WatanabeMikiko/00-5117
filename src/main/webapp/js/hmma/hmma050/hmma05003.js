/**
 * [追加]ボタン押下時の処理
 * 10/02/16 以下のメソッドは現在未使用。
 * 後から追加した行の入力項目ではvalidationが効かない為、
 * submitするよう変更。
 */
var addRss = function( id ) {
	table = document.getElementById( id );
  row1 = table.insertRow( table.rows.length );
  var cell1 = row1.insertCell(0);
  var HTML1 = 'RSS名称：<input type="text" class="ipt" id="rgdName" title="名称" size="20" onkeypress="enterCancel(event||window.event,"doSearchHanyou");"/><br/><span id="rgdNameMessage" class="valimes"/>';
	cell1.innerHTML = HTML1;
	
	row2 = table.insertRow( table.rows.length );
	var cell2 = row2.insertCell(0);
	var HTML2 = 'URL：<input type="text" class="ipt" id="rgdUrl" title="URL" size="20" onkeypress="enterCancel(event||window.event,"doSearchHanyou");"/><br/><span id="rgdUrlMessage" class="valimes"/>';
	cell2.innerHTML = HTML2;
  
}