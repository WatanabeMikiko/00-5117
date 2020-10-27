/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb006;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.MgKariKokyakuDao;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgKariKokyakuDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmmb.HmmbLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 購読フォーム管理－モバイル用購読フォーム　ページ
 * @author T.Anzawa
 *
 */
public class Hmmb00603Logic extends HmmbLogic {

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;
	/**
	 *
	 */
	public MgKariKokyakuDao mgKariKokyakuDao;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 仮登録
	 * @return 登録件数
	 */
	public int mgKariRegist(final Hmmb00603Page page){

		//メルマガ情報取得
		MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(page.companyCd, page.mgNo);

		//認証用パラメータとして使用するランダムキーの生成
		String randomkey = null;
		int i = 0;
		while(true){
			i++;
			randomkey = GrStr.getRandomStr();
			if(0 == this.mgKariKokyakuDao.selectByRandomkey(page.companyCd, randomkey).size()){
				//未使用のランダムキーならOK
				break;
			}
			//10回やってもだめならとりあえずエラー表示。まずありえないが。
			if(i == 10) throw new SRuntimeException("Eapp1061");
		}
		//仮登録情報設定
		MgKariKokyakuDto mkkDto = new MgKariKokyakuDto();
		mkkDto.setMgNo(mgDto.getMgNo());
		mkkDto.setMkkMailAddress(page.kyaMailAddress1);
		if(null == mgDto.getMgTargetTadd()){
			mkkDto.setMkkMakKbn(page.makKbn);	//画面入力値
		}else{
			mkkDto.setMkkMakKbn(mgDto.getMgTargetTadd());	//メルマガ情報のアドレス区分
		}
		mkkDto.setCompanyCd(mgDto.getCompanyCd());
		mkkDto.setMkkRandomKey(GrStr.getRandomStr());
		if(page.nameflg){
			if (!GrStr.isBlank(page.kyaNameSei) && !GrStr.isBlank(page.kyaNameMei)) {
				mkkDto.setMkkName(GrStr.trim(page.kyaNameSei) + "　" + GrStr.trim(page.kyaNameMei));
			} else {
				mkkDto.setMkkName(GrStr.trim(page.kyaNameSei) + GrStr.trim(page.kyaNameMei));
			}
			mkkDto.setMkkNameSei(page.kyaNameSei);
			mkkDto.setMkkNameMei(page.kyaNameMei);
		}
		if(page.telflg){
			mkkDto.setMkkTel1(page.kyaTel1);
			mkkDto.setMkkTel2(page.kyaTel2);
			mkkDto.setMkkTel3(page.kyaTel3);
		}
		if(page.mphoneflg){
			mkkDto.setMkkMTel1(page.kyaMTel1);
			mkkDto.setMkkMTel2(page.kyaMTel2);
			mkkDto.setMkkMTel3(page.kyaMTel3);
		}
		if(page.birthflg) mkkDto.setMkkBirthday(page.birthday);
		if(page.sexflg) mkkDto.setMkkSex(page.kyaSex);
		if(page.postflg) mkkDto.setMkkPostNo1(page.kyaPostNo1);
		if(page.addcdflg) mkkDto.setMkkAddCd(page.kyaAddCd);
		if(page.add1flg) mkkDto.setMkkAddress1(page.kyaAddress1);
		if(page.add2flg) mkkDto.setMkkAddress2(page.kyaAddress2);
		if(page.add3flg) mkkDto.setMkkAddress3(page.kyaAddress3);
		if(page.jobflg) mkkDto.setMkkSyokugyoCd(page.kyaSyokugyoCd);
		if(page.bikoflg) mkkDto.setMkkBikou(page.kyaBikou);
		mkkDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(),
							HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());

		//登録
		int cnt = this.mgKariKokyakuDao.insert(mkkDto);

		return cnt;
	}

}
