SELECT 
	kse.*,  
	se.service_name
FROM  
	kounyu_service kse  
	JOIN service se ON kse.service_cd = se.service_cd
WHERE  
	kse.company_cd = /*companyCd*/35/*END*/
ORDER BY CAST(kse.service_cd as int) ASC