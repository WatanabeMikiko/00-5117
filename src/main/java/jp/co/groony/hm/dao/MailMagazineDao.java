/**
 *
 */
package jp.co.groony.hm.dao;


import java.util.List;

import jp.co.groony.hm.dto.MailMagazineDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * @author T.Anzawa
 *
 */
@S2Dao(bean=MailMagazineDto.class)
public interface MailMagazineDao {

	/**
	 * @return
	 */
	public List<MailMagazineDto> selectAll();

	/**
	 * @param mgNo
	 * @return
	 */
	@SqlFile
	@Arguments({"companyCd", "mgNo"})
	public MailMagazineDto selectById(Integer companyCd, Integer mgNo);

	/**
	 * 会社コードでメルマガ一覧取得
	 */
	@Sql("SELECT * FROM mail_magazine WHERE company_cd = /*companyCd*/ ORDER BY mg_name ASC")
	@Arguments("companyCd")
	public List<MailMagazineDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 会社コードでメルマガ一覧取得（削除フラグ=trueを除く）
	 */
	@Sql("SELECT * FROM mail_magazine WHERE company_cd = /*companyCd*/ AND mg_delflg IS FALSE AND mg_send_grp = TRUE ORDER BY mg_name ASC")
	@Arguments("companyCd")
	public List<MailMagazineDto> selectByCompanyCd2(Integer companyCd);

	/**
	 * 配信先区分でメルマガ一覧取得（削除フラグ=trueを除く）
	 */
	@Sql("SELECT * FROM mail_magazine WHERE company_cd = /*companyCd*/ AND mg_delflg IS FALSE AND mg_target_kbn IN /*tkbnList*/('a') ORDER BY mg_name ASC")
	@Arguments( {"companyCd", "tkbnList"})
	public List<MailMagazineDto> selectByTargetkbn(Integer companyCd, List tkbnList);

	/**
	 * 配信先区分でメルマガ一覧取得(購読チェック対応)
	 * @param  companyCd	会社コード	[必須]　
	 * @param  kokyakuCd	顧客コード	[任意]　条件解除null
	 * @param  tkbnList		配信先区分	[必須]　
	 */
	@SqlFile
	@Arguments( {"companyCd", "kokyakuCd", "tkbnList"})
	public List<MailMagazineDto> selectByKokyaku(Integer companyCd, Integer kokyakuCd, List tkbnList);

	/**
	 * 配信先区分でメルマガ一覧取得(購読チェック対応)の件数
	 * @param  companyCd	会社コード	[必須]　
	 * @param  kokyakuCd	顧客コード	[任意]　条件解除null
	 * @param  tkbnList		配信先区分	[必須]　
	 */
	@Sql(
        "select count(1) from " +
        "(select company_cd, mg_no from mg_reader_byform " +
        "where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/ " +
        "union " +
        "select company_cd, mg_no from mg_individual " +
        "where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/) as t1, mail_magazine mm " +
        "where " +
        "t1.company_cd = mm.company_cd " +
        "and mm.mg_name not like 'jp.co.groony.hm.web.hm%' " +
        "and t1.mg_no = mm.mg_no " +
        "and t1.mg_no not in (select mg_no from mail_rejection_kokyaku " +
        "where kokyaku_cd = /*kokyakuCd*/)"
	)
	@Arguments( {"companyCd", "kokyakuCd", "tkbnList"})
	public int selectCntByKokyaku(Integer companyCd, Integer kokyakuCd, List tkbnList);

