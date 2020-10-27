SELECT
	count(1)
FROM 
	gyousya gy
/*BEGIN*/

WHERE
/*IF skey.schGySyamei!=null*/(gy.gy_sya_mei LIKE '%' || /*skey.schGySyamei*/'業者' || '%' OR gy.gy_furigana LIKE '%' || /*skey.schGySyamei*/'ギョウシャ' || '%' )/*END*/
/*IF skey.schGyAddCd!=null*/AND gy.gy_add_cd = /*skey.schGyAddCd*/'1'/*END*/ 
/*IF skey.schGyGyousyuCd!=null*/AND gy.gy_gyousyu_cd = /*skey.schGyGyousyuCd*/'1'/*END*/
/*IF skey.schGyKashira!=null*/AND gy.gy_kashira ~ /*skey.schGyKashira*/'あ'/*END*/
/*IF skey.schAddress!=null*/AND GET_ADDRESS( gy.gy_add_cd, gy.gy_address1, gy.gy_address2, gy.gy_address3 ) LIKE '%' || /*skey.schAddress*/'住所' || '%'/*END*/
/*END*/