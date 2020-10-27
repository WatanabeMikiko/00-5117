/**
 * ready
 */
var notDeleteMsg = false;
$(document).ready(function(){
	
	/*****************************表示形式共通仕様*****************************/
	
	// アプリが選択されていない場合は何もしない。
	if( $("#selMpaNo").val() == null || $("#selMpaNo").val() == '' ) {
  	return;
  }
  
  // 日付時刻の入力オブジェクトの設定
  settingJqueryDatePicker();
  
  // [絞込検索を開く]クリック時イベント
  $("#searchOpenBtn").click( function() {
  	$("#searchOpendFlg").val( true );
  	$("#searchForms_2").removeClass("switchMenu2_off");
  	$("#searchForms_2").addClass("switchMenu2_on");
  	$("#searchOpenBtn").css( "display", "none" );
		$("#searchCloseBtn").css( "display", "inline" );
  } );
  $("#searchCloseBtn").click( function() {
  	$("#searchOpendFlg").val( false );
  	$("#searchForms_2").removeClass("switchMenu2_on");
  	$("#searchForms_2").addClass("switchMenu2_off");
		$("#searchOpenBtn").css( "display", "inline" );
		$("#searchCloseBtn").css( "display", "none" );
  } );
  
//  // iframeの縦幅をコンテンツのサイズに合わせる
//	$('iframe').load(function(){
//    if (typeof $(this).attr('height') == 'undefined') {
//      $(this).height(this.contentWindow.document.documentElement.scrollHeight+10);
//    }
//    $(this).height(this.contentWindow.document.documentElement.scrollHeight+10);
//  });
//  $('iframe').triggerHandler('load');

	/*******************************リスト仕様********************************/  
  if( $("#doChangeViewNormal").attr( "disabled" ) == true ) {
  	// リスト版一覧に戻り遷移した際に参照していたメールの件名表示色を変更する。
  	editColorReadingMail();
  	return;
  }

  /******************************プレビュー仕様******************************/  
  
  // 一覧のヘッダ部とデータ部のtd幅を調整する。
  tdWidthAdjust();
  
  // 初期表示するメール一覧内のインデックス。
  if( $("#nowPreviewIdx").val() == null || $("#nowPreviewIdx").val() == '' ) {
  	$("#nowPreviewIdx").val(0);
  }
	
	// 表示対象の行をクリック
	notDeleteMsg = true;
	clickTargetMailDataRow();
	notDeleteMsg = false;
  
  // リサイズ動作設定
	$("#listDispDom").resizable({
    handles: "s",
    start: function(event, ui) {
    	$("#iframeCover").css( "height", "280px" );
    	$("#iframeCover").css( "background", "url(../../../img/hmma/other/space.gif)" );
    },
    stop: function(event, ui) {
    	$("#iframeCover").css( "height", "0px" );
    	$("#iframeCover").css( "background", "" );
    }
  });
  
//	// iframeの縦幅をコンテンツのサイズに合わせる
//	$('iframe').load(function(){
//    if (typeof $(this).attr('height') == 'undefined') {
//      $(this).height(this.contentWindow.document.documentElement.scrollHeight+50);
//    }
//    $(this).height(this.contentWindow.document.documentElement.scrollHeight+50);
//  });
//  $('iframe').triggerHandler('load');
});

/**
 * リスト版一覧に戻り遷移した際に
 * 参照していたメールの件名表示色を変更する。
 */
function editColorReadingMail() {
	
	// Ajaxレスポンス
	function hmma_hmma016_hmma01600Page_ajaxGetListSelectIdx( res ) {
		
		// ブラウザの戻るによって一覧を再表示した際、閲覧していたメールの件名の表示色を変更する。
		if( res != null ) {
			$(".listItemsSubject" + res).addClass( "nowPreview" );
		}
	}
	
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01600Page_ajaxGetListSelectIdx );
}

/**
 * 一覧のヘッダ部とデータ部のtd幅を調整する。
 */
