/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;



/**
 * ジョイントメールフォルダの設定画面
 * @author ootsubo
 *
 */
public class Hmma01631Logic extends Hmma016Logic {
	
	/**
	 * 入力値の重複チェック
	 * @param mpsList
	 * @param mpsName
	 * @param selectedIdx
	 */
	public void validateInputData
	( final List<MailProFolderDto> mpfList, final String mpfName, final Integer mpfDispOrder, final Integer selectedIdx ) {
		
		int i = 0;
		for( MailProFolderDto mpfDto : mpfList ) {
			
			if( null == selectedIdx || i != selectedIdx ) {
				
				// フォルダ名称の重複チェック
				if( null != mpfDto.getMpfName() 
						&& mpfDto.getMpfName().equals( mpfName ) ) {
					throw new SRuntimeException( "Wapp1204" );
				}
			}
			
			i++;
		}
	}
	
	/**
	 * 削除許可
	 * @param companyCd
	 * @param mpsNo
	 */
	public void validateDelete( final Integer companyCd, final Integer mpfNo ) {
		
		// 既に振り分けデータに割り当てられている状態は削除できない
		int cnt = this.mailProDivideDao.selectCntByMps( companyCd, mpfNo );
		
		if( 0 < cnt ) {
			throw new SRuntimeException( "Eapp1204" );
		}
	}
	
	/**
	 * フォルダ登録
	 *
	 */
	public void insertMpf( final MailProFolderDto mpfDto ) throws IOException {
		
		this.mailProFolderDao.insert( mpfDto );
		
		// メールフォルダ
		String mpfDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			mpfDto.getCompanyCd() + 
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			mpfDto.getMpaNo() +
			File.separator +
			this.mailProFolderDao.getCurrvalMpfNoCdSeq();
		
		// フォルダ作成
		GrFile.makeDirectory( mpfDir );
	}
	
	/**
	 * フォルダ更新
	 *
	 */
	public int updateMpf( final MailProFolderDto mpfDto ) {
		
		return this.mailProFolderDao.update( mpfDto );
	}
	
	/**
	 * フォルダ 表示順序一括更新
	 *
	 */
	public int updateMpfList( final List<MailProFolderDto> mpfDtoList, final String haUserId ) {
		
		int cnt = 0;
		
		for( MailProFolderDto mpfDto : mpfDtoList ) {
			
			mpfDto.setUpdUser( haUserId );
			
			cnt += this.mailProFolderDao.update( mpfDto );
		}
		
		return cnt;
	}
	
	/**
	 * フォルダ削除
	 * @param mpsDto
	 * @return
	 */
	public int deleteMpf( final MailProFolderDto mpfDto ) {
		
		// 10/12/22 ootsubo 論理削除に変更
		//return this.mailProFolderDao.delete( mpfDto );
		
		// フォルダデータ論理削除
		int cnt = this.mailProFolderDao.updateCompDelFlg( mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo() );
		// 受信データ論理削除
		this.receiptMailDataDao.updateCompDelFlg( mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), null );
		// 送信データ論理削除
		this.sendMailDataDao.updateCompDelFlg( mpfDto.getCompanyCd(), mpfDto.getMpaNo(), mpfDto.getMpfNo(), null );
		
		return cnt;
	}
}
