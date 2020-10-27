function doUpdateConfirm(){
	//所属店舗を変更し、店員休日時間が存在する場合、ダイアログを変える
	if(document.getElementById("tenpoGroupNo").options[document.getElementById("tenpoGroupNo").selectedIndex].value != document.getElementById("tenpoGroupNoOld").value
			&& document.getElementById("haUserHolidayTimeExistsFlag").value == "true"){
		return window.confirm("所属変更前の店舗に登録されていたシフトが削除されます。削除してもよろしいですか？");
	}else{
		return updateConfirm();
	}
}
