/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponTemplateDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * クーポンテンプレート詳細画面ページクラス
 * @author ikemoto
 *
 */
public class Hmma01384Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer ctNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@PageScope
	public String ctName;
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String ctText;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート情報（更新用）
	 */
	@SubapplicationScope
	public List<CouponTemplateDto> ctDtoForUpdItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 *
	 */
	public transient FacesContext facesContext;
	/**
	 * 画面ロジック
	 */
	public transient Hmma01384Logic hmma01384Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 変更画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="ctNo,ctDtoForUpdItems,schCtName,pageNum01382,sortType01382,pageLimit01382")
	public Class doHmma01385() {

		//変更画面に遷移
		return Hmma01385Page.class;
	}
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		if(null == this.ctNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//テンプレート情報の取得
		this.ctDtoForUpdItems = new ArrayList<CouponTemplateDto>();
		this.ctDtoForUpdItems.add(this.hmma01384Logic.selCTemplateById(this.ctNo, this.getHansokuUserDto().getCompanyCd()));
		//ページにセット
		this.setInitPageInfo();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {

		//画面情報の初期設定
		this.ctName = this.ctDtoForUpdItems.get(0).getCtName();
		//this.mgName = this.mgtDtoForUpd.getMgtMgName();
		/* 2009/03/30 ikemoto 複数添付対応
		if(this.mgtDtoForUpd.isMgtImageFlg()){
			this.mgtImage = this.mgtDtoForUpd.getMgtImage();
			this.imageUrl = this.mgtDtoForUpd.getImageUrl() + "?newwindow=true";
		}
		*/
		this.ctText = this.ctDtoForUpdItems.get(0).getCtCouponHtml();
		this.regDate = this.ctDtoForUpdItems.get(0).getRegDate();

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
