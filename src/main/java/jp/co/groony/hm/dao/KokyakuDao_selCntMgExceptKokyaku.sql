SELECT
	count(*)
FROM
	mg_exception mge INNER JOIN kokyaku ko ON mge.kokyaku_cd = ko.kokyaku_cd
WHERE
mge.company_cd = /*companyCd*/ and mge.mg_no = /*mgNo*/23
/*IF schKyaMailAddress!=null*/AND (ko.kya_mail_address LIKE '%' || /*schKyaMailAddress*/'@' || '%')/*END*/
/*IF schKyaName!=null*/AND ((ko.kya_name LIKE '%' || /*schKyaName*/'顧客' || '%') or (ko.kya_furigana LIKE '%' || /*schKyaName*/'aaa' || '%'))/*END*/
;