
/////////////////////////////////////////////////////////////////////////////////
//フォーム上のチェックボックスをON/OFFにする
//chkid指定なしの場合は、フォーム上のすべてのチェックボックスが対象となる。
//@param
//		obj : [すべてチェック]チェックボックスオブジェクト
//		myForm : 対象フォームID
//		chkid : 対象チェックボックス群の共通ID
/////////////////////////////////////////////////////////////////////////////////
/**
* すべてチェック（Teeda 1.0.13-sp2対応版）
* @param
* 	obj(オブジェクト) 		: [すべてチェック]のチェックボックスオブジェクト
* 	myForm(オブジェクト)	: フォームオブジェクト
*  id（文字列）					: チェック対象となるチェックボックスのid
*  formName（文字列）		: フォーム名称
*/
function allcheckId090D1(obj,id,formName,itemsName)
{
	var wkbool;
	if(obj.checked){
		wkbool = true;
	}else{
		wkbool = false;
	}

	var ckIndex = 0;	//チェック対象のチェックボックス用のIndex
	for(var j=0; j<document.getElementById(formName).elements.length; j++)
	{
		if( document.getElementById(formName).elements[j].type == "checkbox")
		{
			if(id==""){
				//ID指定が無ければすべてチェック
				if(document.getElementById(formName).elements[j].disabled == false){	//disabledのものはいじらない
					document.getElementById(formName).elements[j].checked =wkbool;
				}
			}else{
				//チェックIDの生成（これはTeedaに左右されるので注意・・）
				var chkid = "includeChildBody:" + formName + ":" + itemsName + ":" + ckIndex + ":" + id;
				//var chkid = id + ckIndex ;
				//指定IDのものをチェック
				if( document.getElementById(formName).elements[j].id == chkid ){
					if(document.getElementById(formName).elements[j].disabled == false){	//disabledのものはいじらない
						document.getElementById(formName).elements[j].checked =wkbool;
					}
					ckIndex += 1;
				}
			}
		}
	}
}

