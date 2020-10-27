SELECT
	*,
	(SELECT goods_group_name FROM goods_group WHERE company_cd = g.company_cd AND goods_group = g.gds_goods_group) AS gdsGoodsGroupName,
	(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpoGroupName,
	(SELECT item_name FROM hanyou_mast WHERE hanyou_cd = '0000000096' AND item_cd = g.gds_sales_kbn ) AS gdsSalesKbnName
FROM goods g
WHERE
	company_cd = /*companyCd*/1 AND gds_goods_id = /*goodsId*/1