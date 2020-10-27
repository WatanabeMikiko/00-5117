SELECT
	DISTINCT gd.*,
	/*IF skey.childTenpoGroup.size() > 0*/
	CASE WHEN tenpo_group_no IN /*skey.childTenpoGroup*/(1) THEN
		true
	ELSE
		false
	END AS edit_flg
	--ELSE
		false AS edit_flg
	/*END*/
FROM
	(SELECT
		g.company_cd,
		gds_goods_group,
		gds_goods_name,
		gds_goods_name_kana,
		gds_goods_kashira,
		gds_goods_image,
		reg_user,
		reg_date,
		upd_user,
		upd_date,
		gds_recomend_flg,
		g.gds_goods_id,
		tenpo_group_no,
		gds_goods_price_flg,
		gds_point_flg,
		gds_sale_flg,
		gds_timesale_flg,
		gds_sales_kbn,
		gds_goods_text,
		gds_kokyaku_grp_amount_flg,
		gds_public_goods_cd,
		(SELECT goods_group_name FROM goods_group WHERE company_cd = g.company_cd AND goods_group = g.gds_goods_group) AS gdsGoodsGroupName,
		(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpoGroupName,
		(COALESCE (( SELECT of.of_s_name AS of_short_name FROM tenpo_group_mapping tgm1 INNER JOIN office of ON tgm1.office_cd = of.office_cd INNER JOIN tenpo_group tg ON tgm1.tenpo_group_no = tg.tenpo_group_no WHERE tgm1.tenpo_group_no = g.tenpo_group_no AND tg.tenpo_group_kbn = /* HmConst.TENPO_GROUP_KBN_ONE*/'1'), (SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ))) AS tenpoGroupNameDisp,
		(SELECT tenpo_group_kbn FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpoGroupKbn,
		(SELECT gdd_goods_price FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddGoodsPrice,
		(SELECT gdd_price_input_flg FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddPriceInputFlg,
		(SELECT gdd_point_kbn FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddPointKbn,
		(SELECT gdd_manual_point FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddManualPoint,
		get_item_name('0240000004'/* HmConst.HCD_GOODSPOINT_KBN*/,
			(SELECT gdd_point_kbn FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 )) AS gddPointKbnName,
		(SELECT psm_point_active
		   FROM pos_system_manage psm
	 INNER JOIN tenpo_group_mapping tgm
			 ON psm.company_cd = tgm.company_cd
			AND psm.office_cd = tgm.office_cd
		  WHERE psm.company_cd = g.company_cd
			AND tgm.tenpo_group_no = g.tenpo_group_no
			AND psm.psm_point_active = true
			AND psm.psm_point_target = '2' LIMIT 1) AS pointSystemGoods,
			gse.equipment_cnt,
			stmg.step_mail_cnt
	 FROM goods g
	 left join (select company_cd, gds_goods_id, count(1) as equipment_cnt from goods_specific_equipment where company_cd = /*skey.schCompanyCd*/ group by company_cd, gds_goods_id) gse
	 	on (g.company_cd = gse.company_cd and g.gds_goods_id = gse.gds_goods_id)

	 left join (select company_cd, stmg_goods_id, count(1) as step_mail_cnt from step_send_mail_magazine
	 where stmg_delflg != true and company_cd = /*skey.schCompanyCd*/ and office_cd = /*officeCd*/ and stmg_step_item_cd = 2 group by company_cd, stmg_goods_id) stmg
	 	on (g.company_cd = stmg.company_cd and g.gds_goods_id = stmg.stmg_goods_id)
	 /*BEGIN*/
	 WHERE
		/*IF skey.schCompanyCd!=null*/(g.company_cd = /*skey.schCompanyCd*/1)/*END*/
		/*IF skey.schGoodsId!=null*/AND (g.gds_public_goods_cd = /*skey.schGoodsId*/2)/*END*/
		/*IF skey.excludeGoodsId!=null*/AND (g.gds_goods_id != /*skey.excludeGoodsId*/2)/*END*/
		/*IF skey.schTicketKbn!=null*/AND (gds_ticket_kbn = /*skey.schTicketKbn*/)/*END*/
		/*IF skey.schGoodsName!=null*/AND ((gds_goods_name LIKE '%' || /*skey.schGoodsName*/'商品名' || '%') OR (gds_goods_name_kana LIKE '%' || /*skey.schGoodsName*/'ショウ' || '%'))/*END*/
		/*IF skey.schKashira!=null*/AND (gds_goods_kashira ~ /*skey.schKashira*/'[サシスセソ]')/*END*/
		/*IF skey.schGoodsGroup!=null*/AND (gds_goods_group = /*skey.schGoodsGroup*/'10')/*END*/
		/*IF skey.parentTenpoGroup.size() > 0 || skey.childTenpoGroup.size() > 0*/AND (
			false
			/*IF skey.parentTenpoGroup.size() > 0*/OR tenpo_group_no IN /*skey.parentTenpoGroup*/(1) /*END*/
			/*IF skey.childTenpoGroup.size() > 0*/OR tenpo_group_no IN /*skey.childTenpoGroup*/(1) /*END*/
		)/*END*/
		AND (
			false
			/*IF skey.schTechFlg */OR gds_sales_kbn = '1' /*END*/
			/*IF skey.schSellFlg */OR gds_sales_kbn = '2' /*END*/
		)
	 /*END*/
	) gd
	LEFT OUTER JOIN goods_material gm ON gd.company_cd = gm.company_cd AND gd.gds_goods_id = gm.goods_id
	LEFT OUTER JOIN material mt ON gm.company_cd = mt.company_cd AND gm.material_cd = mt.mat_material_cd
/*BEGIN*/
WHERE
	/*IF skey.schMaterialGroup!=null*/(mt.mat_material_group = /*skey.schMaterialGroup*/'1')/*END*/
/*END*/

/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_ASC*/ORDER BY gd.gds_public_goods_cd ASC, gd.gds_goods_id ASC, gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_DESC*/ORDER BY gd.gds_public_goods_cd DESC, gd.gds_goods_id DESC, gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY gd.gds_goods_name_kana DESC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSPRICE_ASC*/ORDER BY gd.gddGoodsPrice ASC, gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSPRICE_DESC*/ORDER BY gd.gddGoodsPrice DESC, gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/
