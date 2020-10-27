/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.apache.commons.lang.StringUtils;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

/**
 * 小口精算-出納簿設定
 * 
 * @author S.Kubota
 * 
 */
public class Hmma03102Page extends Hmma031Page {

	/*----------------------------------------------*/
	/* 画面入力項目                                 */
	/*----------------------------------------------*/

	/**
	 * 管理方法（1:ドロア在高管理,2:別管理）
	 */
	@PageScope
	public Integer managementType;
	
	/**
	 * 今の管理方法が有効かどうか
	 */
	@PageScope
	public boolean availableManagementType;

	/**
	 * ドロア
	 */
	@PageScope
	public boolean availableBalanceInput;

	/**
	 * 明日の日付
	 */
	@PageScope
	public String dispTommorow;

	/**
	 * 店舗コード
	 */
	@Required(target = "doInsertBalance")
	@SubapplicationScope
	public Integer schOfficeCd;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String schOfficeName;

	/**
	 * 店舗リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schOfficeCdItems;

//	/**
//	 * 店舗リスト(検索条件)
//	 */
//	@SubapplicationScope
//	public List<Integer> schOfficeCdList = new ArrayList<Integer>();

	/**
	 * ドロア残高登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doInsertBalance")
	public Timestamp createDate;

	/**
	 * ドロア残高（追加用）
	 */
	@Required(target = "doInsertBalance")
	@NumberLength(integralMax = 9, target = "doInsertBalance")
	@PageScope
	public Integer drawerBalance;

	/*----------------------------------------------*/
	/* 画面表示項目                                 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目                                 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目                                 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移操作情報                           */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数                                   */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma03102Logic hmma03102Logic;

	/*----------------------------------------------*/
	/* メソッド                                     */
	/*----------------------------------------------*/

	/**
	 * 初期処理
	 * 
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.isHaveAuthority();

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma03102Logic.getTenpoGroupName(
				this.getHansokuUserDto().getTenpoGroupNo());

		// DBより出納簿設定を取得する。
		this.managementType= this.hmma03102Logic.getManagementType(
				this.hansokuUserDto.getCompanyCd());
		
		this.availableManagementType = this.hmma03102Logic.isAvailableManagementType(
				this.hansokuUserDto.getCompanyCd());
		
		this.availableBalanceInput = this.hmma03102Logic.isAvailableBalanceInput(
				this.hansokuUserDto.getCompanyCd());
		
		Date today = GrDate.getSysDate();
		Date tomorrow = GrDate.addDate(today, 1);
		this.dispTommorow = GrDate.dateToStr(tomorrow, "MM/dd");

		return null;
	}

	/**
	 * 描画前処理
	 * 
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 権限設定
		this.setAuthority();

		// 店舗リスト(プルダウン)取得
		this.schOfficeCdItems
				= this.hmma03102Logic.getSchOfficeList(this);
		// 日付
		this.createDate = this.setCurrentDate(false);

		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * 
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority() {

	}

	/**
	 * 更新
	 * 
	 * @return
	 */
	public String doUpdate() throws IOException {

		int currentManagementType = hmma03102Logic.getManagementType(this.hansokuUserDto.getCompanyCd());
		if (currentManagementType == this.managementType) {
			// 変更されていません
			FacesMessageUtil.addInfoMessage("Iapp1315");
		} else {

			// 更新処理
			hmma03102Logic.updateManagementType(
					this.managementType, this.hansokuUserDto);

			// 更新メッセージ設定
			FacesMessageUtil.addInfoMessage("Iapp1314");
		}
		// まだ有効じゃないかもしれない
		this.availableManagementType = this.hmma03102Logic.isAvailableManagementType(
				this.hansokuUserDto.getCompanyCd());
		this.availableBalanceInput = this.hmma03102Logic.isAvailableBalanceInput(
				this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * ドロア残高の登録
	 * @return
	 * @throws IOException
	 */
	public String doInsertBalance() throws IOException {

		Date _createDate;
		try {
			_createDate = GrDate.timestampToDate(this.createDate);
		} catch (ParseException e) {
			return null;
		}
		//ドロア残高の登録
		int retVal = hmma03102Logic.insertBalance(
				this.hansokuUserDto, this.schOfficeCd, _createDate, this.drawerBalance);

		//登録メッセージ出力
		this.schOfficeName = this.getOfficeName(schOfficeCd);
		String strCreateDate = GrDate.timestampToStr(createDate, "yyyy/MM/dd");
		Object[] args = {this.schOfficeName, strCreateDate, this.drawerBalance};
		FacesMessageUtil.addInfoMessage("Iapp1316", args);

		this.availableBalanceInput = this.hmma03102Logic.isAvailableBalanceInput(
				this.hansokuUserDto.getCompanyCd());

		//入力内容の初期化
		initInputField();

		return null;
	}

	/**
	 * 店舗名をリスト内から取得する。
	 * @param officeCd 会社コード
	 * @return 会社名
	 */
	private String getOfficeName(Integer officeCd) {

		// 返却値：店舗名
		String officeName = StringUtils.EMPTY;
		// 引数が空の場合
		if (officeCd == null) {
			return officeName;
		}
		
		// 店舗名の取得
		for (FormListDto formListDto : this.schOfficeCdItems) {
			if (!formListDto.getValue().equals(String.valueOf(officeCd))) {
				continue;
			}
			officeName = formListDto.getLabel();
			break;
		}
		return officeName;
	}

	/**
	 * 入力領域のクリアメソッド
	 */
	private void initInputField() {
		this.createDate = this.setCurrentDate(false);
		this.schOfficeCdItems = this.hmma03102Logic.getSchOfficeList(this);
		this.drawerBalance = null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド                           */
	/*----------------------------------------------*/

	@Override
	public Class<?> doHmma03100() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03100();
	}

	@Override
	public Class<?> doHmma03102() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03102();
	}

	@Override
	public Class<?> doHmma03103() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03103();
	}

	@Override
	public Class<?> doHmma03105() {

		// 入力領域のクリア
		initInputField();

		return super.doHmma03105();
	}

}
