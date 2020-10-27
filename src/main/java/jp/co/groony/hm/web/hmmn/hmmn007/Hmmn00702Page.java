/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;

import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PopDesignDto;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * DTPデザイン詳細
 *
 * @author ikemoto
 *
 */
public class Hmmn00702Page extends Hmmn007Page {

/*----------------------------------------------*/
/* パラメータ項目									*/
/*----------------------------------------------*/

	/**
	 * カテゴリ番号
	 */
	@SubapplicationScope
	public Integer pcNo;
	/**
	 * デザイン番号
	 */
	@SubapplicationScope
	public Integer pdNo;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 縦画像フラグ
	 */
	@SubapplicationScope
	public boolean pdTateFlg;

	/**
	 * 表示順序
	 */
	@SubapplicationScope
	public Integer pdDispOrder;

	/**
	 * 画像URL
	 */
	@SubapplicationScope
	public String imageUrl;

	/**
	 * カテゴリ名L
	 */
	@SubapplicationScope
	public String pcName;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 画像横サイズ
	 */
	@SubapplicationScope
	public double pdSizeX;

	/**
	 * 画像縦サイズ
	 */
	@SubapplicationScope
	public double pdSizeY;

	/**
	 * 画像ファイル
	 */
	@SubapplicationScope
	public String pdImage;
	/**
	 * 登録ユーザ
	 */
	@SubapplicationScope
	public String regUser;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	public Timestamp regDate;
	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp updDate;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmmn00702Logic hmmn00702Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_007)
	public Class doHmmn00700() {

		//一覧画面に遷移
		return Hmmn00700Page.class;
	}

	/**
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmmn00703() {

		//変更画面に遷移
		return Hmmn00703Page.class;
	}

	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{
		//画面入力パラメータチェック
		if(null == this.pdNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//デザイン情報の取得
		PopDesignDto dto = this.hmmn00702Logic.imageSelectById(this.pcNo, this.pdNo);
		//ページにセット
		this.setPageInfo(dto);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(PopDesignDto dto){

		this.pcName = dto.getPcName();
		this.pdSizeX = dto.getPdSizeX();
		this.pdSizeY = dto.getPdSizeY();
    	this.pdTateFlg = dto.isPdTateFlg();
    	this.pdDispOrder = dto.getPdDispOrder();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.updDate = dto.getTimestamp();
		this.imageUrl = dto.getImageUrl();
		this.pdImage = dto.getPdImage();
	}

	/**
	 * 画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getImageUrlSrc(){
		return this.imageUrl;
	}

	/**
	 * 画像縦横[ダイナミックプロパティ]
	 * @return
	 */
	public String getpdTate(){
		if (this.pdTateFlg) {
			return "縦画像";
		} else {
			return "横画像";
		}
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}
}
