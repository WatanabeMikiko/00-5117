select * from 
(select company_cd, mg_no from mg_reader_byform
where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/
union 
select company_cd, mg_no from mg_individual
where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/) as t1, mail_magazine mm
where 
t1.company_cd = mm.company_cd
and mm.mg_name not like 'jp.co.groony.hm.web.hm%'
and t1.mg_no = mm.mg_no
and t1.mg_no not in (select mg_no from mail_rejection_kokyaku
where kokyaku_cd = /*kokyakuCd*/)
