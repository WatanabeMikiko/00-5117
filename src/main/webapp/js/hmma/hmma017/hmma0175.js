
/**
 *　担当者名入力チェック
 */
var chkKyaTanName01751 = function() {

	if('' != document.getElementById("kyaTanName").value ){
		  document.getElementById("doInsert").disabled = false;
		  document.getElementById("doInsertLink").disabled = false;
	}else{
		  document.getElementById("doInsert").disabled = true;
		  document.getElementById("doInsertLink").disabled = true;
	}
}

/**
 *　決裁者名入力チェック
 */
var chkKyaKetName01754 = function() {

	if('' != document.getElementById("kyaKetName").value ){
		  document.getElementById("doInsert").disabled = false;
		  document.getElementById("doInsertLink").disabled = false;
	}else{
		  document.getElementById("doInsert").disabled = true;
		  document.getElementById("doInsertLink").disabled = true;
	}
}

/**
 *　代表者名入力チェック
 */
var chkKyaDaiName01757 = function() {

	if('' != document.getElementById("kyaDaiName").value ){
		  document.getElementById("doInsert").disabled = false;
		  document.getElementById("doInsertLink").disabled = false;
	}else{
		  document.getElementById("doInsert").disabled = true;
		  document.getElementById("doInsertLink").disabled = true;
	}
}