/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 
 * 購入履歴のDAO
 * 
 * @author matuda
 *
 */
@S2Dao(bean=KeiyakuHoukokuExpDto.class)
public interface KeiyakuHoukokuExpDao {

//↓↓↓↓↓↓↓↓月間購入履歴リスト表示↓↓↓↓↓↓↓↓↓↓↓
	/**
	 * 会社コードをキーに、その会社の最初の処理日付を取得する。
	 * (リスト初月取得)
	 * @param companyCd
	 * @return Date
	 * @author matuda
	 */
	@Sql(
			"SELECT " +
				"MIN( kh_syori_date ) " +
			"FROM " +
				"keiyaku_houkoku " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
		)
	@Arguments( {"companyCd"} )
	public Date minSyoriDate(Integer companyCd);
	
	/**
	 * ジョイントメール契約条件で契約日付取得
	 * @param companyCd
	 * @param sime
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime"} )
	public String getSimeMeilPro( Integer companyCd, String dispMonth, String sime);
	
	/**
	 * POS契約条件で契約日付取得
	 * @param companyCd
	 * @param sime
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime"} )
	public String getSimePos( Integer companyCd, String dispMonth, String sime);

	/** 
	 * 月単位の合計金額取得(基本項目)
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime"} )
	public Integer getGoukeiKingaku(Integer companyCd, String dispMonth, String sime);

	
	/** 
	 * 月単位の合計金額取得(基本項目)
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@Sql(
			"SELECT SUM( kc1.service_price ) AS manth_goukei FROM (" +
				"SELECT" + 
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
				",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
				",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
				" FROM keiyaku_service ks" +
				" LEFT JOIN keiyaku_houkoku kh" +
				" ON ks.kh_cd = kh.kh_cd" +
				" LEFT JOIN service_mapping sm" +
				" ON ks.service_cd = sm.service_cd" +
				" LEFT JOIN service_category sc" +
				" ON sm.service_cat_cd = sc.service_cat_cd" +
				" WHERE ks.company_cd = kh.company_cd" +
				" AND ks.kh_cd = kh.kh_cd" +
				" GROUP BY" +
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
			") AS kc1" +
			" LEFT JOIN	keiyaku_houkoku kh" +
			" ON kc1.kh_cd = kh.kh_cd" +	
			" WHERE kc1.company_cd = /*companyCd*/35/*END*/" +
			" AND kh.kh_keiyaku_syubetu = '1'" +	
			" AND (kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1' AND kc1.syori_ymd < /*sime*/'2008-07-15'/*END*/::text)" +
			
			" /*IF strSCDKokyaku != ''*/AND kc1.service_cat_cd != /*strSCDKokyaku*/ /*END*/ " +
			
