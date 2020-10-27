package jp.co.groony.hm.dao;

import java.util.Date;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesTrendTotalDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上動向集計DAO
 *
 */
@S2Dao(bean=SalesTrendTotalDto.class)
public interface SalesTrendTotalDao {

	public SalesTrendTotalDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "open_date" })
	public SalesTrendTotalDto selectById(Integer companyCd, Integer officeCd,
			Date openDate);

	public int insert(SalesTrendTotalDto salesTrendTotalDto);

	public int update(SalesTrendTotalDto salesTrendTotalDto);

	public int delete(SalesTrendTotalDto salesTrendTotalDto);


	/**
	 * SalesDao.selectBySkeyからコピーしてselect句に会社コード、店舗コードを追加
	 * 指定期間ではなく未集計の売上全対象
	 * first_visit_flgの取得方法を変更
	 * select-insertするようにした
	 * 男性、女性、その他、全体のselectに分かれているが男性をメインにして他を結合しているので
	 * 男性のデータが無いと他のデータが取得できないので全体をメインにした
	 * 返品売上の場合は来店人数をマイナスで返す
	 * （但し、新規、リピートの売上金額の取得が来店人数０ならば０を返すようになっていたが、
	 * 消し込みデータと返品残のデータで来店人数合計値が０となるため、来店人数０ならば０を返す個所を削除し、来店人数に関係なく値を返す
	 * また、salFlgは売上の有無なので来店人数をマイナスしない値で判断。 ）
	 */
	public static final String SELECT_SALES_TREND =
		"SELECT " +
            "alls.company_cd as company_cd, " +
            "alls.office_cd as office_cd, " +
            "alls.opendate as opendate, " +
            "coalesce(menssumsalheadcount, 0) as menssumsalheadcount, " +
            "coalesce(menssumsaltotal, 0) as menssumsaltotal, " +
            "coalesce(menssrfirstheadcount, 0) as menssrfirstheadcount, " +
            "coalesce(menssrfirsttotal, 0) as menssrfirsttotal, " +
            "coalesce(menssrrepeaterheadcount, 0) as menssrrepeaterheadcount, " +
            "coalesce(menssrrepeatertotal, 0) as menssrrepeatertotal, " +
            "coalesce(wemenssumsalheadcount, 0) as wemenssumsalheadcount, " +
            "coalesce(wemenssumsaltotal, 0) as wemenssumsaltotal, " +
            "coalesce(wemenssrfirstheadcount, 0) as wemenssrfirstheadcount, " +
            "coalesce(wemenssrfirsttotal, 0) as wemenssrfirsttotal, " +
            "coalesce(wemenssrrepeaterheadcount, 0) as wemenssrrepeaterheadcount, " +
            "coalesce(wemenssrrepeatertotal, 0) as wemenssrrepeatertotal, " +
            "coalesce(othersumsalheadcount, 0) as othersumsalheadcount, " +
            "coalesce(othersumsaltotal, 0) as othersumsaltotal, " +
            "coalesce(othersrfirstheadcount, 0) as othersrfirstheadcount, " +
            "coalesce(othersrfirsttotal, 0) as othersrfirsttotal, " +
            "coalesce(othersrrepeaterheadcount, 0) as othersrrepeaterheadcount, " +
            "coalesce(othersrrepeatertotal, 0) as othersrrepeatertotal, " +
            "coalesce(allssumsalheadcount, 0) as allssumsalheadcount, " +
            "coalesce(allssumsaltotal, 0) as allssumsaltotal, " +
            "coalesce(allssrfirstheadcount, 0) as allssrfirstheadcount, " +
            "coalesce(allssrfirsttotal, 0) as allssrfirsttotal, " +
            "coalesce(allssrrepeaterheadcount, 0) as allssrrepeaterheadcount, " +
            "coalesce(allssrrepeatertotal, 0) as allssrrepeatertotal, " +
		"	coalesce(allsHeadCntPerSeatCnt_mol, 0) as allsHeadCntPerSeatCnt_mol, " +
		"	coalesce(allsHeadCntPerSeatCnt_den, 0) as allsHeadCntPerSeatCnt_den, " +
		"	coalesce(allsSalTotalPerHeadCnt_mol, 0) as allsSalTotalPerHeadCnt_mol, " +
		"	coalesce(allsSalTotalPerHeadCnt_den, 0) as allsSalTotalPerHeadCnt_den, " +
		"	coalesce(allsSadAmountPerHeadCnt_mol, 0) as allsSadAmountPerHeadCnt_mol, " +
		"	coalesce(allsSadAmountPerHeadCnt_den, 0) as allsSadAmountPerHeadCnt_den, " +
		"	coalesce(allsSalTotalPerGroupCnt_mol, 0) as allsSalTotalPerGroupCnt_mol, " +
		"	coalesce(allsSalTotalPerGroupCnt_den, 0) as allsSalTotalPerGroupCnt_den, " +
		"	coalesce(allsSadAmountPerGroupCnt_mol, 0) as allsSadAmountPerGroupCnt_mol, " +
		"	coalesce(allsSadAmountPerGroupCnt_den, 0) as allsSadAmountPerGroupCnt_den, " +
		"	coalesce(mensHeadCntPerSeatCnt_mol, 0) as mensHeadCntPerSeatCnt_mol, " +
		"	coalesce(mensHeadCntPerSeatCnt_den, 0) as mensHeadCntPerSeatCnt_den, " +
		"	coalesce(mensSalTotalPerHeadCnt_mol, 0) as mensSalTotalPerHeadCnt_mol, " +
		"	coalesce(mensSalTotalPerHeadCnt_den, 0) as mensSalTotalPerHeadCnt_den, " +
		"	coalesce(mensSadAmountPerHeadCnt_mol, 0) as mensSadAmountPerHeadCnt_mol, " +
		"	coalesce(mensSadAmountPerHeadCnt_den, 0) as mensSadAmountPerHeadCnt_den, " +
		"	coalesce(mensSalTotalPerGroupCnt_mol, 0) as mensSalTotalPerGroupCnt_mol, " +
		"	coalesce(mensSalTotalPerGroupCnt_den, 0) as mensSalTotalPerGroupCnt_den, " +
		"	coalesce(mensSadAmountPerGroupCnt_mol, 0) as mensSadAmountPerGroupCnt_mol, " +
		"	coalesce(mensSadAmountPerGroupCnt_den, 0) as mensSadAmountPerGroupCnt_den, " +
		"	coalesce(wemensHeadCntPerSeatCnt_mol, 0) as wemensHeadCntPerSeatCnt_mol, " +
        "	coalesce(wemensHeadCntPerSeatCnt_den, 0) as wemensHeadCntPerSeatCnt_den, " +
        "	coalesce(wemensSalTotalPerHeadCnt_mol, 0) as wemensSalTotalPerHeadCnt_mol, " +
        "	coalesce(wemensSalTotalPerHeadCnt_den, 0) as wemensSalTotalPerHeadCnt_den, " +
        "	coalesce(wemensSadAmountPerHeadCnt_mol, 0) as wemensSadAmountPerHeadCnt_mol, " +
        "	coalesce(wemensSadAmountPerHeadCnt_den, 0) as wemensSadAmountPerHeadCnt_den, " +
        "	coalesce(wemensSalTotalPerGroupCnt_mol, 0) as wemensSalTotalPerGroupCnt_mol, " +
        "	coalesce(wemensSalTotalPerGroupCnt_den, 0) as wemensSalTotalPerGroupCnt_den, " +
        "	coalesce(wemensSadAmountPerGroupCnt_mol, 0) as wemensSadAmountPerGroupCnt_mol, " +
        "	coalesce(wemensSadAmountPerGroupCnt_den, 0) as wemensSadAmountPerGroupCnt_den, " +
		"	coalesce(otherHeadCntPerSeatCnt_mol, 0) as otherHeadCntPerSeatCnt_mol, " +
		"	coalesce(otherHeadCntPerSeatCnt_den, 0) as otherHeadCntPerSeatCnt_den, " +
		"	coalesce(otherSalTotalPerHeadCnt_mol, 0) as otherSalTotalPerHeadCnt_mol, " +
		"	coalesce(otherSalTotalPerHeadCnt_den, 0) as otherSalTotalPerHeadCnt_den, " +
		"	coalesce(otherSadAmountPerHeadCnt_mol, 0) as otherSadAmountPerHeadCnt_mol, " +
		"	coalesce(otherSadAmountPerHeadCnt_den, 0) as otherSadAmountPerHeadCnt_den, " +
		"	coalesce(otherSalTotalPerGroupCnt_mol, 0) as otherSalTotalPerGroupCnt_mol, " +
		"	coalesce(otherSalTotalPerGroupCnt_den, 0) as otherSalTotalPerGroupCnt_den, " +
		"	coalesce(otherSadAmountPerGroupCnt_mol, 0) as otherSadAmountPerGroupCnt_mol, " +
		"	coalesce(otherSadAmountPerGroupCnt_den, 0) as otherSadAmountPerGroupCnt_den, " +
		"	coalesce(allsSrFirstUnitTotal_mol, 0) as allsSrFirstUnitTotal_mol, " +
		"	coalesce(allsSrFirstUnitTotal_den, 0) as allsSrFirstUnitTotal_den, " +
		"	coalesce(allsSrFirstUnitAmount_mol, 0) as allsSrFirstUnitAmount_mol, " +
		"	coalesce(allsSrFirstUnitAmount_den, 0) as allsSrFirstUnitAmount_den, " +
		"	coalesce(allsSrRepeaterUnitTotal_mol, 0) as allsSrRepeaterUnitTotal_mol, " +
		"	coalesce(allsSrRepeaterUnitTotal_den, 0) as allsSrRepeaterUnitTotal_den, " +
		"	coalesce(allsSrRepeaterUnitAmount_mol, 0) as allsSrRepeaterUnitAmount_mol, " +
		"	coalesce(allsSrRepeaterUnitAmount_den, 0) as allsSrRepeaterUnitAmount_den, " +
		"	coalesce(mensSrFirstUnitTotal_mol, 0) as mensSrFirstUnitTotal_mol, " +
		"	coalesce(mensSrFirstUnitTotal_den, 0) as mensSrFirstUnitTotal_den, " +
		"	coalesce(mensSrFirstUnitAmount_mol, 0) as mensSrFirstUnitAmount_mol, " +
		"	coalesce(mensSrFirstUnitAmount_den, 0) as mensSrFirstUnitAmount_den, " +
		"	coalesce(mensSrRepeaterUnitTotal_mol, 0) as mensSrRepeaterUnitTotal_mol, " +
		"	coalesce(mensSrRepeaterUnitTotal_den, 0) as mensSrRepeaterUnitTotal_den, " +
		"	coalesce(mensSrRepeaterUnitAmount_mol, 0) as mensSrRepeaterUnitAmount_mol, " +
		"	coalesce(mensSrRepeaterUnitAmount_den, 0) as mensSrRepeaterUnitAmount_den, " +
		"	coalesce(wemensSrFirstUnitTotal_mol, 0) as wemensSrFirstUnitTotal_mol, " +
		"	coalesce(wemensSrFirstUnitTotal_den, 0) as wemensSrFirstUnitTotal_den, " +
		"	coalesce(wemensSrFirstUnitAmount_mol, 0) as wemensSrFirstUnitAmount_mol, " +
		"	coalesce(wemensSrFirstUnitAmount_den, 0) as wemensSrFirstUnitAmount_den, " +
		"	coalesce(wemensSrRepeaterUnitTotal_mol, 0) as wemensSrRepeaterUnitTotal_mol, " +
		"	coalesce(wemensSrRepeaterUnitTotal_den, 0) as wemensSrRepeaterUnitTotal_den, " +
		"	coalesce(wemensSrRepeaterUnitAmount_mol, 0) as wemensSrRepeaterUnitAmount_mol, " +
		"	coalesce(wemensSrRepeaterUnitAmount_den, 0) as wemensSrRepeaterUnitAmount_den, " +
		"	coalesce(otherSrFirstUnitTotal_mol, 0) as otherSrFirstUnitTotal_mol, " +
		"	coalesce(otherSrFirstUnitTotal_den, 0) as otherSrFirstUnitTotal_den, " +
		"	coalesce(otherSrFirstUnitAmount_mol, 0) as otherSrFirstUnitAmount_mol, " +
		"	coalesce(otherSrFirstUnitAmount_den, 0) as otherSrFirstUnitAmount_den, " +
		"	coalesce(otherSrRepeaterUnitTotal_mol, 0) as otherSrRepeaterUnitTotal_mol, " +
		"	coalesce(otherSrRepeaterUnitTotal_den, 0) as otherSrRepeaterUnitTotal_den, " +
		"	coalesce(otherSrRepeaterUnitAmount_mol, 0) as otherSrRepeaterUnitAmount_mol, " +
		"	coalesce(otherSrRepeaterUnitAmount_den, 0) as otherSrRepeaterUnitAmount_den " +
		"FROM (" +
		"" +
		"" +
		"" +
