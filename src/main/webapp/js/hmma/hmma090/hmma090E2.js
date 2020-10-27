
$("#ikkatuButton").ready(function(){
	$("#ikkatuButton").bind("click",function(){

		$("[name$='psmAlertSeatFull']").attr("checked", $("#ikkatuPsmAlertSeatFull").attr("checked"));
		$("[name$='psmAlertStaffHoliday']").attr("checked", $("#ikkatuPsmAlertStaffHoliday").attr("checked"));
		$("[name$='psmAlertStaffTime']").attr("checked", $("#ikkatuPsmAlertStaffTime").attr("checked"));
		$("[name$='psmAlertStaffGoods']").attr("checked", $("#ikkatuPsmAlertStaffGoods").attr("checked"));
		$("[name$='psmAlertMaxEquipment']").attr("checked", $("#ikkatuPsmAlertMaxEquipment").attr("checked"));

	});
});

