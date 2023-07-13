--（売上仕様変更：返品フラグ）
SELECT
/*IF skey.cutSalHuNameSize>0*/CASE WHEN /*skey.cutSalHuNameSize*/10 < CHAR_LENGTH( sal.sal_ha_user_name ) THEN SUBSTR( sal.sal_ha_user_name,1,/*skey.cutSalHuNameSize*/10) || '...' ELSE sal.sal_ha_user_name END AS selCutHaUserNameDsp,/*END*/
/*IF skey.cutSalHuNameSize>0*/CASE WHEN /*skey.cutSalHuNameSize*/10 < CHAR_LENGTH( huop.ha_user_name ) THEN SUBSTR( huop.ha_user_name,1,/*skey.cutSalHuNameSize*/10) || '...' ELSE huop.ha_user_name END AS selCutRegUserNameDsp,/*END*/
/*IF skey.cutKyaNameSize>0*/CASE WHEN /*skey.cutKyaNameSize*/10 < CHAR_LENGTH( sal.sal_kya_name ) THEN SUBSTR( sal.sal_kya_name,1,/*skey.cutKyaNameSize*/10) || '...' ELSE sal.sal_kya_name END AS selCutKyaNameDsp,/*END*/
sal.sal_ha_user_name AS salHaUserName,
huop.ha_user_name AS salRegUserName,
sal.sal_kya_name AS salKyaName,
kya.kokyaku_cd AS kokyakuCd,
kya.kya_kbn AS kyaKbn,
(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( sal.sal_sales_date AS DATE)) + 1] AS weekText,
sal.*,
/*IF skey.isZeinuki != null && skey.isZeinuki*/
  COALESCE(sal.sal_sale_proceeds,0) - COALESCE(sal.sal_consumption_tax,0) AS salTotalSum,
/*END*/
/*IF skey.isZeinuki == null || !skey.isZeinuki*/
  COALESCE(sal.sal_sale_proceeds,0) AS salTotalSum,
/*END*/
CASE WHEN COALESCE(sal.sal_head_count,0) != 0 THEN
--  CAST(COALESCE(sal.sal_total,0) AS decimal) / CAST(COALESCE(sal.sal_head_count,0) AS decimal)
/*IF skey.isZeinuki != null && skey.isZeinuki*/
  (CAST(COALESCE(sal.sal_sale_proceeds,0) AS decimal) - CAST(COALESCE(sal.sal_consumption_tax,0) AS decimal)) / CAST(COALESCE(sal.sal_head_count,0) AS decimal)
/*END*/
/*IF skey.isZeinuki == null || !skey.isZeinuki*/
  CAST(COALESCE(sal.sal_sale_proceeds,0) AS decimal) / CAST(COALESCE(sal.sal_head_count,0) AS decimal)
/*END*/
ELSE
  0
END AS salTotalPerHeadCnt,
sal.sal_nominate_flg
/*IF skey.firstAndRepeaterFlg*/
-- #5422 新規／リピート判定見直し
, case when coalesce(sal.sal_office_visit_cnt, 0) <= 1 then true else false end as first_visit_flg
/*END*/
FROM
/*IF null != skey.schGrpKokyakuCdLis && 0 < skey.schGrpKokyakuCdLis.size()*/sales sal JOIN kokyaku kya ON sal.company_cd = kya.company_cd AND sal.sal_kaiin_no = kya.kya_kaiin_no
  -- ELSE sales sal LEFT OUTER JOIN kokyaku kya ON sal.company_cd = kya.company_cd AND sal.sal_kaiin_no = kya.kya_kaiin_no
/*END*/
LEFT JOIN
  hansoku_user_of_period huop
ON
  sal.company_cd = huop.company_cd
  AND sal.reg_user = huop.ha_user_id
  AND sal.reg_date >= op_start_date
  AND sal.reg_date < op_end_date

-- 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
INNER JOIN
(
    -- 売上
    SELECT
        sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no
    FROM sales sa
    INNER JOIN sales_details sd
        ON sd.company_cd = sa.company_cd
        AND sd.office_cd = sa.office_cd
        AND sd.sad_term_id = sa.sal_term_id
        AND sd.sales_no = sa.sales_no
    GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no

    UNION

    -- コースチケット利用
    SELECT
        sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no
    FROM sales sa
    INNER JOIN sales_course_tickets_details sctd
        ON sctd.company_cd = sa.company_cd
        AND sctd.used_office_cd = sa.office_cd
        AND sctd.used_term_id = sa.sal_term_id
        AND sctd.used_sales_no = sa.sales_no
        AND sctd.used_kbn = '1'           -- 利用済み区分：1(利用済み)
    GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no
    
    --Monthly membership ticket use
     UNION 
	SELECT 
		sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no 
	FROM sales sa 
	INNER JOIN sales_monthly_membership_fee_tickets smmft 
		ON smmft.company_cd = sa.company_cd 
		AND smmft.used_office_cd = sa.office_cd 
		AND smmft.used_term_id = sa.sal_term_id 
		AND smmft.used_sales_no = sa.sales_no 
		AND smmft.used_kbn = '1'		
	GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no
	
) sad
    ON sad.company_cd = sal.company_cd
    AND sad.office_cd = sal.office_cd
    AND sad.sal_term_id = sal.sal_term_id
    AND sad.sales_no = sal.sales_no

/*BEGIN*/
WHERE
/*IF skey.schCompanyCd!=null*/(sal.company_cd = /*skey.schCompanyCd*/'53')/*END*/
/*IF skey.schOfficeCd!=null*/ AND sal.office_cd = /*skey.schOfficeCd*//*END*/
/*IF skey.schSalReturnedFlg!=null*/ AND sal.sal_returned_flg = /*skey.schSalReturnedFlg*/ /*END*/
---- 来店人数(sal_head_count)は購入全品を返品した際に作成されるデータであるため除外する。
--AND sal.sal_head_count <> 0
/*IF null != skey.schGrpKokyakuCdLis && 0 < skey.schGrpKokyakuCdLis.size()*/AND (kya.kokyaku_cd IN /*skey.schGrpKokyakuCdLis*/('1') )/*END*/
/*IF skey.timely!=null*/AND (TO_CHAR(sal.sal_sales_date, 'HH24') = /*skey.timely*/)/*END*/
/*IF skey.startTimestamp!=null*/AND (sal.sal_sales_date >= /*skey.startTimestamp*/)/*END*/
/*IF skey.endTimestamp!=null*/AND (sal.sal_sales_date < /*skey.endTimestamp*/)/*END*/
/*IF skey.schOpenDate != null*/ AND sal.sal_open_date = /*skey.schOpenDate*/ /*END*/
/*IF skey.schSalKyaTantouCd != null*/ AND sal.sal_ha_user_id = /*skey.schSalKyaTantouCd*//*END*/
/*IF skey.schSalConsumerKbn != null*/ AND sal.sal_consumer_kbn = /*skey.schSalConsumerKbn*//*END*/
/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY sal.sal_sales_date ASC, sal.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY sal.sal_sales_date DESC, sal.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SAL_TOTAL_ASC*/ORDER BY sal.sal_total ASC, sal.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SAL_TOTAL_DESC*/ORDER BY sal.sal_total DESC, sal.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_ASC*/ORDER BY sal.sal_kya_tantou_name ASC, sal.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERNAME_DESC*/ORDER BY sal.sal_kya_tantou_name DESC, sal.reg_date DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kya.kya_name ASC, sal.reg_date ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kya.kya_name DESC, sal.reg_date DESC/*END*/
/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/
;