// 性別に関係しない 全データ
		"	SELECT " +
		"		mensSal.company_cd, " +
		"		mensSal.office_cd, " +
		"		mensSal.openDate, " +
		"		scSeatCount, " +
		"		holidayFlg, " +
		"		seatFlg , " +
		"		salFlg, " +
		"		allsSumSalHeadCount," +
		"		allsSumSalTotal," +
		"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srFirstHeadCount ,0) ELSE 0 END as allsSrFirstHeadCount," +
		"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstTotal ,0),1) ELSE 0 END as allsSrFirstTotal," +
		"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srRepeaterHeadCount ,0) ELSE 0 END as allsSrRepeaterHeadCount, " +
		"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterTotal ,0),1) ELSE 0 END as allsSrRepeaterTotal," +
		"		allsHeadCntPerSeatCnt_mol, " +
		"		allsHeadCntPerSeatCnt_den, " +
		"		allsSalTotalPerHeadCnt_mol, " +
		"		allsSalTotalPerHeadCnt_den, " +
		"		allsSadAmountPerHeadCnt_mol, " +
		"		allsSadAmountPerHeadCnt_den, " +
		"		allsSalTotalPerGroupCnt_mol, " +
		"		allsSalTotalPerGroupCnt_den, " +
		"		allsSadAmountPerGroupCnt_mol, " +
		"		allsSadAmountPerGroupCnt_den, " +
		"		srFirstUnitTotal_mol as allsSrFirstUnitTotal_mol, " +
		"		srFirstUnitTotal_den as allsSrFirstUnitTotal_den, " +
		"		srFirstUnitAmount_mol as allsSrFirstUnitAmount_mol, " +
		"		srFirstUnitAmount_den as allsSrFirstUnitAmount_den, " +
		"		srRepeaterUnitTotal_mol as allsSrRepeaterUnitTotal_mol, " +
		"		srRepeaterUnitTotal_den as allsSrRepeaterUnitTotal_den, " +
		"		srRepeaterUnitAmount_mol as allsSrRepeaterUnitAmount_mol, " +
		"		srRepeaterUnitAmount_den as allsSrRepeaterUnitAmount_den " +
		"	FROM ( " +
		"		SELECT " +
		"			sal1.company_cd AS company_cd, " +
		"			sal1.office_cd AS office_cd, " +
		"			sal1.sal_open_date AS openDate," +
		"			sc.sc_seat_count AS scSeatCount,  " +
		"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
		"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
		"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) AS allsSumSalHeadCount,  " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//		"           COALESCE(SUM(sal1.sal_total),0) AS allsSumSalTotal, 	" +
		"           COALESCE(SUM(sal1.sal_sale_proceeds),0) AS allsSumSalTotal, 	" +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as allsHeadCntPerSeatCnt_mol, " +
		"			COALESCE(sc.sc_seat_count,0) as allsHeadCntPerSeatCnt_den, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//		"			COALESCE(SUM(sal1.sal_total),0) as allsSalTotalPerHeadCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_sale_proceeds),0) as allsSalTotalPerHeadCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as allsSalTotalPerHeadCnt_den, " +
		"			COALESCE(SUM(sad.sumSadAmount),0) as allsSadAmountPerHeadCnt_mol, " +
		"           COALESCE(SUM(sal1.sal_head_count_res),0) as allsSadAmountPerHeadCnt_den, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//		"           COALESCE(SUM(sal1.sal_total),0) as allsSalTotalPerGroupCnt_mol, " +
		"           COALESCE(SUM(sal1.sal_sale_proceeds),0) as allsSalTotalPerGroupCnt_mol, " +
		"           COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) as allsSalTotalPerGroupCnt_den, " +
		"           COALESCE(SUM(sad.sumSadAmount),0) as allsSadAmountPerGroupCnt_mol, " +
		"           COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) as allsSadAmountPerGroupCnt_den " +
		"		FROM (  " +
		"			SELECT *," +
		"			case when sal_returned_flg = '" + HmConst.POS_RETURNED_RET + "' then sal_head_count*-1 else sal_head_count end as sal_head_count_res " +
		"			 FROM sales sal " +
		"			WHERE sal.company_cd is not null " +

					"/*IF from_date != null*/and tochar(sal.sal_open_date, 'yyyymmdd') >= /*from_date*/ /*END*/ " +

		"			/*IF companyCd != null*/ and sal.company_cd = /*companyCd*/ /*END*/" +
		"			AND sal.sal_returned_flg in /*salReturnedFlgList*/(aaa)  " +
		"			/*IF officeCd != null*/ AND sal.office_cd = /*officeCd*/ /*END*/" +
		"			and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false) " +
		"			) AS sal1 " +
		"		LEFT JOIN seat_count sc " +
		"		ON (" +
		"			SELECT sc1.sc_seat_count_cd " +
		"			FROM seat_count sc1 " +
		"			WHERE sal1.sal_open_date >= sc1.sc_open_date  " +
		"			and sal1.company_cd = sc1.company_cd " +
		"			and sal1.office_cd = sc1.office_cd " +
		"			/*IF companyCd != null*/ AND sc1.company_cd = /*companyCd*/ /*END*/" +
		"			/*IF officeCd != null*/ AND sc1.office_cd = /*officeCd*/ /*END*/" +
		"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
		"		inner JOIN (  " +
		"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
		"			FROM sales_details sad1  " +
		"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
		"		ON sal1.company_cd = sad.company_cd " +
		"		AND sal1.office_cd = sad.office_cd " +
		"		AND sal1.sal_term_id = sad.sad_term_id 	" +
		"		AND sal1.sales_no = sad.sales_no 	" +
		"		LEFT JOIN (" +
		"			SELECT * FROM holiday  " +
		"			WHERE company_cd is not null " +
		"			/*IF companyCd != null*/ and company_cd = /*companyCd*/ /*END*/" +
		"			AND NOT cancel_flg   " +
		"			/*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/" +
		"			) AS hol " +
		"		ON sal1.company_cd = hol.company_cd and sal1.office_cd = hol.office_cd and tochar(sal1.sal_open_date, 'YYYYMMDD') = tochar( hol.hol_holiday ,'YYYYMMDD' ) 	" +
		"		GROUP BY sal1.company_cd,sal1.office_cd,sal1.sal_open_date,hol.hol_holiday,sc.sc_seat_count 	" +
		"		)as mensSal " +
		"	LEFT OUTER JOIN ( " +
		"		SELECT " +
		"			days.company_cd, " +
		"			days.office_cd, " +
		"			days.open_date," +
		"			sum(srFirstHeadCount) AS srFirstHeadCount," +
		"			COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) AS srFirstTotal ," +
		"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
		"			COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) AS srRepeaterTotal , " +
		"			COALESCE(sum(srSalFirstTotal),0) as srFirstUnitTotal_mol, " +
		"			COALESCE(SUM(srFirstHeadCount),0) as srFirstUnitTotal_den, " +
		"			COALESCE(sum(firstAmount),0) as srFirstUnitAmount_mol, " +
		"			COALESCE(SUM(srFirstHeadCount),0) as srFirstUnitAmount_den, " +
		"			COALESCE(sum(srSalRepeaterTotal),0) as srRepeaterUnitTotal_mol, " +
		"			COALESCE(SUM(srRepeaterHeadCount),0) as srRepeaterUnitTotal_den, " +
		"			COALESCE(sum(repeaterAmount),0) as srRepeaterUnitAmount_mol, " +
		"			COALESCE(SUM(srRepeaterHeadCount),0) as srRepeaterUnitAmount_den " +
		"		FROM( " +
		"			SELECT " +
		"				sal.company_cd, " +
		"				sal.office_cd, " +
		"				sal.sales_no, " +
		"				sal.sal_open_date AS open_date, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_sale_proceeds else 0 end),0) AS srSalFirstTotal," +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_sale_proceeds end),0) AS srSalRepeaterTotal,  " +
		"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, " +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count_res,0) ELSE 0 END),0) AS srFirstHeadCount, " +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count_res,0) END),0) AS srRepeaterHeadCount " +
		"			FROM ( " +
		"				SELECT " +
		"					sal1.*," +
		"					case when sal1.sal_kaiin_no is not null and sal_office_visit_cnt > 1 then false else true end as first_visit_flg, " +
		"					case when sal_returned_flg = '" + HmConst.POS_RETURNED_RET + "' then sal_head_count*-1 else sal_head_count end as sal_head_count_res " +
		"				FROM sales sal1 " +
		"				WHERE sal1.company_cd is not null " +

						"/*IF from_date != null*/and tochar(sal1.sal_open_date, 'yyyymmdd') >= /*from_date*/ /*END*/ " +

		"				/*IF companyCd != null*/ and sal1.company_cd = /*companyCd*/ /*END*/" +
		"				AND sal1.sal_returned_flg in /*salReturnedFlgList*/(aaa) " +
		"				/*IF officeCd != null*/ AND sal1.office_cd = /*officeCd*/ /*END*/" +
		"				and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false) " +
		"				AND EXISTS ( " +
		"					SELECT * " +
		"					FROM tenpo_group_mapping tgm " +
		"					WHERE tgm.company_cd is not null " +
		"					/*IF companyCd != null*/ and tgm.company_cd = /*companyCd*/ /*END*/" +
		"					AND tgm.office_cd = sal1.office_cd )  )sal  " +
		"				inner JOIN ( " +
		"					SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
		"					FROM sales_details " +
		"					GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad  " +
		"				ON sad.company_cd = sal.company_cd  " +
		"				AND sad.sad_term_id = sal.sal_term_id " +
		"				AND sad.office_cd = sal.office_cd " +
		"				AND sad.sales_no = sal.sales_no " +
		"				AND sad.sad_open_date = sal.sal_open_date  " +
		"				AND sad.sales_no = sal.sales_no " +
		"				GROUP BY sal.company_cd,sal.office_cd,sal.sal_open_date,sal.sales_no	)as days " +
		"			GROUP BY company_cd,office_cd,open_date )as mensSad " +
		"		ON mensSal.company_cd = menssad.company_cd and mensSal.office_cd = menssad.office_cd and mensSal.openDate = menssad.open_date) AS alls " +
		"" +
		"" +
		"" +
