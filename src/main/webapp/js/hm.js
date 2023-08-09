//登録時の確認
function insertConfirm(){
  return window.confirm('登録します。よろしいですか？');
}

//保存時の確認
function saveConfirm(){
  return window.confirm('保存します。よろしいですか？');
}

//更新時の確認
function updateConfirm(){
  return window.confirm('更新します。よろしいですか？');
}

//削除時の確認
function deleteConfirm(){
  var doAuthReply = document.getElementById( "doAuthReply" ) ;
  if (null == doAuthReply) {
	  return window.confirm('削除します。よろしいですか？');
  } else {
	  return true;
  }
}

//取消時の確認
function cancelConfirm(){
	return window.confirm("取消します。よろしいですか？");
}

//削除フラグ更新時の確認
function updDelflgConfirm(){
  return window.confirm('削除指示されたデータは日次バッチにて削除されます。削除フラグを更新してもよろしいですか？');
}

//送信時の確認
function sendConfirm(){
  return window.confirm('送信します。よろしいですか？');
}

//設定時の確認
function settingConfirm(){
  return window.confirm('設定します。よろしいですか？');
}

//適用時の確認
function setting2Confirm(){
  return window.confirm('適用します。よろしいですか？');
}

//一時登録の確認
function subInsertConfirm(){
  return window.confirm('画面上のでの登録です。次画面にて登録確定してください。');
}
//一時削除の確認
function subDeleteConfirm(){
  return window.confirm('画面上のでの削除です。次画面にて登録確定してください。');
}
//編集内容クリア時の確認
function editClearConfirm(){
  return window.confirm('編集内容をクリアし初期表示状態に戻します。よろしいですか？');
}

//制限時の確認
function restrictionConfirm(){
	return window.confirm('制限します。よろしいですか？');
}
//制限解除時の確認
function cxlRestrictionConfirm(){
	return window.confirm('制限を解除します。よろしいですか？');
}

//リトライ回数リセット確認
function hpbRetryCntResetConfirm(){
  return window.confirm('リトライ出来る状態に戻します。よろしいですか？');
}

//エンターキーキャンセル（submitさせないため）
function enterCancel(evt, btnId){
  if (evt.keyCode == 13) {
  	if( null != btnId && '' != btnId ) {
  		document.getElementById( btnId ).click();
  	}
    if (evt.preventDefault) {
      evt.preventDefault();
    } else {
      evt.returnValue = false;
    }
  }
}
/////////////////////////////////////////////////////////////////////////////////
// フォーム上のチェックボックスをON/OFFにする
// chkid指定なしの場合は、フォーム上のすべてのチェックボックスが対象となる。
// @param
//		obj : [すべてチェック]チェックボックスオブジェクト
//		myForm : 対象フォームID
//		chkid : 対象チェックボックス群の共通ID
/////////////////////////////////////////////////////////////////////////////////
/**
 * すべてチェック（Teeda 1.0.13-sp2対応版）
 * @param
 * 	obj(オブジェクト) 		: [すべてチェック]のチェックボックスオブジェクト
 * 	myForm(オブジェクト)	: フォームオブジェクト
 *  id（文字列）					: チェック対象となるチェックボックスのid
 *  formName（文字列）		: フォーム名称
 *  itemsName（文字列）		: チェックボックスを含むTeeda繰り返し項目のID
 */
function allcheckId(obj,id,formName,itemsName)
{
	var wkbool;
	if(obj.checked){
		wkbool = true;
	}else{
		wkbool = false;
	}

	if(id==""){
		$("input[type='checkbox']").each(function(){
			if(!$(this).is(':disabled')){
				if (wkbool) {
					$(this).attr({'checked':'checked'});
				} else{
					$(this).attr({'checked':false});
				}
			}
		});
	} else {
		$("input[type='checkbox'][id*=':" + id + "']").each(function(){
			if(!$(this).is(':disabled')){
				if (wkbool) {
					$(this).attr({'checked':'checked'});
				} else{
					$(this).attr({'checked':false});
				}
			}
		});
	}
}

/**
 * ラジオの値取得
 * @param
 * 	radioのname
 */
function getRadioValue(radioName)
{
    for(i = 0; i < document.getElementsByName(radioName).length; i++) { //全てのラジオボタンをスキャン
        if(document.getElementsByName(radioName)[i].checked) {        //チェックされていたら
            return document.getElementsByName(radioName)[i].value;  //それが基数
        }
		}
		return "";
}

/**
 * ラジオの値設定
 * @param
 * 	radioのname
 */
function setRadioValue(radioName, val)
{
    for(i = 0; i < document.getElementsByName(radioName).length; i++) { //全てのラジオボタンをスキャン
        if(document.getElementsByName(radioName)[i].value == val) {        //チェックされていたら
            return document.getElementsByName(radioName)[i].checked = true;  //それが基数
        }
		}
		return "";
}

/**
 * ラジオのdisable
 * @param
 * 	radioのname
 */
function setRadioDisable(radioName, stat)
{
    for(i = 0; i < document.getElementsByName(radioName).length; i++) { //全てのラジオボタンをスキャン
        document.getElementsByName(radioName)[i].disabled = stat;
		}
		return "";
}

/**
 * 顧客詳細（個人）ウインドウの呼び出し
 * @param kokyakuCd : 顧客コード、viewKbn : ビュー区分（メルマガビュー、DMビューなど）
 */
