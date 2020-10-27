/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProFolderDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ジョイントメールフォルダテーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailProFolderDto.class)
public interface MailProFolderDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<MailProFolderDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo
	 * @return
	 */
	@Arguments( { "company_cd", "mpa_no", "mpf_no" })
	public MailProFolderDto selectById(int companyCd, int mpaNo, Integer mpfNo);

	/**
	 * 会社コードで取得()
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MPF.*, MPA.MPA_NAME AS MPA_NAME " +
			"FROM " +
				"MAIL_PRO_APP MPA, " +
				"MAIL_PRO_FOLDER MPF, " +
				"MPA_USER MU " + 
			"WHERE " +
				"MPA.COMPANY_CD = /*companyCd*/ " +
				"AND MPA.COMPANY_CD = MPF.COMPANY_CD " +
				"AND MPA.MPA_NO = MPF.MPA_NO " +
				"AND MPA.COMPANY_CD = MU.COMPANY_CD " +
				"AND MPA.MPA_NO = MU.MPA_NO " +
				"AND MU.HA_USER_ID = /*haUserId*/ " +
				"AND " +
				"MPF.MPF_COMP_DEL_FLG = false " +
			"ORDER BY MPA_NO, MPF_NO"
		)
	@Arguments( { "companyCd", "haUserId" })
	public List<MailProFolderDto> selectByCompany(Integer companyCd, String haUserId);
	
	/**
	 * 会社コード・ジョイントメールアプリ番号による検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo　含めないフォルダ番号
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"( SELECT count(1) FROM receipt_mail_data WHERE company_cd = mail_pro_folder.company_cd AND mpa_no = mail_pro_folder.mpa_no AND mpf_no = mail_pro_folder.mpf_no AND ( rmd_readed_flg = false OR rmd_readed_flg = null ) AND rmd_comp_del_flg = false ) as notReadedCnt " +
			"FROM " +
				"mail_pro_folder " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"/*IF mpfNo != null*/AND mpf_no != /*mpfNo*//*END*/ " +
				"/*IF noYetSendFolder == true*/AND mpf_name != '"+ HmConst.MP_STD_FOLDER_YET_SEND +"'/*END*/ " +
				"AND " +
				"mpf_comp_del_flg = false " +
			"ORDER BY " +
				"mpf_disp_order, mpf_no "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfNo", "noYetSendFolder" })
	public List<MailProFolderDto> selectByCompanyCdMpaNo(Integer companyCd, Integer mpaNo, Integer mpfNo, boolean noYetSendFolder);
	
	/**
	 * 会社コード・ジョイントメールアプリ番号による検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo　含めないフォルダ番号
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"( SELECT count(1) FROM receipt_mail_data WHERE company_cd = mail_pro_folder.company_cd AND mpa_no = mail_pro_folder.mpa_no AND mpf_no = mail_pro_folder.mpf_no AND ( rmd_readed_flg = false OR rmd_readed_flg = null ) AND rmd_comp_del_flg = false ) as notReadedCnt " +
			"FROM " +
				"mail_pro_folder " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"/*IF mpfNameList != null*/AND mpf_name NOT IN /*mpfNameList*/(1)/*END*/ " +
				"AND " +
				"mpf_comp_del_flg = false " +
			"ORDER BY " +
				"mpf_disp_order, mpf_no "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfNameList" })
	public List<MailProFolderDto> selectExMpfNameList(Integer companyCd, Integer mpaNo, List<String> mpfNameList);
	
	/**
	 * メールフォルダ番号シーケンスカレント取得
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT CURRVAL('mail_pro_folder_mpf_no_seq') AS SEQ")
	public int getCurrvalMpfNoCdSeq();
	
	/**
	 * フォルダ名によるフォルダ番号の取得
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfName
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"mpf_no " +
			"FROM " +
				"mail_pro_folder " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_name = /*mpfName*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfName" })
	public Integer selectByMpfName( Integer companyCd, Integer mpaNo, String mpfName );
	
	/**
	 * フォルダ名によるフォルダ番号の取得
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfName
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_pro_folder " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_name = /*mpfName*/ "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfName" })
	public MailProFolderDto selectDtoByMpfName( Integer companyCd, Integer mpaNo, String mpfName );
	
	/**
	 * フォルダ名によるフォルダ番号の取得
	 * (指定したフォルダ名のフォルダを省く)
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfName
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"mail_pro_folder " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"/*IF mpfName != null*/AND mpf_name != /*mpfName*//*END*/ " +
				"/*IF noYetSendFolder == true*/AND mpf_name != '"+ HmConst.MP_STD_FOLDER_YET_SEND +"'/*END*/ " +
				"AND " +
				"mpf_comp_del_flg = false " +
			"ORDER BY " +
				"mpf_disp_order, mpf_no "
			)
	@Arguments( { "companyCd", "mpaNo", "mpfName", "noYetSendFolder" })
	public List<MailProFolderDto> selectByNotMpfName(Integer companyCd, Integer mpaNo, String mpfName, boolean noYetSendFolder);
	
	/**
	 * 会社コード・ジョイントメールアプリ番号による検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo　含めないフォルダ番号
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"mpf.* " +
			"FROM " +
				"mail_pro_folder mpf " +
			"WHERE " +
				"mpf.mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf.company_cd = /*companyCd*/ " +
				"AND " +
				"mpf.mpf_comp_del_flg = false " +
				"AND " +
				"mpf_comp_del_flg = false " +
			"ORDER BY " +
				"mpf.mpf_disp_order, mpf.mpf_no "
			)
	@Arguments( { "mpaNo", "companyCd" })
	public List<MailProFolderDto> selectByCompanyCd( Integer mpaNo, Integer companyCd );
	
	/**
	 * ガジェット表示対象のフォルダリストを取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"mpf.*, " +
				"mpa.mpa_name as mpaName, " +
				"mpa.mpa_mail_address as mpaMailAddress " +
			"FROM " +
				"mail_pro_folder mpf " +
				"JOIN mpf_gadget_disp mgd on mpf.company_cd = mgd.company_cd and mpf.mpa_no = mgd.mpa_no and mpf.mpf_no = mgd.mpf_no " +
				"JOIN mail_pro_app mpa on mgd.company_cd = mpa.company_cd and mgd.mpa_no = mpa.mpa_no " +
			"WHERE " +
				"mpf.company_cd = /*companyCd*/ " +
				"AND " +
				"mgd.ha_user_id = /*haUserId*/ " +
				"AND " +
				"mpf.mpf_comp_del_flg = false " +
			"ORDER BY " +
				"mgd.pdg_disp_order asc "
			)
	@Arguments( { "companyCd", "haUserId" })
	public List<MailProFolderDto> selectGadgetDispMpf( Integer companyCd, String haUserId );
	
