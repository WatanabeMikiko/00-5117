/////////////////////////////////////////////////////////////////////////////////
// 利用会社参照画面を開き、選択された利用会社の会社コードを受け取る
//
/////////////////////////////////////////////////////////////////////////////////
function companyRef( url ) {
	if( document.getElementById("refBtnFlg").value == "true" ) {
		new LITBox(url, {type:'window', width:650, height:780, overlay:false, clink:true});
	}

	document.getElementById("refBtnFlg").value = false;
}

function selectAddService(myFormId, id) {
	var myForm = document.getElementById(myFormId);
	var posChk = true;


  for(var i=0; i<myForm.elements.length; i++) {
		if( myForm.elements[i].type == "checkbox" && myForm.elements[i].name == myForm.name + ":" + id ) {
			if( SERVICE_CD_PRO == myForm.elements[i].value ) {

				if( myForm.elements[i].checked == true ) {
					document.getElementById("coMailBoxSize").disabled = false;
					document.getElementById("coMailAppCnt").disabled = false;
					//document.getElementById("coMailFolderCnt").disabled = false;
				} else {
//					document.getElementById("coMailBoxSize").selectedIndex = null;
					document.getElementById("coMailBoxSize").disabled = true;

//					document.getElementById("coMailAppCnt").selectedIndex = null;
					document.getElementById("coMailAppCnt").disabled = true;

//					document.getElementById("coMailFolderCnt").selectedIndex = null;
					//document.getElementById("coMailFolderCnt").disabled = true;
				}
			}

			if( SERVICE_CD_MM == myForm.elements[i].value ) {

				if( myForm.elements[i].checked == true ) {
					//document.getElementById("coMgKounyuCnt").disabled = false;
					document.getElementById("coMgAddMonthlyCnt").disabled = false;
				} else {
//					document.getElementById("coMgKounyuCnt").value = '';
					//document.getElementById("coMgKounyuCnt").disabled = true;
					document.getElementById("coMgAddMonthlyCnt").disabled = true;
				}
			}

			if( SERVICE_CD_KOKYAKU == myForm.elements[i].value ) {
				if( myForm.elements[i].checked == true ) {
					document.getElementById("coKokyakuRecordCnt").disabled = false;
				} else {
//					document.getElementById("coKokyakuRecordCnt").value = '';
					document.getElementById("coKokyakuRecordCnt").disabled = true;
				}
			}

			//POSチェック有り
			if( SERVICE_CD_PORTAL == myForm.elements[i].value) {
				posChk = myForm.elements[i].checked;
			}

		}
	}

	//ECサイト（現状無）
	var ecChk = false;

	//POSチェック有りなら、業種区分、店舗数、POS端末数を有効
	if (posChk) {
		document.getElementById("kosPosKbn").disabled = false;
		document.getElementById("coTenpoCnt").disabled = false;
		document.getElementById("coPosTermCnt").disabled = false;
		//POS詳細を表示
		document.getElementById('pos_detail').style.display='block';

	//POSチェック無し、ECチェック有りなら業種区分、店舗数を有効
	} else if (!posChk && ecChk) {
		document.getElementById("kosPosKbn").disabled = false;
		document.getElementById("coTenpoCnt").disabled = false;
		//document.getElementById("coPosTermCnt").value = "";
		document.getElementById("coPosTermCnt").disabled = true;
		//POS詳細を非表示
		document.getElementById('pos_detail').style.display='none';

	//POSチェック無し、ECチェック無しなら業種区分、店舗数、POS端末数を無効
	} else if (!posChk && !ecChk) {
		//document.getElementById("kosPosKbn").selectedIndex = null;
		document.getElementById("kosPosKbn").disabled = true;
		//document.getElementById("coTenpoCnt").value = "";
		document.getElementById("coTenpoCnt").disabled = true;
		//document.getElementById("coPosTermCnt").value = "";
		document.getElementById("coPosTermCnt").disabled = true;
		//POS詳細を非表示
		document.getElementById('pos_detail').style.display='none';
	}
}

