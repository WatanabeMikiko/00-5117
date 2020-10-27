SELECT
	tantou_eigyou.ta_mail
FROM 
	receipt_mail
	join tantou_eigyou on receipt_mail.ta_eigyo_cd = tantou_eigyou.ta_eigyo_cd
WHERE
	rec_mail_app = /*recMailApp*/5
;