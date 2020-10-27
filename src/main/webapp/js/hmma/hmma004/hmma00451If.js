/**
 * ready
 */
$(document).ready(function(){

	//期限切れ間近 期限切れ間近 ラジオの可否設定
	changeSchMemberRankLimitFlg();

	//期限切れ間近 ラジオ 日後に期限切れテキストの可否設定
	changeSchMemberRankLimitNoticeKbn();
});

//関数のエントリー
$(function() {

	//期限切れ間近 期限切れ間近 ラジオの可否設定
    $("#schMemberRankLimitFlg").change(function() {
		changeSchMemberRankLimitFlg();
    });

	//期限切れ間近 ラジオ 日後に期限切れテキストの可否設定
    $("input[name='includeChildBody:hmma00451IfForm:schMemberRankLimitNoticeKbn']:radio").change(function() {
    	changeSchMemberRankLimitNoticeKbn();
    });
});

/*
 *
 */
function initTableRow(pageNo)
{

	//配信リストのクリア
	clearTable(pageNo);

	//Ajaxレスポンス
	function hmma_hmma004_hmma00451IfPage_ajaxInitSelectedList(res){
		initTable(res);
	}

  var p = {"tmpNowPageNum":currentPageNo};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma004_hmma00451IfPage_ajaxInitSelectedList, p);

}

/**
 * 個別指定リストへ追加
 */
function addTableRow(companyCd, kokyakuCd)
{

	//Ajaxレスポンス
	function hmma_hmma004_hmma00451IfPage_ajaxAddSelectedList(res){
		addTable(res);
	}

	//パラメータ設定
  var p = {"companyCd":companyCd, "kokyakuCd":kokyakuCd};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma004_hmma00451IfPage_ajaxAddSelectedList, p);

	//追加ボタンを使用不可にする
	disableAddButton(companyCd, kokyakuCd);

}

/**
 * 個別指定リストから削除
 */
function delTableRow(companyCd, kokyakuCd) {

	//Ajaxレスポンス
	function hmma_hmma004_hmma00451IfPage_ajaxDelSelectedList(res){
		//配信リストの再作成
		replaceTable(res);
	}
	//パラメータ設定
  var p = {"companyCd":companyCd, "kokyakuCd":kokyakuCd};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma004_hmma00451IfPage_ajaxDelSelectedList, p);

	//追加ボタンを使用可能にする
	ableAddButton(companyCd, kokyakuCd);

}

/**
 * 期限切れ間近 チェック
 * 期限切れ間近 ラジオの可否設定
 */
function changeSchMemberRankLimitFlg() {

	//有効
	if ($("#schMemberRankLimitFlg").is(':checked')) {

		$("[name=schMemberRankLimitNoticeKbnTitle]").removeClass("disabled");
		$("[name$='schMemberRankLimitNoticeKbn']").removeAttr("disabled");

		//デフォルト設定
		if ($('input[name="includeChildBody:hmma00451IfForm:schMemberRankLimitNoticeKbn"]:checked').val() != '1'
			&& $('input[name="includeChildBody:hmma00451IfForm:schMemberRankLimitNoticeKbn"]:checked').val() != '2' ) {
			$('input[name="includeChildBody:hmma00451IfForm:schMemberRankLimitNoticeKbn"]').val(["1"]);
		}

		changeSchMemberRankLimitNoticeKbn();

	//無効
	} else {
		$("[name=schMemberRankLimitNoticeKbnTitle]").addClass("disabled");
		$("[name$='schMemberRankLimitNoticeKbn']").attr("disabled", "true" );
		$("#schMemberRankLimitOverDay").attr("disabled", "true" );
		$("#schMemberRankLimitOverDay").attr('disabled','disabled');

	}
}

/**
 * 期限切れ間近 ラジオ
 * 日後に期限切れテキストの可否設定
 */
function changeSchMemberRankLimitNoticeKbn() {

	//会員ランクごとに設定した日付で絞込み
	if ($('input[name="includeChildBody:hmma00451IfForm:schMemberRankLimitNoticeKbn"]:checked').val() === '1') {

		$("#schMemberRankLimitOverDay").attr("disabled", "true" );
		$("#schMemberRankLimitOverDay").addClass("disabled");

	//日後に期限切れ
	} else {

		$("#schMemberRankLimitOverDay").removeAttr("disabled");
		$("#schMemberRankLimitOverDay").removeClass("disabled");
	}
}
