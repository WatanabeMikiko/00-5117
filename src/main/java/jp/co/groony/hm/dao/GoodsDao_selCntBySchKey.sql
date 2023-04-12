SELECT
	count(1)
FROM
(
	SELECT
		DISTINCT gd.company_cd, gd.gds_goods_id
	FROM
		(SELECT goods.company_cd, goods.gds_goods_id FROM goods

			/*BEGIN*/
			/*IF skey.schSectionCd!=null*/
				inner join goods_group gg on (gg.company_cd = goods.company_cd and gg.goods_group = goods.gds_goods_group)
				inner join goods_section gs on (gs.section_cd = gg.section_cd and gs.section_cd = /*skey.schSectionCd*/)
			/*END*/
			WHERE
				/*IF skey.schCompanyCd!=null*/(goods.company_cd = /*skey.schCompanyCd*/1)/*END*/
				/*IF skey.schGoodsId!=null*/AND (goods.gds_public_goods_cd like /*skey.schGoodsId*/'' || '%')/*END*/
				/*IF skey.schMakerCd!=null*/AND (goods.gds_manufacturer_part_number like /*skey.schMakerCd*/'' || '%')/*END*/
				/*IF skey.excludeGoodsId!=null*/AND (goods.gds_goods_id != /*skey.excludeGoodsId*/1)/*END*/
				/*IF skey.schTicketKbn!=null*/AND (goods.gds_ticket_kbn = /*skey.schTicketKbn*/)/*END*/
				/*IF skey.excludeFlexibleTicket*/
				AND EXISTS (
				    SELECT 'X' FROM course_tickets ct
				    WHERE
				      goods.company_cd = ct.company_cd
				    AND goods.gds_goods_id = ct.goods_id
				)
				/*END*/
				/*IF skey.schGoodsName!=null*/AND ((goods.gds_goods_name LIKE '%' || /*skey.schGoodsName*/'商品名' || '%') OR (gds_goods_name_kana LIKE '%' || /*skey.schGoodsName*/'ショウ' || '%'))/*END*/
				/*IF skey.schKashira!=null*/AND (goods.gds_goods_kashira ~ /*skey.schKashira*/'[サシスセソ]')/*END*/
				/*IF skey.schGoodsGroup!=null*/AND (goods.gds_goods_group = /*skey.schGoodsGroup*/'1')/*END*/
				/*IF skey.parentTenpoGroup.size() > 0 || skey.childTenpoGroup.size() > 0*/AND (
					false
					/*IF skey.parentTenpoGroup.size() > 0*/OR goods.tenpo_group_no IN /*skey.parentTenpoGroup*/(1) /*END*/
					/*IF skey.childTenpoGroup.size() > 0*/OR goods.tenpo_group_no IN /*skey.childTenpoGroup*/(1) /*END*/
				)/*END*/
				/*IF !skey.ticketsTab*/
				AND (
					false
					/*IF skey.schTechFlg */OR goods.gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_TECH*/'1' /*END*/
					/*IF skey.schSellFlg */OR goods.gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_SELL*/'2' /*END*/
				)
				/*END*/

				/*IF skey.ticketsTab*/
					/*IF skey.ticketsTabAll*/
					AND (
						false 
						/*IF skey.schTechFlg */OR goods.gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_TECH*/'1' /*END*/
						/*IF skey.schSellFlg */OR goods.gds_sales_kbn = /* HmConst.GOODS_SALES_KBN_SELL*/'2' /*END*/
						/*IF skey.schCourse  */OR goods.gds_ticket_kbn = '1' /*END*/
						/*IF skey.schCharge  */OR goods.gds_ticket_kbn = '2' /*END*/
						/*IF skey.schMonthly */OR goods.gds_ticket_kbn = '5' /*END*/
					)
					
					/*END*/
					/*IF !skey.ticketsTabAll*/
					AND (
						false
							/*IF skey.schCourse */OR goods.gds_ticket_kbn = '1' /*END*/
							/*IF skey.schCharge */OR goods.gds_ticket_kbn = '2' /*END*/
							/*IF skey.schMonthly*/OR goods.gds_ticket_kbn = '5' /*END*/
					)
					/*END*/
				/*END*/
				/*IF skey.schTenpoGroupNo.size() > 0*/AND (goods.tenpo_group_no IN /*skey.schTenpoGroupNo*/(1))/*END*/
				/*IF skey.schMedicalKbn!=null*/AND (goods.medical_kbn = /*skey.schMedicalKbn*/'1')/*END*/
			/*END*/
		 UNION ALL
		 SELECT company_cd,gw_goods_work_id AS gds_goods_id FROM goods_work
			/*BEGIN*/
			WHERE
				/*IF skey.schCompanyCd!=null*/(company_cd = /*skey.schCompanyCd*/1)/*END*/
				/*IF skey.schSectionCd!=null*/AND false/*END*/
				/*IF skey.schGoodsId!=null*/AND (gw_public_goods_cd like /*skey.schGoodsId*/'' || '%')/*END*/
				/*IF skey.schMakerCd!=null*/AND (gw_manufacturer_part_number like /*skey.schMakerCd*/'' || '%')/*END*/
				/*IF skey.schGoodsName!=null*/AND ((gw_goods_work_name LIKE '%' || /*skey.schGoodsName*/'商品名' || '%') OR (gw_goods_work_name_kana LIKE '%' || /*skey.schGoodsName*/'ショウ' || '%'))/*END*/
				/*IF skey.schKashira!=null*/AND (gw_goods_work_kashira ~ /*skey.schKashira*/'[サシスセソ]')/*END*/
				/*IF skey.schGoodsGroup!=null*/AND (gw_goods_group_work = /*skey.schGoodsGroup*/'1')/*END*/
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
			/*END*/
		) gd
		LEFT OUTER JOIN goods_material gm ON gd.company_cd = gm.company_cd AND gd.gds_goods_id = gm.goods_id
		LEFT OUTER JOIN material mt ON gm.company_cd = mt.company_cd AND gm.material_cd = mt.mat_material_cd
	/*BEGIN*/
	WHERE
		/*IF skey.schMaterialGroup!=null*/(mt.mat_material_group = /*skey.schMaterialGroup*/'1')/*END*/
	/*END*/
) goods
/*IF skey.excludeGoodsIdList!=null*/
WHERE gds_goods_id NOT IN /*skey.excludeGoodsIdList*/('0-0-0000')
/*END*/
;