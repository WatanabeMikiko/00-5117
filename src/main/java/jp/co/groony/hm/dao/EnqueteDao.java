/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.EnqueteDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * アンケートテーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=EnqueteDto.class)
public interface EnqueteDao {

	/**
	 * 全件検索
	 * @return
	 */
	public EnqueteDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param enqNo
	 * @return
	 */
	@SqlFile
	@Arguments({"companyCd","enqNo"})
	public EnqueteDto selectById(Integer companyCd, Integer enqNo);

	/**
	 * 削除フラグでアンケート一覧取得
	 * 条件に会社コードを含まないのでバッチ処理以外では使わない
	 */
	@Arguments("enq_delflg")
	public List<EnqueteDto> selectByDelFlg(boolean enqDelFlg);

	/**
	 * アンケート名によるデータ件数取得
	 * @return
	 */
	@Sql("SELECT count(*) FROM enquete WHERE company_cd = /*companyCd*/ AND enq_name = /*enqName*/")
	@Arguments( {"companyCd", "enqName"})
	public int selCntByEnqName(Integer companyCd, String enqName);

	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"enquete " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("enqNo")
	public int insert(EnqueteDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(EnqueteDto dto);

	/**
	 * 削除フラグの更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE enquete SET enq_delflg=/*enqDelFlg*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "enqDelFlg", "updUser"})
	public int updateEnqDelFlg(Integer companyCd, Integer enqNo, boolean enqDelFlg, String updUser);

	/**
	 * 集計ステータスの更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE enquete SET enq_totaling_status=/*enqTotalingStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "enqTotalingStatus", "updUser"})
	public int updateEnqTotalingSts(Integer companyCd, Integer enqNo, String enqTotalingStatus, String updUser);

	/**
	 * 公開終了日時の更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE enquete SET enq_close_datetime=/*enqCloseDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "enqCloseDatetime", "updUser"})
	public int updateEnqCloseDatetime(Integer companyCd, Integer enqNo, Timestamp enqCloseDatetime, String updUser);

	/**
	 * 公開終了日時、無限フラグの更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE enquete SET enq_close_datetime=/*enqCloseDatetime*/, enq_no_term_limit=/*limitFlg*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "enqCloseDatetime", "limitFlg", "updUser"})
	public int updateEnqCloseDatetimeLimitFlg(Integer companyCd, Integer enqNo, Timestamp enqCloseDatetime, boolean limitFlg, String updUser);

	/**
	 * 最終集計日の更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE enquete SET enq_totaling_datetime=/*enqTotalingDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "enqTotalingDatetime", "updUser"})
	public int updateTotalingDatetime(Integer companyCd, Integer enqNo, Timestamp enqTotalingDatetime, String updUser);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(EnqueteDto dto);

	/**
	 * アンケート番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('enquete_enq_no_seq') AS SEQ")
	public Integer getCurrvalEnqNoSeq();

	/**
	 * アンケートフォームの更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE enquete SET enq_open_type=/*enqOpenType*/, enq_send_client=/*enqSendClient*/, enq_back_ground_color=/*enqBackGroundColor*/, enq_char_color=/*enqCharColor*/, enq_boder_color=/*enqBoderColor*/, enq_link_text=/*enqLinkText*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd = /*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "enqOpenType", "enqSendClient", "enqBackGroundColor", "enqCharColor", "enqBoderColor", "enqLinkText", "updUser"})
	public int updateEnqueteForm(Integer companyCd, Integer enqNo, String enqOpenType, String enqSendClient, String enqBackGroundColor, String enqCharColor, String enqBoderColor, String enqLinkText, String updUser);

}
