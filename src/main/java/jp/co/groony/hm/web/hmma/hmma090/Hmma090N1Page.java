/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserAllDspOrderDto;
import jp.co.groony.hm.dto.HaUserDspOrderDto;
import jp.co.groony.hm.dto.HaUserTenpoGroupDspOrderDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 全店担当者表示順設定 画面
 * @author
 *
 */
public class Hmma090N1Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09084";

	/**
	 * スタッフ 性別 Icon 男性
	 */
	private static final String ICO_SEX_EP_MAN = "../../../img/hmma/icon/bis_man.png";
	/**
	 * スタッフ 性別 Icon 女性
	 */
	private static final String ICO_SEX_EP_WOMAN = "../../../img/hmma/icon/bis_women.png";
	/**
	 * スタッフ 性別 Icon その他
	 */
	private static final String ICO_SEX_EP_OTHER = "../../../img/hmma/icon/bis_other.png";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090N1Logic hmma090N1Logic;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 担当スタッフ表示順一覧
	 */
	@PageScope
	public List<HaUserTenpoGroupDspOrderDto> haUserTenpoGroupDspOrderItems;

	/**
	 * 担当スタッフ表示順 Index
	 */
	@PageScope
	public int haUserTenpoGroupDspOrderIndex;

	/**
	 * 担当者名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 予約対応可能人数
	 */
	@PageScope
	public Integer reservationCapacity;

	/**
	 * 性別
	 */
	@PageScope
	public String haUserSex;

	/**
	 * 職種
	 */
	@PageScope
	public String haUserRoleName;

	/**
	 * ユーザID
	 */
	@PageScope
	public String haUserId;

	/**
	 * 表示順序
	 */
	@PageScope
	public Integer dspOrder;

	/*----------------------------------------------*/
	/* 入力項目										*/
	/*----------------------------------------------*/
	/**
	 * 選択肢
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;

	/**
	 * 店舗コード
	 *
	 */
	@PageScope
	public Integer tenpoGroup;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗の設定
		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), true, true, false);
		}


		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma090N1Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 更新
	 * @return Class
	 */
	public Class<?> doUpdate() {

		// 担当スタッフ表示順登録
		this.hmma090N1Logic.registHaUserDspOrder(this.getHansokuUserDto().getCompanyCd(),
													this.haUserTenpoGroupDspOrderItems, this.getHansokuUserDto().getHaUserId(), this.tenpoGroup);

		//システム更新OKのときメッセージの表示
		FacesMessageUtil.addInfoMessage("Iapp000e");

		return null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchTenpo() {

		// 表示データ取得
			this.haUserTenpoGroupDspOrderItems =
				this.hmma090N1Logic.getHaUserTenpoGroupDspOrderList(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroup);

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 性別 ICON 指定
	 * @return 画像ファイルパス
	 */
	public String getKyaSexImgSrc() {

		if(GrStr.isBlank(this.haUserSex)) {
			return ICO_SEX_EP_OTHER;
		} else if( HmConst.SEX_MAN.equals(this.haUserSex) ) {
			return ICO_SEX_EP_MAN;
		} else if( HmConst.SEX_WOMAN.equals(this.haUserSex) ) {
			return ICO_SEX_EP_WOMAN;
		} else {
			return ICO_SEX_EP_OTHER;
		}
	}

	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return HMMAレイアウトHTML 文字列
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
