/**
 * JM共通ready
 */
$(document).ready(function() {

	// アカウント選択UI作成	
	if( 0 < $("#subMenuCenterJM").size() ) {
		if( ( 0 <= navigator.userAgent.indexOf( "MSIE 6.0", 0 ) ) ) {
			// IE6の場合
			initMpaUiIE6();
		} else {
			// IE6以外の場合
			initMpaUi();
		}
	}
});

/**
 * アカウント選択UI作成（IE6）
 */
function initMpaUiIE6() {
	
	var cnt = 0;
	var etcDispFlg = false;
	var selectMpaCnt = -1;
	
	$("#subMenu div").each(function() {
		
		var mpaName = $(this).find(".mpaNameClass").text();
		if( mpaName.length > 10 ) {
			mpaName = mpaName.substring( 0, 10 ) + "…";
		}
		var mpaMailAddress = $(this).find(".mpaMailAddressClass").text();
		if( mpaMailAddress.length > 20 ) {
			mpaMailAddress = mpaMailAddress.substring( 0, 20 ) + "…";
		}
		var dispClass = "'jmtab jmtab_off'";
		if( $(this).find(".mpaNoClass").text() == $("#selMpaNo").val() ) {
			dispClass = "'jmtab jmtab_stay'";
			$("#selMpaMailAddress").val( $(this).find(".mpaMailAddressClass").text() );
			$("#selMpaMailAddress").addClass( "jmSecretInputText" );
			$("#etcMpaList").addClass( "jmAllButton" );
		}
		
		if( $(this).find(".mpaDispOrderClass").text() <= 4 ) {
			
			$("#mainMpa").append(
				"<div class=" + dispClass + ">" +
				"<a onclick=linkSubmitMpa(" + cnt + ")><p title='" + $(this).find(".mpaNameClass").text() + "'>" + 
				mpaName +
				"</p></a>" +
				"</div>"
			);
			
		} else {
			
			if( etcDispFlg == false ) {
				$("#allMailBoxIe6Select").append(
					$('<option>').attr({ value: -1 }).text("全てのメールアプリ")
				);
			}
			
			etcDispFlg = true;
			
			if( $(this).find(".mpaNoClass").text() == $("#selMpaNo").val() ) {
				selectMpaCnt = cnt;
			}
			
			$("#allMailBoxIe6Select").append(
				$('<option>').attr({ value: cnt }).text($(this).find(".mpaNameClass").text())
			);
		}
		
		cnt++;
  });

  $(".mailTabDropdown").css( "display", "none" );
  $("#subMenu").remove();
  $(".allMpaClass").css( "display", "inline" );
  $("#allMailBoxIe6").css( "display", "inline" );
  $(".allMailBoxIe6SelectClass").val( selectMpaCnt );
}

/**
 * セレクトボックス上でのアカウント選択
 */
function selectOtherMpa() {
	
	var idx = $('#allMailBoxIe6Select').val();
	if( idx < 0 ) {
		return;
	}
	
	linkSubmitMpa(idx);
}

/**
 * アカウント選択UI作成
 */
function initMpaUi() {
	
	var cnt = 0;
	var etcDispFlg = false;
	$("#subMenu div").each(function() {
		
		var mpaName = $(this).find(".mpaNameClass").text();
		if( mpaName.length > 10 ) {
			mpaName = mpaName.substring( 0, 10 ) + "…";
		}
		var mpaMailAddress = $(this).find(".mpaMailAddressClass").text();
		if( mpaMailAddress.length > 20 ) {
			mpaMailAddress = mpaMailAddress.substring( 0, 20 ) + "…";
		}
		var dispClass = "'jmtab jmtab_off'";
		if( $(this).find(".mpaNoClass").text() == $("#selMpaNo").val() ) {
			dispClass = "'jmtab jmtab_stay'";
			$("#selMpaMailAddress").val( $(this).find(".mpaMailAddressClass").text() );
			$("#selMpaMailAddress").addClass( "jmSecretInputText" );
			$("#etcMpaList").addClass( "jmAllButton" );
		}
		
		if( $(this).find(".mpaDispOrderClass").text() <= 4 ) {
			
			$("#mainMpa").append(
				"<div class=" + dispClass + ">" +
				"<a onclick=linkSubmitMpa(" + cnt + ")><p title='" + $(this).find(".mpaNameClass").text() + "'>" + 
				mpaName +
				"</p></a>" +
				"</div>"
			);
			
		} else {
			
			etcDispFlg = true;
			
			if( $(this).find(".mpaNoClass").text() == $("#selMpaNo").val() ) {
				$("#allMpaTitle").text( mpaName );
				$("#allMpaTitle").attr( "title", $(this).find(".mpaNameClass").text() );
				$("#etcMpaList").addClass( "jmAllButton_stay" );
			}
			
			$(".allMailBox").append(
				"<li class='jmMailButton'><div class='jmMailButtonBG'>" +
				"<a onclick=linkSubmitMpa(" + cnt + ")><p title='" + $(this).find(".mpaNameClass").text() + "'><span class='mname'>" + 
				mpaName + "</span><br/><span class='madd'>" +
				mpaMailAddress + 
				"</span></p></a>" +
				"</div></li>"
			);
			
		}
		
		cnt++;
  });

  if( etcDispFlg == false ) {
	  $(".mailTabDropdown").css( "display", "none" );
  }
  
  $("#subMenu").remove();
  $(".allMpaClass").css( "display", "inline" );
}

