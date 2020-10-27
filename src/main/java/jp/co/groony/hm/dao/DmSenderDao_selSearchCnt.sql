SELECT
	count(1)
FROM
	DM_SENDER
WHERE
	/*IF companyCd!=null*/company_cd = /*companyCd*/1/*END*/
	/*IF schDmsCoName!=null*/AND (DMS_CO_NAME LIKE '%' || /*schDmsCoName*/'1' || '%')/*END*/
	/*IF schDmsName!=null*/AND (DMS_NAME LIKE '%' || /*schDmsName*/'1' || '%')/*END*/
	/*IF schDmsBusyo!=null*/AND (DMS_BUSYO LIKE '%' || /*schDmsBusyo*/'1' || '%')/*END*/
	/*IF schDmsBuka!=null*/AND (DMS_BUKA LIKE '%' || /*schDmsBuka*/'1' || '%')/*END*/
;
