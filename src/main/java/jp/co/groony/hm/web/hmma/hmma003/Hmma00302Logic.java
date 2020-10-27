/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma003;


import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.MpaUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MpaUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 表示の設定
 * @author ikemoto
 *
 */
public class Hmma00302Logic extends HmmaLogic {
	
	/**
	 * ジョイントメールアプリケーション参照権限DAO
	 */
	public MpaUserDao mpaUserDao;
	
	/**
	 * ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;
	
	/**
	 * 購入サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;
	
	/**
	 * ユーザ情報の取得
	 * 
	 * @param companyCd
	 * @param hUserId
	 * @return
	 */
	public HansokuUserDto getUserInfo(Integer companyCd, String hUserId) {
		return hansokuUserDao.selectById(companyCd, hUserId);
	}
	
		
	/**
	 * 表示の設定変更
	 * @param  ページクラス
	 * @return 更新データ件数
	 */
	public int doUpdate(final Hmma00302Page page){
		
		int cnt = 0;	//登録結果件数

    	try{
    		
    		// 表示JMアカウント設定
    		this.updateMpaInfo( page );
    		
    	}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他エラー
    		throw new SRuntimeException("Wapp0001");
    	}
		
		return cnt;
	}
	
	/**
	 * 表示メールアカウント設定
	 * @param page
	 */
	private void updateMpaInfo( final Hmma00302Page page ) {
		
		// デフォルト表示メニュー設定
		List<MailProAppDto> mpaList = new ArrayList<MailProAppDto>();
		mpaList.addAll( page.defaultMpaItems );
		mpaList.addAll( page.etcMpaItems );
		if( null != page.defaultMpaOrder ) {
			String[] defMpas = page.defaultMpaOrder.split(",");
			if( 4 < defMpas.length  ) {
				page.defaultMpaOrder = "";
				page.etcMpaOrder = "";
				throw new SRuntimeException("Wapp1034");
			}
			int dispOrder = 1;
			for( String mpaNo : defMpas ) {
				for( MailProAppDto mpaDto : mpaList ) {
					if( true == mpaNo.equals( mpaDto.getMpaNo().toString() ) ) {
						MpaUserDto mpaUserDto = 
							this.mpaUserDao.selectById( page.getHansokuUserDto().getCompanyCd(), Integer.valueOf( mpaNo ), page.getHansokuUserDto().getHaUserId() );
						mpaUserDto.setDispOrder( dispOrder );
						this.mpaUserDao.update( mpaUserDto );
						dispOrder++;
						break;
					}
				}
			}
		}
		// その他表示メニュー設定
		if( null != page.etcMpaOrder ) {
			String[] etcMpas = page.etcMpaOrder.split(",");
			int dispOrder = 5;
			for( String mpaNo : etcMpas ) {
				for( MailProAppDto mpaDto : mpaList ) {
					if( true == mpaNo.equals( mpaDto.getMpaNo().toString() ) ) {
						MpaUserDto mpaUserDto = 
							this.mpaUserDao.selectById( page.getHansokuUserDto().getCompanyCd(), Integer.valueOf( mpaNo ), page.getHansokuUserDto().getHaUserId() );
						mpaUserDto.setDispOrder( dispOrder );
						this.mpaUserDao.update( mpaUserDto );
						dispOrder++;
						break;
					}
				}
			}
		}
	}
	
	/**
	 * グループウェアを契約しているか確認
	 * @param intCompanyCd
	 * @param strSrvGrpCd
	 * @return
	 */
	public boolean isBuyGroupWare(Integer intCompanyCd, String strSrvGrpCd) {
		boolean blnRet = false;
		Integer intVar = 0;
		
		intVar = this.kounyuServiceDao.selectCntByGetGroupWare(intCompanyCd, strSrvGrpCd);
		if (intVar > 0) {
			blnRet = true;
		}
		
		return blnRet;
	}
}
