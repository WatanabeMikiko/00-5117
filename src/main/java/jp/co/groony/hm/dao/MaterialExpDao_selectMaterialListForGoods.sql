SELECT
	mt.*,
	get_chanyou_item_name(1,'0240000002',mt.mat_material_group) AS matMaterialGroupName,
	CASE
		WHEN gm.material_cd IS NOT NULL THEN true
		ELSE false
	END AS goodsUseFlg
FROM
	(SELECT * FROM material WHERE company_cd = /*companyCd*/1 AND mat_material_group = /*materialGroup*/'10') mt 
	LEFT OUTER JOIN 
	(SELECT * FROM goods_material WHERE  company_cd = /*companyCd*/1 AND goods_id = /*goodsId*/'2') gm 
	ON mt.company_cd = gm.company_cd AND mt.mat_material_cd = gm.material_cd
ORDER BY
	mt.mat_disp_order
;