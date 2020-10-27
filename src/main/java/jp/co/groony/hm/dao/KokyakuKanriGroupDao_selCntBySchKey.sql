SELECT
	count(*)
FROM 
	kokyaku_kanri_group
/*BEGIN*/
WHERE
/*IF skey.schCompanyCd!=null*/(company_cd = /*skey.schCompanyCd*/1)/*END*/
/*IF skey.schKokyakuGroupCode!=null*/AND (kokyaku_group_code = /*skey.schKokyakuGroupCodeCond*/1)/*END*/
/*IF skey.schKokyakuGroupName!=null*/AND (kokyaku_group_name LIKE '%' || /*skey.schKokyakuGroupName*/'顧客' || '%')/*END*/
/*END*/
;