/**
 * アカウント選択時処理
 */
function linkSubmitMpa( idx ) {
	
	$("#selListMpaNoIndex").val( idx );
	document.getElementById( 'doSelMpa' ).click();
}

/**
 * 顧客区分によって表示項目を設定する
 */
var kyaKbnInputChange = function setInputObj() {
	
//	document.getElementById("chkKyaNameMessage").innerHTML = "";
	
	var kbn =	document.getElementById("kyaKbnInput").value;	
	
	if( kbn == "1" ) {
//		chkKyaNameKojin();
		document.getElementById('kojinTitleView').style.display = '';
		document.getElementById('kojinValueView').style.display = '';
		document.getElementById('kigyouTitleView').style.display = 'none';
		document.getElementById('kigyouValueView').style.display = 'none';
		document.getElementById('mTelTitleView').style.display = '';
		document.getElementById('mTelValueView').style.display = '';
		document.getElementById('kyaBirthdayTitleView').style.display = '';
		document.getElementById('kyaBirthdayValueView').style.display = '';
		document.getElementById('kyaBirthday2TitleView').style.display = 'none';
		document.getElementById('kyaSexTitleView').style.display = '';
		document.getElementById('kyaSexValueView').style.display = '';
		document.getElementById('kyaSyokugyoCdTitleView').style.display = '';
		document.getElementById('kyaSyokugyoCdValueView').style.display = '';
		document.getElementById('kyaGyousyuCdTitleView').style.display = 'none';
		document.getElementById('kyaGyousyuCdValueView').style.display = 'none';
	} else {
//		chkKyaNameKigyou();
		document.getElementById('kojinTitleView').style.display = 'none';
		document.getElementById('kojinValueView').style.display = 'none';
		document.getElementById('kigyouTitleView').style.display = '';
		document.getElementById('kigyouValueView').style.display = '';
		document.getElementById('mTelTitleView').style.display = 'none';
		document.getElementById('mTelValueView').style.display = 'none';
		document.getElementById('kyaBirthdayTitleView').style.display = 'none';
		document.getElementById('kyaBirthdayValueView').style.display = 'none';
		document.getElementById('kyaBirthday2TitleView').style.display = '';
		document.getElementById('kyaSexTitleView').style.display = 'none';
		document.getElementById('kyaSexValueView').style.display = 'none';
		document.getElementById('kyaSyokugyoCdTitleView').style.display = 'none';
		document.getElementById('kyaSyokugyoCdValueView').style.display = 'none';
		document.getElementById('kyaGyousyuCdTitleView').style.display = '';
		document.getElementById('kyaGyousyuCdValueView').style.display = '';
	}
}

// メール送信時の確認
function sendMailConfirm(){
  return window.confirm('送信します。よろしいですか？');
}

/**
 * 宛先入力後、フォーカスが離れたら区切り文字として";"を付加する。
 * 01606,01614で使用
 */
function setMailAddress( objName ) {
	
	var str = document.getElementById( objName ).value;
	if( str == null || str == "" ) {
		return;
	}
	
	var size = str.length;
	var lastStr = str.substring( size-1, size );
	
	if( lastStr != ";" ) {
		document.getElementById( objName ).value = str + ";";
	}
}

// 設定情報(フォルダ移動)選択時処理
function clickRadioFolder( id ) {
	if( id == 'mpfNoInputDisTop' ) {
		document.getElementById('mpfNoInputTop').disabled = false;
		document.getElementById('mpdNoInputTop').disabled = true;
	} else if( id == 'mpfNoInputDisBottom' ) {
		document.getElementById('mpfNoInputBottom').disabled = false;
		document.getElementById('mpdNoInputBottom').disabled = true;
	}
}

