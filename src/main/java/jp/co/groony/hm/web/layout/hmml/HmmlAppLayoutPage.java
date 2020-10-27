package jp.co.groony.hm.web.layout.hmml;

import java.io.IOException;

import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 * LiveMembersアプリ用レイアウト
 * @author shirokawa
 */
public class HmmlAppLayoutPage extends HmmlPage {

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客コード
	 */
	public Integer kokyakuCd;

	/**
	 * Androidアプリフラグ
	 */
	public Boolean androidAppFlag;
	/**
	 * iosアプリフラグ
	 */
	public Boolean iosAppFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient HmmlLayoutLogic hmmlLayoutLogic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 * @throws Exception
	 */
	public Class<? extends HmmlPage> initialize() throws Exception {

		this.pointActiveFlg = this.hmmlLayoutLogic
				.getPointActiveFlg(this.kokyakuLoginDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException{

		if(this.androidAppFlag == null){
			this.androidAppFlag = false;
		}
		if(this.iosAppFlag == null){
			this.iosAppFlag = false;
		}
		if(this.androidAppFlag && this.iosAppFlag){
			this.androidAppFlag = false;
			this.iosAppFlag = false;
		}

		return null;
	}

}
