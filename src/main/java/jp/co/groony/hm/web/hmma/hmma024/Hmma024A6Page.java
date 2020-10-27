/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.SpecificEquipmentDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 特定機材を選択する（編集）
 *
 * @author ikemoto
 */
public class Hmma024A6Page extends Hmma024Page {

	/*----------------------------------------------*/
	/* 画面表示									*/
	/*----------------------------------------------*/

	/**
	 * 特定機材
	 */
	@PageScope
	public List<SpecificEquipmentDto> specificEquipmentItems;
	@PageScope
	public int specificEquipmentIndex;

	/**
	 * 選択特定機材
	 */
	@PageScope
	public int goodsSpecificEquipmentIndex;

	/**
	 * 選択特定機材（バックアップ）
	 */
	@PageScope
	public List<GoodsSpecificEquipmentDto> selectedGoodsSpecificEquipmentItemsBack;

	/**
	 * 機材名
	 */
	@PageScope
	public String seEquipmentName;

	/**
	 * 表示順序
	 */
	@PageScope
	public Integer dspOrder;

	/**
	 * 設定対象商品名
	 */
	@PageScope
	public String targetGoodsName;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma024A6Logic hmma024A6Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//特定機材
		this.specificEquipmentItems = hmma024A6Logic.getSpecificEquipmentDtoList(this.hansokuUserDto.getCompanyCd());

		//商品と紐付く特定機材
		if (this.goodsSpecificEquipmentItems == null) {

			this.goodsSpecificEquipmentItems = hmma024A6Logic.getGoodsSpecificEquipmentDtoList(this.hansokuUserDto.getCompanyCd(), this.goodsDto4Upd.getGdsGoodsId());
		}

