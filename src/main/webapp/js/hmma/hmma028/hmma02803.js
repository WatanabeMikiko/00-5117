
/**
 * 生年月日設定
 */
function setKyaBirthday() {
	if(document.getElementById("kyaBirthdayYear").value != 0 ||
			document.getElementById("kyaBirthdayMonth").value != 0 || 
			document.getElementById("kyaBirthdayDay").value != 0
			){
		document.getElementById("kyaBirthday").value =
			document.getElementById("kyaBirthdayYear").value + "/" + 
			document.getElementById("kyaBirthdayMonth").value + "/" + 
			document.getElementById("kyaBirthdayDay").value
	}else{
		document.getElementById("kyaBirthday").value = "";
	}
}

$(document).ready(function(){

	$("#kyaNameSei").attr("hint",$("#kyaNameSeiHint").val());
	$("#kyaFurigana").attr("hint",$("#kyaFuriganaHint").val());

	$(".jq-placeholder").ahPlaceholder({
		placeholderColor : "#c6c7be",
		placeholderAttr  : "hint",
		likeApple        : false
	});

});

function kyaInsert(){
	if($("#kyaPublicKaiinNo").val() == ""){
		if($("#rezeptLinkMode").val() == "true"){
			if(window.confirm("会員番号が未入力です。\nお客様情報・予約情報を登録し、レセコン画面へ遷移します。よろしいですか？")){
				linkSubmit("doKyaInsert");
			}
		}else{
			if(window.confirm("会員番号が未入力です。お客様情報を登録してもよろしいですか？")){
				linkSubmit("doKyaInsert");
			}
		}
	}else{
		if($("#rezeptLinkMode").val() == "true"){
			if(window.confirm("お客様情報・予約情報を登録し、レセコン画面へ遷移します。よろしいですか？")){
				linkSubmit("doKyaInsert");
			}
		}else{
			if(window.confirm("お客様情報を登録してもよろしいですか？")){
				linkSubmit("doKyaInsert");
			}
		}
	}
}

function kyaInsertKokyakuRegistLink(){
	if($("#kyaPublicKaiinNo").val() == ""){
		if(window.confirm("会員番号が未入力です。お客様情報を登録し、予約を登録して顧客情報へ移動します。よろしいですか？")){
			linkSubmit("doKyaInsertKokyakuRegistLink");
		}
	}else{
		if(window.confirm("お客様情報を登録し、予約を登録して顧客情報へ移動します。よろしいですか？")){
			linkSubmit("doKyaInsertKokyakuRegistLink");
		}
	}
}
