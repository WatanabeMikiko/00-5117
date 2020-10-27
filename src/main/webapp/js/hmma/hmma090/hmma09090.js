
function deleteConfirm09090(){
	var dispCnt = 10;
	var cnt = 0;
	var confirmMessage = "";
	
	$.each($("#supplierItems input:checked[id$=delflg] ~ input[id$=supplierName]"),function(){
		if(cnt < dispCnt){
			if(cnt > 0){
				confirmMessage += "、";
			}
			confirmMessage += $(this).val();
		}
		cnt++;
	});
	if(cnt > dispCnt){
		confirmMessage += "、他" + (cnt - dispCnt) + "件";
	}
	if(cnt > 0){
		confirmMessage += "は店販・業務商品の仕入先として登録されています。\n削除してもよろしいですか？";
		if(window.confirm(confirmMessage)){
			linkSubmit('doDelete');
		}
	}else{
		linkSubmit('doDelete');
	}
}

