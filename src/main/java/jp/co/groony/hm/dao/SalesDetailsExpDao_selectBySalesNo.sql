--（売上仕様変更：主キー）
SELECT
	/*IF cutGdsNameSize>0*/CASE WHEN /*cutGdsNameSize*/10 < CHAR_LENGTH( sd.sad_goods_name ) THEN SUBSTR( sd.sad_goods_name,1,/*cutGdsNameSize*/10) || '...' ELSE sd.sad_goods_name END AS sadCutGoodsNameDsp,/*END*/
    (sad_goods_price 
      - sad_sale_price 
      - (CASE WHEN sad_sale_percent > 0 THEN sad_goods_price * sad_sale_percent / 100 ELSE 0 END) 
      - sad_time_sale_price 
      - (CASE WHEN sad_time_sale_percent > 0 THEN sad_goods_price * sad_time_sale_percent / 100 ELSE 0 END)) AS salDataPrice,
	((sad_goods_price 
      - sad_sale_price 
      - (CASE WHEN sad_sale_percent > 0 THEN sad_goods_price * sad_sale_percent / 100 ELSE 0 END) 
      - sad_time_sale_price 
      - (CASE WHEN sad_time_sale_percent > 0 THEN sad_goods_price * sad_time_sale_percent / 100 ELSE 0 END)) 
    * sd.sad_amount) AS salDataSubtotal,
	sd.*
FROM
	sales_details sd
/*BEGIN*/
WHERE
/*IF companyCd!=null*/sd.company_cd = /*companyCd*/53/*END*/
/*IF officeCd!=null*/ AND sd.office_cd = /*officeCd*/1/*END*/
/*IF sadTermId!=null*/ AND sd.sad_term_id = /*sadTermId*/'1'/*END*/
/*IF salesNo!=null*/ AND sd.sales_no = /*salesNo*/'5300001'/*END*/
/*END*/
ORDER BY sd.sales_details_no ASC