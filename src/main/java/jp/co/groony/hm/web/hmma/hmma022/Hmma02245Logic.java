/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * メルマガ署名一覧
 * @author ikemoto
 *
 */
public class Hmma02245Logic extends Hmma022Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * メルマガ署名テーブルDAO
	 */
	public MailSignatureDao mailSignatureDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 署名全件数取得
	 * @return
	 */
	public int selectSignatureAllCnt( final Integer companyCd ) {

		return this.mailSignatureDao.selectCntByCompanyCd( companyCd );
	}

	/**
	 * 署名一覧取得
	 * @param
	 * @return
	 */
	public List<MailSignatureDto> selectSignature( final Hmma02245Page page ) {

		return this.mailSignatureDao.selectByCompanyCd(
				page.getHansokuUserDto().getCompanyCd(),
				page.sortType02245,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 更新
	 * @return
	 */
	public int doUpdate( final Hmma02245Page page ) {

		int cnt = 0;

		for( MailSignatureDto mailSignatureDto : page.signatureItems ) {

			if( null == mailSignatureDto.getSigNo() ) {
				int maxNo = this.mailSignatureDao.selectMaxNo( page.getHansokuUserDto().getCompanyCd() );
				mailSignatureDto.setSigNo( maxNo + 1 );
				mailSignatureDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
				mailSignatureDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
				mailSignatureDto.setRegDate( GrDate.getSysTimestamp() );
				mailSignatureDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
				mailSignatureDto.setTimestamp( GrDate.getSysTimestamp() );

				cnt += this.mailSignatureDao.insert( mailSignatureDto );
			} else {
				try {
					// 更新
					mailSignatureDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
					cnt += this.mailSignatureDao.update( mailSignatureDto );

				} catch ( NotSingleRowUpdatedRuntimeException e ) {

					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		return cnt;
	}

	/**
	 * 削除
	 * @param
	 * @return 削除件数
	 */
	public int doDelete( final Hmma02245Page page ) {

		int cnt = 0;

		for( MailSignatureDto mailSignatureDto : page.signatureItems ) {

			if( true == mailSignatureDto.isChkFlgInput() ) {
				try {
					// 削除
					cnt += this.mailSignatureDao.delete( mailSignatureDto );

				} catch ( NotSingleRowUpdatedRuntimeException e ) {

					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		return cnt;
	}
}
