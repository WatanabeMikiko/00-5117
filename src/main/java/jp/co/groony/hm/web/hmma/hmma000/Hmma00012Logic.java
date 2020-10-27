/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DisKigyoKokyakuItemDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupLinkDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.DisKigyoKokyakuItemDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.hm.web.hmma.hmma017.KokyakuKanriGroupLinkRowDto;

/**
 * 顧客（企業）詳細ウインドウ
 * @author matuda
 *
 */
public class Hmma00012Logic extends HmmaLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 顧客マスターDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 用途別顧客情報表示項目(企業）DAO
	 */
	public DisKigyoKokyakuItemDao disKigyoKokyakuItemDao;

	/**
	 * メールマガジンDAO
	 */
	public MailMagazineDao mailMagazineDao;

	/**
	 * 顧客管理グループリンクDAO
	 */
	public KokyakuKanriGroupLinkDao kokyakuKanriGroupLinkDao;

	/**
	 * ＰＯＳシステム管理
	 */
	public PosSystemManageDao posSystemManageDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


	/**
	 * 顧客項目取得
	 *
	 * @return
	 */
	public KokyakuDto getKokyakuDspData(final Integer companyCd, final Integer kokyakuCd) {

		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
	}

	/**
	 * 用途別顧客情報表示情報取得
	 * @param page
	 */
	public void getKokyakuItem( final Hmma00012Page page ){

		List<DisKigyoKokyakuItemDto> itemLis = this.disKigyoKokyakuItemDao.selectByCompanyCd( page.getHansokuUserDto().getCompanyCd() );

		 for(DisKigyoKokyakuItemDto itemDto : (List<DisKigyoKokyakuItemDto>) itemLis) {

			 if( HmConst.INIT_KOKYAKU_YOUTO_DM.equals(itemDto.getDkiYoutoKbn()) )page.dmDspFlg = true;			//ＤＭ用表示
			 if( HmConst.INIT_KOKYAKU_YOUTO_MG.equals(itemDto.getDkiYoutoKbn()) )page.mgDspFlg = true;			//メルマガ用表示
			 if( HmConst.INIT_KOKYAKU_YOUTO_ENQ.equals(itemDto.getDkiYoutoKbn()) )page.ankeitoDspFlg = true;	//アンケート用表示
			 if( HmConst.INIT_KOKYAKU_YOUTO_PRO.equals(itemDto.getDkiYoutoKbn()) )page.mailProDspFlg = true;	//メールＰＲＯ用表示
			 if( HmConst.INIT_KOKYAKU_YOUTO_URIAGE.equals(itemDto.getDkiYoutoKbn()) )page.uriageDspFlg = true;	//売上用表示

		 }
	}

	/**
	 * 全項目表示設定
	 * @param page
	 */
	public DisKigyoKokyakuItemDto itemAllTrue( final Hmma00012Page page ){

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

	/**
	 * 用途別顧客情報表示情報項目取得
	 * @param companyCd
	 * @param dkoYoutoKbn
	 * @return
	 */
	public DisKigyoKokyakuItemDto getDipItem( final Integer companyCd, final String dkoYoutoKbn ){

		return this.disKigyoKokyakuItemDao.selectById(companyCd, dkoYoutoKbn);

	}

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
	 * メールマガジンリスト取得
	 * @param  companyCd	会社コード	[必須]　
	 * @param  kokyakuCd	顧客コード	[任意]　条件解除null
	 * @param  tkbnList		配信先区分	[必須]　
	 */
	public List<MailMagazineDto> getMailMagazineLis( Integer companyCd,Integer kokyakuCd, List<String> tkbnList  ){

		return this.mailMagazineDao.selectByKokyaku(companyCd, kokyakuCd, tkbnList);

	}


	/**
	 * 顧客管理グループリンク取得（顧客グループ名付き）
	 *
	 * @param	companyCd：会社コード
	 * @return 顧客グループリンク（顧客グループ名付き）
	 */
	public List<KokyakuKanriGroupLinkDto> getKokyakuKanriGropupLinkData(final Integer kokyakuCd) {

		return this.kokyakuKanriGroupLinkDao.selectKokyakuGroupNameByKokyakuCd(kokyakuCd);
	}


	/**
	 * 顧客管理グループリンクを
	 * 指定された列数でリストをまとめる
	 *
	 * @param  kkglList：顧客グループリンク（顧客グループ名付き）
	 * @param  col     ：カラム数
	 * @return 顧客管理グループリンクリスト
	 */
	public List<KokyakuKanriGroupLinkRowDto> selectKokyakuKanriGroupLinkCol(List<KokyakuKanriGroupLinkDto> kkglList, int col){

		List<KokyakuKanriGroupLinkRowDto> rowList = new ArrayList<KokyakuKanriGroupLinkRowDto>();
		KokyakuKanriGroupLinkRowDto rowDto = new KokyakuKanriGroupLinkRowDto();
		rowDto.setKokyakuKanriGroupLinkColItems(new ArrayList<KokyakuKanriGroupLinkDto>());

		if (col <= 0) {
			return rowList;
		}
		if (kkglList == null || kkglList.size() <= 0) {
			return rowList;
		}

        for(int i = 0; i < kkglList.size(); i++) {
        	if (i != 0 && (i % col) == 0) {
        		rowList.add(rowDto);
        		rowDto = new KokyakuKanriGroupLinkRowDto();
        		rowDto.setKokyakuKanriGroupLinkColItems(new ArrayList<KokyakuKanriGroupLinkDto>());
        	}
        	rowDto.getKokyakuKanriGroupLinkColItems().add(kkglList.get(i));
        }
        if (rowDto.getKokyakuKanriGroupLinkColItems().size() > 0) {
        	rowList.add(rowDto);
        }

        //2010/07/09 ikemoto 最終行の列数が足りない場合は追加する。但し1行のみならやらない
        if (rowList.size() > 1) {
            int lastIndex = rowList.size()-1;
            int colCnt = rowList.get(lastIndex).getKokyakuKanriGroupLinkColItems().size();
            if (col-colCnt > 0) {
            	for (int i = 0; i < col-colCnt; i++) {
            		rowList.get(lastIndex).getKokyakuKanriGroupLinkColItems().add(new KokyakuKanriGroupLinkDto());
            	}
            }
        }
		return rowList;
	}

	/**
	 * ＰＯＳシステム管理情報取得
	 * @param companyCd
	 * @return
	 */
	public PosSystemManageDto getPosSystemManage( Integer companyCd ){

		return this.posSystemManageDao.selectById(companyCd);
	}

}
