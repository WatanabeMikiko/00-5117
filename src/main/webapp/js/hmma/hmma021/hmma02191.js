
/*
 * ウインドウオンロード
 */
window.onload = function() {

	//担当変更、取消しからの遷移ならば編集の位置に移動
	if ($('#editSalesNo').val() != "" || $('#cancelSalesNo').val() != "") {

    window.scroll( $('#scrollX').val(), $('#scrollY').val() );
	}

	//入力基準
	inputStandardOnClick($('#inputStandard').val());

	//担当変更からの遷移で編集中ならば
	if ($('#editSalesNo').val() != "") {

		//編集項目を表示
		$('[name=doUpdateLink:' + $('#editSalesNo').val() + ']').click();

	}

	//取消した売上No
	if ($('#cancelSalesNo').val() != "") {

    $('#cancelSalesNo').val("");
	}

}

//編集ボタン
function enableInput(salesNo, idx){

	//すべての編集中classを削除
 	//$('[name=salesRow:]').removeClass("billEdit");
 	//対象行を編集中classに変更
 	$('[name=salesRow:' + salesNo + ']').removeClass("billFinish");
 	$('[name=salesRow:' + salesNo + ']').addClass("billEdit");

	$('.billTable > table > tbody > tr.billEdit:even > td.billStuff').css('background-color', '#e6f1f6');
	$('.billTable > table > tbody > tr.billEdit:odd > td.billStuff').css('background-color', '#d8e7ee');

	//すべての編集ボタンを非表示
	$('[name^=doUpdateLink:]').css("display", "none");

	//表示項目を非表示
	$('[name=inputDisable:' + salesNo + ']').css("display", "none");
	//入力項目を表示
	$('[name=inputAble:' + salesNo + ']').css("display", "block");


	//担当者選択ボタンを表示
	$('[name=doChangeHaUserLink:' + salesNo + ']').css("display", "block");

	//保存、取消ボタンを表示
	$('[name=doSaveLink:' + salesNo + ']').css("display", "block");
	$('[name=doCancelLink:' + salesNo + ']').css("display", "block");


	//入力基準
	var inputStandard = $('#inputStandard').val();
  $('[name^=inputRate:' + salesNo + ':]').each(function(i){

		var salesStaffDto = strToSalesStaffDto($(this).attr("name"));
		//入力基準が時間で合計施術時間がある
		if (inputStandard == '0' && salesStaffDto["sadWorkingMins"] != "") {
				//入力時間
				if (salesStaffDto["workingMins"] != "") {
	        $(this).val(salesStaffDto["workingMins"]);
				} else {
	        $(this).val("0");
				}

        //金額
        var inputId = $(this).attr("name");
        inputId = inputId.replace("inputRate:", "");
        $('[name=saleProceeds:' + inputId + ']').html(salesStaffDto["saleProceeds"]);

		//入力基準が金額
		} else {
				//入力金額
        $(this).val(salesStaffDto["saleProceeds"]);
		}

  });

  //スコア
  $('[name^=workPoint:' + salesNo + ':]').each(function(i){

		var salesStaffDto = strToSalesStaffDto($(this).attr("name"));

    $(this).val(salesStaffDto["workPoint"]);

  });

  //編集中の売上No
  $('#editSalesNo').val(salesNo);


}

