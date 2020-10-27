/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 *
 * LiveMembers設定
 * 予約メール事前通知日数初期値
 *
 * @author h.takahashi
 *
 */
public class Hmma090M1Page extends Hmma090Page  {

	/**
	 * 画面ロジック
	 */
	public transient Hmma090M1Logic hmma090M1Logic;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 予約メール事前通知日数
	 */
	@PageScope
	@Required
	public Integer defReservationMailDays;

	/**
	 * 予約メール事前通知日数リスト
	 */
	@PageScope
	@Required
	public List<FormListDto> defReservationMailDaysItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.defReservationMailDays = this.hmma090M1Logic.getDefReservationMailDays(this.hansokuUserDto.getCompanyCd());

		//予約メール事前通知日数リスト設定
		this.defReservationMailDaysItems =
			this.hmma090M1Logic.getDefReservationMailDaysList();

    	//LM設定の権限
    	this.hmma090M1Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090M1Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "16");

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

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
		hmma090M1Logic.update(this.defReservationMailDays, this.hansokuUserDto);

		FacesMessageUtil.addInfoMessage("Iapp1981");

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

}