function tdWidthAdjust() {
	
	var maxTdWidth = 0;
	
	$(".maillist nobr.mpsNobrClass").each( function() {
  	if( maxTdWidth < $(this).width() ) {
  		maxTdWidth = $(this).width();
  	}
  } );

	if( maxTdWidth <= 35 ) {
		maxTdWidth = 35;
	}
	
	$(".maillist_title td.mpsDispTdSplitHead").width( maxTdWidth + 5 );
	$(".maillist p.case1").width( maxTdWidth );
	$(".maillist td.mpsDispTdSplitData").width( maxTdWidth + 10 );
}

/**
 * 日付時刻の入力オブジェクトの設定
 */
function settingJqueryDatePicker() {
	
	// 日付入力Datepickerの設定
  $('#searchTermSta').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/hmma/icon/calendar_s.png',
			buttonImageOnly: true,
			buttonText:"開始日付",
      dateFormat: 'yy/mm/dd', 
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
  $('#searchTermEnd').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/hmma/icon/calendar_s.png',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd', 
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}

/**
 * 10/07/27現在
 * 初期表示時、クリックイベントを呼び出す。
 */
function clickTargetMailDataRow() {
	
	var cnt = 0;
	$("#mailDataItems tr").each(function() {
		if( "mailDatarow_1" == this.id ) {
			if( $("#nowPreviewIdx").val() == cnt ) {
				$(this).click();
				return false;
			}
			cnt++;
		}
  });
}
	


/*----------------------------------------------*/
/* 操作イベント							　　								*/
/*----------------------------------------------*/

var CONFIRM_OPEN_STATUS_YET = "1";
var CONFIRM_OPEN_STATUS_NOT = "2";
var CONFIRM_OPEN_STATUS_END = "3";
/**
 * メール選択チェックボックスクリック時
 */ 
