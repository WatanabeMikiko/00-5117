/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma090/Hmma09055Page.java,v 1.4 2010/09/07 03:53:33 anzawa Exp $
 * VERSION   : $Revision: 1.4 $
 * DATE      : $Date: 2010/09/07 03:53:33 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.MarketingCouponDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 新規会員用クーポンの追加
 * @author kakuta
 */
public class Hmma09055Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード
	 */
	@PageScope
	@Required
	public Integer schTenpoGroup;

	/**
	 * クーポンタイトル
	 */
	@Length(maximum=100, target="doInsert")
	@Required(target="doInsert")
	@PageScope
	public String mcTitle;

	/**
	 * 割引種別
	 */
	@PageScope
	public String mcWariSyu;

	/**
	 * 商品ID
	 */
	@Required(target="doInsert")
	@PageScope
	public String mcGoodsId;

	/**
	 * 商品一覧項目（商品ID）
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 商品一覧項目（公開商品コード）
	 */
	@PageScope
	public String gdsPublicGoodsCd;

	/**
	 * 商品一覧項目（商品名）
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 商品一覧項目（商品グループ名称）
	 */
	@PageScope
	public String gdsGoodsGroupName;

	/**
	 * 商品金額フラグ（true：一括、false：店舗ごと）
	 */
	@PageScope
	public boolean goodsPriceFlg;

	/**
	 * 商品金額
	 */
	@NumberConverter(pattern="#,##0円")
	@PageScope
	public Integer gddGoodsPrice;

	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean gddPriceInputFlg;

	/**
	 * 適応期限有無
	 */
	@PageScope
	public boolean mcLimitFlg;

	/**
	 * 適応期限
	 */
	@Required(target="doInsert")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doInsert")
	@PageScope
	public Timestamp mcLimitDate;

	/**
	 * 割引区分(１：円、２：％)
	 */
	@PageScope
	public String mcDiscountKbn;

	/**
	 * 割引円
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=6, target="doInsert")
	@PageScope
	public Integer mcDiscountPrice;

	/**
	 * 割引％引き
	 */
	@Required(target="doInsert")
	@LongRange(minimum=0, maximum=100, target="doInsert")
	@PageScope
	public Integer mcDiscountPercent;

	/**
	 * 注意書き内容
	 */
	@PageScope
	@Length(maximum=1500, target="doInsert")
	public String mcTextHtml;

	/**
	 * 画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;

	/**
	 * 画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * 画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg = false;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String mcTempDir;

	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;

	/**
	 * レジ表示コメント
	 */
	@Length(maximum=100, target="doInsert")
	@Required(target="doInsert")
	@PageScope
	public String mcNote;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * HTML使用画像の一時フォルダ
	 */
	@PageScope
	public Integer insMcNo;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 会員募集設定リスト
	 */
	@SubapplicationScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * クーポンマスタ番号
	 */
	@SubapplicationScope
	public Integer mcCouponMastNoSelected;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 画面モード
	 */
	@SubapplicationScope
	public String screenMode;

	/**
	 * マーケティングクーポンマスタ
	 */
	@SubapplicationScope
	public MarketingCouponDto marketingCouponDto;

	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;

	/**
	 * レジ表示コメント表示フラグ
	 */
	@PageScope
	public boolean mcNoteDispFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09055Logic hmma09055Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09055";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
