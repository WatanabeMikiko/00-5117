SELECT
	*,
	(SELECT goods_group_name FROM goods_group WHERE company_cd = g.company_cd AND goods_group = g.gds_goods_group) AS gdsGoodsGroupName,
	(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpoGroupName,
	(SELECT gdd_goods_price FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddGoodsPrice,
	(SELECT COALESCE(gdd_goods_cost, 0) AS gdd_goods_cost FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddGoodsCost,
	(SELECT gdd_price_input_flg FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddPriceInputFlg,
	(SELECT gdd_point_kbn FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddPointKbn,
	(SELECT gdd_manual_point FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddManualPoint,
	get_item_name('0240000004'/* HmConst.HCD_GOODSPOINT_KBN*/,
	(SELECT gdd_point_kbn FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 )) AS gddPointKbnName
FROM goods g
WHERE
	company_cd = /*companyCd*/1 AND gds_goods_id = /*goodsId*/1