function selectTr( tr, idx, mpaNo, mpfNo, mdNo, smdFlg ) {
	
	// 操作後の共通処理
	commonAfterOperation();
	
  // チェック時はメールを選択した事としない為の制御。
	if( checkedFlg == true ) {
		checkedFlg = false;
		return false;
	}
	
	$("body").css("cursor","wait");

	// Ajaxレスポンス
	function hmma_hmma016_hmma01600Page_ajaxSelectMailData( res ) {
		
		if( res == null ) {
			$("body").css("cursor","auto");
			return;
		}
		
		// 取得したデータをsplit_bottomに配置
		$('#mpaNoSplit').val( res.mpaNo );
		$('#mpfNoSplit').val( res.mpfNo );
		$('#mdNoSplit').val( res.mdNo );
		$('#smdFlgSplit').val( res.smdFlg );
		$('#mailDataUpdDateSplit').val( res.mailDataUpdDate );
		$('#smdTxtFormatSplit').val( res.smdTxtFormat );
		$('#bodySplitDataHtml').val( res.bodyHtml );
		$('#storageFolderNameSplit').val( res.storageFolderName );
		
//		if( res.dispHtmlMail == true || res.dispHtmlMail == 'true' ) {
//			$('div#dispTextMail').css( "display", "none" );
//			$('div.htmlFrameDisp').css( "display", "inline" );
//			$('div#htmlFrameDisp iframe#htmlFrame').attr( "src", res.htmlMailSrc );
//		} else {
//			$('span#bodySplit').html( res.body );
//			$('div#dispTextMail').css( "display", "inline" );
//			$('div.htmlFrameDisp').css( "display", "none" );
//			$('div#htmlFrameDisp iframe#htmlFrame').attr( "src", "./dummy.html" );
//		}
		if( res.dispHtmlMail == true || res.dispHtmlMail == 'true' ) {
			$('#bodySplit').html( res.bodyText );
			$('#bodySplitData').val( res.bodyTextBase );
			$('#dispTextMail').css( "display", "none" );
			$('#htmlFrame').css( "display", "inline" );
			$('#htmlFrame').attr( "src", res.htmlMailSrc );
		} else {
			$('#bodySplit').html( res.bodyText );
			$('#bodySplitData').val( res.bodyTextBase );
			$('#dispTextMail').css( "display", "inline" );
			$('#htmlFrame').css( "display", "none" );
			$('#htmlFrame').attr( "src", "./dummy.html" );
		}
		
		$('#subjectSplit').html( res.subject );
		$('#subjectSplitData').val( res.subject );
		
		var fromDisp = "【" + res.fromAdd + "】";
		if( false == ( res.fromAdd == res.fromName ) ) {
			fromDisp = res.fromName + fromDisp;
		}
		$('#fromSplit').html( fromDisp );
		$('#fromAddSplit').val( res.fromAdd );
		$('#fromNameSplit').val( res.fromName );
		// [顧客管理に追加]リンク
		if( res.realizeKokyakuFlg == false ) {
			$("#hmma01603Link").attr( "href", "./hmma01603.html?newwindow=true&mailAddressDisp=" + res.fromAdd );
			$("#addressAddBtn").attr( "src", "../../../img/hmma/icon/address_add.gif" );
			$("#addressAddBtn").attr( "alt", "顧客管理に追加" );
			$("#addressAddBtn").attr( "title", "顧客管理に追加" );
		} else {
			$("#hmma01603Link").removeAttr( "href" );
			$("#addressAddBtn").attr( "src", "../../../img/hmma/icon/address_add_disabled.png" );
			$("#addressAddBtn").attr( "alt", "既に顧客管理に登録されています" );
			$("#addressAddBtn").attr( "title", "既に顧客管理に登録されています" );
		}
		
		var totalToInfo = "";
		if( res.toInfoDisp != null && res.toInfoDisp != '' ) {
//			$('#isDispToInfo').attr( "style", "display:inline;" );
//			$('#toInfoDisp').html( res.toInfoDisp );
			totalToInfo +=  "TO：" + res.toInfoDisp + " ";
			$('#toInfoDispSplit').val( res.toInfoDisp );
		} else {
			$('#isDispToInfo').attr( "style", "display:none;" );
			$('#toInfoDisp').html( '' );
		}
		if( res.ccInfoDisp != null && res.ccInfoDisp != '' ) {
//			$('#isDispCcInfo').attr( "style", "display:inline;" );
//			$('#ccInfoDisp').html( res.ccInfoDisp );
			totalToInfo +=  "CC：" + res.ccInfoDisp + " ";
			$('#ccInfoDispSplit').val( res.ccInfoDisp );
		} else {
			$('#isDispCcInfo').attr( "style", "display:none;" );
			$('#ccInfoDisp').html( '' );
		}
		if( res.bccInfoDisp != null && res.bccInfoDisp != '' ) {
//			$('#isDispBccInfo').attr( "style", "display:inline;" );
//			$('#bccInfoDisp').html( res.bccInfoDisp );
			totalToInfo +=  "BCC：" + res.bccInfoDisp + " ";
			$('#bccInfoDispSplit').val( res.bccInfoDisp );
		} else {
			$('#isDispBccInfo').attr( "style", "display:none;" );
			$('#bccInfoDisp').html( '' );
		}
		
		$("#totalToInfo").val( totalToInfo );
		$("#totalToInfo").addClass( "jmSecretInputText" );
		
		$('#dateSplit').html( res.mdDateStr );
		$('#dateSplitData').val( res.mdDateStr );
		if( res.comment == null ) {
			$('#commentInputSplit').val( '' );
			$('#oldCommentSplit').val( '' );
		} else {
			$('#commentInputSplit').val( res.comment );
			$('#oldCommentSplit').val( res.comment );
		}
		$('#dispUpdUser').html( res.dispUpdUser );
		$('#dispUpdDate').html( res.dispUpdDate );
		
		if( res.confirmOpenStatus == CONFIRM_OPEN_STATUS_YET ) {
			$('#confirmOpenTr').attr( "style", "display:inline;" );
		} else {
			$('#confirmOpenTr').attr( "style", "display:none;" );
		}
		if( res.smdFlg == 'false' || res.smdFlg == false ) {
			$("#emgDispTable").css( "display", "inline" );
			if( res.emgFlg == 'false' || res.emgFlg == false ) {
				$("#emgInputSplit").attr( "checked", false );
			} else {
				$("#emgInputSplit").attr( "checked", true );
			}
		} else {
			$("#emgInputSplit").attr( "checked", false );
			$("#emgDispTable").css( "display", "none" );
		}
		
		if( res.mpsNo == null ) {
			$('#mpsNoInputSplit').val( "mpsNull" );
		} else {
			$('#mpsNoInputSplit').val( res.mpsNo );
		}
		if( res.haUserId == null ) {
			$('#haUserIdInputSplit').val( "haUserNull" );
		} else {
			$('#haUserIdInputSplit').val( res.haUserId );
		}
		
		$("#directAccessUrl").val( res.directAccessUrl );
//		var now = new Date();
//		var nowDateTime = 
//			now.getYear().toString() + (now.getMonth() + 1).toString() + now.getDate().toString() +
//			now.getHours().toString() + now.getMinutes().toString() + now.getSeconds().toString();
//		var directAccessUrl =
//		'https://login.power-k.jp/hm-hmma1/view/hmma/hmma016/hmma01602.html' +
//		'?mdNo=' + res.mdNo +
//		'&selMpaNo=' + res.mpaNo +
//		'&selMpfNo=' + res.mpfNo +
//		'&smdFlg=' + res.smdFlg +
//		'&nowDateTime=' + nowDateTime +
//		'&directAccessFlg=true';
//		$("#directAccessUrl").val( directAccessUrl );
		
		// ヘッダファイル参照パス
		$("#headerFile").attr( 
			"href", 
			"hmma01629.html" +
			"?rsDir=" + res.storageFolderName +
			"&smdFlg=" + res.smdFlg +
			"&mailNo=" + res.mdNo  );
		
		
		// 添付ファイル表示設定
		if( 0 < $(res.attachFileNameList).length ) {
			$("#attachFileBox").css( "background", "#dee5f0" );
			$("#attachFileBox").css( "padding", "5px 10px 5px 10px" );
		} else {
			$("#attachFileBox").css( "background", "" );
			$("#attachFileBox").css( "padding", "" );
		}
		
		// 添付ファイル
		$("#attachFileListDisp").empty();
		for( i=0; i<$(res.attachFileNameList).length; i++ ) {   
			$("#attachFileListDisp").append(
				"<div class=\"fleft nowrap\" style=\"margin:0 15px 5px 0; padding:0;\">" +
				"<p style=\"letter-spacing:0; margin:0; padding:0; \"><img src=\"../../../img/hmma/icon/clipfile.gif\" class=\"mr2\" /><a onclick=clickAttachFileName('" + i + "') >" + 
				res.attachFileNameList[i] + 
				"</a></p>" + 
				"</div>");
		}
		
		// 一つ前に選択されていた行のクラス指定を解除する。
		var nowDisp = $("#mailDataItems tr.nowPreview");
		if( $(nowDisp).length <= 0 ) {
			nowDisp = $("#mailDataItems tr.selectNowPreview");
			$(nowDisp).removeClass("selectNowPreview");
		} else {
			$(nowDisp).removeClass("nowPreview");
		}
		
		// 件名スタイル
		var noReadCntDispFlg = false;
		$("span.subjectClass", nowDisp).each(function() {
			// 未読状態を既読状態に更新
			if( "bold" == $(this).css("font-weight") || "700" == $(this).css("font-weight") ) {
				$(this).css("font-weight", "");
				
				// フォルダ内未読件数のデクリメント
				var targetMpfFlg = false;
				$(".leftMenuJM span").each(function() {
					if( "mpfNoInItems" == $(this).attr("class") ) {
						if( $(this).text() == $("#selMpfNo").val() ) {
							// 対象のフォルダでフラグ立てる。
							targetMpfFlg = true;
							return true;
						}
					}
					
					// 次のreadedcntでフラグ立ってたら、デクリメントしてフラグ下ろす。
					if( targetMpfFlg == true ) {
						if( 0 <= $(this).attr("id").indexOf("notReadedCnt") ) {
							if( eval($(this).text()) > 0  ) {
								$(this).text( $(this).text() - 1 );
								targetMpfFlg == false;
								if( $(this).text() <= 0 ) {
									noReadCntDispFlg = true;
								}
								return false;
							}
						}
					}
				});
			}
		});
		if( noReadCntDispFlg == true ) {
			$(".noReadCntDispClass" + $("#selMpfRowIdx").val() + $("#selMpfColIdx").val()).css( "display", "none" );
		}
		noReadCntDispFlg = false;
		
	  // 更新・削除処理の為、選択された行の番号を保持する。
	  $("#nowPreviewIdx").val(idx);
	  
	 	// 選択した行の背景色を変更する。
	 	var className = "nowPreview";
	 	if( 0 <= $(tr).attr("class").indexOf('select') ) {
	 		className = "selectNowPreview";
	 	}
		
	 	if( "mailDatarow_1" == $(tr).attr("id") && "mailDatarow_2" == $(tr).next('tr').attr("id") ) {
			$(tr).next('tr').addClass( className + " comment" );
			$(tr).addClass( className );
	  } else  if( "mailDatarow_2" == $(tr).attr("id") && "mailDatarow_1" == $(tr).prev('tr').attr("id") ) {
	  	$(tr).prev('tr').addClass( className );
	  	$(tr).addClass( className + " comment" );
	  } else {
	  	$(tr).addClass( className );
	  }
	 	
	 	$("body").css("cursor","auto");
	}
	
	// パラメータ設定
	var param = { 
		"mailDataIdxAjaxParam":idx, 
		"mpaNoAjaxParam":mpaNo ,
		"mpfNoAjaxParam":mpfNo ,
		"mdNoAjaxParam":mdNo,
		"smdFlgAjaxParam":smdFlg,
		"mailDataAllCntAjaxParam":$("#allDataCnt-2").val(),
		"selMpfRowIdxAjaxParam":$("#selMpfRowIdx").val(),
		"selMpfColIdxAjaxParam":$("#selMpfColIdx").val(),
		"pageLimit01600AjaxParam":$("#pageLimit01600").val(),
		"pageNum01600AjaxParam":$("#pageNum01600").val()
		};
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01600Page_ajaxSelectMailData, param );
}

