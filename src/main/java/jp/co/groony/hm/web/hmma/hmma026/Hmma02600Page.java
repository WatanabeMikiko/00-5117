/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;


import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AutoMarketingDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 自動マーケティングTOP
 * @author shirokawa
 *
 */
public class Hmma02600Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 自動マーケティング期間(from)
	 */
	@SubapplicationScope
	public Timestamp psmAutoMarketingPFrom;

	/**
	 * 自動マーケティング期間(from)登録用
	 */
	@Required(target="doSetting")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doSetting")
	@PageScope
	public Timestamp psmAutoMarketingPFromForReg;

	/**
	 * 自動マーケティング期間(to)
	 */
	@SubapplicationScope
	public Timestamp psmAutoMarketingPTo;

	/**
	 * 自動マーケティング期間(to)登録用
	 */
	@Required(target="doSetting")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doSetting")
	@PageScope
	public Timestamp psmAutoMarketingPToForReg;

	/**
	 * 自動マーケティング管理
	 */
	@PageScope
	public AutoMarketingDto amDto;
	/**
	 * 自動マーケティング管理リスト（値保存用）
	 */
	@SubapplicationScope
	public List<AutoMarketingDto> amDtoList;

	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;

	/**
	 * 自動クーポン設定済みフラグ
	 */
	@PageScope
	public boolean marketingCouponAuto;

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
	public transient Hmma02600Logic hmma02600Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02600";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}
		
		if(this.previousViewId.indexOf("Hmma026") == -1){
			this.schTenpoGroup = this.schTenpoGroupRedirect;
			this.schTenpoGroupRedirect = null;
		}
		
		//店舗グループセット
		this.initTenpoGroup(true);

		//自動マーケティング期間の設定
		this.amDto = this.hmma02600Logic.selAutoMarketingByTenpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		if(this.amDto == null){
			this.psmAutoMarketingPFrom = null;
			this.psmAutoMarketingPTo = null;
		}else{
			this.psmAutoMarketingPFrom = this.amDto.getPsmAutoMarketingPFrom();
			this.psmAutoMarketingPTo = this.amDto.getPsmAutoMarketingPTo();
		}
		//自動マーケティング管理の保存（値が消えてしまう時のため）
		this.amDtoList = new ArrayList<AutoMarketingDto>();
		this.amDtoList.add(this.amDto);

		//自動クーポン設定可否取得
		this.marketingCouponAuto = this.hmma02600Logic.isMcCouponAuto(this.hansokuUserDto.getCompanyCd(),Integer.valueOf(this.schTenpoGroup));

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
		//権限設定
		this.setAuthority();

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 店舗グループ変更処理
	 */
	public Class doTenpoGroupChange() {

		//自動マーケティング期間の設定
		this.amDto = this.hmma02600Logic.selAutoMarketingByTenpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		if(this.amDto == null){
			this.psmAutoMarketingPFrom = null;
			this.psmAutoMarketingPTo = null;
		}else{
			this.psmAutoMarketingPFrom = this.amDto.getPsmAutoMarketingPFrom();
			this.psmAutoMarketingPTo = this.amDto.getPsmAutoMarketingPTo();
		}
		//自動マーケティング管理の保存（値が消えてしまう時のため）
		this.amDtoList = new ArrayList<AutoMarketingDto>();
		this.amDtoList.add(this.amDto);

		//自動クーポン設定可否取得
		this.marketingCouponAuto = this.hmma02600Logic.isMcCouponAuto(this.hansokuUserDto.getCompanyCd(),Integer.valueOf(this.schTenpoGroup));

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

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


	/**
	 * 自動クーポン設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doHmma02613() {

		return Hmma02613Page.class;

	}

	/**
	 * 手動クーポン設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup, excludeGoodsId")
	public Class doHmma02614() {

		return Hmma02614Page.class;

	}

	/**
	 * ニュースレターメニュー画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,schTenpGroup,selectTenpoGroupName")
	public Class doHmma02601() {

		return Hmma02601Page.class;

	}

	/**
	 * ニュースレターテンプレート一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doHmma02620() {

		return Hmma02620Page.class;

	}

	/**
	 * 設定
	 * @return
	 */
	public Class doSetting() throws Exception{

		//保存用リストから復元
		this.amDto = this.amDtoList.get(0);

		//設定
		this.hmma02600Logic.setPosSystemManage(this);

		//保存用リスト再設定
		this.amDto = this.hmma02600Logic.selAutoMarketingByTenpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		this.amDtoList = new ArrayList<AutoMarketingDto>();
		this.amDtoList.add(this.amDto);

		return null;
	}

}
