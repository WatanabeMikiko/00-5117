/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ReplyEnqueteDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * アンケート返答
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReplyEnqueteDto.class)
public interface ReplyEnqueteDao {

	/**
	 * @return
	 */
	public ReplyEnqueteDto[] selectAll();

	/**
	 * @param replyNo
	 * @return
	 */
	@SqlFile
	@Arguments({"companyCd", "replyNo"})
	public ReplyEnqueteDto selectById(Integer companyCd, Integer replyNo);

	/**
	 * クーポン発行時シリアルNoで取得
	 * @param
	 * @return 論理的に1レコード
	 */
	@Sql("SELECT * FROM reply_enquete WHERE company_cd = /*companyCd*/ AND enq_no = /*enqNo*/ AND enq_coupon_serial_no = /*enqCouponSerialNo*/")
	@Arguments({"companyCd", "enqNo", "enqCouponSerialNo"})
	public ReplyEnqueteDto selectByEnqCouponSerialNo(Integer companyCd, Integer enqNo, String enqCouponSerialNo);

	/**
	 * 顧客コードで取得（アンケート単位）
	 * @param
	 * @return 論理的には1レコード
	 */
	@Sql("SELECT * FROM reply_enquete WHERE company_cd = /*companyCd*/ AND enq_no = /*enqNo*/ AND kokyaku_cd = /*kokyakuCd*/")
	@Arguments({"companyCd", "enqNo", "kokyakuCd"})
	public List<ReplyEnqueteDto> selectByKokyakuCd(Integer companyCd, Integer enqNo, Integer kokyakuCd);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "enqNo", "schRepMail", "schRepName"})
	public int selCntBySchKey(Integer companyCd, Integer enqNo, String schRepMail, String schRepName);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "enqNo", "schRepMail", "schRepName", "sortType", "dispCntFrom", "dispCnt" })
	public List<ReplyEnqueteDto> selPageBySchKey(Integer companyCd, Integer enqNo, String schRepMail, String schRepName, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("replyNo")
	public int insert(ReplyEnqueteDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ReplyEnqueteDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ReplyEnqueteDto dto);

	/**
	 * 返答番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('reply_enquete_reply_no_seq') AS SEQ")
	public Integer getCurrvalReplyNoSeq();


	/**
	 * クーポン発行シリアルNoを登録
	 * @param replyNo
	 * @param enqCouponSerialNo
	 */
	@Sql("UPDATE reply_enquete SET enq_coupon_serial_no = /*enqCouponSerialNo*/ WHERE company_cd = /*companyCd*/ AND reply_no = /*replyNo*/" )
	@Arguments( { "companyCd", "replyNo" , "enqCouponSerialNo" })
	public int updateAddCouponSerialNo(Integer companyCd, Integer replyNo, String enqCouponSerialNo);

	/**
	 * クーポンシリアルNoの削除
	 * @param replyNo
	 * @return
	 */
	@Sql("UPDATE reply_enquete SET enq_coupon_serial_no = null WHERE company_cd = /*companyCd*/ AND reply_no = /*replyNo*/" )
	@Arguments( { "companyCd", "replyNo" })
	public int updateCrearCouponSerialNo(Integer companyCd, Integer replyNo);

	/**
	 * 返答数の取得
	 * @return
	 */
	@Sql("SELECT COUNT(1) FROM REPLY_ENQUETE WHERE company_cd = /*companyCd*/ AND ENQ_NO = /*enqNo*/")
	@Arguments( { "companyCd", "enqNo" })
	public Integer getReplyCount(Integer companyCd, Integer enqNo);

	/**
	 * 回答者への備考更新
	 * @param replyNo
	 * @return
	 */
	@Sql("UPDATE reply_enquete SET rep_note = /*repNote*/ WHERE company_cd = /*companyCd*/ AND reply_no = /*replyNo*/" )
	@Arguments( { "companyCd", "replyNo", "repNote" })
	public int updateRepNote(Integer companyCd, Integer replyNo, String repNote);


}