// 性別が男性のデータ
		"LEFT OUTER JOIN (" +
		"	SELECT" +
		"		mensSal.company_cd, " +
		"		mensSal.office_cd, " +
		"		mensSal.openDate, " +
		"		mensSumSalHeadCount, " +
		"		mensSumSalTotal, " +
		"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srFirstHeadCount ,0) ELSE 0 END as mensSrFirstHeadCount, " +
		"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstTotal ,0) ,1)ELSE 0 END as mensSrFirstTotal, " +
		"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srRepeaterHeadCount ,0) ELSE 0 END as mensSrRepeaterHeadCount, " +
		"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)ELSE 0 END as mensSrRepeaterTotal, " +
		"		mensHeadCntPerSeatCnt_mol, " +
		"		mensHeadCntPerSeatCnt_den, " +
		"		mensSalTotalPerHeadCnt_mol, " +
		"		mensSalTotalPerHeadCnt_den, " +
		"		mensSadAmountPerHeadCnt_mol, " +
		"		mensSadAmountPerHeadCnt_den, " +
		"		mensSalTotalPerGroupCnt_mol, " +
		"		mensSalTotalPerGroupCnt_den, " +
		"		mensSadAmountPerGroupCnt_mol, " +
		"		mensSadAmountPerGroupCnt_den, " +
		"		srFirstUnitTotal_mol as mensSrFirstUnitTotal_mol, " +
		"		srFirstUnitTotal_den as mensSrFirstUnitTotal_den, " +
		"		srFirstUnitAmount_mol as mensSrFirstUnitAmount_mol, " +
		"		srFirstUnitAmount_den as mensSrFirstUnitAmount_den, " +
		"		srRepeaterUnitTotal_mol as mensSrRepeaterUnitTotal_mol, " +
		"		srRepeaterUnitTotal_den as mensSrRepeaterUnitTotal_den, " +
		"		srRepeaterUnitAmount_mol as mensSrRepeaterUnitAmount_mol, " +
		"		srRepeaterUnitAmount_den as mensSrRepeaterUnitAmount_den" +
		"	FROM ( " +
		"		SELECT " +
		"			sal1.company_cd AS company_cd, " +
		"			sal1.office_cd AS office_cd, " +
		"			sal1.sal_open_date AS openDate, " +
		"			sc.sc_seat_count AS scSeatCount, " +
		"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
		"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
		"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) AS mensSumSalHeadCount, " +
//		"			COALESCE(SUM(sal1.sal_total),0) AS mensSumSalTotal, " +
		"			COALESCE(SUM(sal1.sal_sale_proceeds),0) AS mensSumSalTotal, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as mensHeadCntPerSeatCnt_mol, " +
		"			COALESCE(sc.sc_seat_count,0) as mensHeadCntPerSeatCnt_den, " +
//		"			COALESCE(SUM(sal1.sal_total),0) as mensSalTotalPerHeadCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_sale_proceeds),0) as mensSalTotalPerHeadCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as mensSalTotalPerHeadCnt_den, " +
		"			COALESCE(SUM(sad.sumSadAmount),0) as mensSadAmountPerHeadCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as mensSadAmountPerHeadCnt_den, " +
//		"			COALESCE(SUM(sal1.sal_total),0) as mensSalTotalPerGroupCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_sale_proceeds),0) as mensSalTotalPerGroupCnt_mol, " +
		"			COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) as mensSalTotalPerGroupCnt_den, " +
		"			COALESCE(SUM(sad.sumSadAmount),0) as mensSadAmountPerGroupCnt_mol, " +
		"			COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) as mensSadAmountPerGroupCnt_den " +
		"		FROM ( " +
		"			SELECT *," +
		"			case when sal_returned_flg = '" + HmConst.POS_RETURNED_RET + "' then sal_head_count*-1 else sal_head_count end as sal_head_count_res " +
		"			FROM sales sal " +
		"			WHERE sal.company_cd is not null " +

					"/*IF from_date != null*/and tochar(sal.sal_open_date, 'yyyymmdd') >= /*from_date*/ /*END*/ " +

		"			/*IF companyCd != null*/ AND sal.company_cd = /*companyCd*/ /*END*/" +
		"			AND sal.sal_returned_flg in /*salReturnedFlgList*/(aaa) " +
		"			/*IF officeCd != null*/ AND sal.office_cd = /*officeCd*/ /*END*/" +
		"			and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false) " +
		"			AND sal.sal_consumer_kbn in /*mensCustomerList*/(aaa) ) AS sal1 " +
		"		LEFT JOIN seat_count sc " +
		"		ON ( " +
		"			SELECT sc1.sc_seat_count_cd " +
		"			FROM seat_count sc1 " +
		"			WHERE sal1.sal_open_date >= sc1.sc_open_date " +
		"			and sal1.company_cd = sc1.company_cd " +
		"			and sal1.office_cd = sc1.office_cd " +
		"			/*IF companyCd != null*/ AND sc1.company_cd = /*companyCd*/ /*END*/" +
		"			/*IF officeCd != null*/ AND sc1.office_cd = /*officeCd*/ /*END*/" +
		"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
		"		inner JOIN ( " +
		"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
		"			FROM sales_details sad1 " +
		"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
		"		ON sal1.company_cd = sad.company_cd " +
		"		AND sal1.office_cd = sad.office_cd " +
		"		AND sal1.sal_term_id = sad.sad_term_id " +
		"		AND sal1.sales_no = sad.sales_no " +
		"		LEFT JOIN ( " +
		"			SELECT * FROM holiday " +
		"			WHERE company_cd is not null " +
		"			/*IF companyCd != null*/ and company_cd = /*companyCd*/ /*END*/" +
		"			AND NOT cancel_flg " +
		"			/*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/" +
		"			) AS hol " +
		"		ON sal1.company_cd = hol.company_cd and sal1.office_cd = hol.office_cd and tochar(sal1.sal_open_date, 'YYYYMMDD') = tochar( hol.hol_holiday ,'YYYYMMDD' ) " +
		"		GROUP BY sal1.company_cd,sal1.office_cd,sal1.sal_open_date,hol.hol_holiday,sc.sc_seat_count " +
		"		)as mensSal " +
		"	LEFT OUTER JOIN ( " +
		"		SELECT " +
		"			days.company_cd, " +
		"			days.office_cd, " +
		"			days.open_date, " +
		"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
		"			COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) AS srFirstTotal , " +
		"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
		"			COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) AS srRepeaterTotal , " +
		"			COALESCE(sum(srSalFirstTotal),0) as srFirstUnitTotal_mol, " +
		"			COALESCE(SUM(srFirstHeadCount),0) as srFirstUnitTotal_den, " +
		"			COALESCE(sum(firstAmount),0) as srFirstUnitAmount_mol, " +
		"			COALESCE(SUM(srFirstHeadCount),0) as srFirstUnitAmount_den, " +
		"			COALESCE(sum(srSalRepeaterTotal),0) as srRepeaterUnitTotal_mol, " +
		"			COALESCE(SUM(srRepeaterHeadCount),0) as srRepeaterUnitTotal_den, " +
		"			COALESCE(sum(repeaterAmount),0) as srRepeaterUnitAmount_mol, " +
		"			COALESCE(SUM(srRepeaterHeadCount),0) as srRepeaterUnitAmount_den " +
		"		FROM( " +
		"			SELECT " +
		"				sal.company_cd, " +
		"				sal.office_cd, " +
		"				sal.sales_no, " +
		"				sal.sal_open_date AS open_date, " +