/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mpfNo")
	public int insert(MailProFolderDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailProFolderDto dto);
	
	/**
	 * 受信フォルダ内蓄積情報更新
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo
	 * @param mpfStorageRecvName
	 * @param mpfStorageRecvCnt
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_folder " +
			"SET " +
				"mpf_storage_recv_name = /*mpfStorageRecvName*/, " +
				"mpf_storage_recv_cnt = /*mpfStorageRecvCnt*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo", "mpfStorageRecvName", "mpfStorageRecvCnt" })
	public int updateStorageInfoRecv( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpfStorageRecvName, Integer mpfStorageRecvCnt );
	
	/**
	 * 送信フォルダ内蓄積情報更新
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo
	 * @param mpfStorageSendName
	 * @param mpfStorageSendCnt
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_folder " +
			"SET " +
				"mpf_storage_send_name = /*mpfStorageSendName*/, " +
				"mpf_storage_send_cnt = /*mpfStorageSendCnt*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"mpa_no = /*mpaNo*/ " +
				"AND " +
				"mpf_no = /*mpfNo*/ "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo", "mpfStorageSendName", "mpfStorageSendCnt" })
	public int updateStorageInfoSend( Integer companyCd, Integer mpaNo, Integer mpfNo, String mpfStorageRecvName, Integer mpfStorageSendCnt );

	/**
	 * 削除フラグの更新
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"mail_pro_folder " +
			"SET " +
				"mpf_comp_del_flg = true " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF mpaNo != null*/AND mpa_no = /*mpaNo*//*END*/ " +
				"/*IF mpfNo != null*/AND mpf_no = /*mpfNo*//*END*/ " +
				"AND " +
				"mpf_comp_del_flg = false "
			)
	@Arguments({ "companyCd", "mpaNo", "mpfNo" })
	public int updateCompDelFlg( Integer companyCd, Integer mpaNo, Integer mpfNo );
	
/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailProFolderDto dto);
	
}