	/**
	 * 削除フラグでメルマガ一覧取得
	 * 条件に会社コードが入っていないのでバッチ処理以外では使わない
	 *
	 */
	@Arguments("mg_delflg")
	public List<MailMagazineDto> selectByDelFlg(boolean mgDelFlg);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "schMgName", "isLimitedDisplayKokyaku1", "haUserId"})
	public int selCntBySchKey(Integer companyCd, String schMgName, boolean isLimitedDisplayKokyaku1, String haUserId);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "schMgName", "isLimitedDisplayKokyaku1", "haUserId", "sortType", "dispCntFrom", "dispCnt" })
	public List<MailMagazineDto> selPageBySchKey(Integer companyCd, String schMgName, boolean isLimitedDisplayKokyaku1, String haUserId, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * メルマガ名によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "mgName"})
	public int selCntByMgName(Integer companyCd, String mgName);

	/**
	 * メルマガ総配信数取得
	 * @return
	 */
	@Sql("SELECT SUM(mg2.mg_all_send_cnt) FROM (SELECT mg1.* FROM mail_magazine mg1 WHERE mg1.company_cd = /*companyCd*/) mg2")
	@Arguments( {"companyCd"})
	public int selAllSendCnt(Integer companyCd);

	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mgNo")
	public int insert(MailMagazineDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MailMagazineDto dto);

	/**
	 * 総配信数の更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE mail_magazine SET mg_all_send_cnt=/*mgAllSendCnt*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and mg_no=/*mgNo*/")
	@Arguments( {"companyCd", "mgNo", "mgAllSendCnt"})
	public int updateMgAllSendCnt(Integer companyCd, Integer mgNo, int mgAllSendCnt);

	/**
	 * メルマガ購読者セットアップステータスの更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE mail_magazine SET mg_rd_setup_sts=/*mgRdSetupSts*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and mg_no=/*mgNo*/")
	@Arguments( {"companyCd", "mgNo", "mgRdSetupSts", "updUser"})
	public int updateMgRdSetupSts(Integer companyCd, Integer mgNo, String mgRdSetupSts, String updUser);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MailMagazineDto dto);

	/**
	 * メルマガコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('mail_magazine_mg_no_seq') AS SEQ")
	public Integer getCurrvalMgNoSeq();

	/**
	 * フォームからの登録顧客を読者グループに追加フラグをtrueに更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE mail_magazine SET mg_subscribe_flg = true where company_cd=/*companyCd*/ and mg_no=/*mgNo*/")
	@Arguments( {"companyCd", "mgNo"})
	public int updateSubscribeFlg(Integer companyCd, Integer mgNo);


	/**
	 * 登録フォームから顧客が現在所属している読者グループを返す。（解除されたものは含まない。）
	 *
	 * mail_magazine.mg_name not like '%Hmma00502Logic%' → 読者グループ登録でテーブル「mail_magazine」を登録した場合、mg_nameは画面から入力した「読者登録フォーム名」になるが
	 * 読者グループを使わずにメルマガを登録した場合、mg_nameはHmma00502Logicクラス名になる
	 * ここでは、読者グループのみを返す
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"select mail_magazine.mg_no, mail_magazine.company_cd, mail_magazine.mg_name from mail_magazine, " +
            	"(select mg_no " +
                "from mg_reader_byform " +
                "where company_cd = /*companyCd*/ " +
                "and kokyaku_cd = /*kokyakuCd*/ " +
                "except " +
                "select mg_no " +
                "from mail_rejection_kokyaku " +
                "where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/) t1 " +
                "where mail_magazine.mg_no = t1.mg_no " +
                "and mail_magazine.mg_name not like '%Hmma00502Logic%'"
		)
	@Arguments( { "companyCd", "kokyakuCd" })
	public List<MailMagazineDto> getReaderGrpByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * 顧客が現在所属している読者グループを返す。（解除されたものは含まない。）
	 *
	 * mail_magazine.mg_name not like '%Hmma00502Logic%' → 読者グループ登録でテーブル「mail_magazine」を登録した場合、mg_nameは画面から入力した「読者登録フォーム名」になるが
	 * 読者グループを使わずにメルマガを登録した場合、mg_nameはHmma00502Logicクラス名になる
	 * ここでは、読者グループのみを返す
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"select mail_magazine.mg_no, mail_magazine.company_cd, mail_magazine.mg_name from mail_magazine, " +
            	"(select mg_no " +
                "from mg_individual " +
                "where company_cd = /*companyCd*/ " +
                "and kokyaku_cd = /*kokyakuCd*/ " +
                "except " +
                "select mg_no " +
                "from mail_rejection_kokyaku " +
                "where company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/) t1 " +
                "where mail_magazine.mg_no = t1.mg_no " +
                "and mail_magazine.mg_name not like '%Hmma00502Logic%'"
		)
	@Arguments( { "companyCd", "kokyakuCd" })
	public List<MailMagazineDto> getIndividualByKokyakuCd(Integer companyCd, Integer kokyakuCd);

}
