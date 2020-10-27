SELECT
	--顧客業種にとアプリ購入会社による削除フラグ取得 2008-12-19削除表示フラグ機能削除
--	CASE WHEN ( SELECT 1 FROM kokyaku ko WHERE ko.kya_gyosyu_cd = hm.item_cd LIMIT 1 ) IS NULL 
--	AND ( SELECT 1 FROM company co WHERE co.co_gyousyu_cd = hm.item_cd LIMIT 1 ) IS NULL THEN TRUE ELSE FALSE END AS delDispFlg, 
	hm.*
FROM
	hanyou_mast hm
WHERE
	hm.hanyou_cd = /*hanyouCd*/'0000000002'/*END*/
ORDER BY hm.dsp_order, hm.item_cd