var callHmma00011 = function(kokyakuCd, viewKbn) {

	//new LITBox('../hmma000/hmma00011.html?newwindow=true&kokyakuCd=' + kokyakuCd + '&viewKbn=' + viewKbn, {type:'window', width:1010, height:800, overlay:false});
	var w		=780;
	var h		=760;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	//var features = Option + Width + Height + Left + Top;
	var features = Option;
	winName = window.open('../hmma000/hmma00011.html?newwindow=true&kokyakuCd=' + kokyakuCd + '&viewKbn=' + viewKbn,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 顧客詳細（企業）ウインドウの呼び出し
 * @param kokyakuCd : 顧客コード、viewKbn : ビュー区分（メルマガビュー、DMビューなど）
 */
var callHmma00012 = function(kokyakuCd, viewKbn) {

	//new LITBox('../hmma000/hmma00012.html?newwindow=true&kokyakuCd=' + kokyakuCd + '&viewKbn=' + viewKbn, {type:'window', width:950, height:800, overlay:false});
	var w		=780;
	var h		=760;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	//var features = Option + Width + Height + Left + Top;
	var features = Option;
	winName = window.open('../hmma000/hmma00012.html?newwindow=true&kokyakuCd=' + kokyakuCd + '&viewKbn=' + viewKbn,winName,features);
	if (window.focus) {
		winName.focus();
	}

}


/**
 * 汎用別窓処理
 * @param
 */
var openwindowEx = function (url, w, h) {
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,' + Width + Height;
	var features = Option;
	winName = window.open(url,winName,features);
	if (window.focus) {
		winName.focus();
	}

}


/**
 * アプリ利用会社詳細ウインドウの呼び出し
 * @param companyCd : 会社コード
 */
var callHmmn00011 = function(companyCd) {

	new LITBox('../hmmn000/hmmn00011.html?newwindow=true&companyCd=' + companyCd, {type:'window', width:950, height:800, overlay:false});

}

//onMouse時の画像切替
function smartRollover() {
	if(document.getElementsByTagName) {
		var images = document.getElementsByTagName("img");

		for(var i=0; i < images.length; i++) {
			if(images[i].getAttribute("src").match("_off."))
			{
				images[i].onmouseover = function() {
					this.setAttribute("src", this.getAttribute("src").replace("_off.", "_on."));
				}
				images[i].onmouseout = function() {
					this.setAttribute("src", this.getAttribute("src").replace("_on.", "_off."));
				}
			}
		}
	}
}

if(window.addEventListener) {
	window.addEventListener("load", smartRollover, false);
}
else if(window.attachEvent) {
	window.attachEvent("onload", smartRollover);
}

/**
 * 画面のunloadで呼び出される
 */
var unLoadWindow = function() {
}

/**
 * 画面のloadで呼び出される
 */
var loadWindow = function() {
}

//trimの実装
String.prototype.trim =
function()
{
return this.replace(/^\s+|\s+$/g, "");
}

function _sleep(time){

var d1 = new Date().getTime();

var d2 = new Date().getTime();

while( d2 < d1 + time ){

d2=new Date().getTime();

}

return;

}

//ページ遷移
function movePage( myform, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById('page').value = page;
	document.getElementById('clkPrevFlg').value = clkPrevFlg;
	document.getElementById('clkNextFlg').value = clkNextFlg;
	document.getElementById('clkLastFlg').value = clkLastFlg;
	document.getElementById('lastPageNum').value = lastPageNum;
	document.getElementById(myform).submit();
}

/**
 * 201004/07 ikemoto ページ内リンク<a name=#を入れると#の前に自動でパワーナレッジのurlが追加されるので
 * ?te-uniquekey=が本文に含まれていれば自動でurlが追加したと判断して#からhttpまでを削除する
 */
function replaseTeUrl(htmlBody) {
	return	htmlBody.replace(/http.*?te-uniquekey=.*#/g, "#");

}

/**
 * 数値を#,##0"でフォーマットする。
 */
function moneyFormat(str) {　
	var num = new String(str).replace(/,/g, "");　
	while(num != (num = num.replace(/^(-?\d+)(\d{3})/, "$1,$2")));　
	return num;
}

/**
 * aタグ内の要素クリックによりサブミット動作を行う
 */
function linkSubmit( btnId ) {
	if ("doPrint" == btnId) {	// CSVダウンロード時に2重サブミット防止制御(doubleSubmitChk)が正しく動作しない(リロードが発生しないとsubmitcountがクリアーされない)ためsubmitcountをマイナス値に変更する
		submitcount--;
	}
	if ("doCsvPrint" == btnId) {	// CSVダウンロード時に2重サブミット防止制御(doubleSubmitChk)が正しく動作しない(リロードが発生しないとsubmitcountがクリアーされない)ためsubmitcountをマイナス値に変更する
		submitcount--;
	}

	document.getElementById( btnId ).click();
}


//時間をHHMMSSの文字列で返す
function getStrHHMMSS() {

	var d = new Date();
	var hh = d.getHours();
	var mm = d.getMinutes();
	var ss = d.getSeconds();
	if (hh < 10) hh = "0" + hh;
	if (mm < 10) mm = "0" + mm;
	if (ss < 10) ss = "0" + ss;

	return hh + "" + mm + "" + ss;
}

//テストHPのオープン
function openTestUrl(urlStr) {

	if (!urlStr.match(/https?:\/\/[-_.!~*'()a-zA-Z0-9;\/?:@&=+$,%#]+/)) {
		alert("値(ＨＰアドレス)はURL形式にマッチしません。");
		return;
	}

	window.open(urlStr);
}

//Table Stripes for IE
//by hashimoto 2012/11/20
function stripeTableBasic() {
	$('div.table tbody tr:even td,div.table tbody tr:even th').css('background-color', '#f6f6f3');
	$('div.table tbody tr:even td.totalBody').css('background-color', '#f3dce4');
}