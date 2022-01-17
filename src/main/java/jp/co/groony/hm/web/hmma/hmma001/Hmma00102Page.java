/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.text.ParseException;
import java.util.Iterator;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ユーザ権限設定
 * @author ootsubo
 *
 */
public class Hmma00102Page extends Hmma001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00102Logic hmma00102Logic;

	/**
	 * ユーザグループコード
	 */
	@SubapplicationScope
	public String haUserGrpCd;

	/**
	 * 役割区分
	 */
	@SubapplicationScope
	public String roleKbn;

	/**
	 * ユーザ名
	 */
	@SubapplicationScope
	public String haUserName;

	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String haUserFurigana;

	/**
	 * 略称名
	 */
	@SubapplicationScope
	public String haUserNameShort;

	/**
	 * ユーザID
	 */
	@SubapplicationScope
	public String haUserIdReg;

	/**
	 * ユーザパスワード
	 */
	@SubapplicationScope
	public String haPassReg;

	/**
	 * ユーザメールアドレス
	 */
	@SubapplicationScope
	public String haUserMail;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;

	/**
	 * 備考
	 */
	@SubapplicationScope
	public String haUserBikou;

	/**
	 * 公開プロフィール
	 */
	@SubapplicationScope
	public String haUserProfile;

	/**
	 * ユーザデータ格納ディレクトリ名
	 */
	@SubapplicationScope
	public String haUserDataDir;

	/**
	 * サービスリストインデックス
	 */
	@PageScope
	public int funcIndex;

	/**
	 * サービスリスト
	 */
	@PageScope
	public List<ServiceFuncInfoDto> funcItems;

	/**
	 * サービス名
	 */
	@PageScope
	public String serviceName;

	/**
	 * 権限リストインデックス
	 */
	@PageScope
	public int srvFuncMapIndex;

	/**
	 * 権限リスト
	 */
	@PageScope
	public List<ServiceFuncMapDto> srvFuncMapItems;

	/**
	 * 権限名称
	 */
	@PageScope
	public String funcName;

	/**
	 * チェックボックス値
	 */
	@PageScope
	public boolean selected;

	/**
	 * ユーザ画像テンポラリフォルダの画像URL
	 */
	@PageScope
	public String haUserTempImageUrl;

	/**
	 * ユーザ画像テンポラリフォルダの画像
	 */
	@PageScope
	public String haUserTempImage;

	/**
	 *ユーザ画像テンポラリフォルダに画像が蓄積されているか
	 */
	@PageScope
	public boolean haUserTempImageFlg;

	/**
	 * 入力に関する説明
	 */
	public String explain;

	/**
	 * ダミーのhidden値
	 */
	public int chkDumHide;

	/**
	 * サービスコード
	 */
	@PageScope
	public String serviceCd;

	/**
	 * 権限コード
	 */
	@PageScope
	public String funcCd;

	/**
	 * グループに所属していることを示すフラグ
	 */
	public boolean grpFlg;

	/**
	 * 性別 09-09-29 POSで使用する為追加matuda
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * 店舗グループNO
	 */
	@SubapplicationScope
	public Integer tenpoGroupNo;

	/**
	 * RINXフィード投稿閲覧範囲（店舗グループNO）
	 */
	@SubapplicationScope
	public Integer rinxFeedTenpoGroupNo;

	/**
	 * 幹部フラグ
	 */
	@SubapplicationScope
	public boolean executiveFlg;

	/**
	 * Gentle表示フラグ
	 */
	@SubapplicationScope
	public boolean gentleDispFlg;

	/**
	 * POSの契約有無
	 */
	@PageScope
	public boolean contractPosFlg;

	/**
	 * 葉山一色様カスタマイズ リピート率集計 担当者として非優先とするフラグ
	 */
	@SubapplicationScope
	public boolean tantouNonPriorityFlag;

	@SubapplicationScope
	public Integer deemedOverTimeHours;

	@SubapplicationScope
	public Integer deemedOverTimeMinutes;

	@SubapplicationScope
	public Integer yearOfApplication;

	@SubapplicationScope
	public Integer monthOfApplication;

	//スプレッド add 20210118 start
	/**
	 * isDisplayBreakTimeFlg
	 */
	public boolean isDisplayBreakTimeFlg;
	//スプレッド add 20210118 end

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 権限を設定するサービスリスト取得
		this.funcItems =
			this.hmma00102Logic.getSrvFuncList( this.hansokuUserDto.getCompanyCd() );

		//POSの契約有無
		this.contractPosFlg = false;
		for (ServiceFuncInfoDto serviceFuncInfoDto : this.funcItems) {
			if (HmConst.SERVICE_CD_POS.equals(serviceFuncInfoDto.getServiceCd()) || HmConst.SERVICE_CD_POS_PORTAL.equals(serviceFuncInfoDto.getServiceCd())) {
				this.contractPosFlg = true;
				break;
			}
		}

		// グループに属する場合は権限情報を設定
		if( null != this.haUserGrpCd ) {
			this.funcItems =
				this.hmma00102Logic.setHaUserFunc( Integer.valueOf(this.haUserGrpCd), this.hansokuUserDto.getCompanyCd(), this.funcItems );
		}

		// ユーザ画像テンポラリフォルダの画像の設定
		this.haUserTempImage =
			this.hmma00102Logic.getHaUserTempImage( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() );
		if( null != this.haUserTempImage ) {
			// 画像あり
			this.haUserTempImageFlg = true;
			this.haUserTempImageUrl =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				this.hansokuUserDto.getCompanyCd() + "/" +
				HmConst.USER_IMG_FOLDER_NAME + "/" +
				HmConst.USER_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + "/" +
				this.haUserTempImage;
		} else {
			// 画像なし
			this.haUserTempImageFlg = false;
			this.haUserTempImage = null;
			this.haUserTempImageUrl = null;
		}

		// メッセージ表示
		if( null != this.haUserGrpCd ) {
			FacesMessageUtil.addInfoMessage( "Iapp1013" );
			this.grpFlg = true;
		} else {
			this.grpFlg = false;
		}

		//LM 会員ランク無し
		if (!this.isCustomizeMemberRank()) {
//        	boolean existsFlg = false;
			// サービス単位でループ
			for( ServiceFuncInfoDto srvFuncInfoDto : this.funcItems ) {
				//LM
				if ("29".equals(srvFuncInfoDto.getServiceCd())) {
					// 権限単位でループ
					Iterator<?> itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
					while(itr.hasNext()){
					    ServiceFuncMapDto srvFuncMapDto = (ServiceFuncMapDto)itr.next();
					    if ("17".equals(srvFuncMapDto.getFuncCd()) || "18".equals(srvFuncMapDto.getFuncCd())) {
					    	itr.remove();
					    }
					}
				}
			}
		}

		//他社レセコン連携
		String outsideRezeptCd = null;
		boolean outsideOcrFlg = false;
		CompanyDto companyDto = this.getCompanyDto();
		if (companyDto != null) {
			outsideRezeptCd = companyDto.getOutsideRezeptCd();
			outsideOcrFlg = companyDto.isOutsideOcrFlg();
			companyDto = null;
		}
		//無効ならPOS「レセコン連携設定」を削除
        if (GrStr.isBlank(outsideRezeptCd)) {
//        	boolean existsFlg = false;
			// サービス単位でループ
			for( ServiceFuncInfoDto srvFuncInfoDto : this.funcItems ) {
				//POS
				if ("11".equals(srvFuncInfoDto.getServiceCd())) {
					// 権限単位でループ
					Iterator<?> itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
					while(itr.hasNext()){
					    ServiceFuncMapDto srvFuncMapDto = (ServiceFuncMapDto)itr.next();
					    if ("63".equals(srvFuncMapDto.getFuncCd()) || "64".equals(srvFuncMapDto.getFuncCd())) {
					    	itr.remove();
					    }
					}
				}
			}
        } else {
		//他社レセコン連携
        //OCRなしなら「OCRアプリ利用」を削除
        	if (!outsideOcrFlg) {
				// サービス単位でループ
				for( ServiceFuncInfoDto srvFuncInfoDto : this.funcItems ) {
					//POS
					if ("11".equals(srvFuncInfoDto.getServiceCd())) {
						// 権限単位でループ
						Iterator<?> itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
						while(itr.hasNext()){
							ServiceFuncMapDto srvFuncMapDto = (ServiceFuncMapDto)itr.next();
							if ("64".equals(srvFuncMapDto.getFuncCd())) {
								itr.remove();
								break;
							}
						}
					}
				}
        	}
        }

        //OMG,ホットヨガなら新規予約フォーム無し
        if (this.isCustomizeHotyoga() || this.isCustomizeOMG()) {
			// サービス単位でループ
			for( ServiceFuncInfoDto srvFuncInfoDto : this.funcItems ) {
				//LM
				if ("29".equals(srvFuncInfoDto.getServiceCd())) {
					// 権限単位でループ
					Iterator<?> itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
					while(itr.hasNext()){
					    ServiceFuncMapDto srvFuncMapDto = (ServiceFuncMapDto)itr.next();
					    if ("21".equals(srvFuncMapDto.getFuncCd()) || "22".equals(srvFuncMapDto.getFuncCd()) || "23".equals(srvFuncMapDto.getFuncCd())) {
					    	itr.remove();
					    }
					}
				}
			}
		}

		this.isDisplayBreakTimeFlg = HmConst.HM_CUSTOMIZE_ON.equals(
			this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_DEEMED_OVERTIME_HOURS));

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 登録
	 * @return
	 * @throws ParseException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doInsert() throws IOException, SRuntimeException, ParseException {

		this.haUserDataDir = this.haUserDataDir == null ? GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr() : this.haUserDataDir;

		this.hmma00102Logic.doInsert( this );

		// 一覧画面に遷移
		return Hmma00100Page.class;
	}

	/**
	 * ユーザ登録画面への遷移(戻る)
	 * @return
	 */
	@TakeOver
	public Class<?> doHmma00101() {

		return Hmma00101Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 全選択チェックボックス 活性・不活性化
	 * @return
	 */
	public boolean getallchkDisabled() {

		if( null == this.haUserGrpCd ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 機能別権限選択チェックボックス 活性・不活性化
	 * @return
	 */
	public boolean getselectedDisabled() {

		if( null == this.haUserGrpCd ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 一覧内 権限名・チェックボックス表示・非表示
	 */
	public String getfuncDispStyle() {

		if( null != this.funcItems
				&& 0 <= this.funcItems.size() ) {

			if( null != this.funcItems.get( this.funcIndex ).getSrvFuncMapItems()
					&& 0 <= this.funcItems.get( this.funcIndex ).getSrvFuncMapItems().size()  ) {

				if( true == HmConst.SERVICE_CD_MM.equals( this.funcItems.get( this.funcIndex ).getSrvFuncMapItems().get( this.srvFuncMapIndex ).getServiceCd() )
						&& true == HmConst.FUNC_CD_MM_KOUDOKU.equals( this.funcItems.get( this.funcIndex ).getSrvFuncMapItems().get( this.srvFuncMapIndex ).getFuncCd() ) ) {
					return "display:none;";
				} else {
					return "display:inline;";
				}
			} else {
				return "display:none;";
			}
		} else {
			return "display:none;";
		}
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * POS契約が無ければ、ステップメールは無効
	 * @return
	 */
	public boolean isEnableStepMail() {

		if ("1".equals(this.srvFuncMapItems.get(this.srvFuncMapIndex).getServiceCd())
				&& "3".equals(this.srvFuncMapItems.get(this.srvFuncMapIndex).getFuncCd())) {
			if (this.contractPosFlg) {
				return true;
			} else {
				return false;
			}
		} else {
			return true;
		}
	}

	/**
	 * 権限インデックスが指定数で割り切れるとき改行を表示
	 * @return
	 */
	public boolean isbreak() {
		//Live Membersなら2個で改行
		if ("29".equals(this.srvFuncMapItems.get(this.srvFuncMapIndex).getServiceCd())) {

			int funcCd = Integer.parseInt(this.srvFuncMapItems.get(this.srvFuncMapIndex).getFuncCd());

			if (funcCd <= 20) {

				if ( this.srvFuncMapIndex > 0
						&& this.srvFuncMapIndex % 2 == 0 ) {
					return true;
				}
			//新規予約フォームは3つにした
			} else if (funcCd == 21 || funcCd == 24) {
				return true;
			}

		} else {

    		if ( this.srvFuncMapIndex > 0
    				&& this.srvFuncMapIndex % FUNC_BR_ITEM_CNT == 0 ) {
    			return true;
    		}
		}

		return false;
	}
}