/**
 * split表示データ更新
 */
function updateSplitData() {
	
	var flg = window.confirm('更新します。よろしいですか？');
	if( flg == false ) {
		return false;
	}
	
	// メール情報更新時共通処理
	updateOperationCommon();
	
	// Ajaxレスポンス
	function hmma_hmma016_hmma01600Page_ajaxUpdateMailData( res ) {
		
		// エラー発生時
		if( res.dispMessage != null && res.dispMessage != '' ) {
			alert(res.dispMessage);
			$("body").css("cursor","auto");
			return;
		}
		
		$target = $("#mailDataItems tr.row1");
		var targetObj = $( $target ).get( eval($( "#nowPreviewIdx" ).val()) ) ;
		var emgUpdFlg = false;
		$("span", targetObj).each(function() {
			
			// 状況設定
			if( 0 <= $(this).attr("id").indexOf("mpsName") ) {
				if( res.mpsName == null ) {
					$(this).text( "" );
					$(this).removeClass(res.mpsDispClass);
				} else {
					$(this).text( res.mpsName );
					$(this).attr("class", res.mpsDispClass );
				}
			}
			// 担当者設定
			if( 0 <= $(this).attr("id").indexOf("haUserName") ) {
				if( res.haUserName == null ) {
					$(this).text( "" );
				} else {
					$(this).text( res.haUserName );
				}
			}
			// 緊急設定
			if( 0 <= $(this).attr("id").indexOf("dispEmgImgSp") ) {
				if( res.emgFlg == true || res.emgFlg == 'true' ) {
					if( 'none' == $(this).find("#dispEmgImgDi").css( "display" ) ) {
						emgUpdFlg = true;
					} 
					$(this).find("#dispEmgImgDi").css( "display", "inline" );
				} else {
					if( 'none' != $(this).find("#dispEmgImgDi").css( "display" ) ) {
						emgUpdFlg = true;
					} 
					$(this).find("#dispEmgImgDi").css( "display", "none" );
				}
			}
	  });
	  $("input", targetObj).each(function() {
			// 更新日付文字列(hideen)設定
			if( 0 <= $(this).attr("id").indexOf("timestampStrPrevUpd") ) {
				if( res.mailDataUpdDate == null ) {
					$(this).val( "" );
				} else {
					$(this).val( res.mailDataUpdDate );
				}
			}
	  });
	  
	  $targetComment = $("#mailDataItems tr.comment");
		var targetCommentObj = $( $targetComment ).get( eval($( "#nowPreviewIdx" ).val()) ) ;
		$("span", targetCommentObj).each(function() {
			// コメント設定
			if( 0 <= $(this).attr("id").indexOf("commentDisp-2") ) {
				if( res.comment == null || res.comment == '' ) {
					$(this).html( "" );
					$(targetCommentObj).find(".dispComment").css("display","none");
				} else {
					$(this).html( res.comment.replace(/(\n|\r)+/g,'<br/>') );
					$(targetCommentObj).find(".dispComment").css("display","inline");
				}
				return false;
			}
		});
		
  	// 最終更新者
		$("#dispUpdUser").text( res.dispUpdUser );
		// 最終更新日付
		$("#dispUpdDate").text( res.dispUpdDate );
		// 更新日付
		$('#mailDataUpdDateSplit').val( res.mailDataUpdDate );
		
		$("body").css("cursor","auto");
		
//		$("#messageDisp").css( "display", "inline" );
//		$("#messages").text("1件更新しました。");
		
		// 一覧のヘッダ部とデータ部のtd幅を調整する。
		tdWidthAdjust();
		alert("1件更新しました。");
	}
	
	// パラメータ設定
	if( $("#emgInputSplit").attr( "checked" ) == false ) {
		$('#emgInputSplit').val( false );
	} else {
		$('#emgInputSplit').val( true );
	}
	
	var param = { 
//		"mailDataIdxAjaxParamUpd":$("#nowPreviewIdx").val(),
		"mpaNoAjaxParamUpd":$('#mpaNoSplit').val(),
		"mpfNoAjaxParamUpd":$('#mpfNoSplit').val(),
		"storageFolderNameAjaxParamUpd":$('#storageFolderNameSplit').val(),
		"mdNoAjaxParamUpd":$('#mdNoSplit').val(),
		"emgFlgAjaxParamUpd":$('#emgInputSplit').val(),
		"mpsNoAjaxParamUpd":$('#mpsNoInputSplit').val(),
		"haUserIdAjaxParamUpd":$('#haUserIdInputSplit').val(),
		"smdFlgAjaxParamUpd":$('#smdFlgSplit').val(),
		"mailDataUpdDateAjaxParamUpd":$('#mailDataUpdDateSplit').val(),
		"commentAjaxParamUpd":$('#commentInputSplit').val(),
		"oldCommentAjaxParamUpd":$('#oldCommentSplit').val()
		};
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01600Page_ajaxUpdateMailData, param );
}

