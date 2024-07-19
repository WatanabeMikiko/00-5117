package jp.co.groony.hm.web.hmme.hmme001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CreditSettleFeeDao;
import jp.co.groony.hm.dao.CreditSettlePostageDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupLinkDao;
import jp.co.groony.hm.dto.CreditSettleFeeDto;
import jp.co.groony.hm.dto.CreditSettlePostageDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 *  ECサイト － お客様情報の入力 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00106Logic extends HmmeLogic {

	/**
	 * 顧客マスターDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客管理グループDao
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * 顧客管理グループリンクDao
	 */
	public KokyakuKanriGroupLinkDao kokyakuKanriGroupLinkDao;

	/**
	 * クレジット送料Dao
	 */
	public CreditSettlePostageDao creditSettlePostageDao;

	/**
	 * クレジット決済手数料Dao
	 */
	public CreditSettleFeeDao creditSettleFeeDao;

	/**
	 * 配送会社のリスト取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<CreditSettlePostageDto> getCreditSettlePostageDtoList(Integer companyCd) {

		return creditSettlePostageDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 決済方法のリスト取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<CreditSettleFeeDto> getCreditSettleFeeDtoList(Integer companyCd) {

		return creditSettleFeeDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 一見様許可の場合、バリデーションでチェックできない項目のチェック
	 * @param page
	 */
	public void checkExceptOfValidation(Hmme00106Page page){

		//メールアドレス重複チェック
		if(chkKyaMailAddress(page.eCompanyCd, page.kyaMailAddressXXX) ){
			List<Object> olist = new ArrayList<Object>();
			olist.add(page.kyaMailAddressXXX);
			throw new SRuntimeException("Eapp6038", olist.toArray());
		}
		//パスワード設定
		if(page.option) {
			if(GrStr.isBlank(page.kyaPassXXX)) {
				throw new SRuntimeException("Eapp6044");
			}
		}
		//顧客(電話番号)
		if(GrStr.isBlank(page.kyaTel1XXX) && GrStr.isBlank(page.kyaMTel1XXX)) {
			throw new SRuntimeException("Eapp6001");
		}
		//都道府県が入力されていない
		if (GrStr.isBlank(page.kyaAddCd)) {
			throw new SRuntimeException("Eapp6018");
		}
	}
	/**
	 * メールアドレスフォーマットをチェックし結果を返す
	 * @param kyaMailAddress メールアドレス
	 */
	public boolean isCorrectMailAddressFormat(String kyaMailAddress) {
		boolean isCorrect = GrStr.isMatchRegularExpression( kyaMailAddress, HmConst.EMAIL_VALIDATOR_PATTERN_CHECK );
		return isCorrect;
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
}