			"--契約日以降の解約を参照ＡＮＤ解約日が参照月以上なら課金対象のまま。" +
			" AND NOT EXISTS (" + 
				"SELECT * FROM (" +
					" SELECT" + 
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn" +
					",ks.upd_date" +
					",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
					",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
					" FROM keiyaku_service ks" +
					" LEFT JOIN keiyaku_houkoku kh" +
					" ON ks.kh_cd = kh.kh_cd" +
					" LEFT JOIN service_mapping sm" +
					" ON ks.service_cd = sm.service_cd" +
					" LEFT JOIN service_category sc" +
					" ON sm.service_cat_cd = sc.service_cat_cd" +
					" WHERE ks.company_cd = kh.company_cd" + 
					" AND ks.kh_cd = kh.kh_cd" +
					" GROUP BY" +
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn" +
					",ks.upd_date" +
				") AS kc2" +
			" WHERE kc2.service_cat_cd = kc1.service_cat_cd" +
			" AND kc2.company_cd = kc1.company_cd" +
			" AND kc2.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2'" +
			" AND kc2.syori_ymd >= kc1.syori_ymd )"				
			)
	@Arguments( {"companyCd", "dispMonth", "sime", "strSCDKokyaku"} )
	public Integer getGoukeiKingaku2(Integer companyCd, String dispMonth, String sime, String strSCDKokyaku);
	
	/** 
	 * アプリ追加数（基本サービスの顧客管理以外）
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime"} )
	public Integer getAddAppCnt(Integer companyCd, String dispMonth, String sime);
	
	/** 
	 * アプリ追加数（基本サービスの顧客管理以外）
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@Sql(
			"SELECT COUNT(1) FROM (" +
				" SELECT" + 
			 	" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
				",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
				",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
				" FROM keiyaku_service ks" +
				" LEFT JOIN keiyaku_houkoku kh" +
				" ON ks.kh_cd = kh.kh_cd" +
				" LEFT JOIN service_mapping sm" +
				" ON ks.service_cd = sm.service_cd" +
				" LEFT JOIN service_category sc" +
				" ON sm.service_cat_cd = sc.service_cat_cd" +
				" WHERE ks.company_cd = kh.company_cd" + 
				" AND ks.kh_cd = kh.kh_cd" +
				" GROUP BY" +
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
			") AS kc1" +
			
			" WHERE	kc1.company_cd = /*companyCd*/35/*END*/" +
			" AND kc1.service_cat_cd != /* HmConst.SERVICE_CAT_CD_KOKYAKU*/'6' --基本サービスの顧客管理排除" +
			" AND (kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1' AND kc1.syori_ymd < /*sime*/'2008-07-15'/*END*/::text)" +
			" AND NOT EXISTS (" +
				"SELECT" + 
				" 1 " +
				" FROM (" +
					"SELECT" + 
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn" +
					",ks.upd_date" +
					",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
					",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
					" FROM keiyaku_service ks" +
					" LEFT JOIN keiyaku_houkoku kh" +
					" ON ks.kh_cd = kh.kh_cd" +
					" LEFT JOIN service_mapping sm" +
					" ON ks.service_cd = sm.service_cd" +
					" LEFT JOIN service_category sc" +
					" ON sm.service_cat_cd = sc.service_cat_cd" +
					" WHERE ks.company_cd = kh.company_cd" +
					" AND ks.kh_cd = kh.kh_cd" +
					" GROUP BY" +
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn" +
					",ks.upd_date" +
				") AS kc2" +
				" WHERE kc2.service_cat_cd = kc1.service_cat_cd " +
				" AND kc2.company_cd = kc1.company_cd " +
				" AND kc2.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2'" +
				" AND kc2.syori_ymd >= kc1.syori_ymd LIMIT 1 )"
	)
	@Arguments( {"companyCd", "dispMonth", "sime"} )
	public Integer getAddAppCnt2(Integer companyCd, String dispMonth, String sime);
	
	/** 
	 * 月単位の合計金額取得(メルマガ追加購入数(購入月に課金))
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime", "simeMeilPro"} )
	public Integer getGoukeiKingakuMg(Integer companyCd, String dispMonth, String sime, String simeMeilPro);
	
	
	/** 
	 * 月単位の合計金額取得(メルマガ追加購入数(購入月に課金))
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@Sql(

		"SELECT" +
			" ( (SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MG_HAISIN*/'18'  ) * SUM(kh.co_mg_monthly_add_cnt) ) AS co_mg_cnt_price" +
		" FROM" +
			" keiyaku_houkoku kh" +
		" WHERE" +
			" kh.company_cd = /*companyCd*/35/*END*/" +
		" AND kh.kh_keiyaku_syubetu = '1'" +
		" AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) < /*dispMonth*/'2008-08'/*END*/::text" 
	)
	@Arguments( {"companyCd", "dispMonth", "sime", "simeMeilPro"} )
	public Integer getGoukeiKingakuMg2(Integer companyCd, String dispMonth, String sime, String simeMeilPro);
	
	
	
	/** 
	 * 月単位の合計金額取得(メルマガ購入数以外のオプション料金(15日締め))
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd", "sime"} )
	public Integer getGoukeiKingakuOption(Integer companyCd, String sime);
	
	
	@Sql(
			"SELECT" +
			"  kh.co_app_accunt" +
			", kh.co_kokyaku_record_cnt" +
			" FROM keiyaku_houkoku kh" +
			" WHERE kh.company_cd = /*companyCd*/35/*END*/" +
			" AND kh.kh_keiyaku_syubetu = '1'" +
			" AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM-DD'::text) < /*sime*/'2008-08-15'/*END*/::text" +
			" ORDER BY kh.kh_syori_date DESC LIMIT 1" 
	)
	@Arguments( {"companyCd", "sime"} )
	public KeiyakuHoukokuExpDto getOptionAppAcountAndKokyakuRecordCnt(Integer companyCd, String sime);
	
	
	/** 
	 * 月単位の合計金額取得(ジョイントメールオプション(契約サービスのジョイントメール解約判断))
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd", "simeMeilPro"} )
	public Integer getGoukeiKingakuMPro(Integer companyCd, String simeMeilPro);
		
	/** 
	 * 月単位の合計金額取得(POSオプション(契約サービスのPOS解約判断))
	 * @param companyCd
	 * @param preMonth　前月(yyyy-MM)解約は当月は課金される為
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd", "simePos"} )
	public Integer getGoukeiKingakuPos(Integer companyCd, String simePos);
	
//↓↓↓↓↓↓↓↓↓↓↓購入履歴詳細画面↓↓↓↓↓↓↓↓↓↓↓↓↓↓
	
	/**
	 * 当月解約一覧取得(基本項目)
	 * @param companyCd
	 * @param dispMonth	　当月(yyyy-MM)
	 * @param sime　	当月の月末15日前(yyyy-MM-dd)追加は月末15日以前で課金対象になる為
	 * @return　解約サービスカテゴリー
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime" } )
	public List<KeiyakuHoukokuExpDto> kaiyaku( Integer companyCd, String dispMonth, String sime );
	
	/**
	 * 当月解約一覧取得（基本項目）
	 * @param companyCd
	 * @param dispMonth
	 * @param sime
	 * @return
	 */
	@Sql (
			"SELECT" +
			" CASE WHEN kc1.service_cat_cd = /* HmConst.SERVICE_CAT_CD_PRO*/'5' THEN TRUE ELSE FALSE END AS meil_pro_flg" +
			",CASE WHEN kc1.service_cat_cd = /* HmConst.SERVICE_CAT_CD_POS*/'17'" +
			"	THEN TRUE " +
			"	ELSE FALSE " +
			"END AS pos_flg	" +
			",CASE WHEN ( " +
			"	SELECT" +
			" syori_ymd " +
			" FROM (" +
				" SELECT" + 
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
				",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
				",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +				
				" FROM keiyaku_service ks" +
				" LEFT JOIN keiyaku_houkoku kh" +
				" ON ks.kh_cd = kh.kh_cd" +
				" LEFT JOIN service_mapping sm" +
				" ON ks.service_cd = sm.service_cd" +
				" LEFT JOIN service_category sc" +
				" ON sm.service_cat_cd = sc.service_cat_cd" +
				" WHERE ks.company_cd = kh.company_cd" +
				" AND ks.kh_cd = kh.kh_cd" +
				" GROUP BY" +
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
			") AS kc2" +
			" WHERE kc2.company_cd = kc1.company_cd" +
			" AND kc2.service_cat_cd = kc1.service_cat_cd" +
			" AND kc2.kh_syori_date < kc1.kh_syori_date" +			
			" ORDER BY kc2.kh_syori_date DESC LIMIT 1" +
			") < /*sime*/::text THEN kc1.service_price  END AS service_price" +
			"  ,* " +
			" FROM (" +
				" SELECT" + 
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn"+
					",ks.upd_date" +
					",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd"+
					",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym"+
				" FROM" +
					" keiyaku_service ks" +
					" LEFT JOIN keiyaku_houkoku kh" +
					" ON ks.kh_cd = kh.kh_cd" +
					" LEFT JOIN service_mapping sm" +
					" ON ks.service_cd = sm.service_cd" +
					" LEFT JOIN service_category sc" +
					" ON sm.service_cat_cd = sc.service_cat_cd" +
				" WHERE" + 
					" ks.company_cd = kh.company_cd" + 
				" AND" +
					" ks.kh_cd = kh.kh_cd" +
				" GROUP BY" +
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn" +
					",ks.upd_date" +
			") AS kc1" +
			" WHERE kc1.company_cd = /*companyCd*/" +
			" AND kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2'" +  
			" AND kc1.syori_ym = /*dispMonth*/::text" +
			" ORDER BY kh_cd"
			)
	@Arguments( {"companyCd", "dispMonth", "sime" } )
	public List<KeiyakuHoukokuExpDto> kaiyaku2( Integer companyCd, String dispMonth, String sime );
	
	/**
	 * 当月解約取得(メルマガ解約日)
	 * @param companyCd
	 * @param dispMonth 当月(yyyy-MM)
	 * @return メルマガ最新解約日
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth" } )
	public String kaiyakuMg( Integer companyCd, String dispMonth );
	
	/**
	 * 当月解約処理（メルマガ解約日）
	 * @param companyCd
	 * @param dispMonth
	 * @return
	 */
	@Sql(
			"SELECT" +
			" kc1.syori_ymd" +
			" FROM (" +
				" SELECT" +
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
				",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
				",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
				" FROM" +
				" keiyaku_service ks" +
				" LEFT JOIN keiyaku_houkoku kh" +
				" ON ks.kh_cd = kh.kh_cd" +
				" LEFT JOIN service_mapping sm" +
				" ON ks.service_cd = sm.service_cd" +
				" LEFT JOIN service_category sc" +
				" ON sm.service_cat_cd = sc.service_cat_cd" +
				" WHERE" + 
				" ks.company_cd = kh.company_cd" +
				" AND ks.kh_cd = kh.kh_cd" +
				" GROUP BY" +
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
			") AS kc1" +
			" WHERE kc1.company_cd = /*companyCd*/35/*END*/" +
			" AND kc1.syori_ym < /*dispMonth*/'2008-09'/*END*/::text" +
			" AND kc1.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MM*/'1'" +
			" AND kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2'" + 
			" ORDER BY kc1.kh_syori_date DESC LIMIT 1" 	
	)
	@Arguments( {"companyCd", "dispMonth" } )
	public String kaiyakuMg2( Integer companyCd, String dispMonth );
	
	
	/**
	 * 当月追加購入取得(基本項目・メルマガ追加購入数)
	 * @param companyCd
	 * @param dispMonth
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime", "outSCateCdLis" } )
	public List<KeiyakuHoukokuExpDto> tuika( Integer companyCd, String dispMonth, String sime, List<String> outSCateCdLis  );
	
	
	
	
	
	@Sql(
			"SELECT" +
			" kc1.service_cat_name" +
			",CASE WHEN kc1.syori_ymd < /*sime*/'2008-06-15' THEN kc1.service_price ELSE 0 END AS service_price" +
			",'1' AS disp_order" +
			",kc1.kh_syori_date" +
			",kc1.kh_cd" +
			",kh.kh_keiyaku_syubetu" +
		" FROM (" +
			" SELECT" +
			" ks.kh_cd" +
			",ks.company_cd" +
			",kh.kh_syori_date" +
			",sc.service_cat_cd" +
			",sc.service_cat_name" +
			",sc.service_price" +
			",ks.ks_kbn" +
			",ks.upd_date" +
			",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
			",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
			" FROM" + 
			" keiyaku_service ks" +
			" LEFT JOIN keiyaku_houkoku kh" +
			" ON ks.kh_cd = kh.kh_cd" +
			" LEFT JOIN service_mapping sm" +
			" ON ks.service_cd = sm.service_cd" +
			" LEFT JOIN service_category sc" +
			" ON sm.service_cat_cd = sc.service_cat_cd" +
			" WHERE" + 
			" ks.company_cd = kh.company_cd" +
			" AND ks.kh_cd = kh.kh_cd" +
			" GROUP BY" +
			" ks.kh_cd" +
			",ks.company_cd" +
			",kh.kh_syori_date" +
			",sc.service_cat_cd" +
			",sc.service_cat_name" +
			",sc.service_price" +
			",ks.ks_kbn" +
			",ks.upd_date" +
		") AS kc1" +
		" LEFT JOIN " +
			" keiyaku_houkoku kh" +
		" ON" +	
			" kc1.company_cd = kh.company_cd" +
		" AND" +
			" kc1.kh_cd = kh.kh_cd" +
		" WHERE" +
			" kc1.company_cd = /*companyCd*/35/*END*/" +
		" AND kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1'" + 
		" AND kc1.syori_ym = /*dispMonth*/'2008-06'/*END*/::text" +
		" /*IF strSCDKokyaku != ''*/AND kc1.service_cat_cd != /*strSCDKokyaku*/ /*END*/ " +
		" /*IF outSCateCdLis.size() != 0*/AND kc1.service_cat_cd NOT IN /*outSCateCdLis*/('5')/*END*/" +			
		" UNION" +
		" SELECT" +
			" 'メルマガ配信追加購入数(' ||  kh.co_mg_kounyu_cnt  || ')' AS service_cat_name" +
			" ,kh.co_mg_kounyu_cnt * ( SELECT sc.service_price FROM service_category sc WHERE sc.service_cat_cd = /* HmConst.SERVICE_CAT_CD_MG_HAISIN*/'18' ) AS service_price" +
			" ,'2' AS disp_order" +
			" ,kh.kh_syori_date" +
			" ,kh.kh_cd" +
			" ,kh.kh_keiyaku_syubetu" +
		" FROM" +
			" keiyaku_houkoku kh" +
		" WHERE" +
			" kh.company_cd = /*companyCd*/35/*END*/" +
		" AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) = /*dispMonth*/'2008-06'/*END*/::text" +
		" AND kh.co_mg_kounyu_cnt > 0" +
		" ORDER BY disp_order, kh_syori_date, kh_cd" 
	)
	@Arguments( {"companyCd", "dispMonth", "sime", "outSCateCdLis", "strSCDKokyaku" } )
	public List<KeiyakuHoukokuExpDto> tuika2( Integer companyCd, String dispMonth, String sime, List<String> outSCateCdLis, String strSCDKokyaku  );
	
	
	/**
	 * 当月追加購入取得(メルマガ追加購入数のみ)
	 * @param companyCd
	 * @param dispMonth
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime", "outSCateCdLis" } )
	public List<KeiyakuHoukokuExpDto> tuikaMgKounyuCnt( Integer companyCd, String dispMonth, String sime, List<String> outSCateCdLis  );
	
	/**
	 * 当月追加購入取得
	 * 毎月単位の追加
	 * 
	 * @param companyCd
	 * @param dispMonth
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "sime", "outSCateCdLis" } )
	public List<KeiyakuHoukokuExpDto> tuikaMgMonthlyAddCnt( Integer companyCd, String dispMonth, String sime, List<String> outSCateCdLis  );
	
	
	/**
	 * 当月契約中取得(基本項目)
	 * @param companyCd
	 * @param dispMonth
	 * @param outSCateCdLis
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "outSCateCdLis" } )
	public List<KeiyakuHoukokuExpDto> keiyakutyu( Integer companyCd, String dispMonth, List<String> outSCateCdLis );

	
	
	/**
	 * 当月契約中取得（基本項目）
	 * @param companyCd
	 * @param dispMonth
	 * @param outSCateCdLis
	 * @return
	 */
	@Sql(
			"SELECT" + 
			" * " +
			" FROM (" +
				" SELECT" + 
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
				",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
				",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
				" FROM" +
				" keiyaku_service ks" +
				" LEFT JOIN keiyaku_houkoku kh" +
				" ON ks.kh_cd = kh.kh_cd" +
				" LEFT JOIN service_mapping sm" +
				" ON ks.service_cd = sm.service_cd" +
				" LEFT JOIN service_category sc" +
				" ON sm.service_cat_cd = sc.service_cat_cd" +
				" WHERE" +
				" ks.company_cd = kh.company_cd" +
				" AND ks.kh_cd = kh.kh_cd" +
				" GROUP BY" +
				" ks.kh_cd" +
				",ks.company_cd" +
				",kh.kh_syori_date" +
				",sc.service_cat_cd" +
				",sc.service_cat_name" +
				",sc.service_price" +
				",ks.ks_kbn" +
				",ks.upd_date" +
			" ) AS kc1" +
			" LEFT JOIN"  +
			" keiyaku_houkoku kh" +
			" ON" +
			" kc1.company_cd = kh.company_cd" +
			" AND" +
			" kc1.kh_cd = kh.kh_cd" +
			" WHERE" +
			" kc1.company_cd = /*companyCd*/" + 
			" AND kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1'" +
			" AND kc1.syori_ym < /*dispMonth*/::text" +
			" /*IF strSCDKokyaku != ''*/AND kc1.service_cat_cd != /*strSCDKokyaku*/ /*END*/ " +
			" /*IF outSCateCdLis.size() != 0*/AND kc1.service_cat_cd NOT IN /*outSCateCdLis*/('5')/*END*/" +
			" AND NOT EXISTS (" +
				"SELECT" + 
				" 1 " +
				" FROM (" +
					" SELECT" + 
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn" +
					",ks.upd_date" +
					",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
					",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
					" FROM" +
					" keiyaku_service ks" +
					" LEFT JOIN keiyaku_houkoku kh" +
					" ON ks.kh_cd = kh.kh_cd" +
					" LEFT JOIN service_mapping sm" +
					" ON ks.service_cd = sm.service_cd" +
					" LEFT JOIN service_category sc" +
					" ON sm.service_cat_cd = sc.service_cat_cd" +
					" WHERE" +
					" ks.company_cd = kh.company_cd" +
					" AND ks.kh_cd = kh.kh_cd" +
					" GROUP BY" +
					" ks.kh_cd" +
					",ks.company_cd" +
					",kh.kh_syori_date" +
					",sc.service_cat_cd" +
					",sc.service_cat_name" +
					",sc.service_price" +
					",ks.ks_kbn" +
					",ks.upd_date" +
				" ) AS kc2" +			
				" WHERE kc2.service_cat_cd = kc1.service_cat_cd" +
				" AND kc2.company_cd = kc1.company_cd" +
				" AND kc2.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_DEL*/'2'" +
				" AND kc2.syori_ym < /*dispMonth*/::text" +
				" AND kc2.syori_ymd >= kc1.syori_ymd ) " +
			" ORDER BY kc1.kh_syori_date,kc1.kh_cd"
			)
	@Arguments( {"companyCd", "dispMonth", "outSCateCdLis", "strSCDKokyaku"} )
	public List<KeiyakuHoukokuExpDto> keiyakutyu2( Integer companyCd, String dispMonth, List<String> outSCateCdLis, String strSCDKokyaku);
	
	
	/**
	 * 当月契約中(15日締めオプション)[前月契約最終をチェック]
	 * @param companyCd
	 * @param sime
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth" } )
	public KeiyakuHoukokuExpDto keiyakutyuOptionRireki( Integer companyCd, String dispMonth );
	
	/**
	 * 当月契約中(ジョイントメールオプション)[前月契約最終をチェック]
	 * @param companyCd
	 * @param simeMeilPro
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth" } )
	public KeiyakuHoukokuExpDto keiyakutyuMProOptionRireki( Integer companyCd, String dispMonth );
	
	/**
	 * 当月契約中(POSオプション)[前月契約最終をチェック]
	 * @param companyCd
	 * @param simeMeilPro
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth" } )
	public KeiyakuHoukokuExpDto keiyakutyuPosOptionRireki( Integer companyCd, String dispMonth );
	
	/**
	 * 当月契約中(15日締めオプション)[前月契約最終をチェック]
	 * @param companyCd
	 * @param sime
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "sime" } )
	public KeiyakuHoukokuExpDto keiyakutyuOption( Integer companyCd, String sime );
	
	/**
	 * 当月契約中(ジョイントメールオプション)[前月契約最終をチェック]
	 * @param companyCd
	 * @param simeMeilPro
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "simeMeilPro" } )
	public KeiyakuHoukokuExpDto keiyakutyuMProOption( Integer companyCd, String simeMeilPro );
	
	/**
	 * 当月契約中(POSオプション)[前月契約最終をチェック]
	 * @param companyCd
	 * @param simePos
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "simePos" } )
	public KeiyakuHoukokuExpDto keiyakutyuPosOption( Integer companyCd, String simePos );
	
	/**
	 *当月契約中(メルマガ追加購入数)
	 * @param companyCd
	 * @param dispMonth
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "dispMonth", "kaiyakuDate" } )
	public int keiyakutyuCoMgKounyuCnt( Integer companyCd, String dispMonth, String kaiyakuDate );

	
	
	
	/**
	 *当月契約中(メルマガ追加購入数)
	 * @param companyCd
	 * @param dispMonth
	 * @return
	 */
	@Sql(
		"SELECT" +
		" SUM ( kh.co_mg_monthly_add_cnt )" +
		" FROM keiyaku_houkoku kh" +
		" WHERE" +
		" kh.company_cd = /*companyCd*/35/*END*/" +
		" AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM'::text) < /*dispMonth*/'2008-09'/*END*/::text" +
		"/*IF kaiyakuDate != null*/ AND TO_CHAR(kh.kh_syori_date, 'YYYY-MM-DD'::text) >  /*kaiyakuDate*/'2008-08-10'/*END*/" 
		
	)
	@Arguments( {"companyCd", "dispMonth", "kaiyakuDate" } )
	public int keiyakutyuCoMgKounyuCnt2( Integer companyCd, String dispMonth, String kaiyakuDate );
	
	
	
