/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 顧客グループ項目編集
 * @author ikemoto
 *
 */
public class Hmma01791Page extends Hmma01790Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01782";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01791Logic hmma01791Logic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 削除した入力項目リスト
	 */
	@SubapplicationScope
	public List<Integer> kgiItemCdItems;

	@SubapplicationScope
	public int kgiItemCdIndex;

	/**
	 * 項目登録済
	 */
	@SubapplicationScope
	public boolean regedFlg;

	/**
	 * 編集中
	 */
	@SubapplicationScope
	public boolean editFlg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//権限設定
		this.setAuthority();

		//顧客グループ名
		kokyakuGroupName = hmma01791Logic.getKokyakuGrpName(selKokyakuGroupCode);

		//属性の編集から遷移した場合は何もしない
		if (this.previousViewId.indexOf("hmma01792") < 0) {

    		//登録済項目の取得
    		kokyakuGroupItemLayoutDtoItems = hmma01791Logic.getKokyakuGroupItemLayoutList(this.hansokuUserDto.getCompanyCd(), null, selKokyakuGroupCode);
    		if (kokyakuGroupItemLayoutDtoItems != null && kokyakuGroupItemLayoutDtoItems.size() > 0) {
    			regedFlg = true;
    		} else {
    			regedFlg = false;
    		}

    		if (kokyakuGroupItemLayoutDtoItems == null || kokyakuGroupItemLayoutDtoItems.size() == 0) {
        		//初期値として5行1列のテキスト項目を表示する
        		kokyakuGroupItemLayoutDtoItems = new ArrayList<KokyakuGroupItemLayoutDto>();
        		for (int i = 0; i < 5; i++) {

        			kokyakuGroupItemDtoItems = new ArrayList<KokyakuGroupItemDto>();

        			kokyakuGroupItemDtoItems.add(new KokyakuGroupItemDto(this.hansokuUserDto.getCompanyCd(),
        					selKokyakuGroupCode, null, null, null));

        			kokyakuGroupItemLayoutDtoItems.add(new KokyakuGroupItemLayoutDto(this.hansokuUserDto.getCompanyCd(),
        					selKokyakuGroupCode, null, kokyakuGroupItemDtoItems));
        		}
    		}
		}

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 編集画面遷移
	 * @return
	 */
	public Class doHmma01792() {

		// 編集画面に遷移
		return Hmma01792Page.class;
	}

	/**
	 * 一行追加
	 * @return
	 */
	public Class doAddRow() {

		if (kokyakuGroupItemLayoutDtoItems == null) {
    		kokyakuGroupItemLayoutDtoItems = new ArrayList<KokyakuGroupItemLayoutDto>();
		}

		//テキスト項目を一行追加
		kokyakuGroupItemDtoItems = new ArrayList<KokyakuGroupItemDto>();

		kokyakuGroupItemDtoItems.add(new KokyakuGroupItemDto(this.hansokuUserDto.getCompanyCd(),
				selKokyakuGroupCode, null, null, null));

		kokyakuGroupItemLayoutDtoItems.add(new KokyakuGroupItemLayoutDto(this.hansokuUserDto.getCompanyCd(),
				selKokyakuGroupCode, null, kokyakuGroupItemDtoItems));

		return null;
	}

	/**
	 * 一行削除
	 * @return
	 */
	public Class doDelRow() {

		if (kgiItemCdItems == null) {
			kgiItemCdItems = new ArrayList<Integer>();
		}
		//テキスト項目を1列追加
		if (kokyakuGroupItemLayoutDtoItems != null) {

    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems() != null) {

    			for (KokyakuGroupItemDto kokyakuGroupItemDto : kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems()) {
    				if (kokyakuGroupItemDto.getKgiItemCd() != null) {
    					//削除リストに追加
    					kgiItemCdItems.add(kokyakuGroupItemDto.getKgiItemCd());
    				}
				}
    		}

    		kokyakuGroupItemLayoutDtoItems.remove(kokyakuGroupItemLayoutDtoIndex);
		}

		//編集中
		editFlg = true;

		return null;
	}

	/**
	 * 一列追加
	 * @return
	 */
	public Class doAddCol() {

		//テキスト項目を1列追加
		if (kokyakuGroupItemLayoutDtoItems != null) {

    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

            kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();

    		kokyakuGroupItemDtoItems.add(new KokyakuGroupItemDto(this.hansokuUserDto.getCompanyCd(),
    				selKokyakuGroupCode, null, null, null));

            kokyakuGroupItemLayoutDto.setKokyakuGroupItemDtoItems(kokyakuGroupItemDtoItems);
		}
		return null;
	}

	/**
	 * 一列削除
	 * @return
	 */
	public Class doDelCol() {

		if (kgiItemCdItems == null) {
			kgiItemCdItems = new ArrayList<Integer>();
		}
		//テキスト項目を1列追加
		if (kokyakuGroupItemLayoutDtoItems != null) {

    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

            kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();

            KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
            if (kokyakuGroupItemDto.getKgiItemCd() != null) {
            	//削除リストに追加
            	kgiItemCdItems.add(kokyakuGroupItemDto.getKgiItemCd());
            }
            kokyakuGroupItemDtoItems.remove(kokyakuGroupItemDtoIndex);
		}

		//編集中
		editFlg = true;

		return null;
	}

	/**
	 * 顧客グループ項目更新
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doUpdate() {

		// 更新
		hmma01791Logic.doUpdate(this.hansokuUserDto.getCompanyCd(), selKokyakuGroupCode, kokyakuGroupItemLayoutDtoItems, kgiItemCdItems);

		//編集中でない
		editFlg = false;

		// テンプレ一覧画面に遷移
		return Hmma01780Page.class;
	}

	/**
	 * 顧客グループ項目削除
	 * @return
	 */
	public Class doDelete() {

		hmma01791Logic.itemDelete(this.hansokuUserDto.getCompanyCd(), selKokyakuGroupCode);

		// テンプレ一覧画面に遷移
		return Hmma01780Page.class;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * 列を追加するオンクリックイベント
	 * @return
	 */
	public String getdoAddColLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01791Form:kokyakuGroupItemLayoutDtoItems:" + kokyakuGroupItemLayoutDtoIndex + ":doAddCol');";
	}

	/**
	 * 行を追加するオンクリックイベント
	 * @return
	 */
	public String getdoDelRowLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01791Form:kokyakuGroupItemLayoutDtoItems:" + kokyakuGroupItemLayoutDtoIndex + ":doDelRow');";
	}

	/**
	 * 編集するオンクリックイベント
	 * @return
	 */
	public String getdoHmma01792LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01791Form:kokyakuGroupItemLayoutDtoItems:" + kokyakuGroupItemLayoutDtoIndex + ":kokyakuGroupItemDtoItems:" + kokyakuGroupItemDtoIndex + ":doHmma01792');";
	}

	/**
	 * 削除するオンクリックイベント
	 * @return
	 */
	public String getdoDelColLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01791Form:kokyakuGroupItemLayoutDtoItems:" + kokyakuGroupItemLayoutDtoIndex + ":kokyakuGroupItemDtoItems:" + kokyakuGroupItemDtoIndex + ":doDelCol');";
	}

	/**
	 * 列削除可能か否か
	 */
	public boolean isColDelAble() {

		//一行に列が一つの場合は列の削除は不可
		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

		if (kokyakuGroupItemLayoutDto != null) {
			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
			if (kokyakuGroupItemDtoItems != null && kokyakuGroupItemDtoItems.size() == 1) {
				return false;
			}
		}
		return true;
	}

	/**
	 * 列追加可能か否か
	 * @return
	 */
	public boolean isColAddAble() {

		//一行に列が二つの場合は列の追加は不可
		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

		if (kokyakuGroupItemLayoutDto != null) {

			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
			if (kokyakuGroupItemDtoItems != null && kokyakuGroupItemDtoItems.size() == 2) {
				return false;
			}
		}

		return true;
	}

	/**
	 * 行削除可能か否か
	 * @return
	 */
	public boolean isRowDelAble() {

		//一行しかない場合は不可
		if (kokyakuGroupItemLayoutDtoItems != null) {
			if (kokyakuGroupItemLayoutDtoItems.size() > 1) {
				return true;
			}
		}

		return false;
	}

	/**
	 * 行追加可能か否か
	 * @return
	 */
	public boolean isRowAddAble() {

		if (kokyakuGroupItemLayoutDtoItems != null) {
			if (kokyakuGroupItemLayoutDtoItems.size() >= 300) {
				return false;
			}
		}

		return true;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
