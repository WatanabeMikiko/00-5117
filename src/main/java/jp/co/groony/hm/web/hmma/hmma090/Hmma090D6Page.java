/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma001/Hmma00116Page.java,v 1.7 2010/08/12 04:08:56 anzawa Exp $
 * VERSION   : $Revision: 1.7 $
 * DATE      : $Date: 2010/08/12 04:08:56 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RinxEventGroupDto;
import net.arnx.jsonic.JSON;

/**
 * イベント用店舗グループ追加・編集
 * @author kakuta
 *
 */
public class Hmma090D6Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 *　イベントグループ名
	 */
	@PageScope
	@Required(target="doSave")
	@Length(maximum=100, target="doSave")
	public String rinxEventGroupName;

	/**
	 * 登録する店舗コードのリスト
	 */
	public String regOfficeCdList;

	/**
	 * 削除する店舗コードのリスト
	 */
	public String delOfficeCdList;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090D6Logic hmma090D6Logic;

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
	 * 店舗一覧（from）インデックス
	 */
	public int officeLeftIndex;

	/**
	 * 店舗一覧（to）
	 */
	@PageScope
	public String officeRight;

	/**
	 * 店舗一覧（to）インデックス
	 */
	public int officeRightIndex;

	/**
	 * 店舗一覧（to）
	 */
	@PageScope
	public List<OfficeDto> officeRightItems;

	/**
	 * イベント用店舗グループDTO
	 */
	@PageScope
	public RinxEventGroupDto rinxEventGroupDto;

	/**
	 *　イベントグループコード
	 */
	@SubapplicationScope
	public Integer rinxEventGroupCd;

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

	/**
	 * 店舗追加メッセージフラグ
	 */
	public boolean addTenpoFlag = false;

	/*----------------------------------------------*/
	/* Ajax用										*/
	/*----------------------------------------------*/
	/**
	 * 店舗コード
	 */
	public Integer officeCd;

	/**
	 * 全件選択フラグ
	 */
	public boolean allSelectFlg;

	/**
	 * 新規初期選択フラグ
	 */
	public boolean initFlg;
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

		if (this.rinxEventGroupCd == null) {
			//新規
			this.rinxEventGroupDto = new RinxEventGroupDto();
			//店舗グループに所属する店舗一覧を取得
			this.officeRightItems = new ArrayList<OfficeDto>();
			//新規追加
			this.initFlg = true;
		} else {
			//更新
			// ベント用店舗グループDTOを取得
			this.rinxEventGroupDto = this.hmma090D6Logic.getRinxEventGroupDto(this.hansokuUserDto.getCompanyCd(), this.rinxEventGroupCd);
			// 店舗グループ名設定
			this.rinxEventGroupName = rinxEventGroupDto.getRinxEventGroupName();
			// 店舗グループに所属する店舗一覧を取得
			this.officeRightItems = this.hmma090D6Logic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.rinxEventGroupCd);
			this.initFlg = false;
		}
		// 店舗一覧を取得
		this.officeLeftItems = this.officeDao.selectByCompanyCd(this.hansokuUserDto.getCompanyCd());
		for (OfficeDto oDto : this.officeLeftItems) {
			oDto.setOfficeLeft(oDto.getOfName());
		}
		this.selectedTenpoCnt = 0;
		for (OfficeDto orDto : this.officeRightItems) {
			for(OfficeDto olDto:this.officeLeftItems){
				if(orDto.getOfficeCd().equals(olDto.getOfficeCd())){
					olDto.setAddFlg(true);
					this.selectedTenpoCnt++;
				}
			}
		}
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
	 * 登録更新処理
	 * @return
	 */
	public Class doSave() {

		//店舗が未選択の場合はワーニングメッセージ
		if (this.regOfficeCdList == null || this.regOfficeCdList.length() == 0) {
			this.facesMessageHelper.addWarnMessage("Wapp1016");
			return null;
		}
		hmma090D6Logic.insertUpdate(this, this.hansokuUserDto);
		if (this.addTenpoFlag) {
			FacesMessageUtil.addInfoMessage("Iapp1026");
		}
		return Hmma090D5Page.class;
	}


	/**
	 * 登録店舗への追加処理
	 * @return
	 */
	public OfficeDto ajaxAddSelected() {

		OfficeDto dto = new OfficeDto();

		dto = this.hmma090D6Logic.getOffice(this.getHansokuUserDto().getCompanyCd(), this.officeCd);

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
		this.initFlg = true;			//initTableRowが動作するのでajaxInitSelectedListが実行されないようにする。
		this.selectedTenpoCnt = 0;

		return null;
	}

	/**
	 * 個別指定顧客リストの初期化
	 * @return
	 */
	public String ajaxInitSelectedList() {

		List<OfficeDto> list = null;
		if(this.initFlg){
			return null;
		}
		if (this.allSelectFlg) {
			list = this.hmma090D6Logic.getOfficeListAll(this.hansokuUserDto.getCompanyCd());
			return JSON.encode(list);
		}
		list = this.hmma090D6Logic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.rinxEventGroupCd);
		return JSON.encode(list);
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
	 * @return
	 */
	public String getOfrowClass(){
		return (this.officeLeftIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 店舗検索結果の有無
	 * @return　
	 */
	public boolean isTableTenpoList() {

		//検索顧客数
		if (this.officeLeftItems != null && this.officeLeftItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 新規判定
	 * @author kakuta
	 * 
	 * @return true:新規、false:以外(追加)
	 */
	public boolean isAddMode() {
		if (this.rinxEventGroupCd == null) {
			return true;
		}
		return false;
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
}
