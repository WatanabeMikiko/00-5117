/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma001/Hmma00115Page.java,v 1.8 2010/08/12 04:08:56 anzawa Exp $
 * VERSION   : $Revision: 1.8 $
 * DATE      : $Date: 2010/08/12 04:08:56 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;
import net.arnx.jsonic.JSON;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 店舗グループ作成
 * @author kakuta
 *
 */
public class Hmma00115Page extends Hmma001Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 *　店舗グループ名
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	public String tenpoGroupName;

	/**
	 *　説明
	 */
	@PageScope
	@Length(maximum=400, target="doInsert")
	public String note;

	/**
	 * 登録するオフィスコードのリスト
	 */
	@PageScope
	public String regOfficeCdList;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00115Logic hmma00115Logic;

	/**
	 *　オフィスDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗一覧（from）
	 */
	@PageScope
	public String officeLeft;

	/**
	 * 店舗一覧（from）
	 */
	@PageScope
	public List<OfficeDto> officeLeftItems;

	/**
	 *
	 * @author shimajiri;2010/08/06
	 */
	public int officeLeftIndex;

	/**
	 * 店舗一覧（to）
	 */
	@PageScope
	public String officeRight;

	/**
	 *
	 * @author shimajiri;2010/08/06
	 */
	public int officeRightIndex;

	/**
	 * 店舗一覧（to）
	 */
	@PageScope
	public List<OfficeDto> officeRightItems;

	/**
	 * 所属店舗グループNO
	 */
	@SubapplicationScope
	public Integer syozokuGroupNo;

	/**
	 *　店舗グループNO
	 */
	@SubapplicationScope
	public Integer tenpoGroupNo;

	/**
	 * 検索店舗数
	 */
	@PageScope
	public Integer tenpoCnt;

	/**
	 * 選択店舗数
	 */
	@PageScope
	public Integer selectedTenpoCnt;

	/*----------------------------------------------*/
	/* Ajax用										*/
	/*----------------------------------------------*/
	/**
	 * オフィスコード
	 * @author shimajiri;2010/08/06
	 */
	public Integer officeCd;

	/**
	 * 全件選択フラグ
	 * @author shimajiri;2010/08/06
	 */
	public boolean allSelectFlg;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 店舗一覧を取得
		List<OfficeDto> oList;
		if (this.syozokuGroupNo == null) {
			oList =
				this.officeDao.selectByCompanyCd(this.hansokuUserDto.getCompanyCd());
		} else {
			oList =
				this.officeDao.selectByTenpoGroupNo(this.hansokuUserDto.getCompanyCd(), this.syozokuGroupNo);
		}

		this.officeLeftItems = new ArrayList<OfficeDto>();
		this.officeRightItems = new ArrayList<OfficeDto>();

		for (OfficeDto oDto : oList) {
			oDto.setOfficeLeft(oDto.getOfName());

			this.officeLeftItems.add(oDto);
		}

		this.allSelectFlg = false;
		this.selectedTenpoCnt = 0;
		this.tenpoCnt = this.officeLeftItems.size();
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
	 * 登録処理
	 * @return
	 */
	public Class doInsert() {

		//店舗が未選択の場合はワーニングメッセージ
		if (this.regOfficeCdList == null || this.regOfficeCdList.split(",").length == 0) {
    		this.facesMessageHelper.addWarnMessage("Wapp1016");
			return null;
		}

		this.hmma00115Logic.insert(this, this.hansokuUserDto);

		return Hmma00113Page.class;
	}

	/**
	 * 登録店舗への追加処理
	 * @author shimajiri;2010/08/06
	 * @return
	 */
	public OfficeDto ajaxAddSelected() {

		OfficeDto dto = new OfficeDto();

		dto = this.hmma00115Logic.getOffice(this.officeCd);

		dto.setOfficeLeft(dto.getOfName());

		//選択顧客リストをセッションに保持
		return dto;

	}

	/**
	 * すべて追加ボタン
	 * @return
	 */
	public Class doAllAddButton() {

		for(OfficeDto dto:this.officeLeftItems){

			dto.setOfficeRight(dto.getOfficeLeft());
			dto.setAddFlg(true);
		}
		this.officeRightItems = this.officeLeftItems;

		this.allSelectFlg = true;

		this.selectedTenpoCnt = this.tenpoCnt;
		return null;
	}

	/**
	 * すべて削除ボタン
	 * @return
	 */
	public Class doAllDelButton() {

		for(OfficeDto dto:this.officeLeftItems){

			dto.setAddFlg(false);
		}
		this.officeRightItems = null;

		this.allSelectFlg = false;

		this.selectedTenpoCnt = 0;

		return null;
	}

	/**
	 * 個別指定顧客リストの初期化
	 * @return
	 */
	public String ajaxInitSelectedList() {

		if (this.allSelectFlg == false) {
			return null;
		}

		List<OfficeDto> list = new ArrayList<OfficeDto>();
		if(!this.getHansokuUserDto().getCompanyCd().equals(this.syozokuGroupNo)){
			this.officeRightItems = this.officeDao.selectByComCdAndTgNo(this.getHansokuUserDto().getCompanyCd(),this.syozokuGroupNo);
		}else{
			this.officeRightItems = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());
		}
		for(int cnt = 0;cnt < this.officeRightItems.size();cnt++){
        	OfficeDto oDto = new OfficeDto();
        	oDto = this.officeRightItems.get(cnt);
    		list.add(oDto);
        }

		return JSON.encode(list);
	}


	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * 店舗グループ一覧画面への遷移
	 * @return
	 */
	public Class doHmma00113() {

		return Hmma00113Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */
	public boolean getAddButtonDisabled() {
		if (this.officeLeftItems.get(this.officeLeftIndex).isAddFlg()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonClass() {
		if (this.officeLeftItems.get(this.officeLeftIndex).isAddFlg()) {
			return "addButtonMG_off";
		} else {
			return "addButtonMG";
		}
	}

	/**
	 *  追加ボタンの名のダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonName() {
		return "addButton"+this.officeLeftItems.get(this.officeLeftIndex).getOfficeCd();
	}

	/**
	 *  追加ボタンの押下ダイナミックプロパティ
	 * @return　function名
	 */
	public String getAddButtonOnclick() {
		return "addTableRow(" + this.officeLeftItems.get(this.officeLeftIndex).getOfficeCd() + ");";
	}

	/**
	 * 行の色変え
	 * @author shimajiri;2010/08/09
	 * @return
	 */
	public String getOfrowClass(){
		return (this.officeLeftIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 店舗検索結果の有無
	 * @return　
	 */
	public boolean isableTenpoList() {

    	//検索顧客数
        if (this.officeLeftItems != null && this.officeLeftItems.size() > 0) {
        	return true;
        } else {
        	return false;
        }
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 所属添付グループあり判定
	 * @return
	 */
	public boolean isSyozokuTenpoGroupNo() {

		if (syozokuGroupNo != null) {
			return true;
		}

		return false;
	}

	/**
	 * 所属添付グループなし判定
	 * @return
	 */
	public boolean isNotSyozokuTenpoGroupNo() {

		return !isSyozokuTenpoGroupNo();
	}
}