function selectCancelService(myFormId, id) {
	var myForm = document.getElementById(myFormId);
	var posChk = 0; //POSが解約に無ければ０、有ってチェック無しならば１、有ってチェック有りならば２
	var ecChk = 0; //ECサイトが解約に無ければ０、有ってチェック無しならば１、有ってチェック有りならば２

  for(var i=0; i<myForm.elements.length; i++) 	{
		if( myForm.elements[i].type == "checkbox" && myForm.elements[i].name == myForm.name + ":" + id ) {
			if( SERVICE_CD_PRO == myForm.elements[i].value ) {

				if( myForm.elements[i].checked == true ) {
					document.getElementById("coMailBoxSize").disabled = true;
					document.getElementById("coMailAppCnt").disabled = true;
					//document.getElementById("coMailFolderCnt").disabled = true;
				} else {
//					document.getElementById("coMailBoxSize").selectedIndex = null;
					document.getElementById("coMailBoxSize").disabled = false;

//					document.getElementById("coMailAppCnt").selectedIndex = null;
					document.getElementById("coMailAppCnt").disabled = false;

//					document.getElementById("coMailFolderCnt").selectedIndex = null;
					//document.getElementById("coMailFolderCnt").disabled = false;
				}
			}

			if( SERVICE_CD_MM == myForm.elements[i].value ) {

				if( myForm.elements[i].checked == true ) {
					//document.getElementById("coMgKounyuCnt").disabled = true;
					document.getElementById("coMgAddMonthlyCnt").disabled = true;
				} else {
//					document.getElementById("coMgKounyuCnt").value = '';
					//document.getElementById("coMgKounyuCnt").disabled = false;
					document.getElementById("coMgAddMonthlyCnt").disabled = false;
				}
			}

			if( SERVICE_CD_KOKYAKU == myForm.elements[i].value ) {
				if( myForm.elements[i].checked == true ) {
					document.getElementById("coKokyakuRecordCnt").disabled = true;
				} else {
//					document.getElementById("coKokyakuRecordCnt").value = '';
					document.getElementById("coKokyakuRecordCnt").disabled = false;
				}
			}

			//POSチェックが解約に有り
			if( SERVICE_CD_PORTAL == myForm.elements[i].value) {
				if (myForm.elements[i].checked == true) {
					posChk = 2;
				} else {
					posChk = 1;
				}
			}
			//ECサイトチェック有り
			if(SERVICE_CD_EC == myForm.elements[i].value) {
				if (myForm.elements[i].checked == true) {
					ecChk = 2;
				} else {
					ecChk = 1;
				}
			}
		}
	}

	//POSチェック有り、ECチェック有りなら、業種区分、店舗数、POS端末数を無効
	if ((posChk == 0 || posChk == 2) && (ecChk == 0 || ecChk == 2)) {

		//document.getElementById("kosPosKbn").selectedIndex = null;
		document.getElementById("kosPosKbn").disabled = true;
		//document.getElementById("coTenpoCnt").value = "";
		document.getElementById("coTenpoCnt").disabled = true;
		//document.getElementById("coPosTermCnt").value = "";
		document.getElementById("coPosTermCnt").disabled = true;
		//POS詳細を非表示
		document.getElementById('pos_detail').style.display='none';

	//POSチェック有り、ECチェック無しなら業種区分、店舗数を有効
	} else if ((posChk == 0 || posChk == 2) && ecChk == 1) {

		document.getElementById("kosPosKbn").disabled = false;
		document.getElementById("coTenpoCnt").disabled = false;
		//document.getElementById("coPosTermCnt").value = "";
		document.getElementById("coPosTermCnt").disabled = true;
		//POS詳細を非表示
		document.getElementById('pos_detail').style.display='none';

	//POSチェック無しなら業種区分、店舗数、POS端末数を有効
	} else if (posChk == 1) {
    document.getElementById("kosPosKbn").disabled = false;
    document.getElementById("coTenpoCnt").disabled = false;
    document.getElementById("coPosTermCnt").disabled = false;
    //POS詳細を表示
    document.getElementById('pos_detail').style.display='block';
	}

}

/**
 * 店舗ファイル容量制限の開閉
 */
function clickOfficeFileSizeLimitTbl() {

	if (document.getElementById('officeFileSizeLimitTbl').style.display == 'none') {
		document.getElementById('officeFileSizeLimitTbl').style.display='';
	} else {
		document.getElementById('officeFileSizeLimitTbl').style.display='none';
	}

}