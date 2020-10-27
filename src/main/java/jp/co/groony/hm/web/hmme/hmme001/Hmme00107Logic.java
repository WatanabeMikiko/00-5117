package jp.co.groony.hm.web.hmme.hmme001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 *  ECサイト － 会員登録情報編集（共通） ロジック
 *
 * @author ikemoto
 *
 */
public abstract class Hmme00107Logic extends HmmeLogic {


	/**
	 * 顧客マスターDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客情報の更新
	 *
	 * @param page
	 * @return
	 * @throws SRuntimeException
	 */
	public KokyakuLoginDto updKokyaku(final Hmme00107Page page) throws SRuntimeException {

		KokyakuLoginDto kokyakuDto = kokyakuLoginDao.selectById(page.getEcKokyakuLoginDto().getKokyakuCd());

		//メールアドレスチェック
		if(!GrStr.isBlank(page.kyaMailAddress)){
			//メールアドレス変更したかチェック
			if( !page.kyaMailAddress.equals(page.kyaMailAddressOld) ){
				//メールアドレス重複チェック
				if( this.chkKyaMailAddress(page.eCompanyCd, page.kyaMailAddress) ){
					List<Object> olist = new ArrayList<Object>();
					olist.add(page.kyaMailAddress);
					throw new SRuntimeException("Eapp1172", olist.toArray());
				}
			}
		}

		//個人
    	if (HmConst.KYA_KBN_KOJIN.equals(kokyakuDto.getKyaKbn())) {
    		//電話番号、携帯番号のどちらかが入力されていない場合はエラー
    		if (GrStr.isBlank(page.kyaTel1) && GrStr.isBlank(page.kyaMTel1)) {
    			throw new SRuntimeException("Eapp6001");
    		}
    	//企業
		} else {
    		//電話番号が入力されていない場合はエラー
    		if (GrStr.isBlank(page.kyaTel1)) {
    			throw new SRuntimeException("Eapp6019");
    		}
		}

		//都道府県が入力されていない
		if (GrStr.isBlank(page.kyaAddCd)) {
			throw new SRuntimeException("Eapp6018");
		}

		if(false == GrStr.isBlank(page.kyaPass))
			kokyakuDto.setKyaPass(page.kyaPass);	// パスワードは設定されている場合のみ更新する

		//メールアドレス
    	kokyakuDto.setKyaMailAddress(page.kyaMailAddress);
    	//パスワード
    	kokyakuDto.setKyaPass(page.kyaPass);
    	//顧客　姓
    	kokyakuDto.setKyaNameSei(page.kyaNameSei);
    	//顧客　名
    	kokyakuDto.setKyaNameMei(page.kyaNameMei);

    	//個人
    	if (HmConst.KYA_KBN_KOJIN.equals(kokyakuDto.getKyaKbn())) {
    		kokyakuDto.setKyaName(
    			this.getName(page.kyaNameSei, page.kyaNameMei));	//顧客名
    	//企業
    	} else {
    		kokyakuDto.setKyaName(page.kyaName);
    	}

    	//顧客フリガナ
    	kokyakuDto.setKyaFurigana(page.kyaFurigana);
    	//電話番号1
    	kokyakuDto.setKyaTel1(page.kyaTel1);
    	//携帯電話番号
    	kokyakuDto.setKyaMTel1(page.kyaMTel1);
    	//都道府県コード
    	kokyakuDto.setKyaAddCd(page.kyaAddCd);
    	//住所1
    	kokyakuDto.setKyaAddress1(page.kyaAddress1);
    	//住所2
    	kokyakuDto.setKyaAddress2(page.kyaAddress2);
    	//住所3
    	kokyakuDto.setKyaAddress3(page.kyaAddress3);
    	//郵便番号1
    	kokyakuDto.setKyaPostNo1(page.kyaPostNo1);


		try {
			this.kokyakuLoginDao.update(kokyakuDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		//再度、顧客情報取得
		return kokyakuLoginDao.selectById(page.getEcKokyakuLoginDto().getKokyakuCd());

	}

	/**
	 * メール存在チェック
	 * @return
	 */
	private boolean chkKyaMailAddress(final Integer companyCd, final String chkKyaMailAddress ){

		//メールアドレスで検索
		int ret = this.kokyakuDao.selectByKyaMailAddress(companyCd, chkKyaMailAddress ).size();

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 名前取得
	 * @param sei
	 * @param mei
	 * @return
	 */
	private String getName(String sei, String mei){

		if( null == sei ){
			if( null == mei ){
				return "";
			}else{
				return mei;
			}
		}else{
			if( null == mei ){
				return sei;
			}else{
				return sei + "　" + mei;
			}
		}
	}

}
