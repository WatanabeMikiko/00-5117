/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailReceiver;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.web.hmma.hmma016.MailDataDao;


/**
 * ジョイントメール - フォルダ一覧
 * @author shimajiri:2010/08/31
 * 
 */
public class Hmmb01601Logic extends Hmmb016Logic{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * ジョイントメールアプリテーブル Dao
	 * @author shimajiri;2010/08/31
	 */
	public MailDataDao mailDataDao;
	/**
	 * ジョイントメールアプリテーブル Dao
	 * @author shimajiri;2010/08/31
	 */
	public MailProFolderDao mailProFolderDao;
	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * メール受信処理共通クラス
	 */
	public HmMailReceiver hmMailReceiver;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	
	/**
	 * ジョイントメールフォルダリスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProFolderDto> getMpfRowList
	( final Integer companyCd, final Integer mpaNo ) {
		
		List<MailProFolderDto> mpfList =
			this.mailProFolderDao.selectByCompanyCdMpaNo( companyCd, mpaNo, null, false );
		
		if( mpfList == null || mpfList.size() <= 0 ) {
			return mpfList;
		}
		
		// 11/02/16 ootsubo フォルダ一覧の[未送信]フォルダの件数を表示するよう修正。
		for( MailProFolderDto mpfDto : mpfList ) {
			
			if( null != mpfDto &&
        			true == HmConst.MP_STD_FOLDER_YET_SEND.equals( mpfDto.getMpfName() ) ) {
        		// 全件数取得
				mpfDto.setNotReadedCnt( this.selectDraftCnt( companyCd, mpaNo ) );
        	}
		}
		
		return mpfList;
	}
	
	/**
	 * メール下書きデータ全件数取得
	 * @return
	 */
	public int selectDraftCnt( final Integer companyCd, final Integer mpaNo ) {

		return this.saveSendMailDao.selectDraftCntByMpaNo( companyCd, mpaNo );
	}
	
