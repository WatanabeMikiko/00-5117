SELECT
	count(1)
FROM
(
	SELECT
		DISTINCT gd.company_cd, gd.gds_goods_id
	FROM
		(SELECT company_cd,gds_goods_id FROM goods
			/*BEGIN*/
			WHERE
				/*IF skey.schCompanyCd!=null*/(company_cd = /*skey.schCompanyCd*/1)/*END*/
				/*IF skey.schGoodsId!=null*/AND (gds_public_goods_cd = /*skey.schGoodsId*/1)/*END*/
				/*IF skey.excludeGoodsId!=null*/AND (gds_goods_id != /*skey.excludeGoodsId*/1)/*END*/
				/*IF skey.schTicketKbn!=null*/AND (gds_ticket_kbn = /*skey.schTicketKbn*/)/*END*/
				/*IF skey.schGoodsName!=null*/AND ((gds_goods_name LIKE '%' || /*skey.schGoodsName*/'商品名' || '%') OR (gds_goods_name_kana LIKE '%' || /*skey.schGoodsName*/'ショウ' || '%'))/*END*/
				/*IF skey.schKashira!=null*/AND (gds_goods_kashira ~ /*skey.schKashira*/'[サシスセソ]')/*END*/
				/*IF skey.schGoodsGroup!=null*/AND (gds_goods_group = /*skey.schGoodsGroup*/'1')/*END*/
				/*IF skey.parentTenpoGroup.size() > 0 || skey.childTenpoGroup.size() > 0*/AND (
					false
					/*IF skey.parentTenpoGroup.size() > 0*/OR tenpo_group_no IN /*skey.parentTenpoGroup*/(1) /*END*/
					/*IF skey.childTenpoGroup.size() > 0*/OR tenpo_group_no IN /*skey.childTenpoGroup*/(1) /*END*/
				)/*END*/
				AND (
					false
					/*IF skey.schTechFlg */OR gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_TECH*/'1' /*END*/
					/*IF skey.schSellFlg */OR gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_SELL*/'2' /*END*/
				)
			/*END*/
		) gd
		LEFT OUTER JOIN goods_material gm ON gd.company_cd = gm.company_cd AND gd.gds_goods_id = gm.goods_id
		LEFT OUTER JOIN material mt ON gm.company_cd = mt.company_cd AND gm.material_cd = mt.mat_material_cd
	/*BEGIN*/
	WHERE
		/*IF skey.schMaterialGroup!=null*/(mt.mat_material_group = /*skey.schMaterialGroup*/'1')/*END*/
	/*END*/
) goods
;