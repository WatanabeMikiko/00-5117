/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.util.GrStr;

/**
 * ユーザ権限設定
 * @author ootsubo
 *
 */
public class Hmma00105Page extends Hmma001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00105Logic hmma00105Logic;

	/**
	 * ユーザグループコード
	 */
	@SubapplicationScope
	public Integer haUserGrpCd;

	/**
	 * 販促ユーザグループ名
	 */
	@SubapplicationScope
	public String haUserGrpName;

	/**
	 * ユーザID
	 */
	@SubapplicationScope
	public String haUserIdReg;

	/**
	 * ユーザ名
	 */
	@SubapplicationScope
	public String haUserName;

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
	 * ダミーのhidden値
	 */
	public int chkDumHide;

	/**
	 * 入力に関する説明
	 */
	public String explain;

	/**
	 * 全てチェックボックス値
	 */
	@PageScope
	public boolean allchk;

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
	 * POSの契約有無
	 */
	@PageScope
	public boolean contractPosFlg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 権限を設定するサービスリスト取得
		this.funcItems =
			this.hmma00105Logic.getSrvFuncList( this.hansokuUserDto.getCompanyCd() );

		//POSの契約有無
		this.contractPosFlg = false;
		for (ServiceFuncInfoDto serviceFuncInfoDto : this.funcItems) {
			if (HmConst.SERVICE_CD_POS.equals(serviceFuncInfoDto.getServiceCd()) || HmConst.SERVICE_CD_POS_PORTAL.equals(serviceFuncInfoDto.getServiceCd())) {
				this.contractPosFlg = true;
				break;
			}
		}

		// 現在登録されている権限を設定
		this.funcItems =
			this.hmma00105Logic.setHaUserFunc( this.haUserIdReg, this.hansokuUserDto.getCompanyCd(), this.funcItems );

		this.allchk = this.hmma00105Logic.isAllFuncAuth();

		// メッセージ表示
		if( null != this.haUserGrpCd ) {
			FacesMessageUtil.addInfoMessage( "Iapp1013" );
			this.grpFlg = true;
		} else {
			this.grpFlg = false;
		}

		//LM 会員ランク無し
		if (!this.isCustomizeMemberRank()) {
        	boolean existsFlg = false;
			// サービス単位でループ
			for( ServiceFuncInfoDto srvFuncInfoDto : this.funcItems ) {
				//LM
				if ("29".equals(srvFuncInfoDto.getServiceCd())) {
					// 権限単位でループ
					Iterator itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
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
        	boolean existsFlg = false;
			// サービス単位でループ
			for( ServiceFuncInfoDto srvFuncInfoDto : this.funcItems ) {
				//POS
				if ("11".equals(srvFuncInfoDto.getServiceCd())) {
					// 権限単位でループ
					Iterator itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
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
						Iterator itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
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
					Iterator itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
					while(itr.hasNext()){
					    ServiceFuncMapDto srvFuncMapDto = (ServiceFuncMapDto)itr.next();
					    if ("21".equals(srvFuncMapDto.getFuncCd()) || "22".equals(srvFuncMapDto.getFuncCd()) || "23".equals(srvFuncMapDto.getFuncCd())) {
					    	itr.remove();
					    }
					}
				}
			}
		}

        //LM デジタル診察券 無し
        if(!this.isCustomizePatientRegistrationCard()) {
			// サービス単位でループ
			for( ServiceFuncInfoDto srvFuncInfoDto : this.funcItems ) {
				//LM
				if ("29".equals(srvFuncInfoDto.getServiceCd())) {
					// 権限単位でループ
					Iterator itr = srvFuncInfoDto.getSrvFuncMapItems().iterator();
					while(itr.hasNext()){
					    ServiceFuncMapDto srvFuncMapDto = (ServiceFuncMapDto)itr.next();
					    if ("24".equals(srvFuncMapDto.getFuncCd()) || "25".equals(srvFuncMapDto.getFuncCd())) {
					    	itr.remove();
					    }
					}
				}
			}
        }

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class doUpdate() throws IOException {

		this.hmma00105Logic.doUpdate( this, this.hansokuUserDto );

		// 10/04/23 ootsubo
		// 権限設定変更時、ヘッダメニューの表示も再設定する為、
		// セッションで保持するメニュー情報を初期化する。
		// （他ユーザの権限設定時は初期化する必要はないが、
		// 無駄に分岐を増やしたくないのでこのまま。）
		this.session.setAttribute( HmConst.SESSION_DEFAULT_APP_MENU_KEY, null );
//		this.session.setAttribute( HmConst.SESSION_ETC_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_SALES_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_GROUP_APP_MENU_KEY, null );
		this.session.setAttribute( HmConst.SESSION_POS_APP_MENU_KEY, null );

		// 一覧画面に遷移
		return Hmma00100Page.class;
	}

	/**
	 * 一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class doHmma00100() {

		return Hmma00100Page.class;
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
	 * 更新ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoUpdateDisabled() {

		if( null == this.haUserGrpCd ) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * 更新ボタンリンク 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getdoUpdateLinkClass() {

		if( null == this.haUserGrpCd ) {
			return "btn btn_5c centerAuto";
		} else {
			return "btn btn_5c_disabled centerAuto";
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