*/
		if(this.isScreenModeInput()) this.titleValue = "新規会員用クーポンの追加";
		if(this.isScreenModeEdit()) this.titleValue = "新規会員用クーポンの編集";

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09055Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.attachFileHtmlImgFlg = false;
		this.schTenpoGroup = this.hansokuUserDto.getTenpoGroupNo();

		if (HmConst.MC_INPUT_MODE.equals(this.screenMode)) {

			//初期値を設定
			this.goodsPriceFlg = true;							//商品金額フラグ
			this.gddPriceInputFlg = false;						//金額手動入力フラグ
			this.mcLimitFlg = true;								//適応期限有無
			this.mcWariSyu = HmConst.MC_WARI_SYU_GOODS;			//割引種別
			this.mcDiscountKbn = HmConst.MC_DISCOUNT_KBN_YEN;	//割引区分
		}

		if (HmConst.MC_EDIT_MODE.equals(this.screenMode)) {
			this.setMarketingCoupon();
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09055Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//レジ表示コメント表示フラグ設定
		this.mcNoteDispFlag = this.hmma09055Logic.isMcNoteDispFlag(this.getHansokuUserDto().getCompanyCd(), this.officeCd);
		if (!this.mcNoteDispFlag && GrStr.isBlank(this.mcNote)) {
			this.mcNote = "会員募集中";
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 選択されたマーケティングクーポンマスタを入力画面に設定
	 * @return
	 */
	public void setMarketingCoupon(){

		this.mcTitle = this.marketingCouponDto.getMcTitle();				//クーポンタイトル
		this.mcWariSyu = this.marketingCouponDto.getMcWariSyu();			//割引種別
		if (HmConst.MC_WARI_SYU_GOODS.equals(this.mcWariSyu)) {
			this.mcGoodsId = this.marketingCouponDto.getMcGoodsId();
			this.doGoodsSet();
		}
		if (HmConst.MC_WARI_SYU_ACCOUNT.equals(this.mcWariSyu)) {
			this.mcGoodsId = null;
			this.gdsGoodsId = null;
			this.gdsPublicGoodsCd = null;
			this.gdsGoodsName = null;
			this.gdsGoodsGroupName = null;
			this.gddGoodsPrice = null;
			this.goodsPriceFlg = true;
			this.gddPriceInputFlg = false;
		}

		this.mcLimitFlg = this.marketingCouponDto.isMcLimitFlg();			//適応期限
		if (this.mcLimitFlg) {
			this.mcLimitDate = this.marketingCouponDto.getMcLimitDate();
		} else {
			this.mcLimitDate = null;
		}
		this.mcDiscountKbn = this.marketingCouponDto.getMcDiscountKbn();	//割引内容
		if (HmConst.MC_DISCOUNT_KBN_YEN.equals(this.mcDiscountKbn)) {
			this.mcDiscountPrice = this.marketingCouponDto.getMcDiscountPrice();
		} else {
			this.mcDiscountPrice = null;
		}
		if (HmConst.MC_DISCOUNT_KBN_PERCENT.equals(this.mcDiscountKbn)) {
			this.mcDiscountPercent = this.marketingCouponDto.getMcDiscountPercent();
		} else {
			this.mcDiscountPercent = null;
		}
		this.mcTextHtml = this.marketingCouponDto.getMcTextHtml();			//割引内容
		this.mcNote = this.marketingCouponDto.getMcNote();					//レジ表示コメント
	}

	/**
	 * 新規会員用クーポン追加ボタン
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class doInsert()
	throws SRuntimeException, IOException {

		//画像ファイルがアップロードされているかチェック
		if (!this.hmCommonLogic.isExistHtmlImg(this.mcTextHtml)) {
			FacesMessageUtil.addInfoMessage("Eapp0041");
			return null;
		}

		/*
		 * @author shimajiri;2010/10/21
		 */
		// 会計時金額入力の商品の有無判断
		if(this.hmma09055Logic.salseInputFlg(this)){
			throw new SRuntimeException("Eapp1261");
		}

		//登録
		if (HmConst.MC_INPUT_MODE.equals(this.screenMode)) {
			this.hmma09055Logic.insertMc(this);
		//編集
		} else if (HmConst.MC_EDIT_MODE.equals(this.screenMode)) {
			this.hmma09055Logic.updateMc(this);
		} else {
			FacesMessageUtil.addInfoMessage("Eapp0015");
			return null;
		}

		this.insMcNo = this.hmma09055Logic.getInsMcNo();

		if (this.mcTextHtml != null) {

			//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			this.mcTextHtml = this.mcTextHtml.replace(HmConst.RITCH_TEXT_SLUSH, "/");
			this.mcTextHtml = this.mcTextHtml.replace("\\", "/");
			String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + this.mcTempDir + "/";
			String destStr = this.insMcNo + "/";
			this.mcTextHtml = this.mcTextHtml.replace(srcStr, destStr);
		}

		//更新
		this.hmma09055Logic.updateMcTextHtml(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma09055Logic.moveMcTmp(this);

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.MC_FOLDER_NAME + File.separator +
			this.insMcNo + File.separator +
			HmConst.MC_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.mcTextHtml, imagePath);

		//新規会員用クーポン設定画面に遷移
		return Hmma09054Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * アップロード画像のソース
	 * @return
	 */
	public String getAttachFileHtmlImgUrlSrc() {
		if (GrStr.isBlank(this.attachFileHtmlImgUrl)) {
			return "";
		} else {
			return this.attachFileHtmlImgUrl;
		}
	}

	/**
	 * 画像アップロード
	 */
	public Class doAddAttachFileHtmlImg() throws IOException, InterruptedException {

		if( null != this.attachFileHtmlImg ) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.attachFileHtmlImg.getName(), false ) ) {
				Object[] args = { this.attachFileHtmlImg.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.mcTempDir)) {
				this.mcTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			this.attachFileHtmlImgUrl = this.hmma09055Logic.uploadHtmlImage2Mgctmp(this.attachFileHtmlImg, this.mcTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;

    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.mcTitle);

    		long fSize = 0;
        	for(String fpath : (List<String>) fList) {
        		File f = new File(fpath);
        		if (f != null) {
        			fSize += f.length();
        		}
        	}
    		if (fSize > limSizeNum) {
    			this.attachFileHtmlImgUrl = "";
    			this.attachFileHtmlImgFlg = false;
    			Object[] args = { "注意書き", limSizeStr };
    			throw new SRuntimeException("Eapp0035",args);
    		}
		}

		return null;
	}

	/**
	 * 商品IDで商品情報を設定
	 * @return
	 */
	public Class doGoodsSet() {

		if(this.mcGoodsId != null){
			GoodsDto gDto = this.hmma09055Logic.selectGoods(this.getHansokuUserDto().getCompanyCd(), this.mcGoodsId);

			if(gDto != null){
				this.gdsGoodsId = gDto.getGdsGoodsId();
				this.gdsPublicGoodsCd = gDto.getGdsPublicGoodsCd();
				this.gdsGoodsGroupName = gDto.getGdsGoodsGroupName();
				this.gdsGoodsName = gDto.getGdsGoodsName();

				if(HmConst.REGISTER_ALL.equals(gDto.getGdsGoodsPriceFlg())){
					this.goodsPriceFlg = true;
					this.gddGoodsPrice = gDto.getGddGoodsPrice();
					this.gddPriceInputFlg = gDto.isGddPriceInputFlg();
				}else{
					this.goodsPriceFlg = false;
				}
			}
		}

		return null;
	}

	/**
	 * 新規会員用クーポン設定画面遷移
	 * @return
	 */
	public Class doHmma09054() {
		return Hmma09054Page.class;
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02616('" + this.mcGoodsId+ "'," + this.schTenpoGroup + ");";
	}

	/**
	 * プレビューにonclickイベントを設定
	 * @return
	 * @throws IOException
	 */
	public String getcallHmmk00701LinkOnclick() throws IOException {

		return "callHmmk00701('" + this.hmProp.rPropStr(HmConst.HMMK_WEBAPP_ROOT_PROPKEY) + "');";
	}

	/**
	 * 新規会員用クーポン設定 画面モード 入力
	 * @return
	 */
	public boolean isScreenModeInput() {
		return HmConst.MC_INPUT_MODE.equals(this.screenMode);
	}

	/**
	 * 新規会員用クーポン設定 画面モード 編集
	 * @return
	 */
	public boolean isScreenModeEdit() {
		return HmConst.MC_EDIT_MODE.equals(this.screenMode);
	}

	/**
	 * 会社コード取得
	 */
	public Integer getCompanyCd() {
		return this.hansokuUserDto.getCompanyCd();
	}

	/**
	 * 会社コード設定（ダミー）
	 */
	public void setCompanyCd(Integer companyCd) {}

	/**
	 * レジ表示コメントのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getMcNoteDispStyle(){
		return true == this.mcNoteDispFlag ? "display:inline;" : "display:none;";
	}
}
