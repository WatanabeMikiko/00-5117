/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * レイアウト編集時の用紙設定
 * 
 * @author ikemoto
 *
 */
public class Hmma00217Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

	/**
	 * 用紙サイズ（縦） 
	 */
	@SubapplicationScope
	@Required(target="doNext")
	@LongRange(minimum = 100, maximum = 297, target="doNext")
	public Integer putFormY;

	/**
	 * 用紙サイズ（横） 
	 */
	@SubapplicationScope
	@Required(target="doNext")
	@LongRange(minimum = 90, maximum = 210, target="doNext")
	public Integer putFormX;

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
	 * ポストカード上部記載文字 
	 */
	@SubapplicationScope
	public String putPostCardStr;
	
	/**
	 * 郵便番号枠 
	 */
	@SubapplicationScope
// 20100331 Hamada Add Start	
//	public Boolean putAddWaku;
	public String putAddWaku;
// 20100331 Hamada Add End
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
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * ユーザ定義用紙名
	 */
	@SubapplicationScope
	public String putName;
	
	/**
	 * 用紙番号） 
	 */
	@SubapplicationScope
	public Integer putNo;
	
	/**
	 * フォント
	 */
	@Required
	@SubapplicationScope
	public String putFont;
	
	/**
	 * 後納縦位置 
	 */
	@SubapplicationScope
	public double putKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public double putKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public double putAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public double putAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public double putAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public double putAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public double putAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public double putAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiX;
	
	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddX;
	
	/**
	 * 差出人郵便番号縦位置
	 */
	@SubapplicationScope
	public double putSashiAddNoY;
	
	/**
	 * 差出人郵便番号横位置
	 */
	@SubapplicationScope
	public double putSashiAddNoX;
	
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
	 * 更新ユーザ
	 */
	@SubapplicationScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp updDate;
	
	/**
	 * 用紙サイズ初期化
	 */
	@SubapplicationScope
	public boolean initFormFlg = false;
	
	/**
	 * 宛先住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteAddTP;
	
	/**
	 * 宛先指名テキスト開始位置 
	 */
	@SubapplicationScope
	public String putAteTP;
	
	/**
	 * 差出人住所テキスト開始位置 
	 */
	@SubapplicationScope
	public String putSashiAddTP;
	
	/**
	 * 差出人氏名テキスト開始位置 
	 */
	@SubapplicationScope
	public String putSashiTP;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * DMユーザ定義用紙一覧へ戻る
	 * @return
	 * @throws IOException 
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="pageNum00208,sortType00208,pageLimit00208")
	public Class doHmma00208() {
		//一覧画面に遷移
		return Hmma00208Page.class;
	}

	/**
	 * DMユーザ定義用紙レイアウト編集へ遷移
	 * @return
	 * @throws IOException 
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="putName,putNo,putFormY,putFormX,putPrintDest,putTextDest,putAddWaku,putPostCardStr,putPostSp,putAtesaki,putSashi,putFont,putKouY,putKouX,putAddNoY,putAddNoX,putAtesakiY,putAtesakiX,putAtesakiAddY,putAtesakiAddX,putSashiY,putSashiX,putSashiAddY,putSashiAddX,putSashiAddNoY,putSashiAddNoX,regUser,regDate,updUser,updDate,initFormFlg,pageNum00208,sortType00208,pageLimit00208,putAteAddTP,putAteTP,putSashiAddTP,putSashiTP")
	public Class doNext() {
		
		//Eapp_hmma00201=印刷の向きを横、テキストの向きを縦にする場合は、用紙サイズの横幅は縦幅より大きな値にして下さい。		
		if (!putPrintDest && putTextDest 
				&& (putFormY > putFormX)) {
			throw new SRuntimeException("Eapp1021", null);
		}
	
		//DMユーザ定義用紙レイアウト編集へ遷移
		return Hmma00211Page.class;
	}

	/**
	 * 初期表示
	 * 
	 * @return
	 */
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//初期値の設定
		if (this.previousViewId.indexOf("hmma00208") != -1) {
			this.putFormX = null;
			this.putFormY = null;
    		this.putTextDest = true;
    		// 20100331 Hamada Add Start
    		//this.putAddWaku = true;
    		this.putAddWaku = "0";
    		// 20100331 Hamada Add End
    		this.putPostCardStr = "0";
    		this.putPostSp = true;
    		this.putAtesaki = true;
    		this.putSashi = true;
		}
		
		//印刷向きは固定
    	this.putPrintDest = true;
    	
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
		
		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
}