		//選択特定機材のバックアップ
		if (this.goodsSpecificEquipmentItems != null) {

			this.selectedGoodsSpecificEquipmentItemsBack = new ArrayList<GoodsSpecificEquipmentDto>();

    		for (GoodsSpecificEquipmentDto dto : this.goodsSpecificEquipmentItems) {
    			this.selectedGoodsSpecificEquipmentItemsBack.add(dto.clone());
    		}

    		//設定対象回数により表示対象を抽出
    		this.goodsSpecificEquipmentItems = null;
    		this.goodsSpecificEquipmentItems = new ArrayList<GoodsSpecificEquipmentDto>();

    		//コースチケットで一括設定の場合は対象回数を0で作成（最初のコースチケット施術回数のみ取得）
			if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDto4Upd.getGdsTicketKbn()) && this.goodsEquipmentSettingFlg == 0) {
    			Integer preRoundNo = null;
        		for (GoodsSpecificEquipmentDto dto : this.selectedGoodsSpecificEquipmentItemsBack) {

        			if (preRoundNo != null && !preRoundNo.equals(dto.getRoundNo())) {
        				break;
        			}
        			dto = dto.clone();
        			preRoundNo = dto.getRoundNo();
        			dto.setRoundNo(0);
    				this.goodsSpecificEquipmentItems.add(dto);
        		}

    		} else {
        		for (GoodsSpecificEquipmentDto dto : this.selectedGoodsSpecificEquipmentItemsBack) {
        			if (goodsEquipmentSettingRoundNo.equals(dto.getRoundNo())) {
        				this.goodsSpecificEquipmentItems.add(dto.clone());
        			}
        		}
    		}
		}

		//設定対象商品名
    	//対象施術回数が0ならば商品、またはコースチケット一括
		if (this.goodsEquipmentSettingRoundNo == 0) {

			this.targetGoodsName = this.goodsName;
		//コースチケット施術
		} else {

			String ctdName = "";
			if (!GrStr.isBlank(this.courseTicketsDetailsDtoItems.get(this.goodsEquipmentSettingRoundNo-1).getCtdName())) {
				ctdName = this.courseTicketsDetailsDtoItems.get(this.goodsEquipmentSettingRoundNo-1).getCtdName();
			}
			this.targetGoodsName = this.goodsEquipmentSettingRoundNo + "回目 " + ctdName;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


	/**
	 * 特定機材の選択
	 */
	public Class doSelectEquipment() {

    	if (this.goodsSpecificEquipmentItems == null) {
    		this.goodsSpecificEquipmentItems = new ArrayList<GoodsSpecificEquipmentDto>();
    	}

        //選択された特定機材を表示順序でソート
        Collections.sort(this.goodsSpecificEquipmentItems, new GoodsSpecificEquipmentDtoComparatorByDspOrder());

		GoodsSpecificEquipmentDto goodsSpecificEquipmentDto = new GoodsSpecificEquipmentDto();

    	//機材ID
    	goodsSpecificEquipmentDto.setEquipmentId(specificEquipmentItems.get(specificEquipmentIndex).getEquipmentId());
    	//機材名
    	goodsSpecificEquipmentDto.setSeEquipmentName(specificEquipmentItems.get(specificEquipmentIndex).getSeEquipmentName());

    	//コースチケット施術回数
    	goodsSpecificEquipmentDto.setRoundNo(this.goodsEquipmentSettingRoundNo);

		//選択済みに追加
		this.goodsSpecificEquipmentItems.add(goodsSpecificEquipmentDto);

		return null;
	}

	/**
	 * 特定機材取消
	 * @return
	 */
	public Class doDeleteEquipment() {

        //選択された特定機材を表示順序でソート
        Collections.sort(this.goodsSpecificEquipmentItems, new GoodsSpecificEquipmentDtoComparatorByDspOrder());

		//選択済みから削除
		for (int i = 0; i < goodsSpecificEquipmentItems.size(); i++) {

			if (goodsSpecificEquipmentItems.get(goodsSpecificEquipmentIndex).getEquipmentId().equals(goodsSpecificEquipmentItems.get(i).getEquipmentId())) {

				//今回追加されたもの
				if (goodsSpecificEquipmentItems.get(goodsSpecificEquipmentIndex).getGseSerialNumber() == null) {
					//今回追加されたもの
					if (goodsSpecificEquipmentItems.get(i).getGseSerialNumber() == null) {
						goodsSpecificEquipmentItems.remove(i);
						break;
					} else {
						continue;
					}
				//登録済みのもの
				} else {

					if (goodsSpecificEquipmentItems.get(goodsSpecificEquipmentIndex).getGseSerialNumber().equals(goodsSpecificEquipmentItems.get(i).getGseSerialNumber())) {
						goodsSpecificEquipmentItems.remove(i);
						break;
					}
				}
			}
		}

		return null;
	}

	/**
	 * 設定ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class doSetValueHmma024A6() {

    	if (this.goodsSpecificEquipmentItems == null) {
    		this.goodsSpecificEquipmentItems = new ArrayList<GoodsSpecificEquipmentDto>();
    	}

    	//設定対象回数のリストに設定対象回数以外のリストを追加
    	if (this.selectedGoodsSpecificEquipmentItemsBack != null) {

    		for (GoodsSpecificEquipmentDto dto : this.selectedGoodsSpecificEquipmentItemsBack) {
    			if (!goodsEquipmentSettingRoundNo.equals(dto.getRoundNo())) {
    				this.goodsSpecificEquipmentItems.add(dto.clone());
    			}
    		}
    	}

        //選択された特定機材を表示順序でソート
        Collections.sort(this.goodsSpecificEquipmentItems, new GoodsSpecificEquipmentDtoComparatorByDspOrder());

        this.selectedGoodsSpecificEquipmentItemsBack = null;

		return Hmma02403Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class doBack() {

		//バックアップから戻す。
		this.goodsSpecificEquipmentItems = null;
		this.goodsSpecificEquipmentItems = this.selectedGoodsSpecificEquipmentItemsBack;

		return Hmma02403Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 特定機材の選択
	 */
	public String getdoSelectEquipmentLinkOnclick() {
		return "dataSetLinkSubmit('includeChildBody:hmma024A6Form:specificEquipmentItems:" + specificEquipmentIndex + ":doSelectEquipment')";
	}

	/**
	 * 特定機材取消
	 * @return
	 */
	public String getdoDeleteEquipmentLinkOnclick() {
		return "dataSetLinkSubmit('includeChildBody:hmma024A6Form:goodsSpecificEquipmentItems:" + goodsSpecificEquipmentIndex + ":doDeleteEquipment')";
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 特定機材の選択有無
	 *
	 * @return
	 */
	public boolean isSelectedEquipment() {

		if (this.goodsSpecificEquipmentItems != null && this.goodsSpecificEquipmentItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}
}
