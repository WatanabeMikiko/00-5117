//初期化
window.onload = function() {
	var elements = document.getElementsByName('addGoodsIndex') ;
	var length = elements.length ;
	for(var i=0 ; i < length ; i++) {
		check_addGoods(elements[i], false) ;
	}
}

//「追加対象選択」ボタンのON/OFF制御
function check_addGoods(terget, mode) {
//	var id = terget.nextElementSibling.id ;		// ON/OFF管理領域のID
	var id = $(terget).next().attr("id") ;		// ON/OFF管理領域のID
	var element = document.getElementById(id) ;	// ON/OFF管理領域

	// ボタン状態の設定
	if (mode) {
		// 現状態より新状態へ変更する
		if ("true" == element.value) {
			terget.className = "btn_s btn_check_3c_s fleft" ;
			element.value = "false" ;
		} else if ("false" == element.value) {
			terget.className = "btn_s btn_checked_3c_s fleft" ;
			element.value = "true" ;
		} else {
		}
	} else {
		// 現状態を設定する
		if ("true" == element.value) {
			terget.className = "btn_s btn_checked_3c_s fleft" ;
		} else if ("false" == element.value) {
			terget.className = "btn_s btn_check_3c_s fleft" ;
		} else {
		}
	}
}

//「全追加対象選択」ボタンのON/OFF制御
function check_addGoods_all(terget) {
	// 自すべて追加ボタンの状態変更
//	var id		= terget.nextElementSibling.id ;		// ON/OFF管理領域のID
	var id = $(terget).next().attr("id") ;		// ON/OFF管理領域のID
	var all_btn	= document.getElementById(id) ;	// ON/OFF管理領域
	if ("true" == all_btn.value) {
		terget.className	= "btn_s btn_check_7c_s fleft" ;
		all_btn.value		= "false" ;
	} else if ("false" == all_btn.value) {
		terget.className	= "btn_s btn_checked_7c_s fleft" ;
		all_btn.value		= "true" ;
	} else {
	}

	// 各商品追加ボタンの状態変更
	var elements	= document.getElementsByName('addGoodsIndex') ;
	var length		= elements.length ;
	for(var i=0 ; i < length ; i++) {
//		var id		= elements[i].nextElementSibling.id ;		// ON/OFF管理領域のID
		var id		= $(elements[i]).next().attr("id") ;		// ON/OFF管理領域のID
		var each_btn= document.getElementById(id) ;	// ON/OFF管理領域

		if ("true" == all_btn.value) {
			elements[i].className	= "btn_s btn_checked_3c_s fleft" ;
			each_btn.value		= "true" ;
		} else {
			elements[i].className	= "btn_s btn_check_3c_s fleft" ;
			each_btn.value		= "false" ;
		}
	}

}

/**
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){
	
	document.getElementById("selectSalesKbnTab0244B").value = selectTab;
	
	linkSubmit("doSerchNormal");
	
}

