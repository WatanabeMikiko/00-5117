/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 担当編集画面
 * @author matuda
 *
 */
public class Hmmn00104Logic extends HmmnLogic {
	
	
	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * 販売促進アプリユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;
	
	/**
	 * 担当者項目取得
	 * @return　新規は項目データ初期化　更新はＤＢデータ取得
	 */
	public void getTantou(final Hmmn00104Page page){
		
		CompanyDto coDto = new CompanyDto();
		
		HansokuUserDto haUDto = new HansokuUserDto();
		
		if( page.upDateFlg ) {
			//更新画面からの場合
			//アプリ購入会社データ取得
			 coDto = this.companyDao.dipCompanyById(page.companyCd);
			 
			// 10/10/19 ootsubo 管理者ではなく責任者を取得するよう修正。
			//販売促進アプリユーザ(管理)データ取得
//			 List<HansokuUserDto> HansokuUsetLis = this.hansokuUserDao.selectByCompanyCd(page.companyCd,HmConst.USER_ROLE_ADMIN);
//			 if ( HansokuUsetLis.size() > 0 ){
//				 haUDto = HansokuUsetLis.get(0);
//			 }else{
//				 haUDto = new HansokuUserDto(); 
//			 }
			 HansokuUserDto hansokuUserDto = 
				 this.hansokuUserDao.selectAdminUser( page.companyCd );
			 if( null == hansokuUserDto ) {
				 haUDto = new HansokuUserDto(); 
			 } else {
				 haUDto = hansokuUserDto;
			 }
		}
		//担当項目セット
		this.setDto(page, coDto, haUDto);
	}

	/**
	 * 担当項目削除
	 * @return　項目データ初期化
	 */
	public void deletTantou(final Hmmn00104Page page){
		//担当項目セット
		this.setDto(page, new CompanyDto(), new HansokuUserDto());
	}
	
	
	/**
	 * 担当項目セット
	 * @param page
	 * @param coDto
	 * @param haUDto
	 */
	private void setDto( final Hmmn00104Page page ,CompanyDto coDto ,HansokuUserDto haUDto){
		
		page.haUserName = haUDto.getHaUserName();	//ユーザー名
		page.haUserId = haUDto.getHaUserId();		//ユーザーＩＤ
		page.haPass = haUDto.getHaPass();			//パスワード
		page.haUserMail = haUDto.getHaUserMail();	//メールアドレス
		page.coTanTel1 = coDto.getCoTanTel1();		//担当者電話番号(市外局番)
//		page.coTanTel2 = coDto.getCoTanTel2();		//担当者電話番号(市内局番)
//		page.coTanTel3 = coDto.getCoTanTel3();		//担当者電話番号(加入者番号)
		page.coTanMTel1 = coDto.getCoTanMTel1();	//担当者携帯電話番号(0から3桁)
//		page.coTanMTel2 = coDto.getCoTanMTel2();	//担当者携帯電話番号(4から7桁)
//		page.coTanMTel3 = coDto.getCoTanMTel3();	//担当者携帯電話番号(8から11桁)
		page.coTanAge = coDto.getCoTanAge();		//担当者年齢
		page.coTanYaku = coDto.getCoTanYaku();		//担当者役職
		page.haUserBikou = haUDto.getHaUserBikou();	//担当者備考
		page.coTanSexCd = coDto.getCoTanSexCd();	//担当者性別コード
		page.coTanTel = coDto.getCoTanTel();		//担当電話番号(表示用)
		page.coTanMTel = coDto.getCoTanMTel();		//担当携帯番号(表示用)
		page.coTanRegDate = coDto.getCoTanRegDate();//担当登録日付
		
	}
	
	/**
	 * 表示用電話番号取得(番号結合)
	 * @param tel1
	 * @param tel2
	 * @param tel3
	 * @return
	 */
	public String getDispTel( String tel1, String tel2, String tel3 ){
		
		if( GrStr.isBlank(tel1) && GrStr.isBlank(tel2) && GrStr.isBlank(tel3) ){
			return null;
		}else{
			
			if( tel1 == null) tel1 = "";
			if( tel2 == null) tel2 = "";
			if( tel3 == null) tel3 = "";
			
			return	tel1 + HmConst.HAIFUN_STR + tel2 + HmConst.HAIFUN_STR + tel3;
		}
	}
	
	/**
	 * 担当データチェック
	 * @param ページクラス
	 * @return
	 */
	public void validateData(final Hmmn00104Page page)
	// throws SRuntimeException
	{
		//ログインＩＤのチェック(ファイアフォックスAjaxでチェック出来ない為)
		if (!GrStr.isBlank(page.haUserId)) {

			if ( !page.haUserId.equals(page.haUserIdOld) && null != this.hansokuUserDao.selectById(page.companyCd,page.haUserId)) {
				throw new SRuntimeException("Eapp2016");
			}
		}
	}
}
