package jp.co.groony.hm.web.hmma.hmma008;

import java.math.BigDecimal;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PrintUserSealDto;
import jp.co.groony.util.GrDate;

/**
 * ユーザ定義用紙新規作成 シール
 * @author shirokawa
 */
public class Hmma00824Page extends Hmma008Page{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 用紙名
	 */
	@SubapplicationScope
	@Required(target="doSaveAs")
	@Length(maximum=100, target="doSaveAs")
	public String putName;

	/**
	 * 枚数リスト
	 */
	@PageScope
	public List<FormListDto> labelCntItems;

	/**
	 * 枚数
	 */
	@PageScope
	@Required(target="doSaveAs")
	public String labelCnt;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 印刷の種類１
	 */
	@SubapplicationScope
	public String pRegType1;

	/**
	 * 印刷の種類２
	 */
	@SubapplicationScope
	public String pRegType2;

	/**
	 * 印刷の向き
	 */
	@SubapplicationScope
	public Boolean putPrintDest;

	/**
	 * テキストの向き
	 */
	@SubapplicationScope
	public Boolean putTextDest;

	/**
	 * 郵便番号枠
	 */
	@SubapplicationScope
	public String putAddWaku;

	/**
	 * ポストカード上部記載文字
	 */
	@SubapplicationScope
	public String putPostCardStr;

	/**
	 * 切手スペース
	 */
	@SubapplicationScope
	public Boolean putPostSp;

	/**
	 * 宛先
	 */
	@SubapplicationScope
	public Boolean putAtesaki;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Boolean putSashi;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00820";

	/**
	 * 画面ロジック
	 */
	public Hmma00824Logic hmma00824Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//用紙名
		this.putName = null;

		return null;
	}

	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority(PAGE_ID);

		//ラベル枚数リストの設定
		if(null == this.labelCntItems) this.labelCntItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LABEL_CNT);

		return null;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma00820() {
		return Hmma00820Page.class;
	}

	/**
	 * 名前を付けて保存
	 * @return
	 */
	public Class<?> doSaveAs(){

		//名前がかぶってるか？
		if(this.hmma00824Logic.isExistsNamePrintUserSeal(this.getHansokuUserDto().getCompanyCd(), this.putName)){
			FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma00824Form:putName", "Wapp1082", new Object[]{this.putName});
			return null;
		}

		//宛名シールの列数と行数を設定
		int columns = 0;
		int rows = 0;
		if(HmConst.DM_SHIIRU_10MEN.equals(this.labelCnt)){
			//宛名シール10面（2列×5段）
			columns = 2;
			rows = 5;
		}else if(HmConst.DM_SHIIRU_12MEN.equals(this.labelCnt)){
			//宛名シール12面（2列×6段）
			columns = 2;
			rows = 6;
		}else if(HmConst.DM_SHIIRU_14MEN.equals(this.labelCnt)){
			//宛名シール14面（2列×7段）
			columns = 2;
			rows = 7;
		}else if(HmConst.DM_SHIIRU_16MEN.equals(this.labelCnt)){
			//宛名シール16面（2列×8段）
			columns = 2;
			rows = 8;
		}else if(HmConst.DM_SHIIRU_15MEN_THREE.equals(this.labelCnt)){
			//宛名シール15面（3列×5段）
			columns = 3;
			rows = 5;
		}else if(HmConst.DM_SHIIRU_18MEN_THREE.equals(this.labelCnt)){
			//宛名シール18面（3列×6段）
			columns = 3;
			rows = 6;
		}else if(HmConst.DM_SHIIRU_21MEN_THREE.equals(this.labelCnt)){
			//宛名シール21面（3列×7段）
			columns = 3;
			rows = 7;
		}else if(HmConst.DM_SHIIRU_24MEN_THREE.equals(this.labelCnt)) {
			//宛名シール24面（3列×8段）
			columns = 3;
			rows = 8;
		}

		PrintUserSealDto pus = new PrintUserSealDto();

		//会社コード
		pus.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
		//用紙名
		pus.setPusName(this.putName);
		//枚数
		pus.setLabelCnt(this.labelCnt);
		//上余白
		pus.setUeYohaku(0);
		//左余白
		pus.setHidariYohaku(0);
		//シール横幅
		pus.setSheYoko(210f/columns);
		//シール縦幅
		pus.setSheTate(297f/rows);
		//シール横間隔
		pus.setHorizonSp(0);
		//シール上下間隔
		pus.setVerticalSp(0);
		//登録ユーザ
		pus.setRegUser(this.getHansokuUserDto().getHaUserId());
		//登録日付
		pus.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		pus.setUpdUser(this.getHansokuUserDto().getHaUserId());
		//更新日付
		pus.setTimestamp(GrDate.getSysTimestamp());
		//フォント
		pus.setPusFont(this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN).get(0).getValue());
		//フォント（太字）
		pus.setPusFontStyle(false);
		//宛名住所テキスト表示位置
		pus.setPusAtesakiAddTextP(HmConst.TEXT_LEFT);
		//宛名テキスト表示位置
		pus.setPusAtesakiTextP(HmConst.TEXT_LEFT);
		//宛先住所フォントサイズ
		pus.setPusFontSizeAteAddress(new BigDecimal(14));
		//宛先氏名フォントサイズ
		pus.setPusFontSizeAte(new BigDecimal(20));

		pus = this.hmma00824Logic.insertPrintUserSeal(pus);

		if(pus != null){
			//保存したユーザ定義用紙を選択状態にする
			this.pRegType1 = HmConst.DM_SHIIRU;
			this.pRegType2 = "u_" + pus.getPusNo().toString();
		}

		this.putAtesaki = true;
		this.putSashi = false;
		this.putPrintDest = false;
		this.putTextDest = false;
		this.putAddWaku = "2";
		this.putPostCardStr = "2";
		this.putPostSp = true;

		this.firstFlg = true;

		return Hmma00802Page.class;

	}


/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}

}
