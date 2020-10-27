/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailMagazineDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 購読フォーム管理－購読フォームライブプレビュー　ページ
 * @author T.Anzawa
 *
 */
public class Hmma00460IfMbPage extends Hmma004Page {

/*----------------------------------------------*/
/* 画面パラメータ								*/
/*----------------------------------------------*/
	/**
	 * メルマガ番号
	 */
	public Integer mgNo;
	/**
	 * メールアドレスフラグ
	 */
	public boolean maddflg;
	/**
	 * 名前フラグ
	 */
	public boolean nameflg;
	/**
	 * 電話番号フラグ
	 */
	public boolean telflg;
	/**
	 * 携帯番号フラグ
	 */
	public boolean mphoneflg;
	/**
	 * 生年月日フラグ
	 */
	public boolean birthflg;
	/**
	 * 性別フラグ
	 */
	public boolean sexflg;
	/**
	 * 郵便番号フラグ
	 */
	public boolean postflg;
	/**
	 * 都道府県フラグ
	 */
	public boolean addcdflg;
	/**
	 * 住所１フラグ
	 */
	public boolean add1flg;
	/**
	 * 住所２フラグ
	 */
	public boolean add2flg;
	/**
	 * 住所３フラグ
	 */
	public boolean add3flg;
	/**
	 * 職業フラグ
	 */
	public boolean jobflg;
	/**
	 * 備考フラグ
	 */
	public boolean bikoflg;
	/**
	 * バックグラウンドカラー
	 */
	public String bgColor;
	/**
	 * フォントカラー
	 */
	public String fontColor;
	/**
	 * ボーダーカラー
	 */
	public String bdColor;
	/**
	 * モバイルリンクフラグ
	 */
	public boolean mblinkflg;
	/**
	 * 空メールフラグ
	 */
	public boolean empMailflg;

	/**
	 * お知らせテキスト
	 */
	public String announceText;

	/**
	 * 備考項目名
	 */
	public String bikouItemName;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ名
	 */
	public String mgName;
	/**
	 * アドレス区分名称
	 */
	@PageScope
	public String makKbnName;
	/**
	 * アドレス区分リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> makKbnItems;
	/**
	 * 性別リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaSexItems;
	/**
	 * 都道府県リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaAddCdItems;
	/**
	 * 職業リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> kyaSyokugyoCdItems;

	/**
	 * 年リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> birthdayYYYYItems;

	/**
	 * 月リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> birthdayMMItems;

	/**
	 * 日リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> birthdayDDItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * アドレス区分
	 */
	@PageScope
	@Required
	public String makKbn;
	/**
	 * 性別コード
	 */
	@PageScope
	public String kyaSex;
	/**
	 * 都道府県コード
	 */
	@PageScope
	public String kyaAddCd;
	/**
	 * 職業コード
	 */
	@PageScope
	public String kyaSyokugyoCd;
	/**
	 * 生年月日（年）
	 */
	@PageScope
	@Required
	public String birthdayYYYY;
	/**
	 * 生年月日（月）
	 */
	@PageScope
	@Required
	public String birthdayMM;
	/**
	 * 生年月日（日）
	 */
	@PageScope
	@Required
	public String birthdayDD;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * アドレス区分指定有無フラグ
	 */
	@PageScope
	public boolean makKbnflg;
	/**
	 * メールアドレス（購読解除用）表示フラグ
	 */
	@PageScope
	public boolean madd2flg = true;

	/**
	 * プレビューの表示有無
	 */
	@PageScope
	public boolean disableView;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//メルマガ名、アドレス区分の設定
		if(null != this.mgNo){
			MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(this.getHansokuUserDto().getCompanyCd(), this.mgNo);
			if(null == mgDto || mgDto.isMgDelflg()){
				//メルマガが削除された、または削除フラグが立っている。
				FacesMessageUtil.addInfoMessage("Wapp1061");
				//項目表示フラグをすべてOFFに設定
				this.maddflg = false;
				this.nameflg = false;
				this.telflg = false;
				this.mphoneflg = false;
				this.birthflg = false;
				this.sexflg = false;
				this.postflg = false;
				this.addcdflg = false;
				this.add1flg = false;
				this.add2flg = false;
				this.add3flg = false;
				this.jobflg = false;
				this.bikoflg = false;
				this.madd2flg = false;

				return null;
			}else{
				this.mgName = mgDto.getMgName();

				//アドレス区分指定の設定
				if(null == mgDto.getMgTargetTadd()){
					//アドレス区分リストの設定
					this.makKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);
					this.makKbnflg = false;
					if(null == this.makKbn){
						if(this.mblinkflg){
							//設置タイプが「モバイルテキストリンク」の場合、初期表示を"モバイル"に
							this.makKbn = HmConst.MAK_KBN_MB;
						}else{
							this.makKbn = HmConst.MAK_KBN_PC;
						}
					}
				}else{
					this.makKbnflg = true;
					this.makKbnName = mgDto.getMgTargetTaddName();
				}
			}
		}
		//性別リストの設定
		this.kyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//都道府県リストの設定
		this.kyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//職業リストの設定
		this.kyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);

    	//年リスト（プルダウン用）
    	this.birthdayYYYYItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);
    	//月リスト（プルダウン用）
    	this.birthdayMMItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
    	//日リスト（プルダウン用）
    	this.birthdayDDItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
    	//生年月日初期値
    	this.birthdayYYYY = "1980";
    	this.birthdayMM = "6";
    	this.birthdayDD = "15";


		//空メールで個人情報の入力がなければviewを表示しない
    	if(empMailflg && !nameflg && !telflg && !mphoneflg && !birthflg && !sexflg && !addcdflg && !add1flg &&
    		!add2flg && !add3flg && !jobflg && !bikoflg) {
    		this.disableView = true;
    	}

    	return null;
	}

	/**
	 * 背景色ダイナミックプロパティ
	 * @return
	 */
	public String gettextfontBgcolor(){

		return "#" + this.bgColor;
	}
	/**
	 * ボーダー色ダイナミックプロパティ
	 * @return
	 */
	public String getmbBorderStyle(){

		return "border:solid #" + this.bdColor + " 1px";
	}
	/**
	 * 文字色ダイナミックプロパティ
	 * @return
	 */
	public String getTextfontStyle(){

		return "color:#" + this.fontColor;
	}


}
