/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 登録フォーム作成開始
 *
 * @author ikemoto
 *
 */
public class Hmma00410Page extends Hmma004Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

	/**
	 * 登録フォーム存在フラグ
	 */
	@SubapplicationScope
	public boolean formNotExistFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00410Logic hmma00410Logic;
	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma004_hmma00400";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ※サブウインドウから戻ったときもコールされます。
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		this.formNotExistFlg = true;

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
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doHmma00400() {

		//一覧画面に遷移
		return Hmma00400Page.class;
	}

	/**
	 * クーポン画面遷移
	 * @return
	 */
	public Class doHmma00411() {

		//一覧画面に遷移
		return Hmma00411Page.class;
	}

	/**
	 * 登録フォーム作成画面へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400,mgNo,formNotExistFlg")
	public Class doHmma00460()
	throws SRuntimeException, IOException {

		//メルマガTBLの更新。「フォームからの登録顧客を読者グループに追加する
		hmma00410Logic.formUserEnable(this.getHansokuUserDto().getCompanyCd(), this.mgNo);

		//登録フォーム作成画面へ
		return Hmma00460Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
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
