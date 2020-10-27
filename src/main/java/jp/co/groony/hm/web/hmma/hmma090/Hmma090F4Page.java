package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KarteSettingDto;

/**
 * 電子カルテ設定
 * @author shirokawa
 */
public class Hmma090F4Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * カルテ設定DTO
	 */
	public KarteSettingDto karteSettingDto;

	/**
	 * カルテ種別
	 */
	@Required
	@PageScope
	public Integer karteType;

	/**
	 * カルテ種別リスト(select用データ)
	 */
	@PageScope
	public List<HashMap<String, String>> karteTypeItems;

	/**
	 * オフィス用
	 */
	@SubapplicationScope
	public String ofName;

	@SubapplicationScope
	public int officeCd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090F4Logic hmma090F4Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090F4";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090F4Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.karteTypeItems = this.hmma090F4Logic.createListBoxData(this.getHansokuUserDto().getCompanyCd());

		//カルテ設定の取得
		this.karteSettingDto = this.hmma090F4Logic.selectKarteSetting(this.getHansokuUserDto().getCompanyCd(),this.officeCd);

		this.karteType = this.karteSettingDto.getKarteType();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 設定
	 * @return
	 */
	public Class doSetting() throws Exception{

		//設定
		this.hmma090F4Logic.setKarteSetting(this);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
