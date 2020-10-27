/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.WorkStanbyHourDto;

import org.seasar.teeda.extension.annotation.convert.IntegerConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 施術時間調整Pageクラス
 * @author kakuta
 */
public class Hmma090D2Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 商品グループ別施術時間調整一覧リスト
	 */
	@PageScope
	public List<WorkStanbyHourDto> workStanbyHourItems;

	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroup;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 施術目安時間調整
	 */
	@PageScope
	@IntegerConverter(objectMessageId="Eapp1944")
	@Required(target="doUpdate")
	@LongRange(minimum = -99, maximum = 999, target="doUpdate")
	public Integer adjustmentTime;

	/**
	 * 所属店舗
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * スタッフ名
	 */
	@PageScope
	public String staffName;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 販促ユーザDTO
	 */
	@SubapplicationScope
	public HansokuUserDto targetHansokuUserDto;

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090D2Logic hmma090D2Logic;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090D2";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//商品グループ別施術時間調整一覧リスト取得
		this.workStanbyHourItems = hmma090D2Logic.getWorkStanbyHourItems(targetHansokuUserDto);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 所属店舗設定
		this.tenpoGroupName = this.targetHansokuUserDto.getTenpoGroupName();
		//スタッフ名設定
		this.staffName = this.targetHansokuUserDto.getHaUserName();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;

	}

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 更新
	 * @return
	 */
	public String doUpdate() throws IOException {

		//更新処理
		this.hmma090D2Logic.update(this.workStanbyHourItems, this.hansokuUserDto);

		//商品グループ別施術時間調整一覧リスト取得
		this.workStanbyHourItems = hmma090D2Logic.getWorkStanbyHourItems(targetHansokuUserDto);

		FacesMessageUtil.addInfoMessage("Iapp000e");

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

}