//		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_sale_proceeds else 0 end),0) AS srSalFirstTotal," +
//		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  	" +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_sale_proceeds end),0) AS srSalRepeaterTotal,  	" +
		"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount," +
		"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, 	" +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count_res,0) ELSE 0 END),0) AS srFirstHeadCount, " +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count_res,0) END),0) AS srRepeaterHeadCount " +
		"			FROM ( " +
		"				SELECT 	" +
		"					sal1.*, " +
		"					case when sal1.sal_kaiin_no is not null and sal_office_visit_cnt > 1 then false else true end as first_visit_flg, " +
		"					case when sal_returned_flg = '" + HmConst.POS_RETURNED_RET + "' then sal_head_count*-1 else sal_head_count end as sal_head_count_res " +
		"				FROM sales sal1 " +
		"				WHERE sal1.company_cd is not null " +

						"/*IF from_date != null*/and tochar(sal1.sal_open_date, 'yyyymmdd') >= /*from_date*/ /*END*/ " +

		"				/*IF companyCd != null*/ and sal1.company_cd = /*companyCd*/ /*END*/" +
		"				/*IF officeCd != null*/ AND sal1.office_cd = /*officeCd*/ /*END*/" +
		"				AND sal1.sal_returned_flg in /*salReturnedFlgList*/(aaa) " +
		"				AND sal1.sal_consumer_kbn in /*mensCustomerList*/(aaa) " +
		"				and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false) " +
		"				AND EXISTS ( " +
		"					SELECT * " +
		"					FROM tenpo_group_mapping tgm " +
		"					WHERE tgm.company_cd is not null " +
		"					/*IF companyCd != null*/ and tgm.company_cd = /*companyCd*/ /*END*/" +
		"					AND tgm.office_cd = sal1.office_cd ) " +
		"				)sal " +
		"			inner JOIN ( " +
		"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
		"				FROM sales_details " +
		"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no " +
		"				) as sad " +
		"			on sad.company_cd = sal.company_cd " +
		"			and sad.sad_term_id = sal.sal_term_id " +
		"			and sad.office_cd = sal.office_cd 	" +
		"			and sad.sales_no = sal.sales_no " +
		"			and sad.sad_open_date = sal.sal_open_date " +
		"			and sad.sales_no = sal.sales_no " +
		"			GROUP BY sal.company_cd,sal.office_cd,sal.sal_open_date,sal.sales_no )as days " +
		"	GROUP BY company_cd, office_cd, open_date )as mensSad " +
		"   ON mensSal.company_cd = menssad.company_cd and mensSal.office_cd = menssad.office_cd and mensSal.openDate = menssad.open_date ) as mens " +
		"ON mens.company_cd = alls.company_cd and mens.office_cd = alls.office_cd and mens.openDate = alls.openDate " +
		"" +
		"" +
		"" +
// 性別が女性のデータ
		"LEFT OUTER JOIN (" +
		"	SELECT " +
		"		mensSal.company_cd, " +
		"		mensSal.office_cd, " +
		"		mensSal.openDate, " +
		"		wemensSumSalHeadCount, " +
		"		wemensSumSalTotal," +
		"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srFirstHeadCount ,0) ELSE 0 END as wemensSrFirstHeadCount," +
		"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstTotal ,0),1) ELSE 0 END as wemensSrFirstTotal, " +
		"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srRepeaterHeadCount ,0) ELSE 0 END as wemensSrRepeaterHeadCount," +
		"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)ELSE 0 END as wemensSrRepeaterTotal, " +
		"		wemensHeadCntPerSeatCnt_mol, " +
        "		wemensHeadCntPerSeatCnt_den, " +
        "		wemensSalTotalPerHeadCnt_mol, " +
        "		wemensSalTotalPerHeadCnt_den, " +
        "		wemensSadAmountPerHeadCnt_mol, " +
        "		wemensSadAmountPerHeadCnt_den, " +
        "		wemensSalTotalPerGroupCnt_mol, " +
        "		wemensSalTotalPerGroupCnt_den, " +
        "		wemensSadAmountPerGroupCnt_mol, " +
        "		wemensSadAmountPerGroupCnt_den, " +
		"		srFirstUnitTotal_mol as wemensSrFirstUnitTotal_mol, " +
		"		srFirstUnitTotal_den as wemensSrFirstUnitTotal_den, " +
		"		srFirstUnitAmount_mol as wemensSrFirstUnitAmount_mol, " +
		"		srFirstUnitAmount_den as wemensSrFirstUnitAmount_den, " +
		"		srRepeaterUnitTotal_mol as wemensSrRepeaterUnitTotal_mol, " +
		"		srRepeaterUnitTotal_den as wemensSrRepeaterUnitTotal_den, " +
		"		srRepeaterUnitAmount_mol as wemensSrRepeaterUnitAmount_mol, " +
		"		srRepeaterUnitAmount_den as wemensSrRepeaterUnitAmount_den " +
		"	FROM (" +
		"	 	SELECT " +
		"			sal1.company_cd AS company_cd, " +
		"			sal1.office_cd AS office_cd, " +
		"			sal1.sal_open_date AS openDate, " +
		"			sc.sc_seat_count AS scSeatCount, " +
		"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
		"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
		"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) AS wemensSumSalHeadCount, " +
//		"			COALESCE(SUM(sal1.sal_total),0) AS wemensSumSalTotal, " +
		"			COALESCE(SUM(sal1.sal_sale_proceeds),0) AS wemensSumSalTotal, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as wemensHeadCntPerSeatCnt_mol, " +
        "			COALESCE(sc.sc_seat_count,0) as wemensHeadCntPerSeatCnt_den, " +
//        "			COALESCE(SUM(sal1.sal_total),0) as wemensSalTotalPerHeadCnt_mol, " +
        "			COALESCE(SUM(sal1.sal_sale_proceeds),0) as wemensSalTotalPerHeadCnt_mol, " +
        "			COALESCE(SUM(sal1.sal_head_count_res),0) as wemensSalTotalPerHeadCnt_den, " +
        "			COALESCE(SUM(sad.sumSadAmount),0) as wemensSadAmountPerHeadCnt_mol, " +
        "			COALESCE(SUM(sal1.sal_head_count_res),0) as wemensSadAmountPerHeadCnt_den, " +
//        "			COALESCE(SUM(sal1.sal_total),0) as wemensSalTotalPerGroupCnt_mol, " +
        "			COALESCE(SUM(sal1.sal_sale_proceeds),0) as wemensSalTotalPerGroupCnt_mol, " +
        "			COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) as wemensSalTotalPerGroupCnt_den, " +
        "			COALESCE(SUM(sad.sumSadAmount),0) as wemensSadAmountPerGroupCnt_mol, " +
        "			COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) as wemensSadAmountPerGroupCnt_den " +
		"		FROM ( " +
		"			SELECT *," +
		"			case when sal_returned_flg = '" + HmConst.POS_RETURNED_RET + "' then sal_head_count*-1 else sal_head_count end as sal_head_count_res " +
		" 			FROM sales sal " +
		"			WHERE sal.company_cd is not null " +

					"/*IF from_date != null*/and tochar(sal.sal_open_date, 'yyyymmdd') >= /*from_date*/ /*END*/ " +

		"			/*IF companyCd != null*/ and sal.company_cd = /*companyCd*/ /*END*/" +
		"			AND sal.sal_returned_flg in /*salReturnedFlgList*/(aaa) " +
		"			/*IF officeCd != null*/ AND sal.office_cd = /*officeCd*/ /*END*/" +
		"			and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false) " +
		"			AND sal.sal_consumer_kbn in /*wemensCustomerList*/(aaa) ) AS sal1 " +
		"		LEFT JOIN seat_count sc " +
		"		ON ( " +
		"			SELECT sc1.sc_seat_count_cd " +
		"			FROM seat_count sc1 " +
		"			WHERE sal1.sal_open_date >= sc1.sc_open_date " +
		"			and sal1.company_cd = sc1.company_cd " +
		"			and sal1.office_cd = sc1.office_cd " +
		"			/*IF companyCd != null*/ AND sc1.company_cd = /*companyCd*/ /*END*/" +
		"			/*IF officeCd != null*/ AND sc1.office_cd = /*officeCd*/ /*END*/" +
		"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
		"		inner JOIN ( " +
		"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
		"			FROM sales_details sad1 " +
		"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
		"		ON sal1.company_cd = sad.company_cd " +
		"		AND sal1.office_cd = sad.office_cd 	AND sal1.sal_term_id = sad.sad_term_id 	AND sal1.sales_no = sad.sales_no " +
		"		LEFT JOIN ( " +
		"			SELECT * FROM holiday " +
		"			WHERE company_cd is not null " +
		"			/*IF companyCd != null*/ and company_cd = /*companyCd*/ /*END*/" +
		"			AND NOT cancel_flg " +
		"			/*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/" +
		"			) AS hol " +
		"		ON sal1.company_cd = hol.company_cd and sal1.office_cd = hol.office_cd and tochar(sal1.sal_open_date, 'YYYYMMDD') = tochar( hol.hol_holiday ,'YYYYMMDD' ) " +
		"		GROUP BY sal1.company_cd,sal1.office_cd,sal1.sal_open_date,hol.hol_holiday,sc.sc_seat_count " +
		"		)as mensSal " +
		"	LEFT OUTER JOIN ( " +
		"		SELECT " +
		"			days.company_cd, " +
		"			days.office_cd, " +
		"			days.open_date, " +
		"			sum(srFirstHeadCount) AS srFirstHeadCount," +
		"			COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) AS srFirstTotal ," +
		"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
		"			COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) AS srRepeaterTotal , " +
		"			COALESCE(sum(srSalFirstTotal),0) as srFirstUnitTotal_mol, " +
		"			COALESCE(SUM(srFirstHeadCount),0) as srFirstUnitTotal_den, " +
		"			COALESCE(sum(firstAmount),0) as srFirstUnitAmount_mol, " +
		"			COALESCE(SUM(srFirstHeadCount),0) as srFirstUnitAmount_den, " +
		"			COALESCE(sum(srSalRepeaterTotal),0) as srRepeaterUnitTotal_mol, " +
		"			COALESCE(SUM(srRepeaterHeadCount),0) as srRepeaterUnitTotal_den, " +
		"			COALESCE(sum(repeaterAmount),0) as srRepeaterUnitAmount_mol, " +
		"			COALESCE(SUM(srRepeaterHeadCount),0) as srRepeaterUnitAmount_den " +
		"		FROM( " +
		"			SELECT " +
		"				sal.company_cd, " +
		"				sal.office_cd, " +
		"				sal.sales_no," +
		"				sal.sal_open_date AS open_date," +
