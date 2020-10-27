/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DisKigyoKokyakuItemDao;
import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dto.DisKigyoKokyakuItemDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.hm.dto.KokyakuMileageDto;

/**
 * 顧客企業詳細画面
 * @author matuda
 *
 */
public class Hmma01704Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 用途別顧客情報表示項目(企業）DAO
	 */
	public DisKigyoKokyakuItemDao disKigyoKokyakuItemDao;

	/**
	 * 顧客マイレージDAO
	 */
	public KokyakuMileageDao kokyakuMileageDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


//	/**
//	 * 顧客項目取得
//	 *
//	 * @return
//	 */
//	public KokyakuDto getKokyakuDspData(final Integer companyCd, final Integer kokyakuCd) {
//
//		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
//	}

//	/**
//	 * 用途別顧客情報表示情報取得
//	 * @param page
//	 */
//	public void getKokyakuItem( final Hmma01704Page page ){
//
//		List<DisKigyoKokyakuItemDto> itemLis = this.disKigyoKokyakuItemDao.selectByCompanyCd( page.getHansokuUserDto().getCompanyCd() );
//
//		 for(DisKigyoKokyakuItemDto itemDto : (List<DisKigyoKokyakuItemDto>) itemLis) {
//
//			 if( HmConst.INIT_KOKYAKU_YOUTO_DM.equals(itemDto.getDkiYoutoKbn()) )page.dmDspFlg = true;			//ＤＭ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_MG.equals(itemDto.getDkiYoutoKbn()) )page.mgDspFlg = true;			//メルマガ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_ENQ.equals(itemDto.getDkiYoutoKbn()) )page.ankeitoDspFlg = true;	//アンケート用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_PRO.equals(itemDto.getDkiYoutoKbn()) )page.mailProDspFlg = true;	//メールＰＲＯ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_URIAGE.equals(itemDto.getDkiYoutoKbn()) )page.salesDspFlg = true;	//売上用表示
//
//		 }
//	}

	/**
	 * 全項目表示設定
	 * @param page
	 */
	public DisKigyoKokyakuItemDto itemAllTrue( final Hmma01704Page page ){

		DisKigyoKokyakuItemDto itemDto = new DisKigyoKokyakuItemDto();

		itemDto.setDkiKokyakuGrp(true);
		itemDto.setDkiRegDate(true);
		itemDto.setDkiTantou(true);
		itemDto.setDkiName(true);
		itemDto.setDkiFurigana(true);
		itemDto.setDkiKeisyo(true);
		itemDto.setDkiPostNo(true);
		itemDto.setDkiAdd(true);
		itemDto.setDkiAddress(true);
		itemDto.setDkiTel(true);
		itemDto.setDkiFax(true);
		itemDto.setDkiHpUrl(true);
		itemDto.setDkiMailAddress(true);
		itemDto.setDkiEstDate(true);
		itemDto.setDkiGyousyu(true);
		itemDto.setDkiGrpKgyo(true);
		itemDto.setDkiTan(true);
		itemDto.setDkiKet(true);
		itemDto.setDkiDaih(true);
		itemDto.setDkiShihon(true);
		itemDto.setDkiEmp(true);
		itemDto.setDkiNensyo(true);
		itemDto.setDkiKaiinNo(true);
		itemDto.setDkiBikou(true);

		return itemDto;

	}

//	/**
//	 * 用途別顧客情報表示情報項目取得
//	 * @param companyCd
//	 * @param dkoYoutoKbn
//	 * @return
//	 */
//	public DisKigyoKokyakuItemDto getDipItem( final Integer companyCd, final String dkoYoutoKbn ){
//
//		DisKigyoKokyakuItemDto disDto = this.disKigyoKokyakuItemDao.selectById(companyCd, dkoYoutoKbn);
//		//表示項目未登録なら共通項目Groonyの項目条件参照
//		if( null == disDto )disDto = this.disKigyoKokyakuItemDao.selectById(HmConst.GROONY_COMPANY_CD, dkoYoutoKbn);
//
//		return disDto;
//
//	}


//	/**
//	 * 購入回数（売上データ）・最新購入・来店日（売上データ）
//	 * @param uriKokyakuCd
//	 * @return
//	 */
//	public UriageDto uriCntTimeMax( Integer uriKokyakuCd ){
//
//		return this.uriageDao.uriCntTimeMaxByKokoyakuCd(uriKokyakuCd);
//
//	}
	/**
	 * グループ企業取得
	 * @param kokyakuCd
	 * @param nameCutSize
	 * @param addCutSize
	 * @param sortType
	 * @return
	 */
	public List<KokyakuDto> kokyakuGroup( Integer companyCd, Integer kokyakuCd, int nameCutSize, int addCutSize, int huNameCutSize, String sortType ){

		//検索キーの設定
		KokyakuSKey skey = new KokyakuSKey();
		skey.setSchKokyakuCd(kokyakuCd);
		skey.setCutNameSize(nameCutSize);
		skey.setCutAddressSize(addCutSize);
		skey.setCutHuNameSize(huNameCutSize);

		return this.kokyakuDao.selGkigyouBySchKey(companyCd, skey, sortType);

	}

	/**
	 * メールマガジンリスト件数取得
	 * @param  companyCd	会社コード	[必須]　
	 * @param  kokyakuCd	顧客コード	[任意]　条件解除null
	 * @param  tkbnList		配信先区分	[必須]　
	 */
	public int getMailMagazineLisCnt( Integer companyCd,Integer kokyakuCd, List<String> tkbnList  ){

		return this.mailMagazineDao.selectCntByKokyaku(companyCd, kokyakuCd, tkbnList);

	}
	/**
	 * 顧客マイレージリストの取得
	 */
	public List<KokyakuMileageDto> getKmMileageItems(final Hmma01704Page page, int dispCntFrom, int dispCnt) {

		return kokyakuMileageDao.selectListByKokyakuCd(page.getHansokuUserDto()
				.getCompanyCd(), page.kokyakuCd, HmConst.SORT_STMG_OFFICE_NAME_ASC, dispCntFrom, dispCnt);
	}

	/**
	 * 会員ランクの取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuMemberRankDto getKokyakuMemberRankDto(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuMemberRankDao.selectByKeyNoDelete(companyCd, kokyakuCd);
	}
}
