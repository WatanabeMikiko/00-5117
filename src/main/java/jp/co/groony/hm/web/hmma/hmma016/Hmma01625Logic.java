/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.util.List;

import jp.co.groony.hm.dto.SaveSendMailDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * 下書きメール一覧
 * @author ootsubo
 *
 */
public class Hmma01625Logic extends Hmma016Logic {

	/**
	 * メール下書きデータ一覧取得
	 * @param
	 * @return
	 */
	public List<SaveSendMailDto> selectDraft
	( final Hmma01625Page page, final Integer companyCd, final Integer mpaNo ) {
	
		List<SaveSendMailDto> ssmList = 
			this.saveSendMailDao.selectDraftByMpaNo(
					companyCd, 
					mpaNo,
					page.sortType01625,
					(page.dispCntFrom-1), 
					(page.dispCntTo-page.dispCntFrom+1));
		
		return ssmList;
	}
	
	/**
	 * メール削除
	 * @return
	 */
	public int doDelete
	( final Integer companyCd, final List<SaveSendMailDto> saveMailDataItems )
	throws Exception {
		
		int cnt = 0;
		
//		List<SaveSendMailDto> delSsmList = new ArrayList<SaveSendMailDto>();
		
		for( SaveSendMailDto ssmDto : saveMailDataItems ) {
		
			if( true == ssmDto.isChkFlgInput() ) {
				try {
					// 10/12/20 ootsubo 論理削除に変更
//					cnt += this.saveSendMailDao.delete( ssmDto );
					cnt += this.saveSendMailDao.updateCompDelFlg( ssmDto.getCompanyCd(), ssmDto.getMpaNo(), ssmDto.getSsmNo() );
				} catch ( NotSingleRowUpdatedRuntimeException e ) {
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
//				// DB更新後に関連ファイルを削除する
//				delSsmList.add( ssmDto );
			}
		}
		
		// 下書きメール格納フォルダ削除
//		this.delSaveMailFolder( companyCd, delSsmList );
		
		return cnt;
	}
	
//	/**
//	 * 下書きメール格納フォルダを削除する
//	 * @param delMdList
//	 */
//	private void delSaveMailFolder( final Integer companyCd, final List<SaveSendMailDto> delSsmList )
//	throws Exception {
//
//		Hashtable<String, String> bkDirHt = new Hashtable<String, String>();
//		List<String> delList = new ArrayList<String>();
//		List<String> bkList = new ArrayList<String>();
//		
//		boolean error = false;
//		Exception ex = new Exception();
//		
//		try {
//			// メールフォルダ
//			String saveMailDir =
//				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
//				File.separator +
//				HmConst.COMPANY_FOLDER_NAME + 
//				File.separator +
//				companyCd + 
//				File.separator +
//				HmConst.MAIL_FOLDER_NAME;
//			
//			for( SaveSendMailDto ssmDto : delSsmList ) {
//				
//				String mailDataDir = null;
//				String mailDataBkDir = null;
//				
//				mailDataDir = 
//					saveMailDir + 
//					File.separator +
//					ssmDto.getMpaNo() +
//					File.separator +
//					HmConst.SAVE_MAIL_FOLDER_NAME +
//					File.separator +
//					ssmDto.getSsmNo();
//
//				// メールファイルバックアップ
//				mailDataBkDir = mailDataDir + HmConst.MAIL_BK_NAME;
//				GrFile.copyDirectory( mailDataDir, mailDataBkDir );
//				bkDirHt.put( mailDataDir, mailDataBkDir );
//				bkList.add( mailDataBkDir );
//
//				// 削除
//				GrFile.del( mailDataDir );
//				delList.add( mailDataDir );
//			}
//			
//		} catch( Exception e ) {
//			
//			error = true;
//			ex = e;
//			
//			try {
//				for( String dir : delList ) {
//					
//					String bkDir = bkDirHt.get( dir );
//					
//					// メールファイルリストア
//					GrFile.moveDirectory( bkDir, dir );
//				}
//			} catch( Exception ee ) {
//				ex = e;
//			}
//			
//		} finally {
//			
//			// バックアップフォルダ削除
//			try {
//				for( String dir : bkList ) {
//					
//					// 削除
//					GrFile.del( dir );
//				}
//			} catch( Exception e ) {
//				throw e;
//			}
//		}
//		
//		// メソッド内でエラーをcatchしているので、
//		// エラー時はExceptinをthrowする。
//		if( true == error ) {
//			throw ex;
//		}
//	}
}
