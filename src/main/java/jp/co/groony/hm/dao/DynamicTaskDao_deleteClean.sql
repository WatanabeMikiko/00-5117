DELETE
FROM dynamic_task
WHERE
(dt_status = /* HmConst.TK_STS_END*/'3' OR
dt_status = /* HmConst.TK_STS_STOPEND*/'4' OR
dt_status = /* HmConst.TK_STS_ERREND*/'5')
AND
(
((dt_specified_time IS NOT NULL) AND (SUBSTR(dt_specified_time,1,10) < TO_CHAR(CURRENT_TIMESTAMP - /*maintainPeriod*/'2 month'::interval, 'yyyy/MM/dd')))
OR
((dt_specified_time IS NULL) AND (reg_date < (DATE_TRUNC('day', CURRENT_TIMESTAMP) - /*maintainPeriod*/'2 month'::interval)))
)
;