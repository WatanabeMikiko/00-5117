/**
 * ready
 */
$( function() {
	if(j$("#rfValueSetFlg").val() == "true"){
		alert("RF値を登録しました。");
	}
	if(j$("#closeFlg").val() == "true"){
		parent.parent.callBackRfValuesModal(j$('#rfvFDays').val());
		parent.parent.$('#close').click();
	}

} );

function rfValuesYesNoDialog(){
	// ダイアログコンテント
	var $dialogContent = j$("#yesNoDialog");
	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: true,												// モーダル型(falseでバック入力可)
		title:"RF値詳細・変更",		// タイトル
		height:200,
		width:400,
		close: function() {								// 右上に閉じるボタン
			$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
			$dialogContent.hide();						// 
		},
		buttons:{
			"はい": function(){				//はいボタン
				setTimeout("document.getElementById('doRfValuesChange').click();",100);
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();						// 
			},
			"いいえ": function(){				//いいえボタン
				setTimeout("document.getElementById('doRfValuesTempChange').click();",100);
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();						// 		
			},
			"キャンセル": function(){				//キャンセルボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();						// 
			}
		}
	}).show();
}

/**
 * モーダルクローズ処理
 */
function closeModal() {

	parent.parent.$('#close').click();
}