//		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_sale_proceeds else 0 end),0) AS srSalFirstTotal," +
//		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal, " +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_sale_proceeds end),0) AS srSalRepeaterTotal, " +
		"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, " +
		"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount," +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count_res,0) ELSE 0 END),0) AS srFirstHeadCount," +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count_res,0) END),0) AS srRepeaterHeadCount " +
		"			FROM ( " +
		"				SELECT " +
		"					sal1.*, " +
		"					case when sal1.sal_kaiin_no is not null and sal_office_visit_cnt > 1 then false else true end as first_visit_flg, " +
		"					case when sal_returned_flg = '" + HmConst.POS_RETURNED_RET + "' then sal_head_count*-1 else sal_head_count end as sal_head_count_res " +
		"				FROM sales sal1 " +
		"				WHERE sal1.company_cd is not null " +

						"/*IF from_date != null*/and tochar(sal1.sal_open_date, 'yyyymmdd') >= /*from_date*/ /*END*/ " +

		"				/*IF companyCd != null*/ and sal1.company_cd = /*companyCd*/ /*END*/" +
		"				/*IF officeCd != null*/ AND sal1.office_cd = /*officeCd*/ /*END*/" +
		"				AND sal1.sal_returned_flg in /*salReturnedFlgList*/(aaa) " +
		"				AND sal1.sal_consumer_kbn in /*wemensCustomerList*/(aaa)   " +
		"				and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false) " +
		"				AND EXISTS (   	" +
		"					SELECT *   	" +
		"					FROM tenpo_group_mapping tgm   	" +
		"					WHERE tgm.company_cd is not null " +
		"					/*IF companyCd != null*/ and tgm.company_cd = /*companyCd*/ /*END*/" +
		"					AND tgm.office_cd = sal1.office_cd )  " +
		"				)sal  " +
		"			inner JOIN (  	" +
		"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
		"				FROM sales_details  " +
		"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad " +
		"			ON sad.company_cd = sal.company_cd  " +
		"			AND sad.sad_term_id = sal.sal_term_id " +
		"			AND sad.office_cd = sal.office_cd " +
		"			AND sad.sales_no = sal.sales_no " +
		"			AND sad.sad_open_date = sal.sal_open_date " +
		"			AND sad.sales_no = sal.sales_no " +
		"			GROUP BY sal.company_cd,sal.office_cd,sal.sal_open_date,sal.sales_no )as days	" +
		"		GROUP BY company_cd,office_cd,open_date )as mensSad " +
		"	ON mensSal.company_cd = menssad.company_cd and mensSal.office_cd = menssad.office_cd and mensSal.openDate = menssad.open_date) AS wemens " +
		"ON alls.company_cd = wemens.company_cd and alls.office_cd = wemens.office_cd and alls.openDate = wemens.openDate " +
		"" +
		"" +
		"" +
// 性別が 男性、女性以外 のデータ
// 社販は性別判定できないためこちらに該当する。(顧客ではないため顧客データが存在しない sal_consumer_kbn は NULL)
// また、社販は常に「新規」として扱われる。(sal_office_visit_cnt は常に 0)
		"LEFT OUTER JOIN (" +
		"	SELECT " +
		"		mensSal.company_cd, " +
		"		mensSal.office_cd, " +
		"		mensSal.openDate, " +
		"		otherSumSalHeadCount, " +
		"		otherSumSalTotal, " +
		"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srFirstHeadCount ,0) ELSE 0 END as otherSrFirstHeadCount, " +
		"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstTotal ,0),1) ELSE 0 END as otherSrFirstTotal," +
		"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srRepeaterHeadCount ,0) ELSE 0 END as otherSrRepeaterHeadCount, 	" +
		"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterTotal ,0),1) ELSE 0 END as otherSrRepeaterTotal, 	" +
		"		otherHeadCntPerSeatCnt_mol, " +
		"		otherHeadCntPerSeatCnt_den, " +
		"		otherSalTotalPerHeadCnt_mol, " +
		"		otherSalTotalPerHeadCnt_den, " +
		"		otherSadAmountPerHeadCnt_mol, " +
		"		otherSadAmountPerHeadCnt_den, " +
		"		otherSalTotalPerGroupCnt_mol, " +
		"		otherSalTotalPerGroupCnt_den, " +
		"		otherSadAmountPerGroupCnt_mol, " +
		"		otherSadAmountPerGroupCnt_den, " +
		"		srFirstUnitTotal_mol as otherSrFirstUnitTotal_mol, " +
		"		srFirstUnitTotal_den as otherSrFirstUnitTotal_den, " +
		"		srFirstUnitAmount_mol as otherSrFirstUnitAmount_mol, " +
		"		srFirstUnitAmount_den as otherSrFirstUnitAmount_den, " +
		"		srRepeaterUnitTotal_mol as otherSrRepeaterUnitTotal_mol, " +
		"		srRepeaterUnitTotal_den as otherSrRepeaterUnitTotal_den, " +
		"		srRepeaterUnitAmount_mol as otherSrRepeaterUnitAmount_mol, " +
		"		srRepeaterUnitAmount_den as otherSrRepeaterUnitAmount_den " +
		"	FROM (" +
		"	 	SELECT " +
		"			sal1.company_cd AS company_cd, " +
		"			sal1.office_cd AS office_cd, " +
		"			sal1.sal_open_date AS openDate," +
		"			sc.sc_seat_count AS scSeatCount,  " +
		"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
		"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
		"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) AS otherSumSalHeadCount,  " +
//		"			COALESCE(SUM(sal1.sal_total),0) AS otherSumSalTotal, 	" +
		"			COALESCE(SUM(sal1.sal_sale_proceeds),0) AS otherSumSalTotal, 	" +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as otherHeadCntPerSeatCnt_mol, " +
		"			COALESCE(sc.sc_seat_count,0) as otherHeadCntPerSeatCnt_den, " +
//		"			COALESCE(SUM(sal1.sal_total),0) as otherSalTotalPerHeadCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_sale_proceeds),0) as otherSalTotalPerHeadCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as otherSalTotalPerHeadCnt_den, " +
		"			COALESCE(SUM(sad.sumSadAmount),0) as otherSadAmountPerHeadCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_head_count_res),0) as otherSadAmountPerHeadCnt_den, " +
//		"			COALESCE(SUM(sal1.sal_total),0) as otherSalTotalPerGroupCnt_mol, " +
		"			COALESCE(SUM(sal1.sal_sale_proceeds),0) as otherSalTotalPerGroupCnt_mol, " +
		"			COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) as otherSalTotalPerGroupCnt_den, " +
		"			COALESCE(SUM(sad.sumSadAmount),0) as otherSadAmountPerGroupCnt_mol, " +
		"			COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) as otherSadAmountPerGroupCnt_den " +
		"		FROM (" +
		"			SELECT *," +
		"			case when sal_returned_flg = '" + HmConst.POS_RETURNED_RET + "' then sal_head_count*-1 else sal_head_count end as sal_head_count_res " +
		" 			FROM sales sal " +
		"			WHERE sal.company_cd is not null " +

					"/*IF from_date != null*/and tochar(sal.sal_open_date, 'yyyymmdd') >= /*from_date*/ /*END*/ " +

		"			/*IF companyCd != null*/ and sal.company_cd = /*companyCd*/ /*END*/" +
		"			AND sal.sal_returned_flg in /*salReturnedFlgList*/(aaa) " +
		"			/*IF officeCd != null*/ AND sal.office_cd = /*officeCd*/ /*END*/" +
		"			and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false) " +
		"			AND (sal.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal.sal_consumer_kbn IS NULL )) AS sal1 	" +
		"		LEFT JOIN seat_count sc " +
		"		ON (" +
		"			SELECT sc1.sc_seat_count_cd  " +
		"			FROM seat_count sc1  " +
		"			WHERE sal1.sal_open_date >= sc1.sc_open_date  " +
		"			and sal1.company_cd = sc1.company_cd " +
		"			and sal1.office_cd = sc1.office_cd " +
		"			/*IF companyCd != null*/ AND sc1.company_cd = /*companyCd*/ /*END*/" +
		"			/*IF officeCd != null*/ AND sc1.office_cd = /*officeCd*/ /*END*/" +
		"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
		"		inner JOIN (" +
		"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
		"			FROM sales_details sad1 " +
		"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
		"		ON sal1.company_cd = sad.company_cd " +
		"		AND sal1.office_cd = sad.office_cd 	" +
		"		AND sal1.sal_term_id = sad.sad_term_id 	" +
		"		AND sal1.sales_no = sad.sales_no " +
		"		LEFT JOIN ( " +
		"			SELECT * FROM holiday " +
		"			WHERE company_cd is not null " +
		"			/*IF companyCd != null*/ and company_cd = /*companyCd*/ /*END*/" +
		"			AND NOT cancel_flg " +
		"			/*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/" +
		"			) AS hol " +
		"		ON sal1.company_cd = hol.company_cd and sal1.office_cd = hol.office_cd and tochar(sal1.sal_open_date, 'YYYYMMDD') = tochar( hol.hol_holiday ,'YYYYMMDD' ) " +
		"		GROUP BY sal1.company_cd,sal1.office_cd,sal1.sal_open_date,hol.hol_holiday,sc.sc_seat_count " +
		"		)as mensSal " +
		"	LEFT OUTER JOIN ( " +
		"		SELECT " +
		"			days.company_cd, " +
		"			days.office_cd, " +
		"			days.open_date," +
		"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
		"			COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) AS srFirstTotal ,  " +
		"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
		"			COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) AS srRepeaterTotal , " +
		"			COALESCE(sum(srSalFirstTotal),0) as srFirstUnitTotal_mol, " +
		"			COALESCE(SUM(srFirstHeadCount),0) as srFirstUnitTotal_den, " +
		"			COALESCE(sum(firstAmount),0) as srFirstUnitAmount_mol, " +
		"			COALESCE(SUM(srFirstHeadCount),0) as srFirstUnitAmount_den, " +
		"			COALESCE(sum(srSalRepeaterTotal),0) as srRepeaterUnitTotal_mol, " +
		"			COALESCE(SUM(srRepeaterHeadCount),0) as srRepeaterUnitTotal_den, " +
		"			COALESCE(sum(repeaterAmount),0) as srRepeaterUnitAmount_mol, " +
		"			COALESCE(SUM(srRepeaterHeadCount),0) as srRepeaterUnitAmount_den " +
		"		FROM( " +
		"			SELECT  " +
		"				sal.company_cd, " +
		"				sal.office_cd, " +
		"				sal.sales_no, " +
		"				sal.sal_open_date AS open_date, " +