//↓↓↓↓↓↓↓↓↓↓↓商品詳細画面(現在契約中)↓↓↓↓↓↓↓↓↓↓↓↓↓↓
	
	/**
	 * 現在契約中サービスカテゴリー
	 * @param companyCd
	 * @param serviceCatCd　対象カテゴリーコード
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd", "serviceCatCd" } )
	public KeiyakuHoukokuExpDto kounyuCat( Integer companyCd, String serviceCatCd );
	
	/**
	 * 現在契約中サービスカテゴリー
	 * @param companyCd
	 * @param serviceCatCd　対象カテゴリーコード
	 * @return　
	 */
	@Sql(
		"SELECT" + 
			" kc1.service_cat_name" +
			",kh.reg_date" +
			",kc1.syori_ymd" +
			",kc1.service_price" +
			",kh.ta_eigyo_name" +
			",kh.kh_keiyaku_syubetu" +
		" FROM (" +
			" SELECT" + 
			" ks.kh_cd" +
			",ks.company_cd" +
			",kh.kh_syori_date" +
			",sc.service_cat_cd" +
			",sc.service_cat_name" +
			",sc.service_price" +
			",ks.ks_kbn" +
			",ks.upd_date" +
			",to_char(kh.kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd" +
			",to_char(kh.kh_syori_date, 'YYYY-MM'::text) AS syori_ym" +
			" FROM keiyaku_service ks" +
			" LEFT JOIN keiyaku_houkoku kh" +
			" ON ks.kh_cd = kh.kh_cd" +
			" LEFT JOIN service_mapping sm" +
			" ON ks.service_cd = sm.service_cd" +
			" LEFT JOIN service_category sc" +
			" ON sm.service_cat_cd = sc.service_cat_cd" +
			" WHERE ks.company_cd = kh.company_cd" +
			" AND ks.kh_cd = kh.kh_cd" +
			" GROUP BY" +
			" ks.kh_cd" +
			",ks.company_cd" +
			",kh.kh_syori_date" +
			",sc.service_cat_cd" +
			",sc.service_cat_name" +
			",sc.service_price" +
			",ks.ks_kbn" +
			",ks.upd_date" +
		") AS kc1" +
		" LEFT JOIN keiyaku_houkoku kh" +
		" ON kc1.kh_cd = kh.kh_cd" +
		" WHERE kc1.company_cd = /*companyCd*/35/*END*/" +
		" AND kc1.ks_kbn = /* HmConst.KEIYAKU_SERVICE_KBN_ADD*/'1'" +
		" AND kc1.service_cat_cd =/*serviceCatCd*/'5'/*END*/" +
		" ORDER BY kc1.kh_syori_date DESC LIMIT 1"
	)
	@Arguments( {"companyCd", "serviceCatCd" } )
	public KeiyakuHoukokuExpDto kounyuCat2( Integer companyCd, String serviceCatCd );
	
	/**
	 * 現在契約中サービスカテゴリー(オプション)最新の契約報告取得
	 * @param companyCd
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd"} )
	public KeiyakuHoukokuExpDto kounyuCatOption( Integer companyCd );
	
	/**
	 * 現在契約中サービスカテゴリー(メルマガ購入数)最新追加時取得
	 * @param companyCd
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd"} )
	public KeiyakuHoukokuExpDto kounyuCatMgKounyu( Integer companyCd );

	/**
	 * 現在契約中サービスカテゴリー(メルマガ購入数)最新追加時取得（毎月）
	 * @param companyCd
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd"} )
	public KeiyakuHoukokuExpDto kounyuCatMgMonthlyAddCnt( Integer companyCd );
	
	/**
	 * 最新アプリケーション利用アカウント変更契約報告取得
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd" , "appAccunt" } )
	public KeiyakuHoukokuExpDto selectByAppAccunt( Integer companyCd, Integer appAccunt );

	/**
	 * 最新メールBOXサイズ変更契約報告取得
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd" , "mailBoxSize" } )
	public KeiyakuHoukokuExpDto selectByMailBoxSize( Integer companyCd, Integer mailBoxSize );

	/**
	 * 最新ジョイントメールアプリケーション数変更契約報告取得
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd" , "mailAppCnt" } )
	public KeiyakuHoukokuExpDto selectByMailAppCnt( Integer companyCd, Integer mailAppCnt );

	/**
	 * 最新ジョイントメールフォルダ数変更契約報告取得
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd" , "mailFolderCnt" } )
	public KeiyakuHoukokuExpDto selectByMailFolderCnt( Integer companyCd, Integer mailFolderCnt );
	
	/**
	 * 最新グループ企業用統合変更契約報告取得
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd" , "appGroup" } )
	public KeiyakuHoukokuExpDto selectByAppGroup( Integer companyCd, Boolean appGroup );

	/**
	 * 最新ジョイントメールフォルダ数変更契約報告取得
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd" , "kokyakuRecordCnt" } )
	public KeiyakuHoukokuExpDto selectByKokyakuRecordCnt( Integer companyCd, Integer kokyakuRecordCnt );

	/**
	 * 最新店舗数変更契約報告取得
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd" , "TenpoCnt" } )
	public KeiyakuHoukokuExpDto selectByTenpoCnt( Integer companyCd, Integer TenpoCnt );
	
	/**
	 * 最新POS端末数変更契約報告取得
	 * @return　
	 */
	@SqlFile
	@Arguments( {"companyCd" , "PosTermCnt" } )
	public KeiyakuHoukokuExpDto selectByPosTermCnt( Integer companyCd, Integer PosTermCnt );
	
	/**
	 * 初期契約報告取得
	 * @return　
	 */
	@Sql(
			"SELECT " +
				"TO_CHAR( kh_syori_date, 'YYYY-MM-DD'::text) AS syori_ymd, " + //処理日
				"* " +
			"FROM " +
				"keiyaku_houkoku " +
			"WHERE " +
				"company_cd = /*companyCd*/53/*END*/" +
			"ORDER BY kh_syori_date " +
			"LIMIT 1 "
			)
	@Arguments( {"companyCd"} )
	public KeiyakuHoukokuExpDto selectByFast( Integer companyCd );
	
	
//↓↓↓↓↓↓↓↓↓商品詳細画面（当月追加オプション取得）↓↓↓↓↓↓↓↓↓↓
	
	/**
	 * 当月の契約報告取得　各オプション料金表示
	 * @param companyCd
	 * @return　
	 */
	@SqlFile
	@Arguments( { "companyCd", "dispMonth"} )
	public List<KeiyakuHoukokuExpDto> tuikaOption( Integer companyCd, String dispMonth );
	
	/**
	 * アカウント数取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
		" SELECT" + 
			" co_app_accunt" +
		" FROM" +
			" keiyaku_houkoku" +
		" WHERE" +
			" company_cd = /*companyCd*/" +
		" ORDER BY" +
			" kh_syori_date DESC"		
	)
	@Arguments({"companyCd"} )
	public Integer getCoAppAccount(Integer companyCd); 
}
