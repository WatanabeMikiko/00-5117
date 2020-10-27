SELECT
	gy.gy_post_no1 AS gy_post_no,
	GET_ADDRESS( gy.gy_add_cd, gy.gy_address1, gy.gy_address2, gy.gy_address3 ) AS gy_address ,
	gy.gy_tel1 AS gy_tel,
	gy.*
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
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_SYAMEI_ASC */ ORDER BY gy.gy_kashira ASC, gy.gyousya_cd ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_SYAMEI_DESC*/ ORDER BY gy.gy_kashira DESC, gy.gyousya_cd DESC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_ADDRESS_ASC */ ORDER BY gy_address ASC, gy.gyousya_cd ASC/*END*/
/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_ADDRESS_DESC*/ ORDER BY gy_address DESC, gy.gyousya_cd DESC/*END*/
/*IF sortType==null*/ ORDER BY gy.gy_kashira ASC, gy.gy_furigana ASC, gy.gyousya_cd ASC/*END*/

OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10
;