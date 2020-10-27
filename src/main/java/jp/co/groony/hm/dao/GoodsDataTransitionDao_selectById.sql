SELECT 
	*, 
	get_item_name('0240000005'/* HmConst.HCD_GOODS_IMPEXP_STS*/, gdt_import_status) AS gdtImportStatusName,
	get_item_name('0240000005'/* HmConst.HCD_GOODS_IMPEXP_STS*/, gdt_export_status) AS gdtExportStatusName
FROM goods_data_transition
WHERE
	company_cd = /*companyCd*/1