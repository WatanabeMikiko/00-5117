/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.dao.DisKojinKokyakuItemDao;
import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;

/**
 * 顧客詳細：メルマガ配信履歴一覧（最新100件）
 * @author matuda
 *
 */
public class Hmma01796Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 用途別顧客情報表示項目(個人）DAO
	 */
	public DisKojinKokyakuItemDao disKojinKokyakuItemDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

//	/**
//	 * 顧客項目取得
//	 *
//	 * @return 新規は項目データ初期化 更新はＤＢデータ取得
//	 */
//	public KokyakuDto getKokyakuDspData(final Integer companyCd, final Integer kokyakuCd) {
//
//		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
//	}

//	/**
//	 * 用途別顧客情報表示情報取得　未使用予定2008-12-19（権限のみでタブ表示条件設定）
//	 * @param page
//	 */
//	public void getKokyakuItem( final Hmma01703Page page ){
//
//		List<DisKojinKokyakuItemDto> itemLis = this.disKojinKokyakuItemDao.selectByCompanyCd( page.getHansokuUserDto().getCompanyCd() );
//		//表示項目未登録なら共通項目Groonyの項目参照
//		if( 0 == itemLis.size() )itemLis = this.disKojinKokyakuItemDao.selectByCompanyCd( HmConst.GROONY_COMPANY_CD );
//
//		 for(DisKojinKokyakuItemDto itemDto : (List<DisKojinKokyakuItemDto>) itemLis) {
//
//			 if( HmConst.INIT_KOKYAKU_YOUTO_DM.equals(itemDto.getDkoYoutoKbn()) )page.dmDspFlg = true;			//ＤＭ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_MG.equals(itemDto.getDkoYoutoKbn()) )page.mgDspFlg = true;			//メルマガ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_ENQ.equals(itemDto.getDkoYoutoKbn()) )page.ankeitoDspFlg = true;	//アンケート用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_PRO.equals(itemDto.getDkoYoutoKbn()) )page.mailProDspFlg = true;//メールＰＲＯ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_URIAGE.equals(itemDto.getDkoYoutoKbn()) )page.salesDspFlg = true;	//売上用表示
//
//		 }
//	}

	/**
	 * 全項目表示設定
	 * @param page
	 */
	public DisKojinKokyakuItemDto itemAllTrue( final Hmma01703Page page ){

		DisKojinKokyakuItemDto itemDto = new DisKojinKokyakuItemDto();

		itemDto.setDkoKokyakuGrp(true);
		itemDto.setDkoRegDate(true);
		itemDto.setDkoTantou(true);
		itemDto.setDkoName(true);
		itemDto.setDkoFurigana(true);
		itemDto.setDkoKeisyo(true);
		itemDto.setDkoSex(true);
		itemDto.setDkoBType(true);
		itemDto.setDkoPostNo(true);
		itemDto.setDkoAdd(true);
		itemDto.setDkoAddress(true);
		itemDto.setDkoBirthday(true);
		itemDto.setDkoTel(true);
		itemDto.setDkoMTel(true);
		itemDto.setDkoFax(true);
		itemDto.setDkoHpUrl(true);
		itemDto.setDkoMailAddress(true);
		itemDto.setDkoKaiinNo(true);
		itemDto.setDkoSyokugyo(true);
		itemDto.setDkoKinmuSakiMei(true);
		itemDto.setDkoBusyo(true);
		itemDto.setDkoYakus(true);
		itemDto.setDkoKinmuSakiAdd(true);
		itemDto.setDkoKinmuSakiTel(true);
		itemDto.setDkoBikou(true);

		return itemDto;

	}

//	/**
//	 * 用途別顧客情報表示情報項目取得
//	 * @param companyCd
//	 * @param dkoYoutoKbn
//	 * @return
//	 */
//	public DisKojinKokyakuItemDto getDipItem( final Integer companyCd, final String dkoYoutoKbn ){
//
//		DisKojinKokyakuItemDto disDto = this.disKojinKokyakuItemDao.selectById(companyCd, dkoYoutoKbn);
//		//表示項目未登録なら共通項目Groonyの項目条件参照
//		if( null == disDto )disDto = this.disKojinKokyakuItemDao.selectById(HmConst.GROONY_COMPANY_CD, dkoYoutoKbn);
//
//		return disDto;
//
//	}

	/**
	 * 用途別顧客情報表示情報項目取得
	 * @param companyCd
	 * @param dkoYoutoKbn
	 * @return
	 */
	public List<String> getKokyakuGropupName(List<KokyakuKanriGroupLinkDto> kkglDtoForUpd, Map kokyakuKanriGroup) {

		List<String> kokyakuGropupNameList = new ArrayList<String>();

        for(KokyakuKanriGroupLinkDto kkglDto : (List<KokyakuKanriGroupLinkDto>) kkglDtoForUpd)
        {
        	kokyakuGropupNameList.add(kokyakuKanriGroup.get(kkglDto.getKokyakuGroupCode()).toString());
        }

		return kokyakuGropupNameList;
	}

	/**
	 * 顧客のポイント取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public Integer getKokyakuPoint(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuDao.selectKokyakuPoint(companyCd, kokyakuCd);
	}
}
