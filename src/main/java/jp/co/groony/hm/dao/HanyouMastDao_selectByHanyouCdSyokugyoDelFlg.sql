SELECT
	--顧客職業による削除フラグ取得 2008-12-20削除表示フラグ条件削除
	--CASE WHEN ( SELECT 1 FROM kokyaku ko WHERE ko.kya_syokugyo_cd = hm.item_cd LIMIT 1 ) IS NULL THEN TRUE ELSE FALSE END AS delDispFlg, 
	hm.*
FROM
	hanyou_mast hm
where
	hm.hanyou_cd = /*hanyouCd*/'0170000001'/*END*/
ORDER BY hm.dsp_order, hm.item_cd