--（売上仕様変更：返品フラグ）
SELECT
SUM( sal.sal_total ) AS salTotalSum,
SUM( sal.sal_head_count ) AS salHeadCountSum,
TO_CHAR(sal.sal_sales_date, 'yyyymm' ) AS monthly,
TO_CHAR(sal.sal_sales_date, 'dd' ) AS day
FROM
sales sal LEFT OUTER JOIN kokyaku kya ON sal.company_cd = kya.company_cd AND sal.sal_kaiin_no = kya.kya_kaiin_no
--LEFT OUTER JOIN hansoku_user hu ON sal.company_cd = hu.company_cd AND sal.sal_ha_user_id = hu.ha_user_id
/*BEGIN*/
WHERE
/*IF skey.schCompanyCd!=null*/(sal.company_cd = /*skey.schCompanyCd*/'53')/*END*/
/*IF skey.schSalReturnedFlg!=null*/ AND sal.sal_returned_flg = /*skey.schSalReturnedFlg*/ /*END*/
/*IF null != skey.schGrpKokyakuCdLis && 0 < skey.schGrpKokyakuCdLis.size()*/AND (kya.kokyaku_cd IN /*skey.schGrpKokyakuCdLis*/('1') )/*END*/
/*IF skey.timely!=null*/AND (TO_CHAR(sal.sal_sales_date, 'HH24') = /*skey.timely*/)/*END*/
/*IF skey.startTimestamp!=null*/AND (sal.sal_sales_date >= /*skey.startTimestamp*/)/*END*/
/*IF skey.endTimestamp!=null*/AND (sal.sal_sales_date < /*skey.endTimestamp*/)/*END*/
/*END*/
GROUP BY monthly,day 
ORDER BY monthly ,day
;