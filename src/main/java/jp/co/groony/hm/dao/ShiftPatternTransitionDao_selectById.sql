SELECT
	*,
	get_item_name('0240000005'/* HmConst.HCD_GOODS_IMPEXP_STS*/, spt_import_status) AS sptImportStatusName,
	get_item_name('0240000005'/* HmConst.HCD_GOODS_IMPEXP_STS*/, spt_export_status) AS sptExportStatusName
FROM shift_pattern_transition
WHERE
	company_cd = /*companyCd*/1