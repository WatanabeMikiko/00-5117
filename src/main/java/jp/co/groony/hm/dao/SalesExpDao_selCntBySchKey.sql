--（売上仕様変更：返品フラグ）
SELECT
count(sal.sales_no)
FROM
/*IF null != skey.schGrpKokyakuCdLis && 0 < skey.schGrpKokyakuCdLis.size()*/sales sal JOIN kokyaku kya ON sal.company_cd = kya.company_cd AND sal.sal_kaiin_no = kya.kya_kaiin_no
  -- ELSE sales sal LEFT OUTER JOIN kokyaku kya ON sal.company_cd = kya.company_cd AND sal.sal_kaiin_no = kya.kya_kaiin_no
/*END*/
LEFT OUTER JOIN hansoku_user hu ON sal.company_cd = hu.company_cd AND sal.sal_ha_user_id = hu.ha_user_id
/*BEGIN*/
WHERE
/*IF skey.schCompanyCd!=null*/(sal.company_cd = /*skey.schCompanyCd*/'53')/*END*/
/*IF skey.schSalReturnedFlg!=null*/ AND sal.sal_returned_flg = /*skey.schSalReturnedFlg*/ /*END*/
/*IF null != skey.schGrpKokyakuCdLis && 0 < skey.schGrpKokyakuCdLis.size()*/AND (kya.kokyaku_cd IN /*skey.schGrpKokyakuCdLis*/('1') )/*END*/
/*IF skey.timely!=null*/AND (TO_CHAR(sal.sal_sales_date, 'HH24') = /*skey.timely*/)/*END*/
/*IF skey.startTimestamp!=null*/AND (sal.sal_sales_date >= /*skey.startTimestamp*/)/*END*/
/*IF skey.endTimestamp!=null*/AND (sal.sal_sales_date < /*skey.endTimestamp*/)/*END*/
/*END*/
;