select
	count(*)
from
	mg_reader_byform mgr INNER JOIN kokyaku kya ON mgr.kokyaku_cd = kya.kokyaku_cd
where
	mgr.company_cd = /*companyCd*/ and mgr.mg_no = /*mgNo*/1
	AND kya.kya_mail_address = /*maddress*/'aaa@bbb'
;
