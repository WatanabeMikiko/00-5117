SELECT
	us.*,
	se.srv_page_id AS srvPageId,
	se.srv_menu_img AS srvMenuImg,
	se.service_name AS serviceName
FROM 
	(user_service us INNER JOIN user_srv_group usg ON us.ha_user_id = usg.ha_user_id AND us.company_cd = usg.company_cd AND us.srv_grp_cd = usg.srv_grp_cd)
	INNER JOIN service se ON us.service_cd = se.service_cd
WHERE
us.active IS TRUE
AND us.ha_user_id = /*HUserId*/'anz'
AND us.company_cd = /*companyCd*/1
AND usg.srv_grp_cd = /*srvGrpCd*/'1'
AND se.service_url is not null
ORDER BY us.us_disp_order, TO_NUMBER(US.SERVICE_CD, '9999999999')
;