//保存
var saveInput = function(officeCd, termId, salesNo, idx) {

	if (false == window.confirm('保存します。よろしいですか？')) {
		return;
	}

	//エラーチェックのため1明細ずつ分ける（商品ごとのリスト）
	var list = new Array();
	var salesStaffDtoList = new Array();

	//売上No
	var salSalesNo = "";
	//売上明細NO
	var sadSalesDetailsNo = "";
	//販売チケット番号
	var sctSalesCourseTicketsNo = "";
	//回目
	var sctSalesRoundNo = "";

	var listCnt = 0;
	var salesStaffDtoCnt = 0;

	$('[name^=inputRate:' + salesNo + ':]').each(function(i){

		var salesStaffDto = strToSalesStaffDto($(this).attr("name"));

		if ($(this).val() == "") {
			$(this).val("0");
		}
		salesStaffDto["val"] = $(this).val();

		//スコア
		var inputId = $(this).attr("name");
		inputId = inputId.replace("inputRate:", "");
		salesStaffDto["workPointVal"] = $('[name^=workPoint:' + inputId + ']').val();

		//明細ごとにリスト作成
		if (salSalesNo == salesStaffDto["salSalesNo"] && sadSalesDetailsNo == salesStaffDto["sadSalesDetailsNo"]
							&& sctSalesCourseTicketsNo == salesStaffDto["sctSalesCourseTicketsNo"] && sctSalesRoundNo == salesStaffDto["sctSalesRoundNo"]) {
			salesStaffDtoList[salesStaffDtoCnt] = salesStaffDto;

		} else {
			if (i != 0) {
    			list[listCnt] = salesStaffDtoList;
    			listCnt++;
			}
			salesStaffDtoList = new Array();
			salesStaffDtoCnt = 0;
			salesStaffDtoList[salesStaffDtoCnt] = salesStaffDto;

		}
		salesStaffDtoCnt++;
		salSalesNo = salesStaffDto["salSalesNo"];
		sadSalesDetailsNo = salesStaffDto["sadSalesDetailsNo"];
		sctSalesCourseTicketsNo = salesStaffDto["sctSalesCourseTicketsNo"];
		sctSalesRoundNo = salesStaffDto["sctSalesRoundNo"];
	});

	list[listCnt] = salesStaffDtoList;
	//エラーチェックのため1明細ずつ分ける（ここまで）

	//エラーチェック
	//入力基準
	var inputStandard = $('#inputStandard').val();
	//入力値の合計
	var inputSum = 0;
	for (i = 0; i < list.length; i++) {
		//1商品の担当者のリスト
		var dtoList = list[i];
		//画面ID
		var inputId = "";

		var dto;
		for (n = 0; n < dtoList.length; n++) {
			dto = dtoList[n];

			//担当者が未設定
			if (dto["haUserId"] == "") {
				alert("担当者が設定されていません。\n担当変更ボタンをクリックして担当者を設定してください。");
				return;
			}

			inputId = dto["salSalesNo"] + ":" + dto["sadSalesDetailsNo"] + ":" + dto["sctSalesCourseTicketsNo"] + ":" + dto["sctSalesRoundNo"] + ":" + dto["haUserId"];

			//入力値
			var inputVal = "0";
			if (dto["val"] != "") {
				inputVal = dto["val"];
			}

			//入力基準が時間で合計施術時間がある
			if (inputStandard == '0' && dto["sadWorkingMins"] != "") {

				//半角数字以外
				if (isNaN(parseFloat(inputVal))) {

					errorFocus(inputId, "分配時間は半角数字、0以上で入力してください。");
					return;
				}

				inputSum += Number(inputVal);

				//合計時間超え
				//合計金額超え(返品処理対応)
				if(Number(dto["sadSaleProceeds"]) >= 0) {
    				if (Number(dto["sadWorkingMins"]) < Number(inputSum)) {
    					errorFocus(inputId, "合計時間が" + dto["sadWorkingMins"] + "分を超えています。");
    					return;
    				}
				} else {
    				if (Number(dto["sadWorkingMins"]) > Number(inputSum)) {
    					errorFocus(inputId, "合計時間が" + dto["sadWorkingMins"] + "分を超えています。");
    					return;
    				}
				}

			//入力基準が金額
			} else {

				//半角数字以外
//				if (inputVal.match(/[^0-9]+/)) {
//
//					errorFocus(inputId, "分配金額は半角数字、0以上で入力してください。");
//					return;
//				}
				// 返品処理対応
				if (isNaN(parseFloat(inputVal))) {
					errorFocus(inputId, "分配金額は半角数字で入力してください。");
					return;
				}

				inputSum += Number(inputVal);

//				//合計金額超え
//				if (Number(dto["sadSaleProceeds"]) < Number(inputSum)) {
//
//					errorFocus(inputId, "合計金額が" + dto["sadSaleProceeds"] + "円を超えています。");
//					return;
//				}

				//合計金額超え(返品処理対応)
				if(Number(dto["sadSaleProceeds"]) >= 0) {
					if (Number(dto["sadSaleProceeds"]) < Number(inputSum)) {
						errorFocus(inputId, "合計金額が" + dto["sadSaleProceeds"] + "円を超えています。");
						return;
					}
				} else {
					// 返品(負数)の場合
					if (Number(dto["sadSaleProceeds"]) > Number(inputSum)) {
						errorFocus(inputId, "合計金額が" + dto["sadSaleProceeds"] + "円と一致しません。");
						return;
					}
				}

			}

			//スコア
			if (dto["workPointVal"] != "") {

				if (isNaN(parseFloat(dto["workPointVal"]))) {
					errorFocusScore(inputId, "スコアは半角数字で入力してください。");
					return;
				}

				var msg = "スコアは整数部分2桁まで入力可能です。\n小数点以下を入力する場合は第一位まで入力してください。"
				//マイナスが複数
				if (dto["workPointVal"].split("-").length - 1 > 1) {
					errorFocusScore(inputId, msg);
					return;
				}

				var workPointVal = dto["workPointVal"].replace("-", "");
				//小数点が複数
				var dotLen = workPointVal.split(".").length - 1;
				if (dotLen > 1) {
					errorFocusScore(inputId, msg);
					return;
				}
				//桁数
				if (dotLen == 0) {
					if (workPointVal.length > 2) {
    				errorFocusScore(inputId, msg);
    				return;
					}
				}	else {
					var array = workPointVal.split(".");

					if (array[0].length > 2 || array[0].length == 0 || array[1].length > 1 || array[1].length == 0) {
    					errorFocusScore(inputId, msg);
    					return;
					}

				}
			} else {
				dto["workPointVal"] = "0.0";
			}


		}
		//合計不足
		//入力基準が時間で合計施術時間がある
		if (inputStandard == '0' && dto["sadWorkingMins"] != "") {

			//合計金額不足(返品処理対応)
			if(Number(dto["sadWorkingMins"]) > 0) {
				//合計時間不足
				if (Number(dto["sadWorkingMins"]) > Number(inputSum)) {

					errorFocus(inputId, "合計時間が不足しています。");
					return;
				}
			} else {
				// 返品(負数)の場合
				if (Number(dto["sadWorkingMins"]) < Number(inputSum)) {

					errorFocus(inputId, "合計時間が" + dto["sadWorkingMins"] + "分と一致しません。");
					return;
				}
			}
		//入力基準が金額
		} else {

//			//合計金額不足
//			if (Number(dto["sadSaleProceeds"]) > Number(inputSum)) {
//
//				errorFocus(inputId, "合計金額が不足しています。");
//				return;
//			}

			//合計金額不足(返品処理対応)
			if(Number(dto["sadSaleProceeds"]) > 0) {
				if (Number(dto["sadSaleProceeds"]) > Number(inputSum)) {

					errorFocus(inputId, "合計金額が不足しています。");
					return;
				}
			} else {
				// 返品(負数)の場合
				if (Number(dto["sadSaleProceeds"]) < Number(inputSum)) {

					errorFocus(inputId, "合計金額が" + dto["sadSaleProceeds"] + "円と一致しません。");
					return;
				}
			}
		}

		inputSum = 0

	}
	//エラーチェック（ここまで）

	var salesStaffStr = "";

	$('[name^=inputRate:' + salesNo + ':]').each(function(){
		salesStaffStr += $(this).attr("name") + ":inputVal=" + $(this).val();

		//スコア
		var inputId = $(this).attr("name");
		inputId = inputId.replace("inputRate:", "");
		salesStaffStr += ":inputWorkPointVal=" + $('[name^=workPoint:' + inputId + ']').val();

		salesStaffStr += ",";
	});

	document.body.style.cursor = 'wait';

	//パラメータ設定
	var p = {"ajaxSalesStaffStr":salesStaffStr, "ajaxInputStandard":$('#inputStandard').val(), "ajaxOfficeCd":officeCd, "ajaxTermId":termId, "ajaxSalesNo":salesNo};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma021_hmma02191Page_ajaxSaveInput, p);


	//Ajaxレスポンス
	function hmma_hmma021_hmma02191Page_ajaxSaveInput(res) {

		var listIdx = idx;
		//入力値を表示に反映
		$('[name^=inputRate:' + salesNo + ':]').each(function(i){

			var salesStaffDto = strToSalesStaffDto($(this).attr("name"));
			//配分項目ID
			var inputId = $(this).attr("name");
			inputId = inputId.replace("inputRate:", "");

			//スコア
			salesStaffDto["workPointVal"] = $('[name^=workPoint:' + inputId + ']').val();

			//入力基準が時間で合計施術時間がある
			if (inputStandard == '0' && salesStaffDto["sadWorkingMins"] != "") {

				//分配時間
				$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':workingMinsDsp]').html($(this).val());

				//分配金額
				$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':saleProceedsDsp]').html($('[name=saleProceeds:' + inputId + ']').html());

				//入力項目のname属性に変更した値を反映
				var savedName = getSavedName(salesStaffDto, $('[name=saleProceeds:' + inputId + ']').html(), $(this).val(), res[i], salesStaffDto["workPointVal"]);
				$(this).attr("name", "inputRate:" + savedName);
				$('[name=saleProceeds:' + inputId + ']').attr("name", "saleProceeds:" + savedName)

			//入力基準が金額
			} else {

				//分配金額
				$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':saleProceedsDsp]').html($(this).val());

				//合計施術時間がある場合は分配時間を表示
				if (salesStaffDto["sadWorkingMins"] != "") {
					var rate = 0;
					if (Number(salesStaffDto["sadWorkingMins"] ) != 0) {
						rate = Number($(this).val()) / Number(salesStaffDto["sadSaleProceeds"]);
					}
					var devProc = 0;
					devProc = Number(salesStaffDto["sadWorkingMins"]) * rate;
					$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':workingMinsDsp]').html(Math.round(devProc));
				}

				//入力項目のname属性に変更した値を反映
				var savedName = getSavedName(salesStaffDto, $(this).val(), "", res[i], salesStaffDto["workPointVal"]);
				$(this).attr("name", "inputRate:" + savedName);
			}
			//担当者の行名に更新を反映
			$('[name=staffRow:' + inputId + ']').attr("name", "staffRow:" + savedName)
			//登録したスタッフ売上Noを反映
			$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':salesStaffNo]').val(res[i]);

			//スコア
			$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':workPointDsp]').html(salesStaffDto["workPointVal"]);
			$('[name=workPoint:' + inputId + ']').attr("name", "workPoint:" + savedName)

			listIdx++;
		});

		//すべての編集ボタンを表示
		$('[name^=doUpdateLink]').css("display", "block");

		//表示項目を表示
		$('[name=inputDisable:' + salesNo + ']').css("display", "block");
		//入力項目を非表示
		$('[name=inputAble:' + salesNo + ']').css("display", "none");

		//担当者選択ボタンを非表示
		$('[name=doChangeHaUserLink:' + salesNo + ']').css("display", "none");

		//保存、取消ボタンを非表示
		$('[name=doSaveLink:' + salesNo + ']').css("display", "none");
		$('[name=doCancelLink:' + salesNo + ']').css("display", "none");

		//未分配リストで保存すると分配済みになるが、リストに保存した売上を残すための処理
		//対象行の色を変える
		$('[name=salesRow:' + salesNo + ']').addClass("billFinish");
		$('.billTable > table > tbody > tr.billFinish:even > td.billStuff').css('background-color', '#eeefea');
		$('.billTable > table > tbody > tr.billFinish:odd > td.billStuff').css('background-color', '#e6e7e2');

		//保存した売上Noをカンマ区切りで保持
		if ($('#savedSalesNos').val() != "") {

			var savedSalesNoArray = $('#savedSalesNos').val().split(",");
			var existFlg = false;
			for (i = 0; i < savedSalesNoArray.length; i++) {
				if (savedSalesNoArray[i] == salesNo) {
					existFlg = true;
					break;
				}
			}
			if (!existFlg) {
				var savedSalesNos = $('#savedSalesNos').val();
				$('#savedSalesNos').val(savedSalesNos + "," + salesNo);
			}
		} else {
			$('#savedSalesNos').val(salesNo);
		}

		//対象売上の入力値をhiddenに入れる
		tempSaveInputVal(salesNo, idx);

		//編集中の売上Noをクリア
		$('#editSalesNo').val("");

		document.body.style.cursor = 'auto';
	}

}

