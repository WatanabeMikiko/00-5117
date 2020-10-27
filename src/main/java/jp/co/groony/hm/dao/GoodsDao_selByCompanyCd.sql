SELECT
	*,
	(SELECT goods_group_name FROM goods_group WHERE company_cd = goods.company_cd AND goods_group = goods.gds_goods_group) AS gdsGoodsGroupName,
	get_item_name('0240000003'/* HmConst.HCD_TSALE_OPE_KBN*/, gds_timesale_ope_kbn) AS gdsTimesaleOpeKbnName,
	get_item_name('0240000004'/* HmConst.HCD_GOODSPOINT_KBN*/, gds_point_kbn) AS gdsPointKbnName
FROM goods
WHERE company_cd = /*companyCd*/1
ORDER BY gds_goods_id
;