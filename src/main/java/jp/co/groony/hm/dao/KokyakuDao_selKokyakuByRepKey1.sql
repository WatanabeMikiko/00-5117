SELECT
	ko.*,
	GET_ADDRESS(null, ko.kya_address1, ko.kya_address2, ko.kya_address3) AS kyaAddressDsp
FROM
	(SELECT * FROM send_enq_control WHERE send_enq_control.company_cd = /*companyCd*/ and sec_rep_key = /*secRepKey*/'817805400186108') sec
	INNER JOIN kokyaku ko ON sec.company_cd = ko.company_cd and sec.kokyaku_cd = ko.kokyaku_cd
;
