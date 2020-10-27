SELECT
	ko.*
FROM
	(SELECT * FROM send_enq_control WHERE send_enq_control.company_cd = /*companyCd*/ and enq_no = /*enqNo*/'54') sec
	INNER JOIN kokyaku ko ON sec.company_cd = ko.company_cd and sec.kokyaku_cd = ko.kokyaku_cd
WHERE
	ko.kya_mail_address = /*kyaMailAddress*/'aaa@bbb'
;