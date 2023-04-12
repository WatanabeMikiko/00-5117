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
		gs.section_name,
		g.gds_ticket_kbn,
		g.gds_goods_group,
		g.gds_goods_name,
		g.gds_goods_name_kana,
		g.gds_goods_kashira,
		g.gds_goods_image,
		g.reg_user,
		g.reg_date,
		g.upd_user,
		g.upd_date,
		g.gds_recomend_flg,
		g.gds_goods_id,
		g.tenpo_group_no,
		g.gds_goods_price_flg,
		g.gds_point_flg,
		g.gds_sale_flg,
		g.gds_timesale_flg,
		g.gds_sales_kbn,
		g.gds_goods_text,
		g.gds_kokyaku_grp_amount_flg,
		g.gds_public_goods_cd,
		g.gds_goods_tax_cd,
		gt.goods_tax_name,
		(SELECT goods_group_name FROM goods_group WHERE company_cd = g.company_cd AND goods_group = g.gds_goods_group) AS gdsGoodsGroupName,
		(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpoGroupName,
		(SELECT tenpo_group_kbn FROM tenpo_group WHERE tenpo_group_no = g.tenpo_group_no ) AS tenpoGroupKbn,
		COALESCE
		(
			(
				SELECT
					of.of_s_name AS of_short_name
				FROM
					tenpo_group_mapping tgm1
					INNER JOIN office of
					ON tgm1.office_cd = of.office_cd
					INNER JOIN tenpo_group tg
					ON tgm1.tenpo_group_no = tg.tenpo_group_no
				WHERE
					tgm1.tenpo_group_no = g.tenpo_group_no
					AND tg.tenpo_group_kbn = /* HmConst.TENPO_GROUP_KBN_ONE*/'1'
			)
			,
			(
				SELECT
					tenpo_group_name
				FROM
					tenpo_group
				WHERE
					tenpo_group_no = g.tenpo_group_no
			)
		) AS tenpoGroupNameDisp,
		(SELECT gdd_goods_price FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddGoodsPrice,
		(SELECT COALESCE(gdd_goods_cost, 0) AS gdd_goods_cost FROM goods_details WHERE company_cd = g.company_cd AND gdd_goods_id = g.gds_goods_id LIMIT 1 ) AS gddGoodsCost,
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
			g.gds_manufacturer_part_number as gdsManufacturerPartNumber
		,get_item_name(/* HmConst.HCD_MEDICAL_KBN*/'0000000130', g.medical_kbn) AS medicalKbnName	--診療区分
	 FROM goods g
		/*IF skey.schSectionCd!=null*/
			inner join goods_group gg on (gg.company_cd = g.company_cd and gg.goods_group = g.gds_goods_group)
			inner join goods_section gs on (gs.section_cd = gg.section_cd and gs.section_cd = /*skey.schSectionCd*/)
		/*END*/
		/*IF skey.schSectionCd==null*/
			left outer join goods_group gg on (gg.company_cd = g.company_cd and gg.goods_group = g.gds_goods_group)
			left outer join goods_section gs on (gs.section_cd = gg.section_cd)
		/*END*/
	 left join (select company_cd, gds_goods_id, count(1) as equipment_cnt from goods_specific_equipment where company_cd = /*skey.schCompanyCd*/ group by company_cd, gds_goods_id) gse
	 	on (g.company_cd = gse.company_cd and g.gds_goods_id = gse.gds_goods_id)
	 left join goods_tax gt
		on g.gds_goods_tax_cd = gt.goods_tax_cd
	 /*BEGIN*/
	 WHERE
		/*IF skey.schCompanyCd!=null*/(g.company_cd = /*skey.schCompanyCd*/1)/*END*/
		/*IF skey.schGoodsId!=null*/AND (g.gds_public_goods_cd like /*skey.schGoodsId*/'' || '%')/*END*/
		/*IF skey.schMakerCd!=null*/AND (g.gds_manufacturer_part_number like /*skey.schMakerCd*/'' || '%')/*END*/
		/*IF skey.excludeGoodsId!=null*/AND (g.gds_goods_id != /*skey.excludeGoodsId*/2)/*END*/
		/*IF skey.schTicketKbn!=null*/AND (g.gds_ticket_kbn = /*skey.schTicketKbn*/)/*END*/
		/*IF skey.excludeFlexibleTicket*/
                AND EXISTS (
                    SELECT 'X' FROM course_tickets ct
                    WHERE
                      g.company_cd = ct.company_cd
                    AND g.gds_goods_id = ct.goods_id
                )
                /*END*/
		/*IF skey.schGoodsName!=null*/AND ((g.gds_goods_name LIKE '%' || /*skey.schGoodsName*/'商品名' || '%') OR (g.gds_goods_name_kana LIKE '%' || /*skey.schGoodsName*/'ショウ' || '%'))/*END*/
		/*IF skey.schKashira!=null*/AND (g.gds_goods_kashira ~ /*skey.schKashira*/'[サシスセソ]')/*END*/
		/*IF skey.schGoodsGroup!=null*/AND (g.gds_goods_group = /*skey.schGoodsGroup*/'10')/*END*/
		/*IF skey.parentTenpoGroup.size() > 0 || skey.childTenpoGroup.size() > 0*/AND (
			false
			/*IF skey.parentTenpoGroup.size() > 0*/OR g.tenpo_group_no IN /*skey.parentTenpoGroup*/(1) /*END*/
			/*IF skey.childTenpoGroup.size() > 0*/OR g.tenpo_group_no IN /*skey.childTenpoGroup*/(1) /*END*/
		)/*END*/

		/*IF !skey.ticketsTab*/
		AND (
			false
			/*IF skey.schTechFlg */OR g.gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_TECH*/'1' /*END*/
			/*IF skey.schSellFlg */OR g.gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_SELL*/'2' /*END*/
		)
		/*END*/

		/*IF skey.ticketsTab*/
			/*IF skey.ticketsTabAll*/
			AND (
				false 
				/*IF skey.schTechFlg */OR g.gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_TECH*/'1' /*END*/
				/*IF skey.schSellFlg */OR g.gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_SELL*/'2' /*END*/
				/*IF skey.schCourse  */OR g.gds_ticket_kbn = '1' /*END*/
				/*IF skey.schCharge  */OR g.gds_ticket_kbn = '2' /*END*/
				/*IF skey.schMonthly */OR g.gds_ticket_kbn = '5' /*END*/
				)
			/*END*/
			/*IF !skey.ticketsTabAll*/
				AND (
			
				false
					/*IF skey.schCourse */OR g.gds_ticket_kbn = '1' /*END*/
					/*IF skey.schCharge */OR g.gds_ticket_kbn = '2' /*END*/
					/*IF skey.schMonthly*/OR g.gds_ticket_kbn = '5' /*END*/
			)
			/*END*/
		/*END*/
		/*IF skey.schTenpoGroupNo.size() > 0*/AND (g.tenpo_group_no IN /*skey.schTenpoGroupNo*/(1))/*END*/
		/*IF skey.schMedicalKbn!=null*/AND (g.medical_kbn = /*skey.schMedicalKbn*/'1')/*END*/
		/*IF skey.schTenpoGroupNoSingle!=null*/AND g.tenpo_group_no = /*skey.schTenpoGroupNoSingle*/ /*END*/
	 /*END*/
	 UNION ALL
	 SELECT
		company_cd,
		null as section_name,
		null as gds_ticket_kbn,
		gw_goods_group_work,
		gw_goods_work_name,
		gw_goods_work_name_kana,
		gw_goods_work_kashira,
		null AS gds_goods_image,
		reg_user,
		reg_date,
		upd_user,
		upd_date,
		null AS gds_recomend_flg,
		gw_goods_work_id,
		tenpo_group_no,
		gw_goods_cost_flg,
		null AS gds_point_flg,
		null AS gds_sale_flg,
		null AS gds_timesale_flg,
		gw_sales_kbn,
		null AS gds_goods_text,
		null AS gds_kokyaku_grp_amount_flg,
		gw_public_goods_cd AS gds_public_goods_cd,
		0 AS gds_goods_tax_cd,
		'' AS goods_tax_name,
		(SELECT goods_group_work_name FROM goods_group_work WHERE company_cd = gw.company_cd AND goods_group_work = gw.gw_goods_group_work) AS gdsGoodsGroupName,
		(SELECT tenpo_group_name FROM tenpo_group WHERE tenpo_group_no = gw.tenpo_group_no ) AS tenpoGroupName,
		(SELECT tenpo_group_kbn FROM tenpo_group WHERE tenpo_group_no = gw.tenpo_group_no ) AS tenpoGroupKbn,
		COALESCE
		(
			(
				SELECT
					of.of_s_name AS of_short_name
				FROM
					tenpo_group_mapping tgm1
					INNER JOIN office of
					ON tgm1.office_cd = of.office_cd
					INNER JOIN tenpo_group tg
					ON tgm1.tenpo_group_no = tg.tenpo_group_no
				WHERE
					tgm1.tenpo_group_no = gw.tenpo_group_no
					AND tg.tenpo_group_kbn = /* HmConst.TENPO_GROUP_KBN_ONE*/'1'
			)
			,
			(
				SELECT
					tenpo_group_name
				FROM
					tenpo_group
				WHERE
					tenpo_group_no = gw.tenpo_group_no
			)
		) AS tenpoGroupNameDisp,
		null AS gddGoodsPrice,
		(SELECT COALESCE(gwd_goods_cost, 0) FROM goods_work_details WHERE company_cd = gw.company_cd AND gwd_goods_work_id = gw.gw_goods_work_id LIMIT 1 ) AS gddGoodsCost,
		null AS gddPriceInputFlg,
		null AS gddPointKbn,
		null AS gddManualPoint,
		null AS gddPointKbnName,
		null AS pointSystemGoods,
		null as equipment_cnt,
		gw.gw_manufacturer_part_number as gdsManufacturerPartNumber
		,null AS medicalKbnName
	 FROM goods_work gw
	 /*BEGIN*/
	 WHERE
		/*IF skey.schCompanyCd!=null*/(company_cd = /*skey.schCompanyCd*/1)/*END*/
		/*IF skey.schSectionCd!=null*/AND false/*END*/
		/*IF skey.schGoodsId!=null*/AND (gw_public_goods_cd like /*skey.schGoodsId*/'' || '%')/*END*/
		/*IF skey.schMakerCd!=null*/AND (gw_manufacturer_part_number like /*skey.schMakerCd*/'' || '%')/*END*/
		/*IF skey.schGoodsName!=null*/AND ((gw_goods_work_name LIKE '%' || /*skey.schGoodsName*/'商品名' || '%') OR (gw_goods_work_name_kana LIKE '%' || /*skey.schGoodsName*/'ショウ' || '%'))/*END*/
		/*IF skey.schKashira!=null*/AND (gw_goods_work_kashira ~ /*skey.schKashira*/'[サシスセソ]')/*END*/
		/*IF skey.schGoodsGroup!=null*/AND (gw_goods_group_work = /*skey.schGoodsGroup*/'10')/*END*/
		/*IF skey.parentTenpoGroup.size() > 0 || skey.childTenpoGroup.size() > 0*/AND (
			false
			/*IF skey.parentTenpoGroup.size() > 0*/OR tenpo_group_no IN /*skey.parentTenpoGroup*/(1) /*END*/
			/*IF skey.childTenpoGroup.size() > 0*/OR tenpo_group_no IN /*skey.childTenpoGroup*/(1) /*END*/
		)/*END*/
		AND (
			false
			/*IF skey.schWorkFlg */OR gw_sales_kbn = /* HmConst.GOODS_SALES_KBN_WORK*/'3' /*END*/
		)
		/*IF skey.schTenpoGroupNo.size() > 0*/AND (tenpo_group_no IN /*skey.schTenpoGroupNo*/(1))/*END*/
		/*IF skey.schMedicalKbn!=null*/AND FALSE/*END*/
		/*IF skey.schTenpoGroupNoSingle!=null*/AND tenpo_group_no = /*skey.schTenpoGroupNoSingle*/ /*END*/
	 /*END*/
	) gd
	LEFT OUTER JOIN goods_material gm ON gd.company_cd = gm.company_cd AND gd.gds_goods_id = gm.goods_id
	LEFT OUTER JOIN material mt ON gm.company_cd = mt.company_cd AND gm.material_cd = mt.mat_material_cd
/*BEGIN*/
WHERE
	/*IF skey.schMaterialGroup!=null*/(mt.mat_material_group = /*skey.schMaterialGroup*/'1')/*END*/
	/*IF skey.excludeGoodsIdList!=null*/
	AND gds_goods_id NOT IN /*skey.excludeGoodsIdList*/('0-0-0000')
	/*END*/
/*END*/

/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_ASC*/ORDER BY gd.gds_public_goods_cd ASC, gd.gds_goods_id ASC, gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSID_DESC*/ORDER BY gd.gds_public_goods_cd DESC, gd.gds_goods_id DESC, gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY gd.gds_goods_name_kana DESC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSPRICE_ASC*/ORDER BY gd.gddGoodsPrice ASC, gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSPRICE_DESC*/ORDER BY gd.gddGoodsPrice DESC, gd.gds_goods_name_kana ASC, gd.gds_goods_name ASC/*END*/
/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/
