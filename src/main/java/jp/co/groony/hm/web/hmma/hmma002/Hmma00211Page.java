/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * @author ikemoto
 *
 */
public class Hmma00211Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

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

	/**
	 * ユーザ定義用紙名
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String putName;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public double putFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public double putFormX;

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
	 * フォントリスト
	 */
	@SubapplicationScope
	public List<FormListDto> putFontItems;

	/**
	 * 太字
	 */
	@SubapplicationScope
	public boolean fontStyle;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 用紙番号）
	 */
	@SubapplicationScope
	public Integer putNo;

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

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 用紙サイズ設定済み
	 */
	@PageScope
	public boolean setXYFlg = true;

	/**
	 * 用紙サイズ初期化
	 */
	@SubapplicationScope
	public boolean initFormFlg = false;

	/**
	 * 一覧から呼び出された
	 */
	@SubapplicationScope
	public boolean firstFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00211Logic hmma00211Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 一覧画面へ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="pageNum00208,sortType00208,pageLimit00208")
	public Class doHmma00208() {
		//一覧画面に遷移
		return Hmma00208Page.class;
	}


	/**
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//呼び出し元が自画面の場合は処理しない
		if (!this.firstFlg && (this.previousViewId.indexOf("hmma00211") > 0
				|| this.previousViewId.indexOf("Hmma00211") > 0)) {
			//フォントリストの設定
			this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);
    		//用紙設定画面で用紙が初期化されたらレイアウトの初期化表示
    		if (initFormFlg) {
    			initFormFlg = false;
    			//項目位置を初期表示する
    			this.setXYFlg = false;
    		}
    		//一覧から呼び出された
    		this.firstFlg = false;
			return null;
		}
		//用紙サイズが入力されていなければ登録されている値を取得
		//呼び出し元がHMMA00217の場合も同様
		if (this.firstFlg
				|| this.previousViewId.indexOf("hmma00217") > 0 || this.previousViewId.indexOf("Hmma00217") > 0) {
			//一覧から呼び出された場合は用紙番号から用紙サイズを取得する。
			if ((this.firstFlg || this.previousViewId.indexOf("hmma00208") > 0 || this.previousViewId.indexOf("Hmma00208") > 0)) {
        		//DMユーザ定義用紙取得
        		PrintUserTypeDto dto = this.hmma00211Logic.selectPutPage(this.putNo, this.hansokuUserDto.getCompanyCd());
        		//ページにセット
        		this.setPageInfo(dto);
			}
			//項目位置は登録されている値で表示する
    		this.setXYFlg = true;

    		//テキスト表示位置がクリアされた場合は初期値(左詰めor上詰め)を設定

            //'宛名テキスト表示位置';
            if (GrStr.isBlank(this.putAteTP)) {
            	this.putAteTP = "0";
            }
            //'宛名住所テキスト表示位置';
            if (GrStr.isBlank(this.putAteAddTP)) {
            	this.putAteAddTP = "0";
            }
            //'差出人テキスト表示位置';
            if (GrStr.isBlank(this.putSashiTP)) {
            	this.putSashiTP = "0";
            }
            //'差出人住所テキスト表示位置';
            if (GrStr.isBlank(this.putSashiAddTP)) {
            	this.putSashiAddTP = "0";
            }

		} else {
			//項目位置を初期表示する
			this.setXYFlg = false;
		}
		//後納が有りが選択された場合は後納の位置を再取得
   		if (!this.putPostSp) {
   			PrintUserTypeDto dto = this.hmma00211Logic.selectPutPage(this.putNo, this.hansokuUserDto.getCompanyCd());
            this.putKouY = dto.getPutKouY(); 										//'後納縦位置';
            this.putKouX = dto.getPutKouX(); 										//'後納横位置';
   		}

		//フォントリストの設定
		this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);

		//用紙設定画面で用紙が初期化されたらレイアウトの初期化表示
		if (initFormFlg) {
   			initFormFlg = false;
			//項目位置を初期表示する
			this.setXYFlg = false;
		}

   		//一覧から呼び出された
   		this.firstFlg = false;
		return null;
	}

	/**
	 * 用紙定義画面へ戻る
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="putName,putNo,putFormY,putFormX,putPrintDest,putTextDest,putAddWaku,putPostCardStr,putPostSp,putAtesaki,putSashi,putFont,putKouY,putKouX,putAddNoY,putAddNoX,putAtesakiY,putAtesakiX,putAtesakiAddY,putAtesakiAddX,putSashiY,putSashiX,putSashiAddY,putSashiAddX,putSashiAddNoY,putSashiAddNoX,regUser,regDate,updUser,updDate,initFormFlg,pageNum00208,sortType00208,pageLimit00208,putAteAddTP,putAteTP,putSashiAddTP,putSashiTP")
	public Class doHmma00217() {
		//DMユーザ定義用紙画面に遷移
		return Hmma00217Page.class;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(PrintUserTypeDto dto){

        this.putName = dto.getPutName(); 										//'用紙名';
        this.putFormY = dto.getPutFormY(); 									//'用紙縦サイズ';
        this.putFormX = dto.getPutFormX(); 									//'用紙横サイズ';
        this.putPrintDest = dto.isPutPrintDest(); 							//'印刷向き';
        this.putTextDest = dto.isPutTextDest(); 								//'テキスト向き';
        this.putAddWaku = dto.getPutAddWaku(); 								//'郵便番号枠';
        this.putPostCardStr = dto.getPutPostCardStr(); 								//'ポストカード上部記載文字';
        this.putPostSp = dto.isPutPostSp(); 									//'切手スペース';
        this.putAtesaki = dto.isPutAtesaki(); 								//'宛先';
        this.putSashi = dto.isPutSashi(); 									//'差出人';
        this.putKouY = dto.getPutKouY(); 										//'後納縦位置';
        this.putKouX = dto.getPutKouX(); 										//'後納横位置';
        this.putAddNoY = dto.getPutAddNoY(); 									//'郵便番号縦位置';
        this.putAddNoX = dto.getPutAddNoX(); 									//'郵便番号横位置';
        this.putAtesakiY = dto.getPutAtesakiY(); 								//'宛先縦位置';
        this.putAtesakiX = dto.getPutAtesakiX(); 								//'宛先横位置';
        this.putAtesakiAddY = dto.getPutAtesakiAddY(); 								//'宛先住所縦位置';
        this.putAtesakiAddX = dto.getPutAtesakiAddX(); 								//'宛先住所横位置';
        this.putSashiY = dto.getPutSashiY(); 									//'差出人縦位置';
        this.putSashiX = dto.getPutSashiX(); 									//'差出人横位置';
        this.putSashiAddY = dto.getPutSashiAddY(); 									//'差出人住所縦位置';
        this.putSashiAddX = dto.getPutSashiAddX(); 									//'差出人住所横位置';
        this.putFont = dto.getPutFont(); 										//'フォント';
        this.putAteTP = dto.getPutAtesakiTextP(); 										//'宛名テキスト表示位置';
        this.putAteAddTP = dto.getPutAtesakiAddTextP(); 										//'宛名住所テキスト表示位置';
        this.putSashiTP = dto.getPutSashiTextP(); 										//'差出人テキスト表示位置';
        this.putSashiAddTP = dto.getPutSashiAddTextP(); 										//'差出人住所テキスト表示位置';
        this.putSashiAddNoY = dto.getPutSashiAddNoY();
        this.putSashiAddNoX = dto.getPutSashiAddNoX();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.updUser = dto.getUpdUser();
		this.updDate = dto.getTimestamp();
	}

	/**
	 * ユーザ定義用紙の更新
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="pageNum00208,sortType00208,pageLimit00208")
	public Class doUpdate()
	throws SRuntimeException, IOException {

		//更新
		this.hmma00211Logic.doUpdate(this);

		return Hmma00208Page.class;
	}

	/**
	 * ユーザ定義用紙の削除
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doDelete() {

		//削除
		this.hmma00211Logic.deleteById(this);

		//一覧画面に遷移
		return Hmma00208Page.class;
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
