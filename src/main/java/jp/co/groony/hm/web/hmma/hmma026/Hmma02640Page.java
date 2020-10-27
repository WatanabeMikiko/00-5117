/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;


import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterPeriodDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレターTOP
 * @author shimajiri;2010/12/16
 *
 */
public class Hmma02640Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * ニュースレター配信開始
	 * @author shimajiri;2010/12/16
	 */
	@Required(target="doSetting")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doSetting")
	@SubapplicationScope
	public Timestamp psmNewsLetterStart;

	/**
	 * 自動マーケティング期間(to)
	 * @author shimajiri;2010/12/16
	 */
	@Required(target="doSetting")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doSetting")
	@SubapplicationScope
	public Timestamp psmNewsLetterEnd;

	/**
	 * 自動マーケティング管理
	 * @author shimajiri;2010/12/16
	 */
	@PageScope
	public NewsLetterPeriodDto nlPeriodDto;
	/**
	 * 自動マーケティング管理リスト（値保存用）
	 * @author shimajiri;2010/12/16
	 */
	@SubapplicationScope
	public List<NewsLetterPeriodDto> nlPeriodDtoList;

	/**
	 * RFMグループ
	 * @author shimajiri;2010/12/16
	 */
	@SubapplicationScope
	public Integer rfgCd;

	/**
	 * 自動クーポン設定済みフラグ
	 * @author shimajiri;2010/12/16
	 */
	@PageScope
	public boolean marketingCouponAuto;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/12/16
	 */
	public transient Hmma02640Logic hmma02640Logic;
	/**
	 * 画面ID
	 * @author shimajiri;2010/12/16
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02640";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @author shimajiri;2010/12/16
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

		//店舗グループセット
		this.initTenpoGroup(true);

		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/12/16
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
	 * 
	 * @author shimajiri;2010/12/16
	 */
	public void setAuthority() {
		//自動マーケティング期間の設定
		this.nlPeriodDto = this.hmma02640Logic.selNewsLetterPiriodByTenpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		if(this.nlPeriodDto == null){
			this.psmNewsLetterStart = null;
			this.psmNewsLetterEnd = null;
		}else{
			this.psmNewsLetterStart = this.nlPeriodDto.getPsmNewsLetterStart();
			this.psmNewsLetterEnd = this.nlPeriodDto.getPsmNewsLetterEnd();
		}
		//自動マーケティング管理の保存（値が消えてしまう時のため）
		this.nlPeriodDtoList = new ArrayList<NewsLetterPeriodDto>();
		this.nlPeriodDtoList.add(this.nlPeriodDto);

	}

	/**
	 * @author shimajiri;2010/12/16
	 * 店舗グループ変更処理
	 */
	public Class doTenpoGroupChange() {

		//自動マーケティング期間の設定
		this.nlPeriodDto = this.hmma02640Logic.selNewsLetterPiriodByTenpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		if(this.nlPeriodDto == null){
			this.psmNewsLetterStart = null;
			this.psmNewsLetterEnd = null;
		}else{
			this.psmNewsLetterStart = this.nlPeriodDto.getPsmNewsLetterStart();
			this.psmNewsLetterEnd = this.nlPeriodDto.getPsmNewsLetterEnd();
		}
		//自動マーケティング管理の保存（値が消えてしまう時のため）
		this.nlPeriodDtoList = new ArrayList<NewsLetterPeriodDto>();
		this.nlPeriodDtoList.add(this.nlPeriodDto);


		return null;
	}

	/**
	 * 設定
	 * @author shimajiri;2010/12/16
	 * @return
	 */
	public Class doSetting() throws Exception{

		//保存用リストから復元
		this.nlPeriodDto = this.nlPeriodDtoList.get(0);

		//設定
		this.hmma02640Logic.setPosSystemManage(this);

		//保存用リスト再設定
		this.nlPeriodDto = this.hmma02640Logic.selNewsLetterPiriodByTenpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		this.nlPeriodDtoList = new ArrayList<NewsLetterPeriodDto>();
		this.nlPeriodDtoList.add(this.nlPeriodDto);

		return null;
	}

	/*----------------------------------------------*/
	/* 画面遷移									　　*/
	/*----------------------------------------------*/
	/**
	 * 自動クーポン設定画面遷移
	 * @author shimajiri;2010/12/16
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doHmma02613() {

		return Hmma02613Page.class;

	}

	/**
	 * 手動クーポン設定画面遷移
	 * @author shimajiri;2010/12/16
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doHmma02614() {

		return Hmma02614Page.class;

	}

	/**
	 * ニュースレターメニュー画面遷移
	 * @author shimajiri;2010/12/16
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,schTenpoGroup,selectTenpoGroupName")
	public Class doHmma02601() {

		return Hmma02601Page.class;

	}

	/**
	 * ニュースレターテンプレート一覧画面遷移
	 * @author shimajiri;2010/12/16
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doHmma02620() {

		return Hmma02620Page.class;

	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/
	/**
	 * 店舗切り替えボタン表示可否
	 * @author shimajiri;2010/12/16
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

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @author shimajiri;2010/12/16
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
