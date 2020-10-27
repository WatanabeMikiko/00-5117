SELECT
*,
GET_ITEM_NAME(/* HmConst.HCD_DT_CTRL_CD*/'0000000020', dt_control_cd) AS dtControlCdName,
GET_ITEM_NAME(/* HmConst.HCD_DT_STS*/'0000000021', dt_status) AS dtStatusName
FROM dynamic_task
ORDER BY reg_date desc,function_id,company_cd desc
;