//nameからdto作成
var strToSalesStaffDto = function(str) {

	var col = str.split(":");
	var salesStaffDto = new Array();
	//売上No
	salesStaffDto["salSalesNo"] = col[1];
	//売上明細NO
	salesStaffDto["sadSalesDetailsNo"] = col[2];
	//販売チケット番号
	salesStaffDto["sctSalesCourseTicketsNo"] = col[3];
	//回目
	salesStaffDto["sctSalesRoundNo"] = col[4];
	//ユーザID
	salesStaffDto["haUserId"] = col[5];
	//会社コード
	salesStaffDto["companyCd"] = col[6];
	//店舗コード
	salesStaffDto["officeCd"] = col[7];
	//端末ID
	salesStaffDto["salTermId"] = col[8];
	//合計施術時間
	salesStaffDto["sadWorkingMins"] = col[9];
	//合計金額
	salesStaffDto["sadSaleProceeds"] = col[10];
	//売上金額
	salesStaffDto["saleProceeds"] = col[11];
	//施術時間
	salesStaffDto["workingMins"] = col[12];
	//スタッフ売上No
	salesStaffDto["salesStaffNo"] = col[13];
	//登録区分
	salesStaffDto["registKbn"] = col[14];
	//作業ポイント
	salesStaffDto["workPoint"] = col[15];
	//販売済コースチケット店舗コード
	salesStaffDto["sctOfficeCd"] = col[16];
	//販売済コースチケット端末ID
	salesStaffDto["sctTermId"] = col[17];
	//画面からの入力値
	salesStaffDto["val"] = $(this).val();

	return salesStaffDto;
}