/**
 * split表示データ更新
 * （状況を処理済みに更新）
 */
function updateSplitDataStat() {
	
	var flg = window.confirm('更新します。よろしいですか？');
	if( flg == false ) {
		return false;
	}
	
	// メール情報更新時共通処理
	updateOperationCommon();
	
	// Ajaxレスポンス
	function hmma_hmma016_hmma01600Page_ajaxUpdateMailDataStat( res ) {
		
		// エラー発生時
		if( res.dispMessage != null && res.dispMessage != '' ) {
			alert(res.dispMessage);
			$("body").css("cursor","auto");
			return;
		}
		
		$target = $("#mailDataItems tr.row1");
		var targetObj = $( $target ).get( eval($( "#nowPreviewIdx" ).val()) ) ;
		var emgUpdFlg = false;
		$("span", targetObj).each(function() {
			
			// 状況設定
			if( 0 <= $(this).attr("id").indexOf("mpsName") ) {
				if( res.mpsName == null ) {
					$(this).text( "" );
					$(this).removeClass(res.mpsDispClass);
				} else {
					$(this).text( res.mpsName );
					$(this).attr("class", res.mpsDispClass );
				}
			}
			
			// 担当者設定
			if( 0 <= $(this).attr("id").indexOf("haUserName") ) {
				if( res.haUserName == null ) {
					$(this).text( "" );
				} else {
					$(this).text( res.haUserName );
				}
			}
	  });
	  $("input", targetObj).each(function() {
			// 更新日付文字列(hideen)設定
			if( 0 <= $(this).attr("id").indexOf("timestampStrPrevUpd") ) {
				if( res.mailDataUpdDate == null ) {
					$(this).val( "" );
				} else {
					$(this).val( res.mailDataUpdDate );
				}
			}
	  });
	  
	  // 状況セレクトボックス
	  $('#mpsNoInputSplit').val( res.mpsNo );
  	// 最終更新者
		$("#dispUpdUser").text( res.dispUpdUser );
		// 最終更新日付
		$("#dispUpdDate").text( res.dispUpdDate );
		// 更新日付
		$('#mailDataUpdDateSplit').val( res.mailDataUpdDate );
		
		$("body").css("cursor","auto");
		
		alert("1件更新しました。");
	}
	
	// パラメータ設定
	if( $("#emgInputSplit").attr( "checked" ) == false ) {
		$('#emgInputSplit').val( false );
	} else {
		$('#emgInputSplit').val( true );
	}
	
	var param = { 
//		"mailDataIdxAjaxParamUpd":$("#nowPreviewIdx").val(),
		"mpaNoAjaxParamUpd":$('#mpaNoSplit').val(),
		"mpfNoAjaxParamUpd":$('#mpfNoSplit').val(),
		"mdNoAjaxParamUpd":$('#mdNoSplit').val(),
		"smdFlgAjaxParamUpd":$('#smdFlgSplit').val(),
		"mailDataUpdDateAjaxParamUpd":$('#mailDataUpdDateSplit').val(),
		"haUserIdAjaxParamUpd":$('#haUserIdInputSplit').val()
		};
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01600Page_ajaxUpdateMailDataStat, param );
}

