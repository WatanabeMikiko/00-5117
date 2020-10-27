// サービス権限選択時、その機能に関連する他の機能の権限も自動で与えられる場合もある為、
// js処理で、関連付く機能の権限選択チェックボックスも自動でchecekdにする処理
function checkRelateFunc(obj,chkBox,formName,itemsNameRow,itemsNameCol,serviceCdId,funcCdId) {
	// クリックされたチェックボックスのIDを取得
	var id = obj.id;
	// IDから行・列のインデックスを取る為':'で文字列を分割
	var ids = id.split(':')
	// サービス・権限のインデックス
	var serIdx = ids[3];
	var funcIdx = ids[5];
	// サービスコード・権限コードを保持オブジェクトのIDを生成
	var serCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + serviceCdId;
	var fncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + funcIdx + ":" + funcCdId;
	var chkBoxId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + funcIdx + ":" + chkBox;
	// サービスコード・権限コードを取得
	var serCd = document.getElementById(serCdId).value;
	var funcCd = document.getElementById(fncCdId).value;

	// Live Members
	if( serCd == "29" ) {

		var r_idx = parseInt(funcIdx);

		//インデックスが偶数なら閲覧（新規予約フォームは除外）
		if (!(parseInt(funcCd) >= 21 && parseInt(funcCd) <= 25) && r_idx % 2 == 0) {

			//編集がONなら閲覧もON
			r_idx = r_idx + 1;
			if (document.getElementById("includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + r_idx + ":" + chkBox).checked) {
				document.getElementById(chkBoxId).checked = true;
			}

		//新規予約フォーム閲覧
		} else if (parseInt(funcCd) == 21) {

			//編集がONなら閲覧もON
			if (document.getElementById("includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + (r_idx+1) + ":" + chkBox).checked ||
					document.getElementById("includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + (r_idx+2) + ":" + chkBox).checked) {
				document.getElementById(chkBoxId).checked = true;
			}

		//新規予約フォーム 予約受付時間編集のみ
		} else if (parseInt(funcCd) == 23) {

			//編集がONなら閲覧もON
			if (document.getElementById(chkBoxId).checked) {
    			r_idx = r_idx - 2;
    			document.getElementById("includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + r_idx + ":" + chkBox).checked = true;
			}


		} else if (parseInt(funcCd) == 24) {


			//Digital Ticket Setting set to ON
			if ( document.getElementById("includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + (r_idx+1) + ":" + chkBox).checked) {

				document.getElementById(chkBoxId).checked = true;
			}

		//編集
		} else {

			//編集がONなら閲覧もON
			if (document.getElementById(chkBoxId).checked) {
    			r_idx = r_idx - 1;
    			document.getElementById("includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + r_idx + ":" + chkBox).checked = true;
			}

		}
	}

	// メルマガの場合
	if( serCd == SERVICE_CD_MM ) {
		// "読者グループ"権限の場合
		if( funcCd == FUNC_CD_MM_DOKUSYA ) {
			var dokusyaId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + '0' + ":" + chkBox;
			var koudokuId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + '3' + ":" + chkBox;
			//2010/07/10 ikemoto 権限整理で以下削除
			/*
			if( document.getElementById(dokusyaId).checked == true ) {
				document.getElementById(koudokuId).checked = true;
			} else if( document.getElementById(dokusyaId).checked == false ) {
				document.getElementById(koudokuId).checked = false;
			}
			*/
		}
	}

	// 顧客管理の場合
	if( serCd == SERVICE_CD_KOKYAKU ) {
		var idx = 0;
		// 顧客管理の閲覧・追加・編集権限
		var elmRef = null;
		var isCheckRef = false;
		// メールアドレスの閲覧
		var elmMailRef = null;
		var isCheckMailRef = false;
		// 住所情報の閲覧
		var elmAddrRef = null;
		var isCheckAddrRef = false;

		do {
			var targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
			var elm = document.getElementById(targetId);
			// 要素がなければ終了
			if (!elm) break;
			// 権限コードを取得する
			var targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
			var targetFuncCdElm = document.getElementById(targetFuncCdId);
			if (!targetFuncCdElm) continue;
			targetFuncCd = targetFuncCdElm.value;

			// 権限設定する要素を保持
			if (targetFuncCd == FUNC_CD_CSTM_REF) {
				elmRef = elm;
			} else if (targetFuncCd == FUNC_CD_CSTM_ADDR_REF){
				elmAddrRef = elm;
			} else if (targetFuncCd == FUNC_CD_CSTM_MAIL_REF){
				elmMailRef = elm;
			}

			// 顧客管理の閲覧以外のいずれかにチェックがついていたら顧客管理の閲覧をチェック
			if (targetFuncCd != FUNC_CD_CSTM_REF) {
				if (elm.checked) {
					isCheckRef = true;
				}
			}

			// 住所の追加　住所の編集にチェックがついていたら住所の閲覧をチェック
			if (targetFuncCd == FUNC_CD_CSTM_ADDR_ADD || targetFuncCd == FUNC_CD_CSTM_ADDR_MOD) {
				if (elm.checked) {
					isCheckAddrRef = true;
				}
			}

			// メールの追加　メールの編集にチェックがついていたらメールの閲覧をチェック
			if (targetFuncCd == FUNC_CD_CSTM_MAIL_ADD || targetFuncCd == FUNC_CD_CSTM_MAIL_MOD) {
				if (elm.checked) {
					isCheckMailRef = true;
				}
			}

			idx++;
		} while(true);

		if (elmRef && !elmRef.checked) elmRef.checked = isCheckRef;
		if (elmAddrRef && !elmAddrRef.checked) elmAddrRef.checked = isCheckAddrRef;
		if (elmMailRef && !elmMailRef.checked) elmMailRef.checked = isCheckMailRef;
	}

	// POSの場合
	if( serCd == SERVICE_CD_POS ) {
		var idx = 0;
		// 端末利用権限
		var elmUse = null;
		var isCheckUse = false;
		do {
			var targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
			var elm = document.getElementById(targetId);
			// 要素がなければ終了
			if (!elm) break;
			// 権限コードを取得する
			var targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
			var targetFuncCdElm = document.getElementById(targetFuncCdId);
			if (!targetFuncCdElm) continue;
			targetFuncCd = targetFuncCdElm.value;

			// 要素を保持
			if (targetFuncCd == FUNC_CD_TERMINAL_USE) {
				elmUse = elm;
			}
			// 閲覧権限以外にチェックがついていたら、閲覧権限をチェック
			if (targetFuncCd != FUNC_CD_TERMINAL_USE) {
				if (elm.checked) isCheckUse = true;
			}
			idx++;
		} while(true);
		if (elmUse && !elmUse.checked) elmUse.checked = isCheckUse;
	}

	// 商品管理の場合
	if( serCd == SERVICE_CD_GOODS ) {
		var idx = 0;
		// 閲覧権限
		var elmRef = null;
		var isCheckRef = false;
		do {
			var targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
			var elm = document.getElementById(targetId);
			// 要素がなければ終了
			if (!elm) break;
			// 権限コードを取得する
			var targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
			var targetFuncCdElm = document.getElementById(targetFuncCdId);
			if (!targetFuncCdElm) continue;
			targetFuncCd = targetFuncCdElm.value;

			// 要素を保持
			if (targetFuncCd == FUNC_CD_GDS_REF) {
				elmRef = elm;
			}
			// 閲覧権限以外にチェックがついていたら、閲覧権限をチェック
			if (targetFuncCd != FUNC_CD_GDS_REF) {
				if (elm.checked) isCheckRef = true;
			}
			idx++;
		} while(true);

		if (elmRef && !elmRef.checked) elmRef.checked = isCheckRef;

		// 2018/9/24 追加(start)
		// 在庫管理の権限チェックが１つでも存在する場合は商品管理の閲覧権限にチェックを入れる
		// 在庫管理は商品管理の１つ先なので「serIdx + 1」「w_idx = 0～n」
		var w_serCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + (parseInt(serIdx) + parseInt(1)) + ":" + serviceCdId;
		var w_serCd = document.getElementById(w_serCdId).value;
		if(w_serCd == SERVICE_CD_INVENTORY){
			// キー合致を確認
			idx = 0;
			var w_elmRef = null;
			var w_isCheckRef = false;
			do {
				var w_targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + (parseInt(serIdx) + parseInt(1)) + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
				var w_elm = document.getElementById(w_targetId);
				// 要素がなければ終了
				if (!w_elm) break;

				// 要素を保持
				w_elmRef = w_elm;

				// 権限コードを取得する
				var w_targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + (parseInt(serIdx) + parseInt(1)) + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
				var w_targetFuncCdElm = document.getElementById(targetFuncCdId);
				if (!w_targetFuncCdElm) continue;
				w_targetFuncCd = w_targetFuncCdElm.value;

				if(w_elm.checked) w_isCheckRef = true;

				idx++;
			} while(true);
			if (w_elmRef && !elmRef.checked) elmRef.checked = w_isCheckRef;
		}
		// 2018/9/24 追加(end)
	}

	// 2018/9/24 追加(start)
	// 在庫管理
	if( serCd == SERVICE_CD_INVENTORY ) {
		var idx = 0;
		// 閲覧権限
		var elmRef = null;
		var isCheckRef = false;
		do {
			var targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
			var elm = document.getElementById(targetId);
			// 要素がなければ終了
			if (!elm) break;
			// 権限コードを取得する
			var targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
			var targetFuncCdElm = document.getElementById(targetFuncCdId);
			if (!targetFuncCdElm) continue;
			targetFuncCd = targetFuncCdElm.value;
			// 在庫管理内のいずれかにチェックがついていたら、閲覧権限をチェック
			if (elm.checked) isCheckRef = true;
			idx++;
		} while(true);

		// 商品管理の閲覧権限設定
		// 在庫管理は商品管理の１つ前なので「serIdx - 1」「w_idx = 0」
		var w_serCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + (serIdx - 1) + ":" + serviceCdId;
		var w_serCd = document.getElementById(w_serCdId).value;
		if(w_serCd == SERVICE_CD_GOODS){
			// キー合致を確認
			var w_idx = 0;
			var w_targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + (serIdx - 1) + ":" + itemsNameCol + ":" + w_idx + ":" + chkBox;
			var w_elm = document.getElementById(w_targetId);
			// 要素存在時設定
			if (w_elm) {
				var w_targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + (serIdx - 1) + ":" + itemsNameCol + ":" + w_idx + ":" + funcCdId;
				var w_targetFuncCdElm = document.getElementById(w_targetFuncCdId);
				if(w_targetFuncCdElm){
					w_targetFuncCd = w_targetFuncCdElm.value;
					if(w_targetFuncCd == FUNC_CD_GDS_REF){
						if(!w_elm.checked && isCheckRef) w_elm.checked = isCheckRef;
					}
				}
			}
		}
	}
	// 2018/9/24 追加(end)


	// 勤怠管理の場合の場合
	if( serCd == SERVICE_CD_USER_ATTENDANCE ) {
		var idx = 0;
		// 閲覧権限
		var elmRef = null;
		var isCheckRef = false;
		do {
			var targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
			var elm = document.getElementById(targetId);
			// 要素がなければ終了
			if (!elm) break;
			// 権限コードを取得する
			var targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
			var targetFuncCdElm = document.getElementById(targetFuncCdId);
			if (!targetFuncCdElm) continue;
			targetFuncCd = targetFuncCdElm.value;

			// 要素を保持
			if (targetFuncCd == FUNC_CD_ATTENDANCE_REF) {
				elmRef = elm;
			}
			// 閲覧権限以外にチェックがついていたら、閲覧権限をチェック
			if (targetFuncCd != FUNC_CD_ATTENDANCE_REF) {
				if (elm.checked) isCheckRef = true;
			}
			idx++;
		} while(true);
		if (elmRef && !elmRef.checked) elmRef.checked = isCheckRef;
	}

	// 売上管理の場合の場合
	if( serCd == SERVICE_CD_SALES ) {
		var idx = 0;
		// 閲覧権限
		var elmRef = null;
		var isCheckRef = false;
		do {
			var targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
			var elm = document.getElementById(targetId);
			// 要素がなければ終了
			if (!elm) break;
			// 権限コードを取得する
			var targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
			var targetFuncCdElm = document.getElementById(targetFuncCdId);
			if (!targetFuncCdElm) continue;
			targetFuncCd = targetFuncCdElm.value;

			// 要素を保持
			if (targetFuncCd == FUNC_CD_SALES_READ) {
				elmRef = elm;
			}
			// 閲覧権限以外にチェックがついていたら、閲覧権限をチェック
			if (targetFuncCd != FUNC_CD_SALES_READ) {
				if (elm.checked) isCheckRef = true;
			}
			idx++;
		} while(true);
		if (elmRef && !elmRef.checked) elmRef.checked = isCheckRef;
	}

	// 営業分析の場合の場合
	if( serCd == SERVICE_CD_ANALYZE ) {
		var idx = 0;
		// 閲覧権限
		var elmRef = null;
		var isCheckRef = false;
		do {
			var targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
			var elm = document.getElementById(targetId);
			// 要素がなければ終了
			if (!elm) break;
			// 権限コードを取得する
			var targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
			var targetFuncCdElm = document.getElementById(targetFuncCdId);
			if (!targetFuncCdElm) continue;
			targetFuncCd = targetFuncCdElm.value;

			// 要素を保持
			if (targetFuncCd == FUNC_CD_ANALYZE_READ) {
				elmRef = elm;
			}
			// 閲覧権限以外にチェックがついていたら、閲覧権限をチェック
			if (targetFuncCd != FUNC_CD_ANALYZE_READ) {
				if (elm.checked) isCheckRef = true;
			}
			idx++;
		} while(true);
		if (elmRef && !elmRef.checked) elmRef.checked = isCheckRef;
	}

	// 出納管理の場合の場合
	if( serCd == SERVICE_CD_CASHBOOK ) {
		var idx = 0;
		// 閲覧権限
		var elmRef = null;
		var isCheckRef = false;
		do {
			var targetId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + chkBox;
			var elm = document.getElementById(targetId);
			// 要素がなければ終了
			if (!elm) break;
			// 権限コードを取得する
			var targetFuncCdId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + idx + ":" + funcCdId;
			var targetFuncCdElm = document.getElementById(targetFuncCdId);
			if (!targetFuncCdElm) continue;
			targetFuncCd = targetFuncCdElm.value;

			// 要素を保持
			if (targetFuncCd == FUNC_CD_CASHBOOK_BROWSE) {
				elmRef = elm;
			}
			// 閲覧権限以外にチェックがついていたら、閲覧権限をチェック
			if (targetFuncCd != FUNC_CD_CASHBOOK_BROWSE) {
				if (elm.checked) isCheckRef = true;
			}
			idx++;
		} while(true);
		if (elmRef && !elmRef.checked) elmRef.checked = isCheckRef;
	}

	// 以下コメント部分のサービスは廃案となった 09/03/11 ootsubo
//	// 商品・サービス管理の場合
//	} else if( serCd == SERVICE_CD_SHOUHIN ) {
//		// "閲覧"権限の場合
//		if( funcCd == FUNC_CD_SHO_REF ) {
//			var fcd = +funcIdx+1;
//			var editId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + fcd + ":" + chkBox;
//			var useId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + funcIdx + ":" + chkBox;
//			if( document.getElementById(editId).checked == true ) {
//				document.getElementById(useId).checked = true;
//			}
//
//		// "追加・編集・削除"権限の場合
//		} else if( funcCd == FUNC_CD_SHO_EDIT ) {
//			if( document.getElementById(chkBoxId).checked == true ) {
//				var fcd = funcIdx-1;
//				var editId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + fcd + ":" + chkBox;
//				document.getElementById(editId).checked = true;
//			}
//		}
//
//	// 取引先管理の場合
//	} else if( serCd == SERVICE_CD_TORIHIKISAKI ) {
//		// "閲覧"権限の場合
//		if( funcCd == FUNC_CD_TORI_REF ) {
//			var fcd = +funcIdx+1;
//			var editId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + fcd + ":" + chkBox;
//			var useId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + funcIdx + ":" + chkBox;
//			if( document.getElementById(editId).checked == true ) {
//				document.getElementById(useId).checked = true;
//			}
//
//		// "追加・編集・削除"権限の場合
//		} else if( funcCd == FUNC_CD_TORI_EDIT ) {
//			if( document.getElementById(chkBoxId).checked == true ) {
//				var fcd = funcIdx-1;
//				var editId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + fcd + ":" + chkBox;
//				document.getElementById(editId).checked = true;
//			}
//		}
//
//	// 売上管理の場合
//	} else if( serCd == SERVICE_CD_URIAGE ) {
//		// "閲覧"権限の場合
//		if( funcCd == FUNC_CD_URI_REF ) {
//			var fcd = +funcIdx+1;
//			var editId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + fcd + ":" + chkBox;
//			var useId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + funcIdx + ":" + chkBox;
//			if( document.getElementById(editId).checked == true ) {
//				document.getElementById(useId).checked = true;
//			}
//
//		// "入力"権限の場合
//		} else if( funcCd == FUNC_CD_URI_EDIT ) {
//			if( document.getElementById(chkBoxId).checked == true ) {
//				var fcd = funcIdx-1;
//				var editId = "includeChildBody:" + formName + ":" + itemsNameRow + ":" + serIdx + ":" + itemsNameCol + ":" + fcd + ":" + chkBox;
//				document.getElementById(editId).checked = true;
//			}
//		}
//	}
}


//ページ遷移
function movePage001( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

//店舗追加
function moveItems(moveFlag) {
	var officeLeftItems = document.getElementById("officeLeftItems");
	var officeRightItems = document.getElementById("officeRightItems");
	var regOfficeCdList = document.getElementById("regOfficeCdList");
	var fromBox, toBox;

	// btnMoveRight/btnMoveLeftのvalueプロパティをチェック
	if (moveFlag == 1) {
		fromBox = officeLeftItems;
		toBox = officeRightItems;
	} else if (moveFlag == 2) {
		fromBox = officeRightItems;
		toBox = officeLeftItems;
	}

	if ((fromBox != null) && (toBox != null)) {
		if(fromBox.length < 1) {
			return false;
		}
		if(fromBox.selectedIndex == -1) {
			return false;
		}
		if (fromBox.options[fromBox.selectedIndex].value == "") {
			return false;
		}
		while ( fromBox.selectedIndex >= 0 ) {
			var newOption = new Option();
			newOption.text = fromBox.options[fromBox.selectedIndex].text;
			newOption.value = fromBox.options[fromBox.selectedIndex].value;
   		toBox.options[toBox.length] = newOption;
			fromBox.remove(fromBox.selectedIndex);
		}

		regOfficeCdList.value = "";
		for (var i = 1; i < officeRightItems.length; i++) {
			regOfficeCdList.value += officeRightItems.options[i].value + ",";
		}
	}
	return false;
}

//ユーザ削除確認
function deleteConfirm001(methodId){
  if (window.confirm('削除します。よろしいですか？')) {
	  linkSubmit(methodId);
	  return true;
  } else {
  	return false;
  }
}