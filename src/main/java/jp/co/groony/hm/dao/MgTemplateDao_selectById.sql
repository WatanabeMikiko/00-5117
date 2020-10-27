SELECT
mgt.*,
/*hmDataUrl*/'http://aaa/' || /* HmConst.COMPANY_FOLDER_NAME*/'company/' || mgt.company_cd || /* HmConst.MGT_FOLDER_NAME*/'/mgt/' || mgt.mgt_no || '/' || mgt.mgt_image AS imageUrl,
CASE WHEN mgt.mgt_image IS NULL THEN false ELSE true END AS mgtImageFlg
FROM
mg_template mgt
WHERE
mgt.mgt_no = /*mgtNo*/1
;