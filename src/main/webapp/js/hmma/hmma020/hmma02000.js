/*
 * 「SMTP認証の有無」をクリック時の画面制御
 */
var smtpAuthClick = function() {
	
	if( document.getElementById("inputDisabledFlg").value == true 
				|| document.getElementById("inputDisabledFlg").value == 'true' ) {
		document.getElementById("smtpAccountInput").value = "";
		document.getElementById("smtpAccountInput").disabled = true;
		document.getElementById("smtpPasswordInput").value = "";
		document.getElementById("smtpPasswordInput").disabled = true;
		document.getElementById('smtpAccountInput').style.backgroundColor = '#BEBEBE';
		document.getElementById('smtpPasswordInput').style.backgroundColor = '#BEBEBE';
		return;
	}
	
	if( document.getElementById("smtpAuthInput").checked == true ) {
		document.getElementById("smtpAccountInput").disabled = false;
		document.getElementById("smtpPasswordInput").disabled = false;
		document.getElementById('smtpAccountInput').style.backgroundColor = '#FFFFFF';
		document.getElementById('smtpPasswordInput').style.backgroundColor = '#FFFFFF';
	} else {
		document.getElementById("smtpAccountInput").value = "";
		document.getElementById("smtpAccountInput").disabled = true;
		document.getElementById("smtpPasswordInput").value = "";
		document.getElementById("smtpPasswordInput").disabled = true;
		document.getElementById('smtpAccountInput').style.backgroundColor = '#BEBEBE';
		document.getElementById('smtpPasswordInput').style.backgroundColor = '#BEBEBE';
	}
}

///*
// * 「受信したメールをメールサーバ内に保存する 」をクリック時の画面制御
// */
//var delSettingClick = function() {
//	
//	if( document.getElementById("saveRecMailInput").checked == true ) {
//		document.getElementById("mpaTermDeleteFlgInput").disabled = false;
//		document.getElementById('mpaCompleteDeleteFlgInput').disabled = false;
//		if( document.getElementById("mpaTermDeleteFlgInput").checked == true ) {
//			document.getElementById("mpaTermDeleteDaysInput").disabled = false;
//			if( document.getElementById("mpaTermDeleteDaysInput").value == null
//			|| document.getElementById("mpaTermDeleteDaysInput").value == "" ) {
//				document.getElementById("mpaTermDeleteDaysInput").value = 10;
//			}
//			
//		} else {
//			document.getElementById("mpaTermDeleteDaysInput").disabled = true;
//		}
//	} else {
//		document.getElementById("mpaTermDeleteFlgInput").disabled = true;
//		document.getElementById("mpaTermDeleteFlgInput").checked = false;
//		document.getElementById("mpaTermDeleteDaysInput").disabled = true;
//		document.getElementById('mpaCompleteDeleteFlgInput').disabled = true;
//		document.getElementById("mpaCompleteDeleteFlgInput").checked = false;
//	}
//}
//
//var TermDeleteDaysBlur = function() {
//
//	if( document.getElementById("mpaTermDeleteDaysInput").value == null
//			|| document.getElementById("mpaTermDeleteDaysInput").value == ""
//			|| document.getElementById("mpaTermDeleteDaysInput").value <= 0 ) {
//		document.getElementById("mpaTermDeleteDaysInput").value = 10;
//	} else if( document.getElementById("mpaTermDeleteDaysInput").value > 100 ) {
//		document.getElementById("mpaTermDeleteDaysInput").value = 100;
//	}
//}

/**
 * すべてチェック（Teeda 1.0.13-sp2対応版）
 * @param 
 * 	obj(オブジェクト) 		: [すべてチェック]のチェックボックスオブジェクト
 * 	myForm(オブジェクト)	: フォームオブジェクト
 *  id（文字列）					: チェック対象となるチェックボックスのid
 *  formName（文字列）		: フォーム名称
 *  itemsNamePar					: チェックボックスを含むTeeda繰り返し項目(行)のID
 *  itemsNameChi（文字列）: チェックボックスを含むTeeda繰り返し項目(列)のID
 */
function allcheckIdHmma02000(obj,id,formName,itemsNameRow,itemsNameCol)
{
	var wkbool;
	if(obj.checked){
		wkbool = true;
	}else{
		wkbool = false;
	}

  var ckRowIndex = 0;	//チェック対象のチェックボックス用のIndex(行)
	var ckColIndex = 0;	//チェック対象のチェックボックス用のIndex(列)
	for(var j=0; j<document.getElementById(formName).elements.length; j++)
	{
		if( document.getElementById(formName).elements[j].type == "checkbox")
		{
			if(id==""){
				//ID指定が無ければすべてチェック
				if(document.getElementById(formName).elements[j].disabled == false){	//disabledのものはいじらない
					document.getElementById(formName).elements[j].checked =wkbool;
				}
			}else{
				//チェックIDの生成（これはTeedaに左右されるので注意・・）
				var chkid = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + ckRowIndex + ":" + itemsNameCol + ":" + ckColIndex + ":" + id;
				
				//指定IDのものをチェック
				if( document.getElementById(formName).elements[j].id == chkid ){
					if(document.getElementById(formName).elements[j].disabled == false){	//disabledのものはいじらない
						document.getElementById(formName).elements[j].checked =wkbool;
					}
					ckColIndex += 1;
					if( ckColIndex == 5 ) {
						ckRowIndex += 1;
						ckColIndex = 0;
					}
				}
			}
		}
	}
}	

/**
 * [Esc]キー 無効化処理
 * 10/05/31 キー制御はlayoutで一元管理するよう修正済み。
 */
//function keydown() {
//  if(event.keyCode == 27){
//    event.keyCode = 0;
//    event.returnValue = false; 
//    return false;
//  }
//}
//document.onkeydown = keydown


/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

//ページ遷移
function movePage020( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}