DELETE
FROM mg_kari_kokyaku
WHERE
DATE_TRUNC('day',reg_date) < DATE_TRUNC('day',CURRENT_TIMESTAMP - '5 day'::interval)
;