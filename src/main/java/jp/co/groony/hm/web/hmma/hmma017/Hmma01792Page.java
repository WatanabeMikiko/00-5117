/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;
import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客グループ項目属性編集
 * @author ikemoto
 *
 */
public class Hmma01792Page extends Hmma01790Page {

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
	public transient Hmma01792Logic hmma01792Logic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/

	/**
	 * 項目名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String kgiItemName;

	/**
	 * 入力形式
	 */
	@PageScope
	public List<FormListDto> kgiItemAttriItems;

	/**
	 * 入力形式
	 */
	@PageScope
	@Required(target="doUpdate")
	public String kgiItemAttri;

	/**
	 * 通知検索月ごと
	 */
	@PageScope
	public List<FormListDto> kgiNoticeByMonthItems;

	/**
	 * 通知検索月ごと
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer kgiNoticeByMonth;

	/**
	 * 通知検索年ごと
	 */
	@PageScope
	public List<FormListDto> kgiNoticeByYearItems;

	/**
	 * 通知検索年ごと
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer kgiNoticeByYear;

	/**
	 * 検索条件として使用する
	 */
	@PageScope
	public boolean kgiItemSearchFlg;

	/**
	 * 通知検索として使用する
	 */
	@PageScope
	public Integer kgiItemNoticeKbn;

	/**
	 * 通知検索日前
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 100, target="doUpdate")
	@RegularExpression(messageId="Wapp0010",pattern = HmConst.PATTERN_HNKAKU_SUJI, target="doUpdate")
	public Integer kgiItemDayBefore;

	/**
	 * リストの選択項目
	 */
	@PageScope
	public List<String> itemOptionItems;

	@PageScope
	public int itemOptionIndex;

	/**
	 * リストの選択項目必須エラー
	 */
	@PageScope
	public boolean itemOptionRequiredErrFlg;

	/**
	 * リストの選択肢
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	public String itemOptionVal;

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 項目に対する顧客データの登録有無
	 */
	@PageScope
	public boolean kokyakuDataExistsFlg;

	/**
	 * リスト項目数
	 */
	@PageScope
	public int itemOptionCnt;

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
		kokyakuGroupName = hmma01792Logic.getKokyakuGrpName(selKokyakuGroupCode);

