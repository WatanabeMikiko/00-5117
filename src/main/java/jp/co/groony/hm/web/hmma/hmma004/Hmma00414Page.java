/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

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
public class Hmma00414Page extends Hmma004Page {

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
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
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
	public transient Hmma00414Logic hmma00414Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma004_hmma00400";
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 変更画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="ctNo,ctDtoForUpdItems,schCtName,pageNum00412,sortType00412,pageLimit00412")
	public Class doHmma00415() {

		//変更画面に遷移
		return Hmma00415Page.class;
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
		this.ctDtoForUpdItems.add(this.hmma00414Logic.selMgcTemplateById(this.ctNo, this.getHansokuUserDto().getCompanyCd()));
		//ページにセット
		this.setInitPageInfo();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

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
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00460-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
