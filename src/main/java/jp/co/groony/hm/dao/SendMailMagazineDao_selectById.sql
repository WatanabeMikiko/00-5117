SELECT
smg.*,
/*hmDataUrl*/'http://aaa/' || /* HmConst.COMPANY_FOLDER_NAME*/'company/' || smg.company_cd || /* HmConst.SMG_FOLDER_NAME*/'/smg/' || smg.smg_no || /* HmConst.SMG_IMG_FOLDER_NAME*/'/image/' || smg.smg_image AS smgImageUrl,
CASE WHEN smg.smg_image IS NULL THEN false ELSE true END AS smgImageFlg,
GET_ITEM_NAME('0040000003'/* HmConst.HCD_SMG_SEND_KBN*/, smg_send_kbn) AS smgSendKbnName,
GET_ITEM_NAME('0000000011'/* HmConst.HCD_SEND_STATUS*/, smg_send_status) AS smgSendStatusName,
GET_MGNAME(smg.mg_no) AS smgMgName
FROM
send_mail_magazine smg
WHERE
smg.company_cd = /*companyCd*/ AND smg.smg_no = /*smgNo*/3
;