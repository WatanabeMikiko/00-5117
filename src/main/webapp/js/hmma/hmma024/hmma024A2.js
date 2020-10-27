function changeSeqEquipmentQuantity(idx) {
	if ($("input[id$='specificEquipmentQuantityItems:" + idx + ":noUseFlg']").is(':checked')) {
		$("input[id$='specificEquipmentQuantityItems:" + idx + ":seqEquipmentQuantity']").attr("disabled","disabled");
	} else {
		$("input[id$='specificEquipmentQuantityItems:" + idx + ":seqEquipmentQuantity']").removeAttr("disabled");
	}
}