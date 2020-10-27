SELECT
ko1.kokyaku_cd,
ko1.company_cd
FROM
kokyaku ko1
WHERE
ko1.company_cd = /*companyCd*/1
/*IF makKbn!=null*/AND ko1.mak_kbn = /*makKbn*/'1'/*END*/
AND ko1.kya_mail_address IS NOT NULL
EXCEPT
SELECT
ko2.kokyaku_cd,
ko2.company_cd
FROM
(SELECT * FROM mg_reader_byform WHERE mg_no = /*mgNo*/28 and company_cd = /*companyCd*/) mgr INNER JOIN kokyaku ko2 ON mgr.kokyaku_cd = ko2.kokyaku_cd
;