	/**
	 * メール受信
	 *
	 */
	public void doReceiveMail( final Integer companyCd, final Integer mpaNo ) 
	throws IOException, MessagingException {
		
		// ジョイントメールアプリ情報取得
		MailProAppDto mpaDto = 
			this.mailProAppDao.selectById( companyCd, mpaNo );
		
		if( null == mpaDto
				|| null == mpaDto.getMpaAccount() 
				|| null == mpaDto.getMpaPassword() ) {
			return;
		}
		
		this.hmMailReceiver.popSvrInfo( mpaDto );
		
		this.hmMailReceiver.receiveProc();
	}
//	/**
//	 * メールデータ全件数取得
//	 * @return
//	 */
//	public int selectCntByInputCond( final Hmmb01601Page page, final Integer companyCd ) throws IOException {
//
////		// 状態『処理済み』の状態番号を取得
////		Integer mpsNoStatEnd =
////		this.mailProStatDao.selectByMpsName( 
////		companyCd, 
////		page.accountNo, 
////		HmConst.MP_STD_STAT_END );
////		String mpsNoCondRecv = this.getSelectSQLMpsNoCondition( page.mpsNo, mpsNoStatEnd, false );
////		String mpsNoCondSend = this.getSelectSQLMpsNoCondition( page.mpsNo, mpsNoStatEnd, true );
//
//		MailProFolderDto mpfDto =
//			this.mailProFolderDao.selectById( companyCd, page.accountNo, page.mpfNo );
//
//		// Lucene検索クエリ生成
//		String queryString = this.makeLuceneQuery( page );
//
//		// 添付有無フラグ
//		Boolean appendFlg = null;
////		if( false == GrStr.isBlank( page.searchAppend ) ) {
////		if( true == Hmmb01602Page.SEARCH_APPEND_NOT_EXSIT.equals( page.searchAppend ) ) {
////		appendFlg = false;
////		} else {
////		appendFlg = true;
////		}
////		}
//
//		// 受信
//		if( true == HmConst.MP_STD_FOLDER_REC.equals( page.mpfName ) ) {
//
//			List<Integer> rmdNoList = null;
//			if( null != queryString ) {
//				rmdNoList = this.luceneSearch( companyCd, page.accountNo, mpfDto, false, queryString );
//				if( null == rmdNoList || 0 == rmdNoList.size() ) {
//					return 0;
//				}
//			}
//
//			return this.mailDataDao.selectRmdCntByInputCond(
//					companyCd,
//					page.accountNo,
//					page.mpfNo,
//					null,
//					null,
//					null,
//					null,
//					null,
//					appendFlg
//			);
//
//			// 送信
//		} else if( true == HmConst.MP_STD_FOLDER_SEND.equals( page.mpfName ) ) {
//
//			List<Integer> smdNoList = null;
//			if( null != queryString ) {
//				smdNoList = this.luceneSearch( companyCd, page.accountNo, mpfDto, true, queryString );
//				if( null == smdNoList || 0 == smdNoList.size() ) {
//					return 0;
//				}
//			}
//
//			return this.mailDataDao.selectSmdCntByInputCond(
//					companyCd,
//					page.accountNo,
//					page.mpfNo,
//					null,
//					smdNoList,
//					null,
//					null,
//					null,
//					appendFlg
//			);
//
//			// ごみ箱
//		} else if( true == HmConst.MP_STD_FOLDER_BOX.equals( page.mpfName ) ) {
//
//			List<Integer> rmdNoList = null;
//			List<Integer> smdNoList = null;
//			if( null != queryString ) {
//				rmdNoList = this.luceneSearch( companyCd, page.accountNo, mpfDto, false, queryString );
//				smdNoList = this.luceneSearch( companyCd, page.accountNo, mpfDto, true, queryString );
//			}
//			if( ( null == rmdNoList || 0 == rmdNoList.size() )
//					&& ( null == smdNoList || 0 == smdNoList.size() ) 
//					&& null != queryString ) {
//				return 0;
//			}
//			if( null != rmdNoList && null != smdNoList ) {
//				if( ( 0 < rmdNoList.size() && 0 == smdNoList.size() ) ){
//					return this.mailDataDao.selectRmdCntByInputCond(
//							companyCd,
//							page.accountNo,
//							page.mpfNo,
//							null,
//							rmdNoList,
//							null,
//							null,
//							null,
//							appendFlg
//					);
//				} else if( ( 0 < smdNoList.size() && 0 == rmdNoList.size() ) ){
//					return this.mailDataDao.selectSmdCntByInputCond(
//							companyCd,
//							page.accountNo,
//							page.mpfNo,
//							null,
//							smdNoList,
//							null,
//							null,
//							null,
//							appendFlg
//					);
//				}
//			}
//
//			return this.mailDataDao.selectMdCntByInputCond(
//					companyCd,
//					page.accountNo,
//					page.mpfNo,
//					null,
//					null,
//					rmdNoList,
//					smdNoList,
//					null,
//					null,
//					null,
//					appendFlg
//			);
//
//			// その他フォルダ	
//		} else {
//
//			List<Integer> rmdNoList = null;
//			List<Integer> smdNoList = null;
//			if( null != queryString ) {
//				rmdNoList = this.luceneSearch( companyCd, page.accountNo, mpfDto, false, queryString );
//				smdNoList = this.luceneSearch( companyCd, page.accountNo, mpfDto, true, queryString );
//			}
//			if( ( null == rmdNoList || 0 == rmdNoList.size() )
//					&& ( null == smdNoList || 0 == smdNoList.size() ) 
//					&& null != queryString ) {
//				return 0;
//			}
//			if( null != rmdNoList && null != smdNoList ) {
//				if( ( 0 < rmdNoList.size() && 0 == smdNoList.size() ) ){
//					return this.mailDataDao.selectRmdCntByInputCond(
//							companyCd,
//							page.accountNo,
//							page.mpfNo,
//							null,
//							rmdNoList,
//							null,
//							null,
//							null,
//							appendFlg
//					);
//				} else if( ( 0 < smdNoList.size() && 0 == rmdNoList.size() ) ){
//					return this.mailDataDao.selectSmdCntByInputCond(
//							companyCd,
//							page.accountNo,
//							page.mpfNo,
//							null,
//							smdNoList,
//							null,
//							null,
//							null,
//							appendFlg
//					);
//				}
//			}
//
//			return this.mailDataDao.selectMdCntByInputCond(
//					companyCd,
//					page.accountNo,
//					page.mpfNo,
//					null,
//					null,
//					rmdNoList,
//					smdNoList,
//					null,
//					null,
//					null,
//					appendFlg
//			);
//		}
//	}
//	/** 
//	 * Lucene検索のクエリを作成
//	 * @param page
//	 * @return
//	 */
//	private String makeLuceneQuery( final Hmmb01601Page page ) {
//
//		String queryString = null;
//
////		String searchToInfo = this.hmMailLuceneUtil.replaceCode( page.searchToInfo );
////		if( false == GrStr.isBlank( searchToInfo ) ) {
////		queryString = "to:" + searchToInfo;
////		}
////		String searchFromInfo = this.hmMailLuceneUtil.replaceCode( page.searchFromInfo );
////		if( false == GrStr.isBlank( searchFromInfo ) ) {
////		if( null == queryString ) {
////		queryString = "from:" + searchFromInfo;
////		} else {
////		queryString += " AND from:" + searchFromInfo;
////		}
////		}
////		String searchSubject = this.hmMailLuceneUtil.replaceCode( page.searchSubject );
////		if( false == GrStr.isBlank( searchSubject ) ) {
////		if( null == queryString ) {
////		queryString = "subject:" + searchSubject;
////		} else {
////		queryString += " AND subject:" + searchSubject;
////		}
////		}
////		String searchComment = this.hmMailLuceneUtil.replaceCode( page.searchComment );
////		if( false == GrStr.isBlank( searchComment ) ) {
////		if( null == queryString ) {
////		queryString = "comment:" + searchComment;
////		} else {
////		queryString += " AND comment:" + searchComment;
////		}
////		}
////		String  searchBody = this.hmMailLuceneUtil.replaceCode( page.searchBody );
////		if( false == GrStr.isBlank( searchBody ) ) {
////		if( null == queryString ) {
////		queryString = "body:" + searchBody;
////		} else {
////		queryString += " AND body:" + searchBody;
////		}
////		}
////		if( null != date && "" != date ) {
////		if( null == queryString ) {
////		queryString = "date:" + date;
////		} else {
////		queryString += " AND date:" + date;
////		}
////		}
////		if( false == GrStr.isBlank( page.searchAppend ) ) {
////		String append = null;
////		if( true == Hmma01600Page.SEARCH_APPEND_NOT_EXSIT.equals( page.searchAppend ) ) {
////		append = "false";
////		} else {
////		append = "true";
////		}
////		if( null == queryString ) {
////		queryString = "append:" + append;
////		} else {
////		queryString += " AND append:" + append;
////		}
////		}
//
//		return queryString;
//	}
	
	public String getMailProAppName( final Integer companyCd, final Integer mpaNo){
		if(companyCd == null || mpaNo == null){
			return null;
		}
		// ジョイントメールアプリ情報取得
		MailProAppDto mpaDto = 
			this.mailProAppDao.selectById( companyCd, mpaNo );
		return mpaDto.getMpaName();
		
	}
	
	
}
