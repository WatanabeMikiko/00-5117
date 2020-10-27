/*
 *
 */
function initTableRow()
{
	if ($("#initFlg").val() == "true") {
		$("#isNotTableSelectedTenpoList").css("display","");
		$("#isTableSelectedTenpoList").css("display","none");
		$("#initFlg").val(false);
		return;
	}

	$(document.body).css("cursor","wait");
	//Ajaxレスポンス
	function hmma_hmma090_hmma090D6Page_ajaxInitSelectedList(res){
		if (res == null) {
			$(document.body).css("cursor","auto");
			$("#isNotTableSelectedTenpoList").css("display","");
			$("#isTableSelectedTenpoList").css("display","none");
			return;
		}
		var officeList = res;

		//配信リストの表示切り替え
		if (officeList.length > 0) {
			$("#isNotTableSelectedTenpoList").css("display","none");
			$("#isTableSelectedTenpoList").css("display","");
		} else {
			$("#isNotTableSelectedTenpoList").css("display","");
			$("#isTableSelectedTenpoList").css("display","none");
		}
		for(j=0; j<officeList.length; j++) {
			var dto = officeList[j];
			//一行追加
			appendTableRow(dto);
		}
		$(document.body).css("cursor","auto");
	}
	var rinxEventGroupCd = $("#rinxEventGroupCd").val();
	var allSelectFlg = $("#allSelectFlg").val();
	var param = {"allSelectFlg":allSelectFlg,"rinxEventGroupCd":rinxEventGroupCd};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma090_hmma090D6Page_ajaxInitSelectedList, param);
}

/**
 * 個別指定リストへ追加
 */
function addTableRow(officeCd)
{
	//Ajaxレスポンス
	function hmma_hmma090_hmma090D6Page_ajaxAddSelected(res){

		if (res == null) {
			return;
		}
		//一行追加
		appendTableRow(res);

		//配信リストの表示切り替え
		$("#isNotTableSelectedTenpoList").css("display","none");
		$("#isTableSelectedTenpoList").css("display","");
		//配信件数
		$("#selectedTenpoCnt").html(new Number($("#selectedTenpoCnt").html())+1);
	}

	//パラメータ設定
	var p = {"officeCd":officeCd};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma090_hmma090D6Page_ajaxAddSelected, p);
	//追加ボタンを使用不可にする
	var addButton = $("input[name='addButton"+officeCd+"']");
	if (addButton.length > 0) {
		addButton.addClass("addButtonMG_off");
		addButton.removeClass("addButtonMG");
		addButton.attr("disabled", "disabled");
	}

}

/**
 * テーブルに一行追加
 */
function appendTableRow(dto) {

	//顧客コード
	var ofCd = dto.officeCd;
	//店舗名
	var officeName = dto.ofName;
	if (officeName == null) {
		officeName = "";
	}

	var tableElement = $("#selectedList");
	var tbodyElement = $("<tbody>");
	tableElement.append(tbodyElement);

	var trElement = $("<tr>");
	trElement.attr("id","expkorow");
	trElement.attr("name",ofCd);
	var tcnt = tableElement[0].rows.length;
	if (tcnt % 2) {
		trElement.addClass("table_alt");
	}


	//除外ボタン
	var tdElement1 = $("<td>");
	tdElement1.css("width","1px");
	tdElement1.addClass("mgButtonTd");
	tdElement1.attr("align","left");
	var btnElement1 = $("<input>");
	btnElement1.attr("id","del:0");
	btnElement1.attr('type','button');
	btnElement1.addClass("exclusionButtonMG");
	btnElement1.click(function() {
		delTableRow(ofCd);
	});
	tdElement1.append(btnElement1);

	//店舗名
	var tdElementP3 = $("<p>");
	var tdElement3 = $("<td>");
	tdElement3.attr("align","left");
	tdElementP3.addClass("mgListTh");
	tdElement3.css("width","120px");
	tdElement3.append(tdElementP3);
	tdElementP3.html(officeName);

	trElement.append(tdElement1);
	trElement.append(tdElement3);
	tbodyElement.append(trElement);

	moveList(ofCd);
}

/**
 * 個別指定リストから削除
 */
function delTableRow(officeCd) {

	var tableElement = $("tr#expkorow[name='" + officeCd + "']").remove();
	//追加ボタンを使用可能にする
	var addButton = $("input#addButton[name='addButton"+officeCd+"']");
	if (addButton.length > 0) {
		addButton.removeAttr("disabled");
		addButton.addClass("addButtonMG");
		addButton.removeClass("addButtonMG_off");
	}

	//配信件数
	$("#selectedTenpoCnt").html(new Number($("#selectedTenpoCnt").html())-1);
	//配信リストの表示切り換え
	if (new Number($("#selectedTenpoCnt").html()) == 0) {
		$("#isNotTableSelectedTenpoList").css("display","");
		$("#isTableSelectedTenpoList").css("display","none");
	}

	var regOfCdList = $("#regOfficeCdList").val().split(",");
	var newRegOfCdList = "";
	for(i = 0;i<regOfCdList.length;i++){
		if(officeCd != regOfCdList[i]){
			newRegOfCdList += regOfCdList[i] + ",";
		}
	}
	$("#regOfficeCdList").val(newRegOfCdList);
	$("#delOfficeCdList").val($("#delOfficeCdList").val() + officeCd + ",");
}

/**
 * 全件選択
 */
function allSelect(){

	$("#allSelectFlg").val(true);
	$("#initFlg").val(false);
}

/**
 * 全件削除
 */
function allDelete(){

	$("#allSelectFlg").val(false);
	$("#initFlg").val(false);
	$("#regOfficeCdList").val("");
}

/**
 * リスト追加
 */
function moveList(officeCd){

	var regOfficeCdList = $("#regOfficeCdList");

	if(regOfficeCdList.val() == null){
		regOfficeCdList.val("");
	}
	regOfficeCdList.val(regOfficeCdList.val() + officeCd + ",");

	var delOfCdList = $("#delOfficeCdList").val().split(",");
	var newDelOfCdList = "";
	for(i = 0;i<delOfCdList.length;i++){
		if(officeCd != delOfCdList[i]){
			newDelOfCdList += delOfCdList[i] + ",";
		}
	}
	$("delOfficeCdList").val(newDelOfCdList);

}
