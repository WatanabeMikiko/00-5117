/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;
import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 顧客グループ項目の親クラス
 * @author ikemoto
 *
 */
public abstract class Hmma01790Page extends Hmma017Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/

	/**
	 * 1行ごとのリスト
	 */
	@SubapplicationScope
	public List<KokyakuGroupItemLayoutDto> kokyakuGroupItemLayoutDtoItems;

	@SubapplicationScope
	public int kokyakuGroupItemLayoutDtoIndex;

	/**
	 * 入力項目のリスト
	 */
	@SubapplicationScope
	public List<KokyakuGroupItemDto> kokyakuGroupItemDtoItems;

	@SubapplicationScope
	public int kokyakuGroupItemDtoIndex;

	/**
	 * リスト形式入力項目の選択肢のリスト
	 */
	@SubapplicationScope
	public List<KokyakuGroupItemOptionDto> kokyakuGroupItemOptionDtoItems;

	@SubapplicationScope
	public int kokyakuGroupItemOptionDtoIndex;

	/**
	 * タブ用顧客グループ
	 */
	@PageScope
	public List<KokyakuKanriGroupDto> kokyakuKanriGroupDtoItems;

	@PageScope
	public int kokyakuKanriGroupDtoIndex;



/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/

	/**
	 * 一覧から選択されたグループ情報の番号
	 */
	@SubapplicationScope
	public Integer selKokyakuGroupCode;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @param テキスト形式の入力値をセットする
	 */
	public void setItemColumnTextValue(String itemColumnTextValue) {
		setItemColumnValue(itemColumnTextValue);
	}

	/**
	 * @param テキスト形式の入力値を返す
	 */
	public String getItemColumnTextValue() {
		return getItemColumnValue();
	}

	/**
	 * @param 日付形式の入力値をセットする itemColumnDateValue
	 */
	public void setItemColumnDateValue(String itemColumnDateValue) {
		setItemColumnValue(itemColumnDateValue);
	}

	/**
	 * @param 日付形式の入力値を返す
	 */
	public String getItemColumnDateValue() {
		return getItemColumnValue();
	}

	/**
	 * @param リスト形式の入力値をセットする itemColumnSelectValue
	 */
	public void setItemColumnSelectValue(String itemColumnCheckValue) {
		setItemColumnValue(itemColumnCheckValue);
	}

	/**
	 * @param リスト形式の入力値を返す
	 */
	public String getItemColumnSelectValue() {
		return getItemColumnValue();
	}

	/**
	 * @param チェック形式の入力値をセットする itemColumnCheckValue
	 */
	public void setItemColumnCheckValue(String itemColumnCheckValue) {
		setItemColumnValue(itemColumnCheckValue);
	}

	/**
	 * @param チェック形式の入力値を返す
	 */
	public String getItemColumnCheckValue() {
		String val = getItemColumnValue();
		if (GrStr.isBlank(val)) {
			val = "false";
		}
		return val;
	}

	/**
	 * 画面からの値をデータ構造にセットする
	 * @param itemCloumnValue
	 */
	private void setItemColumnValue(String itemCloumnValue) {

		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto != null) {
    			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
    			if (kokyakuGroupItemDtoItems != null) {
            		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
            		if (kokyakuGroupItemDto != null) {
            			kokyakuGroupItemDto.setItemColumnValue(itemCloumnValue);
            		}
    			}
    		}
		}
	}

	/**
	 * データ構造から画面に出力
	 */
	private String getItemColumnValue() {

		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto != null) {
    			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
    			if (kokyakuGroupItemDtoItems != null) {
            		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
            		if (kokyakuGroupItemDto != null) {
            			return kokyakuGroupItemDto.getItemColumnValue();
            		}
    			}
    		}
		}
		return null;
	}
	/**
	 * selectのoptionを取得
	 */
	public List<KokyakuGroupItemOptionDto> getItemColumnSelectValueItems() {

		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto == null || kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems() == null) {
    			return null;
    		}

    		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);

    		if (kokyakuGroupItemDto == null || kokyakuGroupItemDto.getKokyakuGroupItemOptionDtoItems() == null) {
    			return null;
    		}

    		return kokyakuGroupItemDto.getKokyakuGroupItemOptionDtoItems();
		}

		return null;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * 項目名を画面に出力
	 */
	public String getItemName() {

		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto != null) {
    			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
    			if (kokyakuGroupItemDtoItems != null) {
            		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
            		if (kokyakuGroupItemDto != null) {
            			return kokyakuGroupItemDto.getKgiItemName();
            		}
    			}
    		}
		}

		return null;
	}

	/**
	 * 項目名を画面に出力
	 */
	public boolean isNullItemName() {

		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto != null) {
    			kokyakuGroupItemDtoItems = kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems();
    			if (kokyakuGroupItemDtoItems != null) {
            		KokyakuGroupItemDto kokyakuGroupItemDto = kokyakuGroupItemDtoItems.get(kokyakuGroupItemDtoIndex);
            		if (kokyakuGroupItemDto != null) {
            			if (!GrStr.isBlank(kokyakuGroupItemDto.getKgiItemName())) {
            				return false;
            			}
            		}
    			}
    		}
		}
		return true;
	}

	/**
	 * 一行に表示する列によるcolspan
	 */
	public String getitemColumnColspan(){

		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto == null || kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems() == null) {
    			return null;
    		}

    		if (kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems().size() != 2) {
    			return "3";
    		} else {
    			return "1";
    		}
		}

		return "1";
	}

	/**
	 * 一行に表示する列によるテキストのサイズ
	 * @return
	 */
	public int getitemColumnTextValueSize(){

		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto == null || kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems() == null) {
    			return 40;
    		}

    		if (kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems().size() != 2) {
    			return 150;
    		} else {
    			return 40;
    		}
		}

		return 40;
	}

	/**
	 * 入力項目がテキスト形式
	 * @return
	 */
	public boolean isTextColumn() {

		return isMatchColumnType(HmConst.KGI_ITEM_ATTRI_TEXT);
	}

	/**
	 * 入力項目が日付形式
	 * @return
	 */
	public boolean isDateColumn() {

		return isMatchColumnType(HmConst.KGI_ITEM_ATTRI_DATE);
	}

	/**
	 * 入力項目がリスト形式
	 * @return
	 */
	public boolean isSelectColumn() {

		return isMatchColumnType(HmConst.KGI_ITEM_ATTRI_SELECT);
	}

	/**
	 * 入力項目がチェック形式
	 * @return
	 */
	public boolean isCheckColumn() {

		return isMatchColumnType(HmConst.KGI_ITEM_ATTRI_CHECK);
	}

	/**
	 * 入力形式の判断
	 * @param typeStr
	 * @return
	 */
	private boolean isMatchColumnType(String typeStr) {

		if (kokyakuGroupItemLayoutDtoItems != null) {
    		KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto = kokyakuGroupItemLayoutDtoItems.get(kokyakuGroupItemLayoutDtoIndex);

    		if (kokyakuGroupItemLayoutDto == null || kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems() == null) {
    			return false;
    		}

    		if (typeStr.equals(kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems().get(kokyakuGroupItemDtoIndex).getKgiItemAttri())) {
    			return true;
    		} else {
    			return false;
    		}
		}
		return false;
	}

	/**
	 * 顧客グループタブ選択の有無表示
	 * @return
	 */
	public String getkokyakuGroupTubClass() {

		//自画面の場合タブの色を変える
		if (kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(selKokyakuGroupCode) == 0) {
				return "stay";
			}
		}
		return "";
	}

}