/**
 * メール情報更新時共通処理
 */
function updateOperationCommon() {
	
	// 操作後の共通処理
	commonAfterOperation();
	
	if( $("#selMpaNo").val() == null || $("#selMpaNo").val() == '' ) {
		return;
	}
	
	$("body").css("cursor","wait");
}

/**
 * 表示メール選択（▲▼ボタン操作時）
 */
function changeDispTarget( kbn ) {

	var move = eval(0);
	if( kbn == '1' ) {
		move = -1;
	} else {
		move = 1;
	}
	
	var cnt = 0;
	var idx = eval($("#nowPreviewIdx").val());
	$("#mailDataItems tr").each(function() {
		if( "mailDatarow_1" == this.id ) {
			if( idx + move == cnt ) {
				$(this).click();
				var limitDisp = $("#listDispDomScroll").height() - $(this).height();
				if( $(this).offset().top - $("#listDispDomScroll").offset().top >= limitDisp 
						|| $(this).offset().top - $("#listDispDomScroll").offset().top < 0 ) {
					$("#listDispDomScroll").scrollTop( ($(this).offset().top + $("#listDispDomScroll").scrollTop()) - $("#listDispDomScroll").offset().top );
				}
				return false;
			}
			cnt++;
		}
  });
}

/**
 * 本文格納ファイルダウンロード処理
 */
