SELECT
	coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) AS kyaAddressDsp,
	CASE 
		WHEN 35 < CHAR_LENGTH(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2)) THEN
			coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') ||
			SUBSTR(GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2),1,35) || '...' 
		ELSE 
			coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') ||
			GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2) 
	END AS kyaCutAddressDsp,
	ko.*,
	mgf.upd_date AS mg_reg_Date
FROM
	(SELECT * FROM mg_reader_byform WHERE mg_no = /*mgNo*/2) mgf INNER JOIN kokyaku ko ON mgf.kokyaku_cd = ko.kokyaku_cd
WHERE
	ko.company_cd = /*companyCd*/1 
	/*IF makKbn!=null*/AND ko.mak_kbn = /*makKbn*/'1'/*END*/
	AND ko.mg_flg IS TRUE 
	AND ko.kya_mail_address IS NOT NULL
;