//保存した値でname属性の値を再作成
var getSavedName = function(salesStaffDto, saleProceeds, workingMins, salesStaffNo, workPoint) {

	var attrName = "";
	//売上No
	attrName += salesStaffDto["salSalesNo"] + ":";
	//売上明細NO
	attrName += salesStaffDto["sadSalesDetailsNo"] + ":";
	//販売チケット番号
	attrName += salesStaffDto["sctSalesCourseTicketsNo"] + ":";
	//回目
	attrName += salesStaffDto["sctSalesRoundNo"] + ":";
	//ユーザID
	attrName += salesStaffDto["haUserId"] + ":";
	//会社コード
	attrName += salesStaffDto["companyCd"] + ":";
	//店舗コード
	attrName += salesStaffDto["officeCd"] + ":";
	//端末ID
	attrName += salesStaffDto["salTermId"] + ":";
	//合計施術時間
	attrName += salesStaffDto["sadWorkingMins"] + ":";
	//合計金額
	attrName += salesStaffDto["sadSaleProceeds"] + ":";
	//売上金額
	attrName += saleProceeds + ":";
	//施術時間
	attrName += workingMins + ":";
	//スタッフ売上No
	attrName += salesStaffNo + ":";
	//登録区分（登録区分が無いものはサーバで登録したものなので0
	if (salesStaffDto["registKbn"] == "") {
		attrName += "0:";
	} else {
		attrName += salesStaffDto["registKbn"] + ":";
	}
	//作業ポイント
	attrName += workPoint + ":";

	return attrName;
}