// 設定情報(振分)選択時処理
function clickRadioDivide( id ) {
	if( id == 'mpdNoInputDisTop' ) {
		document.getElementById('mpfNoInputTop').disabled = true;
		document.getElementById('mpdNoInputTop').disabled = false;
	} else if( id == 'mpdNoInputDisBottom' ) {
		document.getElementById('mpfNoInputBottom').disabled = true;
		document.getElementById('mpdNoInputBottom').disabled = false;
	}
}

// フォルダ移動時の確認
function moveFolderConfirm(){
  return window.confirm('フォルダを移動します。よろしいですか？');
}

// チェック時はメールを選択した事としない為の制御フラグ。
var checkedFlg = false;
// メール選択チェックボックスクリック時
function checkSelect( checkBox, trName ) {

	var id = checkBox.id;
	var ids = id.split( ":" );
	var idx = parseInt( ids[3] );

	var TRs = document.getElementsByTagName( "tr" );
	var len = TRs.length;
	var cnt = 0;
	for( var i=0; i<len; i++ ) {
		
		var num = (idx + 1) % 2;
		
		if( TRs[i].id == trName ) {
			if( idx == cnt ) {
				
				// チェックボックスON・OFF時の行のクラス指定
				checkRowEdit( TRs, i, num, trName, cnt, checkBox );
				
				break;
			}
			cnt++;
		}
	}
	// チェック時はメールを選択した事としない為の制御。
	checkedFlg  = true;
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
function allcheckId016(obj,id,formName,itemsName)
{
	var wkbool;
	if(obj.checked){
		wkbool = true;
	}else{
		wkbool = false;
	}

	var ckIndex = 0;	//チェック対象のチェックボックス用のIndex
	for( var j=0; j<document.getElementById(formName).elements.length; j++ )	{
		if( document.getElementById(formName).elements[j].type == "checkbox" ){
			//チェックIDの生成（これはTeedaに左右されるので注意・・）
			var chkid = "includeChildBody:" + formName + ":" + itemsName + ":" + ckIndex + ":" + id;

			if( document.getElementById(formName).elements[j].id == chkid ){
				document.getElementById(formName).elements[j].checked =wkbool;
				
				ckIndex += 1;
			}
		}
	}
	
	if( formName == 'hmma01600Form' ) {
		checkSelect2( 'mailDatarow_1', 'includeChildBody:hmma01600Form:mailDataItems:' );
	} else if( formName == 'hmma01625Form' ) {
		checkSelect2( 'saveMailDatarow', 'includeChildBody:hmma01625Form:saveMailDataItems:' );
	}
}	

// "全てチェック"クリック時
function checkSelect2( trName, objId ) {
	
	var TRs = document.getElementsByTagName( "tr" );
	var len = TRs.length;
	var cnt = 0;
	for( var i=0; i<len; i++ ) {
		
		var num = (parseInt(cnt) + 1) % 2;
		
		if( TRs[i].id == trName ) {
			
			var chkid = objId + cnt + ":chkFlgInput";
			var checkBox = document.getElementById(chkid);
			
			// チェックボックスON・OFF時の行のクラス指定
			checkRowEdit( TRs, i, num, trName, cnt, checkBox );
			
			cnt++;
		}
	}
}

/**
 * チェックボックスON・OFF時の行のクラス指定
 * ※個別チェックON・OFF 全チェックON・OFF共通
 */
 function checkRowEdit( TRs, i, num, trName, cnt, checkBox ) {
 	
 	// チェックON時
 	if( checkBox.checked == true ) {
 		
		// 偶数行
		if( num == 0 ) {
			if( trName == 'saveMailDatarow' ) {
				TRs[i].className = "select";
			}	else if( trName != 'saveMailDatarow' ) {
				
				if( $("#nowPreviewIdx").val() == cnt && $("#doChangeViewNormal").attr( "disabled" ) == false ) {
					TRs[i].className = "select row1 selectNowPreview";
					TRs[i+1].className = "select comment selectNowPreview";
				} else {
					TRs[i].className = "select row1";
					TRs[i+1].className = "select comment";
				}
//				TRs[i].className = "select row1";
//				TRs[i+1].className = "select comment";
				
			}
		// 奇数行
		} else {
			if( trName == 'saveMailDatarow' ) {
				TRs[i].className = "select";
			}	else if( trName != 'saveMailDatarow' ) {
				
				if( $("#nowPreviewIdx").val() == cnt && $("#doChangeViewNormal").attr( "disabled" ) == false ) {
					TRs[i].className = "select row1 selectNowPreview";
					TRs[i+1].className = "select comment selectNowPreview";
				} else {
					TRs[i].className = "select row1";
					TRs[i+1].className = "select comment";
				}
//				TRs[i].className = "select row1";
//				TRs[i+1].className = "select comment";
			}
		}
		
	// チェックOFF時
	} else {
		
		// 偶数行
		if( num == 0 ) {
			if( trName == 'saveMailDatarow' ) {
				TRs[i].className = "";
			}	else if( trName != 'saveMailDatarow' ) {
				
				if( $("#nowPreviewIdx").val() == cnt && $("#doChangeViewNormal").attr( "disabled" ) == false ) {
					TRs[i].className = "white row1 nowPreview";
					TRs[i+1].className = "white comment nowPreview";
				} else {
					TRs[i].className = "white row1";
					TRs[i+1].className = "white comment";
				}
			}
		// 奇数行
		} else {
			if( trName == 'saveMailDatarow' ) {
				TRs[i].className = "table_alt";
			} else	if( trName != 'saveMailDatarow' ) {
				if( $("#nowPreviewIdx").val() == cnt && $("#doChangeViewNormal").attr( "disabled" ) == false ) {
					TRs[i].className = "table_alt row1 nowPreview";
					TRs[i+1].className = "table_alt comment nowPreview";
				} else {
					TRs[i].className = "table_alt row1";
					TRs[i+1].className = "table_alt comment";
				}
			}
		}
	}
}

// メール保存時の確認
function saveMailConfirm(){
  return window.confirm('編集中のメールを保存します。よろしいですか？\n※保存したメールは未送信フォルダに格納されます。');
}

// 検索条件(期間)の初期化
function clearSearchDate() {

  if( 'true' == document.getElementById( 'mpaBtnClick' ).value ) {
  	document.getElementById( 'searchTermSta' ).value = '';
  	document.getElementById( 'searchTermEnd' ).value = '';
  }
  
  document.getElementById( 'mpaBtnClick' ).value = 'false';
}

// 09/11/23 未使用
///**
// * 検索条件入力フォームオープン
// */
//function openSearch(obj) {
//	document.getElementById( 'searchFormHanyouCond' ).style.display = 'none';
//	document.getElementById( 'searchForms' ).style.display = '';
//	document.getElementById( 'searchOpendFlg' ).value = 'true';
//	document.getElementById( 'searchOpenClose' ).src = '../../../img/hmma016/btn_search_close.gif';
//	document.getElementById( 'openSearch' ).onclick = new Function( "closeSearch();" );
//}
//
///**
// * 検索条件入力フォームクローズ
// */
//function closeSearch() {
//	document.getElementById( 'searchFormHanyouCond' ).style.display = '';
//	document.getElementById( 'searchForms' ).style.display = 'none';
//	document.getElementById( 'searchOpendFlg' ).value = 'false';
//	document.getElementById( 'searchOpenClose' ).src = '../../../img/hmma016/btn_search_open.gif';
//	document.getElementById( 'openSearch' ).onclick = new Function( "openSearch();" );
//}	



/**
 * アカウント選択時イベント
 */
function selectMpa() {
	document.getElementById( 'doSelMpa' ).click();
}

/**
 * フォルダ選択時イベント
 */
function selectMpf( formId, mpfRowIdx, mpfColIdx ) {
	var targetId = "includeChildBody:" + formId + ":mpfRowItems:" + mpfRowIdx + ":mpfColItems:" + mpfColIdx + ":doSelMpf";
	document.getElementById( targetId ).click();
}

/**
 * 未送信フォルダ選択時イベント
 */
function selectYetSendFolder() {
	document.getElementById( "doHmma01625" ).click();
}

/**
 * 件名クリック時イベント(送信履歴画面)
 */
function clickSubject01604( formId, smdHistIndex ) {
	var targetId = "includeChildBody:" + formId + ":smdHistItems:" + smdHistIndex + ":doHmma01608";
	document.getElementById( targetId ).click();
}

/**
 * 件名クリック時イベント(受信履歴画面)
 */
function clickSubject01605( formId, rmdHistIndex ) {
	var targetId = "includeChildBody:" + formId + ":rmdHistItems:" + rmdHistIndex + ":doHmma01607";
	document.getElementById( targetId ).click();
}

/**
 * メール再送信ボタンクリック時処理
 */
function linkSubmitReSend( btnId ) {
	
	var flg  = reConfirm();
	if( true == flg ) {
		document.getElementById( btnId ).click();
	}
}

/**
 * メール返信ボタンクリック時処理
 */
function linkSubmitReMail( btnId ) {
	
	var flg  = reConfirm();
	if( true == flg ) {
		document.getElementById( btnId ).click();
	}
}

/**
 * 返信時の確認
 */
function reConfirm(){
	if( document.getElementById( "bodyDispKbn" ).value == '3' ) {
  	return window.confirm('返信対象のメールには外部コンテンツへの参照が含まれている場合があります。\n当メール内容を参照し、返信を行いますか？');
	} else {
		return true;
	}
}

/**
 * メール転送ボタンクリック時処理
 */
function linkSubmitFwMail( btnId ) {
	
	var flg  = fwConfirm();
	if( true == flg ) {
		document.getElementById( btnId ).click();
	}
}

/**
 * 転送時の確認
 */
function fwConfirm(){
	if( document.getElementById( "bodyDispKbn" ).value == '3' ) {
	  return window.confirm('転送対象のメールには外部コンテンツへの参照が含まれている場合があります。\n当メール内容を参照し、転送を行いますか？');
	} else {
		return true;
	}
}

/**
 * メール削除ボタンクリック時処理
 */
function linkSubmitDeleteMail( btnId ) {
	
	var flg  = deleteConfirm();
	if( true == flg ) {
		document.getElementById( btnId ).click();
	}
}

/**
 * ごみ箱を空にするボタンクリック時処理
 */
function linkSubmitAllDelete( btnId ) {
	
	var flg  = deleteAllConfirm();
	if( true == flg ) {
		document.getElementById( btnId ).click();
	}
}

/**
 * 『ごみ箱を空にする』実行時の確認
 */
function deleteAllConfirm(){
  return window.confirm('ごみ箱から削除したメール情報は二度と参照する事が出来ません。よろしいですか？');
}


//ページ遷移
function movePage016( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

function movePage01600( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	
	$("#nowPreviewIdx").val(0);
	movePage016( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum );
}

/**
 * 署名選択画面（01626）
 * [選択]ボタン押下イベント
 */
function returnSelSignature(idx) {

	returnValue = document.getElementById( 'hmma01626Form:signatureItems:' + idx + ':smsText' ).value;
	self.window.close();
}

/**
 * 署名選択画面（01626）
 * [閉じる]ボタン押下イベント
 */
function cancelSelSignature() {
	returnValue = null;
	self.window.close();
}

/**
 * テンプレート選択画面（01620If）
 * [閉じる]ボタン押下イベント
 */
function cancelSelTemplate() {
	returnValue = null;
	self.window.close();
}

/**
 * フォルダ削除時の確認
 */
function deleteFolderConfirm(){
  return window.confirm('フォルダ内のメールも全て削除されます。よろしいですか？');
}

/**
 * 送信メール内容画面の宛先アドレスリスト選択時イベント
 */
function changeHistDispAddress() {
	var selectIndex = document.getElementById("histDispAddress").selectedIndex;
	var address = document.getElementById("histDispAddress").options[selectIndex].value;
	document.getElementById('doHmma01603Link').href = "./hmma01603.html?newwindow=true&mailAddressDisp=" + address;
}

/**
 * display表示・非表示切り替え
 */
function changeDisplayStatus( param ) {
	
	var idArray = param.split(",");
	var len = idArray.length;
	var cnt = 0;
	for( var i=0; i<len; i++ ) {
		
		var id = idArray[i];
		
		if( 'none' == document.getElementById( id ).style.display ) {
			document.getElementById( id ).style.display = '';
		} else {
			document.getElementById( id ).style.display = 'none';
		}
	}
}

/**
 * 01600
 * class変更処理
 * [選択メールを操作]・[フォルダ移動]押下時のイベント
 */
function changeClassName( id, openTargetId, classNameA, classNameB ) {
	if( classNameA == document.getElementById( openTargetId ).className ) {
		document.getElementById( openTargetId ).className = classNameB;
	} else {
		document.getElementById( openTargetId ).className = classNameA;
	}
	
	var classname = document.getElementById( id ).className;
	if( 0 <= classname.indexOf( '_pulldown' ) ) {
		document.getElementById( id ).className = classname.replace( '_pulldown', '' );
	} else {
		document.getElementById( id ).className = classname + '_pulldown';
	}
}

/**
 * 添付ファイル選択イベントハンドラ
 */
function selectedAttachFile( id ) {
	try{
		document.getElementById( id ).click();
	} catch(e) {
		alert("ファイルアップロードに失敗しました。");
	}
}

/**
 * メール内容表示画面において、
 * メールアドレスリンククリック時の処理
 */
function mailAddClk( paramId, value, btnId ) {
		document.getElementById( paramId ).value = value;
		linkSubmit( btnId );
}

/**
 * ファイルストリーム出力時処理
 */
function outStream( id ) {
	linkSubmit(id);
}