		//入力形式リストを取得
		this.kgiItemAttriItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_GRP_ITEM_ATTRI);

		//通知検索月ごとリストを取得
		this.kgiNoticeByMonthItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_GRP_NOTICE_BY_MONTH);

		//通知検索年ごとリストを取得
		this.kgiNoticeByYearItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_GRP_NOTICE_BY_YEAR);


		//項目の属性を表示
		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

		if (kokyakuGroupItemLayoutDto != null) {
			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
			if (kokyakuGroupItemDtoItems != null) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
        			//項目名
        			kgiItemName = kokyakuGroupItemDto.getKgiItemName();
      				//項目属性
        			kgiItemAttri = kokyakuGroupItemDto.getKgiItemAttri();
      				//検索項目にするか否か
        			if (kokyakuGroupItemDto.getKgiItemSearchFlg() != null) {
            			kgiItemSearchFlg = kokyakuGroupItemDto.getKgiItemSearchFlg();
        			} else {
        				kgiItemSearchFlg = false;
        			}
      				//通知区分
        			if (kokyakuGroupItemDto.getKgiItemNoticeKbn() != null) {
        				kgiItemNoticeKbn = kokyakuGroupItemDto.getKgiItemNoticeKbn();
        			} else {
                		//初期値：通知しない
                		kgiItemNoticeKbn = 0;
        			}
      				//通知月毎
        			if (kgiItemNoticeKbn == 1) {
        				kgiNoticeByMonth = kokyakuGroupItemDto.getKgiItemNoticeEvery();
        			}
      				//通知年毎
        			if (kgiItemNoticeKbn == 2) {
        				kgiNoticeByYear = kokyakuGroupItemDto.getKgiItemNoticeEvery();
        			}
      				//通知日前
           			kgiItemDayBefore = kokyakuGroupItemDto.getKgiItemDayBefore();
           			if (kgiItemDayBefore == null) {
           				kgiItemDayBefore = 0;
           			}

            		//リストの選択項目
            		//入力形式がリストの選択ならば登録値を表示
            		if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kgiItemAttri)) {
            			itemOptionItems = new ArrayList<String>();
            			for (KokyakuGroupItemOptionDto kokyakuGroupItemOptionDto : kokyakuGroupItemDto.getKokyakuGroupItemOptionDtoItems()) {
							itemOptionItems.add(kokyakuGroupItemOptionDto.getLabel());
						}
            			itemOptionCnt = hmma01792Logic.getItemOptionCnt(kokyakuGroupItemDto.getCompanyCd(), kokyakuGroupItemDto.getKokyakuGroupCode(), kokyakuGroupItemDto.getKgiItemCd());
            		}
            		//顧客データ登録有無
            		kokyakuDataExistsFlg = hmma01792Logic.isKokyakuDataExists(kokyakuGroupItemDto.getCompanyCd(), kokyakuGroupItemDto.getKokyakuGroupCode(), kokyakuGroupItemDto.getKgiItemCd());

        		}
			}
		}

		//リストの選択項目
		if (!HmConst.KGI_ITEM_ATTRI_SELECT.equals(kgiItemAttri)) {
			itemOptionItems = new ArrayList<String>();
    		//初期値として3行表示する
    		for (int i = 0; i < 3; i++) {
    			itemOptionItems.add(new String(""));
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
	 * リスト一行追加
	 * @return
	 */
	public Class doAddRow() {


		if (itemOptionItems == null) {
    		itemOptionItems = new ArrayList<String>();
		}

        itemOptionItems.add(new String(""));

        nullOption();

		return null;
	}

	/**
	 * リスト一行削除
	 * @return
	 */
	public Class doDelRow() {


		if (itemOptionItems != null) {

    		itemOptionItems.remove(itemOptionIndex);
		}

        nullOption();

		return null;
	}

	/**
	 * リストの値がnullだと画面に表示されないのでnewし直し
	 */
	private void nullOption() {

		for (int i = 0; i < itemOptionItems.size(); i++) {
			String val = itemOptionItems.get(i);

			if (val == null) {
    			itemOptionItems.set(i, new String(""));
			}
		}
	}

	/**
	 * 削除可能か否か
	 * @return
	 */
	public boolean isDelAble() {

		if (itemOptionItems != null && itemOptionItems.size() > 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 削除可能か否か（顧客データ登録有り）
	 * @return
	 */
	public boolean isDelDisAbleKokyakuDataExists() {

		//顧客データ登録有り、かつ既存のリスト項目
		if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kgiItemAttri) && kokyakuDataExistsFlg && itemOptionCnt >= itemOptionIndex+1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 追加可能か否か
	 * @return
	 */
	public boolean isAddAble() {

		if (itemOptionItems != null) {
			if (itemOptionItems.size() >= 100) {
				return false;
			}
		}
		return true;
	}

	/**
	 * 顧客グループ項目更新
	 * @return
	 */
	public Class doUpdate() {

		itemOptionRequiredErrFlg = false;

		//項目の属性をセット
		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

		//入力エラーチェック
		if (kokyakuGroupItemLayoutDto != null) {
			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
			if (kokyakuGroupItemDtoItems != null) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
            		if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kgiItemAttri)) {
        				List<KokyakuGroupItemOptionDto> itemOptionDtoList = new ArrayList<KokyakuGroupItemOptionDto>();
        				for (int i = 0; i < itemOptionItems.size(); i++) {

        					//必須チェック
        					if (GrStr.isBlank(itemOptionItems.get(i))) {
        						itemOptionRequiredErrFlg = true;
        						//nullだと画面に表示されないので文字列を入れる
        						itemOptionItems.set(i, new String(""));
        					}
						}
           			}
        		}
			}
		}

		//リストの選択項目必須エラーに掛かった
		if (itemOptionRequiredErrFlg) {
			return null;
		}

		if (kokyakuGroupItemLayoutDto != null) {
			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
			if (kokyakuGroupItemDtoItems != null) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
        			//項目名
        			kokyakuGroupItemDto.setKgiItemName(kgiItemName);
      				//項目属性
        			kokyakuGroupItemDto.setKgiItemAttri(kgiItemAttri);
      				//検索項目にするか否か
        			kokyakuGroupItemDto.setKgiItemSearchFlg(kgiItemSearchFlg);
      				//通知区分
        			kokyakuGroupItemDto.setKgiItemNoticeKbn(kgiItemNoticeKbn);
      				//通知月毎
        			if (kgiItemNoticeKbn == 1) {
            			kokyakuGroupItemDto.setKgiItemNoticeEvery(kgiNoticeByMonth);
        			}
      				//通知年毎
        			if (kgiItemNoticeKbn == 2) {
            			kokyakuGroupItemDto.setKgiItemNoticeEvery(kgiNoticeByYear);
        			}
      				//通知日前
        			if (kgiItemDayBefore == null) {
               			kokyakuGroupItemDto.setKgiItemDayBefore(0);
        			} else {
               			kokyakuGroupItemDto.setKgiItemDayBefore(kgiItemDayBefore);
        			}
            		if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kgiItemAttri)) {
        				List<KokyakuGroupItemOptionDto> itemOptionDtoList = new ArrayList<KokyakuGroupItemOptionDto>();
        				for (int i = 0; i < itemOptionItems.size(); i++) {

            				KokyakuGroupItemOptionDto kokyakuGroupItemOptionDto =
            					new KokyakuGroupItemOptionDto(kokyakuGroupItemDto.getCompanyCd(), kokyakuGroupItemDto.getKokyakuGroupCode(),
            							kokyakuGroupItemDto.getKgiItemCd(), new Integer(i).toString(), itemOptionItems.get(i));
            				itemOptionDtoList.add(kokyakuGroupItemOptionDto);
						}
        				kokyakuGroupItemDto.setKokyakuGroupItemOptionDtoItems(itemOptionDtoList);
           			}
        		}
			}
		}

		//編集中
		editFlg = true;

		// レイアウト画面に遷移
		return Hmma01791Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doHmma01791() {

		//リスト項目が空のものを削除
		if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kgiItemAttri)) {

		}
		// 編集画面に遷移
		return Hmma01791Page.class;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * リスト選択項目オンクリックイベント
	 * @return
	 */
	public String getdoDelRowLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01792Form:itemOptionItems:" + itemOptionIndex + ":doDelRow');";
	}

	/**
	 * 顧客データが登録されている場合、入力形式の変更不可
	 */
	public boolean getKgiItemAttriItemsDisabled(){

		if (kokyakuDataExistsFlg) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * リストの選択肢
	 */
	public String getItemOptionVal() {

		if (itemOptionItems.size() > itemOptionIndex) {
    		return itemOptionItems.get(itemOptionIndex);
		} else {
			return null;
		}
	}

	/**
	 * リストの選択肢
	 */
	public void setItemOptionVal(String itemOptionVal) {

		if (itemOptionItems.size() > itemOptionIndex) {
    		itemOptionItems.set(itemOptionIndex, itemOptionVal);
		}
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	public String getitemOptionValRequiredErrMsg() {

		//他のvalidateエラーが出ていない場合のみ表示（必須チェックの後、文字数チェックでエラーになると、必須のエラーメッセージが残るから）
		if (itemOptionRequiredErrFlg && !this.facesMessageHelper.hasMessages()) {
			if (GrStr.isBlank(itemOptionItems.get(itemOptionIndex))) {
				return "値を入力してください(リストの選択項目)";
			}
		}
		return "";
	}

}