//		"			 	COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
		"			 	COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_sale_proceeds else 0 end),0) AS srSalFirstTotal," +
//		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_sale_proceeds end),0) AS srSalRepeaterTotal,  " +
		"			 	COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, " +
		"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount,  " +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count_res,0) ELSE 0 END),0) AS srFirstHeadCount, " +
		"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count_res,0) END),0) AS srRepeaterHeadCount " +
		"			FROM ( " +
		"				SELECT " +
		"					sal1.*, " +
		"					case when sal1.sal_kaiin_no is not null and sal_office_visit_cnt > 1 then false else true end as first_visit_flg, " +
		"					case when sal_returned_flg = '" + HmConst.POS_RETURNED_RET + "' then sal_head_count*-1 else sal_head_count end as sal_head_count_res " +
		"				FROM sales sal1 " +
		"				WHERE sal1.company_cd is not null " +

						"/*IF from_date != null*/and tochar(sal1.sal_open_date, 'yyyymmdd') >= /*from_date*/ /*END*/ " +

		"				/*IF companyCd != null*/ and sal1.company_cd = /*companyCd*/ /*END*/" +
		"				/*IF officeCd != null*/ AND sal1.office_cd = /*officeCd*/ /*END*/" +
		"				AND sal1.sal_returned_flg in /*salReturnedFlgList*/(aaa) " +
		"				AND ( sal1.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal1.sal_consumer_kbn IS NULL )   " +
		"				and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false) " +
		"				AND EXISTS ( " +
		"				  	SELECT * " +
		"					FROM tenpo_group_mapping tgm " +
		"					WHERE tgm.company_cd is not null " +
		"					/*IF companyCd != null*/ and tgm.company_cd = /*companyCd*/ /*END*/" +
		"					AND tgm.office_cd = sal1.office_cd )  )sal " +
		"			inner JOIN ( " +
		"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
		"				FROM sales_details " +
		"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no  ) as sad " +
		"			ON sad.company_cd = sal.company_cd " +
		"			AND sad.sad_term_id = sal.sal_term_id " +
		"			AND sad.office_cd = sal.office_cd " +
		"			AND sad.sales_no = sal.sales_no " +
		"			AND sad.sad_open_date = sal.sal_open_date " +
		"			AND sad.sales_no = sal.sales_no " +
		"			GROUP BY sal.company_cd,sal.office_cd,sal.sal_open_date,sal.sales_no	)as days " +
		"		GROUP BY days.company_cd,days.office_cd,days.open_date )as mensSad " +
		"	ON mensSal.company_cd = menssad.company_cd and mensSal.office_cd = menssad.office_cd and mensSal.openDate = menssad.open_date) AS other " +
		"ON alls.company_cd = other.company_cd and alls.office_cd = other.office_cd and alls.openDate = other.openDate ";


	/**
	 * 集計データ登録
	 *
	 * @return
	 */
	@Sql(
			"insert into sales_trend_total ( " +
                "company_cd, " +
                "office_cd, " +
                "open_date, " +
                "mens_sum_sal_head_count, " +
                "mens_sum_sal_total, " +
                "mens_sr_first_head_count, " +
                "mens_sr_first_total, " +
                "mens_sr_repeater_head_count, " +
                "mens_sr_repeater_total, " +
                "wemens_sum_sal_head_count, " +
                "wemens_sum_sal_total, " +
                "wemens_sr_first_head_count, " +
                "wemens_sr_first_total, " +
                "wemens_sr_repeater_head_count, " +
                "wemens_sr_repeater_total, " +
                "other_sum_sal_head_count, " +
                "other_sum_sal_total, " +
                "other_sr_first_head_count, " +
                "other_sr_first_total, " +
                "other_sr_repeater_head_count, " +
                "other_sr_repeater_total, " +
                "alls_sum_sal_head_count, " +
                "alls_sum_sal_total, " +
                "alls_sr_first_head_count, " +
                "alls_sr_first_total, " +
                "alls_sr_repeater_head_count, " +
                "alls_sr_repeater_total, " +
                "alls_head_cnt_per_seat_cnt_mol, " +
                "alls_head_cnt_per_seat_cnt_den, " +
                "alls_sal_total_per_head_cnt_mol, " +
                "alls_sal_total_per_head_cnt_den, " +
                "alls_sad_amount_per_head_cnt_mol, " +
                "alls_sad_amount_per_head_cnt_den, " +
                "alls_sal_total_per_group_cnt_mol, " +
                "alls_sal_total_per_group_cnt_den, " +
                "alls_sad_amount_per_group_cnt_mol, " +
                "alls_sad_amount_per_group_cnt_den, " +
                "mens_head_cnt_per_seat_cnt_mol, " +
                "mens_head_cnt_per_seat_cnt_den, " +
                "mens_sal_total_per_head_cnt_mol, " +
                "mens_sal_total_per_head_cnt_den, " +
                "mens_sad_amount_per_head_cnt_mol, " +
                "mens_sad_amount_per_head_cnt_den, " +
                "mens_sal_total_per_group_cnt_mol, " +
                "mens_sal_total_per_group_cnt_den, " +
                "mens_sad_amount_per_group_cnt_mol, " +
                "mens_sad_amount_per_group_cnt_den, " +
                "wemens_head_cnt_per_seat_cnt_mol, " +
                "wemens_head_cnt_per_seat_cnt_den, " +
                "wemens_sal_total_per_head_cnt_mol, " +
                "wemens_sal_total_per_head_cnt_den, " +
                "wemens_sad_amount_per_head_cnt_mol, " +
                "wemens_sad_amount_per_head_cnt_den, " +
                "wemens_sal_total_per_group_cnt_mol, " +
                "wemens_sal_total_per_group_cnt_den, " +
                "wemens_sad_amount_per_group_cnt_mol, " +
                "wemens_sad_amount_per_group_cnt_den, " +
                "other_head_cnt_per_seat_cnt_mol, " +
                "other_head_cnt_per_seat_cnt_den, " +
                "other_sal_total_per_head_cnt_mol, " +
                "other_sal_total_per_head_cnt_den, " +
                "other_sad_amount_per_head_cnt_mol, " +
                "other_sad_amount_per_head_cnt_den, " +
                "other_sal_total_per_group_cnt_mol, " +
                "other_sal_total_per_group_cnt_den, " +
                "other_sad_amount_per_group_cnt_mol, " +
                "other_sad_amount_per_group_cnt_den, " +
                "alls_sr_first_unit_total_mol, " +
                "alls_sr_first_unit_total_den, " +
                "alls_sr_first_unit_amount_mol, " +
                "alls_sr_first_unit_amount_den, " +
                "alls_sr_repeater_unit_total_mol, " +
                "alls_sr_repeater_unit_total_den, " +
                "alls_sr_repeater_unit_amount_mol, " +
                "alls_sr_repeater_unit_amount_den, " +
                "mens_sr_first_unit_total_mol, " +
                "mens_sr_first_unit_total_den, " +
                "mens_sr_first_unit_amount_mol, " +
                "mens_sr_first_unit_amount_den, " +
                "mens_sr_repeater_unit_total_mol, " +
                "mens_sr_repeater_unit_total_den, " +
                "mens_sr_repeater_unit_amount_mol, " +
                "mens_sr_repeater_unit_amount_den, " +
                "wemens_sr_first_unit_total_mol, " +
                "wemens_sr_first_unit_total_den, " +
                "wemens_sr_first_unit_amount_mol, " +
                "wemens_sr_first_unit_amount_den, " +
                "wemens_sr_repeater_unit_total_mol, " +
                "wemens_sr_repeater_unit_total_den, " +
                "wemens_sr_repeater_unit_amount_mol, " +
                "wemens_sr_repeater_unit_amount_den, " +
                "other_sr_first_unit_total_mol, " +
                "other_sr_first_unit_total_den, " +
                "other_sr_first_unit_amount_mol, " +
                "other_sr_first_unit_amount_den, " +
                "other_sr_repeater_unit_total_mol, " +
                "other_sr_repeater_unit_total_den, " +
                "other_sr_repeater_unit_amount_mol, " +
                "other_sr_repeater_unit_amount_den " +
                ") " +
			"select * from hmma02200SalesTrendTmp as qst" +
			" where " +
            "not exists (select 1 from sales_trend_total stt " +
            "where " +
            "qst.company_cd = stt.company_cd " +
            "and qst.office_cd = stt.office_cd " +
            "and qst.opendate = stt.open_date) "
			)
	@Arguments( { "targetDateStr", "companyCd", "officeCd", "mensCustomerList","wemensCustomerList","otherCustomerList","salReturnedFlgList", "from_date"})
	public int insertTotal( String targetDateStr, Integer companyCd, Integer officeCd ,
			String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList, String[] salReturnedFlgList, String from_date);


	/**
	 * 集計データ更新
	 * 回転数を出すための席数は加算せずに更新、更新データが無ければ前回の座席数を使う
	 *
	 * @return
	 */
	@Sql(
            "update sales_trend_total as target_total " +
            	"set " +
                "mens_sum_sal_head_count = coalesce(mens_sum_sal_head_count, 0) + coalesce(qst.menssumsalheadcount, 0), " +
                "mens_sum_sal_total = coalesce(mens_sum_sal_total, 0) + coalesce(qst.menssumsaltotal, 0), " +
                "mens_sr_first_head_count = coalesce(mens_sr_first_head_count, 0) + coalesce(qst.menssrfirstheadcount, 0), " +
                "mens_sr_first_total = coalesce(mens_sr_first_total, 0) + coalesce(qst.menssrfirsttotal, 0), " +
                "mens_sr_repeater_head_count = coalesce(mens_sr_repeater_head_count, 0) + coalesce(qst.menssrrepeaterheadcount, 0), " +
                "mens_sr_repeater_total = coalesce(mens_sr_repeater_total, 0) + coalesce(qst.menssrrepeatertotal, 0), " +
                "wemens_sum_sal_head_count = coalesce(wemens_sum_sal_head_count, 0) + coalesce(qst.wemenssumsalheadcount, 0), " +
                "wemens_sum_sal_total = coalesce(wemens_sum_sal_total, 0) + coalesce(qst.wemenssumsaltotal, 0), " +
                "wemens_sr_first_head_count = coalesce(wemens_sr_first_head_count, 0) + coalesce(qst.wemenssrfirstheadcount, 0), " +
                "wemens_sr_first_total = coalesce(wemens_sr_first_total, 0) + coalesce(qst.wemenssrfirsttotal, 0), " +
                "wemens_sr_repeater_head_count = coalesce(wemens_sr_repeater_head_count, 0) + coalesce(qst.wemenssrrepeaterheadcount, 0), " +
                "wemens_sr_repeater_total = coalesce(wemens_sr_repeater_total, 0) + coalesce(qst.wemenssrrepeatertotal, 0), " +
                "other_sum_sal_head_count = coalesce(other_sum_sal_head_count, 0) + coalesce(qst.othersumsalheadcount, 0), " +
                "other_sum_sal_total = coalesce(other_sum_sal_total, 0) + coalesce(qst.othersumsaltotal, 0), " +
                "other_sr_first_head_count = coalesce(other_sr_first_head_count, 0) + coalesce(qst.othersrfirstheadcount, 0), " +
                "other_sr_first_total = coalesce(other_sr_first_total, 0) + coalesce(qst.othersrfirsttotal, 0), " +
                "other_sr_repeater_head_count = coalesce(other_sr_repeater_head_count, 0) + coalesce(qst.othersrrepeaterheadcount, 0), " +
                "other_sr_repeater_total = coalesce(other_sr_repeater_total, 0) + coalesce(qst.othersrrepeatertotal, 0), " +
                "alls_sum_sal_head_count = coalesce(alls_sum_sal_head_count, 0) + coalesce(qst.allssumsalheadcount, 0), " +
                "alls_sum_sal_total = coalesce(alls_sum_sal_total, 0) + coalesce(qst.allssumsaltotal, 0), " +
                "alls_sr_first_head_count = coalesce(alls_sr_first_head_count, 0) + coalesce(qst.allssrfirstheadcount, 0), " +
                "alls_sr_first_total = coalesce(alls_sr_first_total, 0) + coalesce(qst.allssrfirsttotal, 0), " +
                "alls_sr_repeater_head_count = coalesce(alls_sr_repeater_head_count, 0) + coalesce(qst.allssrrepeaterheadcount, 0), " +
                "alls_sr_repeater_total = coalesce(alls_sr_repeater_total, 0) + coalesce(qst.allssrrepeatertotal, 0), " +
                "alls_head_cnt_per_seat_cnt_mol = coalesce(alls_head_cnt_per_seat_cnt_mol, 0) + coalesce(qst.allsheadcntperseatcnt_mol, 0), " +
                "alls_head_cnt_per_seat_cnt_den = case when (qst.allsheadcntperseatcnt_den is not null and qst.allsheadcntperseatcnt_den > 0) then coalesce(qst.allsheadcntperseatcnt_den, 0) else alls_head_cnt_per_seat_cnt_den end, " +
                "alls_sal_total_per_head_cnt_mol = coalesce(alls_sal_total_per_head_cnt_mol, 0) + coalesce(qst.allssaltotalperheadcnt_mol, 0), " +
                "alls_sal_total_per_head_cnt_den = coalesce(alls_sal_total_per_head_cnt_den, 0) + coalesce(qst.allssaltotalperheadcnt_den, 0), " +
                "alls_sad_amount_per_head_cnt_mol = coalesce(alls_sad_amount_per_head_cnt_mol, 0) + coalesce(qst.allssadamountperheadcnt_mol, 0), " +
                "alls_sad_amount_per_head_cnt_den = coalesce(alls_sad_amount_per_head_cnt_den, 0) + coalesce(qst.allssadamountperheadcnt_den, 0), " +
                "alls_sal_total_per_group_cnt_mol = coalesce(alls_sal_total_per_group_cnt_mol, 0) + coalesce(qst.allssaltotalpergroupcnt_mol, 0), " +
                "alls_sal_total_per_group_cnt_den = coalesce(alls_sal_total_per_group_cnt_den, 0) + coalesce(qst.allssaltotalpergroupcnt_den, 0), " +
                "alls_sad_amount_per_group_cnt_mol = coalesce(alls_sad_amount_per_group_cnt_mol, 0) + coalesce(qst.allssadamountpergroupcnt_mol, 0), " +
                "alls_sad_amount_per_group_cnt_den = coalesce(alls_sad_amount_per_group_cnt_den, 0) + coalesce(qst.allssadamountpergroupcnt_den, 0), " +
                "mens_head_cnt_per_seat_cnt_mol = coalesce(mens_head_cnt_per_seat_cnt_mol, 0) + coalesce(qst.mensheadcntperseatcnt_mol, 0), " +
                "mens_head_cnt_per_seat_cnt_den = case when (qst.mensheadcntperseatcnt_den is not null and qst.mensheadcntperseatcnt_den > 0) then coalesce(qst.mensheadcntperseatcnt_den, 0) else mens_head_cnt_per_seat_cnt_den end, " +
                "mens_sal_total_per_head_cnt_mol = coalesce(mens_sal_total_per_head_cnt_mol, 0) + coalesce(qst.menssaltotalperheadcnt_mol, 0), " +
                "mens_sal_total_per_head_cnt_den = coalesce(mens_sal_total_per_head_cnt_den, 0) + coalesce(qst.menssaltotalperheadcnt_den, 0), " +
                "mens_sad_amount_per_head_cnt_mol = coalesce(mens_sad_amount_per_head_cnt_mol, 0) + coalesce(qst.menssadamountperheadcnt_mol, 0), " +
                "mens_sad_amount_per_head_cnt_den = coalesce(mens_sad_amount_per_head_cnt_den, 0) + coalesce(qst.menssadamountperheadcnt_den, 0), " +
                "mens_sal_total_per_group_cnt_mol = coalesce(mens_sal_total_per_group_cnt_mol, 0) + coalesce(qst.menssaltotalpergroupcnt_mol, 0), " +
                "mens_sal_total_per_group_cnt_den = coalesce(mens_sal_total_per_group_cnt_den, 0) + coalesce(qst.menssaltotalpergroupcnt_den, 0), " +
                "mens_sad_amount_per_group_cnt_mol = coalesce(mens_sad_amount_per_group_cnt_mol, 0) + coalesce(qst.menssadamountpergroupcnt_mol, 0), " +
                "mens_sad_amount_per_group_cnt_den = coalesce(mens_sad_amount_per_group_cnt_den, 0) + coalesce(qst.menssadamountpergroupcnt_den, 0), " +
                "wemens_head_cnt_per_seat_cnt_mol = coalesce(wemens_head_cnt_per_seat_cnt_mol, 0) + coalesce(qst.wemensheadcntperseatcnt_mol, 0), " +
                "wemens_head_cnt_per_seat_cnt_den = case when (qst.wemensheadcntperseatcnt_den is not null and qst.wemensheadcntperseatcnt_den > 0) then coalesce(qst.wemensheadcntperseatcnt_den, 0) else wemens_head_cnt_per_seat_cnt_den end, " +
                "wemens_sal_total_per_head_cnt_mol = coalesce(wemens_sal_total_per_head_cnt_mol, 0) + coalesce(qst.wemenssaltotalperheadcnt_mol, 0), " +
                "wemens_sal_total_per_head_cnt_den = coalesce(wemens_sal_total_per_head_cnt_den, 0) + coalesce(qst.wemenssaltotalperheadcnt_den, 0), " +
                "wemens_sad_amount_per_head_cnt_mol = coalesce(wemens_sad_amount_per_head_cnt_mol, 0) + coalesce(qst.wemenssadamountperheadcnt_mol, 0), " +
                "wemens_sad_amount_per_head_cnt_den = coalesce(wemens_sad_amount_per_head_cnt_den, 0) + coalesce(qst.wemenssadamountperheadcnt_den, 0), " +
                "wemens_sal_total_per_group_cnt_mol = coalesce(wemens_sal_total_per_group_cnt_mol, 0) + coalesce(qst.wemenssaltotalpergroupcnt_mol, 0), " +
                "wemens_sal_total_per_group_cnt_den = coalesce(wemens_sal_total_per_group_cnt_den, 0) + coalesce(qst.wemenssaltotalpergroupcnt_den, 0), " +
                "wemens_sad_amount_per_group_cnt_mol = coalesce(wemens_sad_amount_per_group_cnt_mol, 0) + coalesce(qst.wemenssadamountpergroupcnt_mol, 0), " +
                "wemens_sad_amount_per_group_cnt_den = coalesce(wemens_sad_amount_per_group_cnt_den, 0) + coalesce(qst.wemenssadamountpergroupcnt_den, 0), " +
                "other_head_cnt_per_seat_cnt_mol = coalesce(other_head_cnt_per_seat_cnt_mol, 0) + coalesce(qst.otherheadcntperseatcnt_mol, 0), " +
                "other_head_cnt_per_seat_cnt_den = case when (qst.otherheadcntperseatcnt_den is not null and qst.otherheadcntperseatcnt_den > 0) then coalesce(qst.otherheadcntperseatcnt_den, 0) else other_head_cnt_per_seat_cnt_den end, " +
                "other_sal_total_per_head_cnt_mol = coalesce(other_sal_total_per_head_cnt_mol, 0) + coalesce(qst.othersaltotalperheadcnt_mol, 0), " +
                "other_sal_total_per_head_cnt_den = coalesce(other_sal_total_per_head_cnt_den, 0) + coalesce(qst.othersaltotalperheadcnt_den, 0), " +
                "other_sad_amount_per_head_cnt_mol = coalesce(other_sad_amount_per_head_cnt_mol, 0) + coalesce(qst.othersadamountperheadcnt_mol, 0), " +
                "other_sad_amount_per_head_cnt_den = coalesce(other_sad_amount_per_head_cnt_den, 0) + coalesce(qst.othersadamountperheadcnt_den, 0), " +
                "other_sal_total_per_group_cnt_mol = coalesce(other_sal_total_per_group_cnt_mol, 0) + coalesce(qst.othersaltotalpergroupcnt_mol, 0), " +
                "other_sal_total_per_group_cnt_den = coalesce(other_sal_total_per_group_cnt_den, 0) + coalesce(qst.othersaltotalpergroupcnt_den, 0), " +
                "other_sad_amount_per_group_cnt_mol = coalesce(other_sad_amount_per_group_cnt_mol, 0) + coalesce(qst.othersadamountpergroupcnt_mol, 0), " +
                "other_sad_amount_per_group_cnt_den = coalesce(other_sad_amount_per_group_cnt_den, 0) + coalesce(qst.othersadamountpergroupcnt_den, 0), " +
                "alls_sr_first_unit_total_mol = coalesce(alls_sr_first_unit_total_mol, 0) + coalesce(qst.allssrfirstunittotal_mol, 0), " +
                "alls_sr_first_unit_total_den = coalesce(alls_sr_first_unit_total_den, 0) + coalesce(qst.allssrfirstunittotal_den, 0), " +
                "alls_sr_first_unit_amount_mol = coalesce(alls_sr_first_unit_amount_mol, 0) + coalesce(qst.allssrfirstunitamount_mol, 0), " +
                "alls_sr_first_unit_amount_den = coalesce(alls_sr_first_unit_amount_den, 0) + coalesce(qst.allssrfirstunitamount_den, 0), " +
                "alls_sr_repeater_unit_total_mol = coalesce(alls_sr_repeater_unit_total_mol, 0) + coalesce(qst.allssrrepeaterunittotal_mol, 0), " +
                "alls_sr_repeater_unit_total_den = coalesce(alls_sr_repeater_unit_total_den, 0) + coalesce(qst.allssrrepeaterunittotal_den, 0), " +
                "alls_sr_repeater_unit_amount_mol = coalesce(alls_sr_repeater_unit_amount_mol, 0) + coalesce(qst.allssrrepeaterunitamount_mol, 0), " +
                "alls_sr_repeater_unit_amount_den = coalesce(alls_sr_repeater_unit_amount_den, 0) + coalesce(qst.allssrrepeaterunitamount_den, 0), " +
                "mens_sr_first_unit_total_mol = coalesce(mens_sr_first_unit_total_mol, 0) + coalesce(qst.menssrfirstunittotal_mol, 0), " +
                "mens_sr_first_unit_total_den = coalesce(mens_sr_first_unit_total_den, 0) + coalesce(qst.menssrfirstunittotal_den, 0), " +
                "mens_sr_first_unit_amount_mol = coalesce(mens_sr_first_unit_amount_mol, 0) + coalesce(qst.menssrfirstunitamount_mol, 0), " +
                "mens_sr_first_unit_amount_den = coalesce(mens_sr_first_unit_amount_den, 0) + coalesce(qst.menssrfirstunitamount_den, 0), " +
                "mens_sr_repeater_unit_total_mol = coalesce(mens_sr_repeater_unit_total_mol, 0) + coalesce(qst.menssrrepeaterunittotal_mol, 0), " +
                "mens_sr_repeater_unit_total_den = coalesce(mens_sr_repeater_unit_total_den, 0) + coalesce(qst.menssrrepeaterunittotal_den, 0), " +
                "mens_sr_repeater_unit_amount_mol = coalesce(mens_sr_repeater_unit_amount_mol, 0) + coalesce(qst.menssrrepeaterunitamount_mol, 0), " +
                "mens_sr_repeater_unit_amount_den = coalesce(mens_sr_repeater_unit_amount_den, 0) + coalesce(qst.menssrrepeaterunitamount_den, 0), " +
                "wemens_sr_first_unit_total_mol = coalesce(wemens_sr_first_unit_total_mol, 0) + coalesce(qst.wemenssrfirstunittotal_mol, 0), " +
                "wemens_sr_first_unit_total_den = coalesce(wemens_sr_first_unit_total_den, 0) + coalesce(qst.wemenssrfirstunittotal_den, 0), " +
                "wemens_sr_first_unit_amount_mol = coalesce(wemens_sr_first_unit_amount_mol, 0) + coalesce(qst.wemenssrfirstunitamount_mol, 0), " +
                "wemens_sr_first_unit_amount_den = coalesce(wemens_sr_first_unit_amount_den, 0) + coalesce(qst.wemenssrfirstunitamount_den, 0), " +
                "wemens_sr_repeater_unit_total_mol = coalesce(wemens_sr_repeater_unit_total_mol, 0) + coalesce(qst.wemenssrrepeaterunittotal_mol, 0), " +
                "wemens_sr_repeater_unit_total_den = coalesce(wemens_sr_repeater_unit_total_den, 0) + coalesce(qst.wemenssrrepeaterunittotal_den, 0), " +
                "wemens_sr_repeater_unit_amount_mol = coalesce(wemens_sr_repeater_unit_amount_mol, 0) + coalesce(qst.wemenssrrepeaterunitamount_mol, 0), " +
                "wemens_sr_repeater_unit_amount_den = coalesce(wemens_sr_repeater_unit_amount_den, 0) + coalesce(qst.wemenssrrepeaterunitamount_den, 0), " +
                "other_sr_first_unit_total_mol = coalesce(other_sr_first_unit_total_mol, 0) + coalesce(qst.othersrfirstunittotal_mol, 0), " +
                "other_sr_first_unit_total_den = coalesce(other_sr_first_unit_total_den, 0) + coalesce(qst.othersrfirstunittotal_den, 0), " +
                "other_sr_first_unit_amount_mol = coalesce(other_sr_first_unit_amount_mol, 0) + coalesce(qst.othersrfirstunitamount_mol, 0), " +
                "other_sr_first_unit_amount_den = coalesce(other_sr_first_unit_amount_den, 0) + coalesce(qst.othersrfirstunitamount_den, 0), " +
                "other_sr_repeater_unit_total_mol = coalesce(other_sr_repeater_unit_total_mol, 0) + coalesce(qst.othersrrepeaterunittotal_mol, 0), " +
                "other_sr_repeater_unit_total_den = coalesce(other_sr_repeater_unit_total_den, 0) + coalesce(qst.othersrrepeaterunittotal_den, 0), " +
                "other_sr_repeater_unit_amount_mol = coalesce(other_sr_repeater_unit_amount_mol, 0) + coalesce(qst.othersrrepeaterunitamount_mol, 0), " +
                "other_sr_repeater_unit_amount_den = coalesce(other_sr_repeater_unit_amount_den, 0) + coalesce(qst.othersrrepeaterunitamount_den, 0) " +
                "from " +
                "hmma02200SalesTrendTmp as qst " +
    			"where target_total.company_cd = /*companyCd*/ " +

				"/*IF from_date != null*/and to_char(target_total.open_date, 'yyyymmdd') >= /*from_date*//*END*/ " +

    			"and target_total.company_cd = qst.company_cd " +
    			"and target_total.office_cd = qst.office_cd " +
    			"and target_total.open_date = qst.opendate " +
                "and exists (select 1 from sales_trend_total stt " +
                "where stt.company_cd = /*companyCd*/ " +
                "and qst.company_cd = stt.company_cd " +
                "and qst.office_cd = stt.office_cd " +
                "and qst.opendate = stt.open_date) "
			)
	@Arguments( { "targetDateStr", "companyCd", "officeCd", "mensCustomerList","wemensCustomerList","otherCustomerList","salReturnedFlgList", "from_date"})
	public int updateTotal( String targetDateStr, Integer companyCd, Integer officeCd ,
			String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList, String[] salReturnedFlgList, String from_date);

	/**
	 * 一時データ作成
	 *
	 * @param targetDateStr
	 * @param companyCd
	 * @param officeCd
	 * @param mensCustomerList
	 * @param wemensCustomerList
	 * @param otherCustomerList
	 * @param salReturnedFlgList
	 * @param from_date
	 */
	@Sql(
		"CREATE TEMPORARY TABLE hmma02200SalesTrendTmp as (" + SELECT_SALES_TREND + ")"
			)
	@Arguments( { "targetDateStr", "companyCd", "officeCd", "mensCustomerList","wemensCustomerList","otherCustomerList","salReturnedFlgList", "from_date"})
	public void createHmma02200SalesTrendTmp( String targetDateStr, Integer companyCd, Integer officeCd ,
			String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList, String[] salReturnedFlgList, String from_date);

	/**
	 * 一時データ
	 * インデックス作成
	 *
	 */
	@Sql("CREATE INDEX idx_hmma02200SalesTrendTmp " +
			"ON hmma02200SalesTrendTmp " +
			"USING btree " +
			"(company_cd, office_cd, opendate) "
	)
	public void createHmma02200SalesTrendTmpIndex();

	/**
	 * 一時データ削除
	 *
	 * @param companyCd
	 * @param officeCd
	 */
	@Sql("DROP TABLE hmma02200SalesTrendTmp ")
	public void deleteHmma02200SalesTrendTmp();



	/**
	 * 合算会計の合算会計の「別に会計」したレコードを削除します。
	 *
	 * @return
	 */
	@Sql(
			"DELETE FROM sales_trend_total stt " +
			"WHERE EXISTS ( " +
				"SELECT 1 FROM ( " +
					"SELECT company_cd, office_cd, sal_open_date " +
					"FROM sales_combine_base " +
					"WHERE sal_sales_trend_total_flg = false " +
					"GROUP BY company_cd, office_cd, sal_open_date) scb " +
				"WHERE stt.company_cd = scb.company_cd " +
				"AND stt.office_cd = scb.office_cd " +
				"AND stt.open_date = scb.sal_open_date); "
			)
	public int deleteBySalesCombineBase();

	/**
	 * 合算会計の合算会計の「別に会計」したレコードを削除します。
	 * (#1976 バッチ用 処理対象を日付で制限)
	 *
	 * @return
	 */
	@Sql(
			"DELETE FROM sales_trend_total stt " +
			"WHERE " +
			"/*IF from_date != null*/to_char(stt.open_date, 'yyyymmdd') >= /*from_date*/ and /*END*/ " +
			"EXISTS ( " +
				"SELECT 1 FROM ( " +
					"SELECT company_cd, office_cd, sal_open_date " +
					"FROM sales_combine_base " +
					"WHERE " +
					"/*IF from_date != null*/to_char(sal_open_date, 'yyyymmdd') >= /*from_date*/ and /*END*/ " +
					"sal_sales_trend_total_flg = false " +
					"GROUP BY company_cd, office_cd, sal_open_date) scb " +
				"WHERE stt.company_cd = scb.company_cd " +
				"AND stt.office_cd = scb.office_cd " +
				"AND stt.open_date = scb.sal_open_date); "
			)
	@Arguments( { "from_date" })
	public int deleteBySalesCombineBaseForBatch(String from_date);
}
