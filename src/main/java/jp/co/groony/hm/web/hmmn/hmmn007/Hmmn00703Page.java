/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PopDesignDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * DTPデザイン編集
 * @author ikemoto
 *
 */
public class Hmmn00703Page extends Hmmn007Page{

/*----------------------------------------------*/
/* パラメータ項目									*/
/*----------------------------------------------*/

	/**
	 * カテゴリ番号
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public Integer pcNo;
	/**
	 * デザイン番号
	 */
	@SubapplicationScope
	public Integer pdNo;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 添付画像
	 */
	@PageScope
	public UploadedFile uploadedFile;

	/**
	 * 縦画像フラグ
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public boolean pdTateFlg;

	/**
	 * 表示順序
	 */
	@SubapplicationScope
	public Integer pdDispOrder;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * カテゴリリスト
	 */
	@PageScope
	public List<FormListDto> pcNoItems;

	/**
	 * 縦横フラグリスト
	 */
	@PageScope
	public List<FormListDto> pdTateFlgItems;

	/**
	 * 画像URL
	 */
	@SubapplicationScope
	public String imageUrl;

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
	@PageScope
	public String pdImage;
	/**
	 * 登録ユーザ
	 */
	@PageScope
	public String regUser;
	/**
	 * 登録日付
	 */
	@PageScope
	public Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	@PageScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@PageScope
	public Timestamp updDate;
	/**
	 * 更新前カテゴリ番号
	 */
	@PageScope
	public Integer prePcno;
	/**
	 * 更新前画像ファイル
	 */
	@PageScope
	public String prePdImage;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00703Logic hmmn00703Logic;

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
	 * @return
	 */
	public Class initialize() throws Exception{

		//画面入力パラメータチェック
		if(null == this.pdNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//カテゴリリストを取得
		this.pcNoItems = this.hmmn00703Logic.selectCategory();

		//デザイン情報の取得
		PopDesignDto dto = this.hmmn00703Logic.imageSelectById(this.pcNo, this.pdNo);
		//更新前カテゴリ保持
		this.prePcno = dto.getPcNo();
		this.prePdImage = dto.getPdImage();

		pdTateFlgItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DTP_DESINE_TATE);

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
	 * DTPデザイン更新トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_007 + ",pcNo,pdNo")
	public Class doUpdate()
	throws SRuntimeException, IOException, InterruptedException {

		//データチェック
		this.hmmn00703Logic.validateData(this.uploadedFile);

		//更新
		this.hmmn00703Logic.doUpdate(this);

		//一覧画面に遷移
		return Hmmn00702Page.class;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(PopDesignDto dto){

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
	public String getImageUrlHref(){
		return this.imageUrl;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

}