function clickBodyTextFileName( fileName ) {
	$("#bodyTextFileName").val( fileName );
	$("#doDownloadBodyTextFile").click();
}

/**
 * 添付ファイル名クリック時処理
 */
function clickAttachFileName( idx ) {
	$("#dlAttachFileNameIndex").val( idx );
	$("#doAttachProc").click();
}

/**
 * 差出人アドレスクリック時処理
 */
function clickFromInfoLink() {
	
	if( false == ( $('#fromAddSplit').val() == $('#fromNameSplit').val() ) ) {
		$('#mtToAddress').val( $('#fromNameSplit').val() + "<" + $('#fromAddSplit').val() + ">" );
	} else {
		$('#mtToAddress').val( $('#fromAddSplit').val() );
	}
	
	$("#doHmma01606ClickFromInfo").click();
}


///**
// * メール削除処理
// */
//function deleteSplitData() {
//	
//	var flg = window.confirm('削除します。よろしいですか？');
//	if( flg == false ) {
//		return false;
//	}
//	
//	$("body").css("cursor","wait");
//	
//	var idx = $( "#nowPreviewIdx" ).val();
//	
//	$target = $("#mailDataItems tr.row1");
//	var targetObj = $( $target ).get( eval(idx) ) ;
//	targetObj = $( $target ).get( eval(idx) ) ;
//	var targetObj2 = null;
//	
//	if( "mailDatarow_1" == $(targetObj).attr("id") && "mailDatarow_2" == $(targetObj).next('tr').attr("id") ) {
//		targetObj2 = $(targetObj).next('tr');
//  } else  if( "mailDatarow_2" == $(targetObj).attr("id") && "mailDatarow_1" == $(targetObj).prev('tr').attr("id") ) {
//  	targetObj2 = $(targetObj).prev('tr');
//  } else {
//  }
//  
//  $( targetObj ).remove();
//  if( targetObj2 != null ) {
//	  $( targetObj2 ).remove();
//  }
//  
//  // 削除により奇数行と偶数行が入れ替わる為、class等を再設定する。
//  var cnt = 0;
//	$("#mailDataItems tr").each(function() {
//		
//		// clickイベント設定
//		var onclk = $(this).attr("onclick").toString().replace(/(\n|\r)+/g,'').replace(/'/g,'').replace(/\)/g,'').replace(/}/g,'');
//		var funcName = onclk.split('{');
//		var onclks = funcName[1].split(',');
//		var setidx = eval(onclks[1]);
//		if( eval(onclks[1]) > idx ) {
//			setidx = eval(onclks[1])-1;
//		}
//		
////		$(this).attr("onclick", null);
//		$(this).attr("onclick", function(event) { 
//			selectTr( this,setidx,onclks[2],onclks[3],onclks[4],onclks[5] );
//		});
//		$(this).bind("click",function(event) { 
//			event.preventDefault();
//			selectTr( this,setidx,onclks[2],onclks[3],onclks[4],onclks[5] );
//		});
//	  
//	  $(this).removeClass();
//	  if( eval( cnt % 2 ) == 0 ) {
//	  	if("mailDatarow_1" == $(this).attr("id")  ) {
//	  		$(this).addClass("table_alt row1");
//	  	} else if( "mailDatarow_2" == $(this).attr("id") ) {
//	  		$(this).addClass("table_alt comment");
//	  	}
//	  } else {
//	  	if("mailDatarow_1" == $(this).attr("id")  ) {
//	  		$(this).addClass("white row1");
//	  	} else if( "mailDatarow_2" == $(this).attr("id") ) {
//	  		$(this).addClass("white comment");
//	  	}
//	  }
//	  
//	  if( "mailDatarow_2" == $(this).attr("id") ) {
//			cnt++;
//		}
//
//
////var param = { 
//////		"mailDataIdxAjaxParamUpd":$("#nowPreviewIdx").val(),
////		"mpaNoAjaxParamUpd":$('#mpaNoSplit').val(),
////		"mdNoAjaxParamUpd":$('#mdNoSplit').val(),
////		"emgFlgAjaxParamUpd":$('#emgInputSplit').val(),
////		"mpsNoAjaxParamUpd":$('#mpsNoInputSplit').val(),
////		"haUserIdAjaxParamUpd":$('#haUserIdInputSplit').val(),
////		"smdFlgAjaxParamUpd":$('#smdFlgSplit').val(),
////		"mailDataUpdDateAjaxParamUpd":$('#mailDataUpdDateSplit').val(),
////		"commentAjaxParamUpd":$('#commentInputSplit').val(),
////		"oldCommentAjaxParamUpd":$('#oldCommentSplit').val()
////		};
////  // サーバロジックをコール
////  Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01600Page_ajaxUpdateMailData, param );
//	  
//	  
//	});
//  
//  // 表示対象の行をクリック
////  clickTargetMailDataRow();
//  
//  $("body").css("cursor","auto");
//}

/**
 * 操作後の共通処理
 */
function commonAfterOperation() {
	if( notDeleteMsg == false || notDeleteMsg == 'false' ) {
		$("#messageDisp").css( "display", "none" );
		$("#messages").text("");
	}
}

/**
 * 件名クリック時イベント(メール一覧画面)
 */
function clickSubject( formId, mailDataIndex ) {
	var targetId = "includeChildBody:" + formId + ":mailDataItems:" + mailDataIndex + ":doHmma01602";
	document.getElementById( targetId ).click();
}