SELECT
  kokyaku_kanri_group.*,
  ilay.item_row_cnt
FROM
	kokyaku_kanri_group left outer join
	(select company_cd, kokyaku_group_code, count(row_no) as item_row_cnt from kokyaku_group_item_layout where company_cd = /*skey.schCompanyCd*/ group by company_cd, kokyaku_group_code) as ilay
	on (kokyaku_kanri_group.company_cd = ilay.company_cd and kokyaku_kanri_group.kokyaku_group_code = ilay.kokyaku_group_code)
/*BEGIN*/
WHERE
/*IF skey.schCompanyCd!=null*/(kokyaku_kanri_group.company_cd = /*skey.schCompanyCd*/1)/*END*/
/*IF skey.schKokyakuGroupCode!=null*/AND (kokyaku_kanri_group.kokyaku_group_code = /*skey.schKokyakuGroupCodeCond*/1)/*END*/
/*IF skey.schKokyakuGroupName!=null*/AND (kokyaku_kanri_group.kokyaku_group_name LIKE '%' || /*skey.schKokyakuGroupName*/'顧客' || '%')/*END*/
/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_DISPORDER_ASC*/ ORDER BY kokyaku_kanri_group.dsp_order ASC /*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_DISPORDER_DESC*/ ORDER BY kokyaku_kanri_group.dsp_order DESC /*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_NAME_ASC*/ ORDER BY kokyaku_kanri_group.kokyaku_group_name ASC, kokyaku_kanri_group.dsp_order ASC /*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KOKYAKU_GROUP_NAME_DESC*/ ORDER BY kokyaku_kanri_group.kokyaku_group_name DESC, kokyaku_kanri_group.dsp_order ASC /*END*/
/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/
;