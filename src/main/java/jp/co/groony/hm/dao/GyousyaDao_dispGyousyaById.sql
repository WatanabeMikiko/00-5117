SELECT
	GET_ITEM_NAME( /* HmConst.HCD_GY_GYOUSYU_CD*/'0000000031', gy.gy_gyousyu_cd) AS gy_gyousyu_name,
	gy.gy_post_no1 AS gy_post_no,
	GET_ADDRESS( gy.gy_add_cd, gy.gy_address1, gy.gy_address2, gy.gy_address3 ) AS gy_address ,	
	gy.gy_tel1 AS gy_tel,
	*
FROM
	gyousya gy
WHERE
	gy.gyousya_cd = /*gyousyaCd*/'3'/*END*/