//エラー時のフォーカス移動
var errorFocus = function(inputId, msg) {

	alert(msg);
	$('[name^=inputRate:' + inputId + ']').focus();
	$('[name^=inputRate:' + inputId + ']').select();
}

//スコアエラー時のフォーカス移動
var errorFocusScore = function(inputId, msg) {

	alert(msg);
	$('[name^=workPoint:' + inputId + ']').focus();
	$('[name^=workPoint:' + inputId + ']').select();
}

//入力基準の選択
var inputStandardOnClick = function(kbn) {
	//時間
	if (kbn == '0') {

    $("#byTime").addClass("btnActive");
    $("#byAmount").removeClass("btnActive");

  //金額
	} else {

	    $("#byTime").removeClass("btnActive");
	    $("#byAmount").addClass("btnActive");
	}
	$('#inputStandard').val(kbn);
}

//入力値のフォーカス移動で金額計算
var inputRateOnBlur = function(obj) {

	//配分項目ID
	var inputId = $(obj).attr("name");
	inputId = inputId.replace("inputRate:", "");

	if ($(obj).val() == "") {
		$(obj).val("0");
    $('[name=saleProceeds:' + inputId + ']').html("0");
	}


	//入力基準
	// 返品処理対応
	var inputStandard = $('#inputStandard').val();

	//入力基準が時間
	if (inputStandard == '0') {
		if (!$(obj).val().match(/^[-]?[0-9]+(¥.[0-9]+)?$/)) {
			$('[name=saleProceeds:' + inputId + ']').html("0");
			return;
		}
	} else {
		// 入力基準が金額(返品の場合は負数)
		if ($(obj).val().match(/^[-]?[0-9]+(¥.[0-9]+)/)) {
			$('[name=saleProceeds:' + inputId + ']').html("0");
			return;
		}
	}

	var salesStaffDto = strToSalesStaffDto($(obj).attr("name"));

	//金額
	var amount = 0;

	//入力基準
//	var inputStandard = $('#inputStandard').val();
	//入力基準が時間で合計施術時間がある
	if (inputStandard == '0' && salesStaffDto["sadWorkingMins"] != "") {
		//入力時間
		var rate = 0;
		if (Number(salesStaffDto["sadWorkingMins"]) != 0) {
			rate = Number($(obj).val()) / Number(salesStaffDto["sadWorkingMins"]);
		}
		amount = Number(salesStaffDto["sadSaleProceeds"]) * rate;

	}

	//金額
//	if (amount >= 0) {
//		$('[name=saleProceeds:' + inputId + ']').html(Math.round(amount));
//	}
	// 返品処理対応
	$('[name=saleProceeds:' + inputId + ']').html(Math.round(amount));


	//次の入力項目が最後ならば、自動で値を入れる
	var detailGrpId = salesStaffDto["salSalesNo"] + ":" + salesStaffDto["sadSalesDetailsNo"] + ":" + salesStaffDto["sctSalesCourseTicketsNo"] + ":" + salesStaffDto["sctSalesRoundNo"];
	var currentFlg = false;
	//自分以降の入力項目数
	var inputCnt = 0;
	//最後の入力項目名
	var lastInputId = "";
	//入力項目の合計値
	var inputSum = 0;

	$('[name^=inputRate:' + detailGrpId + ']').each(function(i){
		if (currentFlg) {
			inputCnt++;
		}
		if ($(this).attr("name") == $(obj).attr("name")) {
			currentFlg = true;
		}
		lastInputId = $(this).attr("name");

		//合計値
		if ($(this).val() != "") {
//			if (!($(this).val().match(/[^0-9]+/))) {
//				inputSum += Number($(this).val());
//			}
			// 返品処理対応
			if (inputStandard == '0') {
				// 入力基準が時間
				if ($(this).val().match(/^[-]?[0-9]+(¥.[0-9]+)?$/)) {
					inputSum += Number($(this).val());
				}
			} else {
				// 入力基準が金額
				if (!($(this).val().match(/^[-]?[0-9]+(¥.[0-9]+)/))) {
					inputSum += Number($(this).val());
				}
			}
		}
	});

	//次の入力項目が最後
	if (inputCnt == 1) {

		//最後の値を引く
		var lastInputVal = $('[name^=' + lastInputId  + ']').val();
		if (lastInputVal != "") {
//	    	if (!(lastInputVal.match(/[^0-9]+/))) {
//	    		inputSum -= Number(lastInputVal);
//	    	}
			// 返品処理対応
			if (inputStandard == '0') {
				// 入力基準が時間
		    	if (lastInputVal.match(/^[-]?[0-9]+(¥.[0-9]+)?$/)) {
		    		inputSum -= Number(lastInputVal);
				}
			} else {
				// 入力基準が金額
				if (!(lastInputVal.match(/^[-]?[0-9]+(¥.[0-9]+)/))) {
					inputSum -= Number(lastInputVal);
				}
			}
		}

		//入力基準
//		var inputStandard = $('#inputStandard').val();
		amount = 0;
		//入力基準が時間で合計施術時間がある
		if (inputStandard == '0' && salesStaffDto["sadWorkingMins"] != "") {
			var lastVal = Number(salesStaffDto["sadWorkingMins"]) - inputSum;
			if (lastVal != 0) {
				$('[name^=' + lastInputId  + ']').val(lastVal);
				//入力時間
				var rate = 0;
				if (Number(salesStaffDto["sadWorkingMins"]) != 0) {
					rate = lastVal / Number(salesStaffDto["sadWorkingMins"]);
				}
				amount = Number(salesStaffDto["sadSaleProceeds"]) * rate;
			}
			//入力基準が金額
		} else {
			amount = Number(salesStaffDto["sadSaleProceeds"]) - inputSum;
		}

		//金額
//		if (amount >= 0) {
//			lastInputId = lastInputId.replace("inputRate:", "");
//			$('[name=saleProceeds:' + lastInputId + ']').html(Math.round(amount));
//
//			//入力基準が金額の場合は入力項目にも設定
//			if (!(inputStandard == '0' && salesStaffDto["sadWorkingMins"] != "")) {
//				$('[name=inputRate:' + lastInputId + ']').val(Math.round(amount));
//			}
//		}
		// 返品処理対応
		lastInputId = lastInputId.replace("inputRate:", "");
		$('[name=saleProceeds:' + lastInputId + ']').html(Math.round(amount));

		//入力基準が金額の場合は入力項目にも設定
		if (!(inputStandard == '0' && salesStaffDto["sadWorkingMins"] != "")) {
			$('[name=inputRate:' + lastInputId + ']').val(Math.round(amount));
		}
	}

}

//対象売上の入力値をhiddenに入れる
function tempSaveInputVal(salesNo, idx){

	var listIdx = idx;
  $('[name^=inputRate:' + salesNo + ':]').each(function(i){

  	//テキスト入力値
		$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':inputValHidden]').val($(this).val());

		//入力値により算出された配分金額
    inputId = $(this).attr("name");
    inputId = inputId.replace("inputRate:", "");
		$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':proceedsHidden]').val($('[name=saleProceeds:' + inputId + ']').html());

		//スコア
		$('[id=includeChildBody:hmma02191Form:salesStaffDtoItems:' + listIdx + ':inputWorkPointValHidden]').val($('[name^=workPoint:' + inputId + ']').val());

  	listIdx++;

  });

  //現在のスクロール位置を保存
  saveScrollPoint();

}

//現在のスクロール位置を保存
function saveScrollPoint(){

  $('#scrollX').val(document.documentElement.scrollLeft || document.body.scrollLeft);
  $('#scrollY').val(document.documentElement.scrollTop || document.body.scrollTop);
}