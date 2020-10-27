SELECT
	mt.*,
	get_chanyou_item_name(1,'0240000002',mt.mat_material_group) AS matMaterialGroupName,
FROM
	(SELECT * FROM material WHERE company_cd = /*companyCd*/1 AND mat_material_group = /*materialGroup*/'10') mt 
WHERE

ORDER BY
	mt.mat_disp_order
;