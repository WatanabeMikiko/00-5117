/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrStr;

/**
 * 顧客管理－グループ企業追加ウインドウ（インライン） ロジック
 * @author matuda
 *
 */
public class Hmma01750IfLogic extends Hmma017Logic {


	/**
	 * 顧客件数取得(企業)
	 * @return
	 */
	public int selKokyakuCnt(final Integer companyCd, final Hmma01750IfPage page) {

		//検索キーの設定
		KokyakuSKey skey = new KokyakuSKey();
		skey.setSchCompanyCd(companyCd);

		String kyaName = page.schKyaName;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		skey.setSchKyaName(kyaName);
		skey.setSchKyaAddCd(page.schKyaAddCd);
		skey.setSchKyaTantouCd(page.schKyaTantouCd);
		skey.setSchKyaKbn(HmConst.KYA_KBN_KIGYO);		//顧客区分「企業」指定

		return this.kokyakuDao.selCntBySchKey(skey, null);
	}

	/**
	 * 顧客検索(企業)
	 * @return
	 */
	public List<KokyakuDto> selKokyakuPage(final Integer companyCd, final Hmma01750IfPage page, int dispCnt){

		//社名カットサイズの取得
		Integer nameCutSize = this.hmCommonLogic.getIntegerParam(companyCd, null, "hmma01750If.name.cutsize");
		//住所カットサイズの取得
		Integer addCutSize = this.hmCommonLogic.getIntegerParam(companyCd, null, "hmma01750If.add.cutsize");
		//当社担当者名カットサイズの取得
		Integer huNameCutSize = this.hmCommonLogic.getIntegerParam(companyCd, null, "hmma01750If.huName.cutsize");

		//検索キーの設定
		KokyakuSKey skey = new KokyakuSKey();
		skey.setSchCompanyCd(companyCd);

		String kyaName = page.schKyaName;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		skey.setSchKyaName(kyaName);
		skey.setSchKyaAddCd(page.schKyaAddCd);
		skey.setSchKyaTantouCd(page.schKyaTantouCd);
		skey.setSchKyaKbn(HmConst.KYA_KBN_KIGYO);		//顧客区分「企業」指定
		skey.setSchOutKokyakuCd(page.kokyakuCd);		//自社データの排除
		skey.setCutNameSize(nameCutSize);
		skey.setCutAddressSize(addCutSize);
		skey.setCutHuNameSize(huNameCutSize);

		return this.kokyakuDao.selPageBySchKey(skey, HmConst.SORT_KYANAME_ASC, 0, dispCnt, null);
	}

	/**
	 * 顧客グループリスト（グループ企業）にいるかチェック
	 * @return true : いる
	 */
	public boolean isExistExceptKokyaku(final List<KokyakuDto> kokyakuGroupItems, final Integer kokyakuCd){

		//リスト内を走査
        for(KokyakuDto koDto : (List<KokyakuDto>) kokyakuGroupItems){
        	if(koDto.getKokyakuCd().equals(kokyakuCd)){
        		return true;
        	}
        }

		return false;
	}

	/**
	 * 個別指定顧客リストから対象顧客のインデックスを取得
	 * @return Integer : インデックス
	 */
	public Integer getCntExistIndividualKokyaku(final List<KokyakuDto> mgIndividualKokyakuItems, final Integer kokyakuCd){

		int idx = 0;
		//リスト内を走査
        for(KokyakuDto koDto : (List<KokyakuDto>) mgIndividualKokyakuItems){
        	if(koDto.getKokyakuCd().equals(kokyakuCd)){
        		return idx;
        	}
        	idx++;
        }

		return null;
	}
	/**
	 * 顧客検索
	 * @return
	 */
	public KokyakuDto selKokyaku(final Integer companyCd, final Integer kokyakuCd){

		return this.kokyakuDao.selectByCompanyKokyaku(companyCd, kokyakuCd);
	}

	/**
	 * 個別指定顧客リストにいるかチェック
	 * @return true : いる
	 */
	public boolean isExistIndividualKokyaku(final List<KokyakuDto> mgIndividualKokyakuItems, final Integer kokyakuCd){

		//リスト内を走査
        for(KokyakuDto koDto : (List<KokyakuDto>) mgIndividualKokyakuItems){
        	if(koDto.getKokyakuCd().equals(kokyakuCd)){
        		return true;
        	}
        }

		return false;
	}
}
