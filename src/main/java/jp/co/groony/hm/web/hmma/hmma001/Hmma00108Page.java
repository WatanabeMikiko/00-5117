/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HaUserGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.web.hmma.dto.HansokuUserRowDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ユーザグループ編集
 * @author ootsubo
 *
 */
public class Hmma00108Page extends Hmma001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00108Logic hmma00108Logic;

	/**
	 * 販促ユーザリスト(行)
	 */
	@SubapplicationScope
	public List<HansokuUserRowDto> haUserRowItems;

	/**
	 * 販促ユーザリスト(列)
	 */
	@SubapplicationScope
	public List<HansokuUserDto> haUserColItems;

	/**
	 * 販促ユーザ名
	 */
	public String haUserName;

	/**
	 * 販促ユーザグループ名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String haUserGrpNameInput;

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
	 * 所属ユーザが存在することを示すフラグ
	 */
	@SubapplicationScope
	public boolean belongUser;

	// 販促ユーザグループテーブルDTO保持項目
	/**
	 * 販促ユーザグループコード
	 */
	@SubapplicationScope
	public Integer haUserGrpCd;
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;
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
	 * 登録日付(hidden保持用文字列)
	 */
	@SubapplicationScope
	public String regDateStr;
	/**
	 * 更新ユーザ
	 */
	@SubapplicationScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp timestamp;
	/**
	 * 更新日付(hidden保持用文字列)
	 */
	@SubapplicationScope
	public String timestampStr;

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

		// グループ情報取得
		HaUserGroupDto dto =
			this.hmma00108Logic.selectHaUserGrp( this.haUserGrpCd );

		// ページにセット
		this.setPageInfo(dto);

		// 所属ユーザリスト取得
		this.haUserRowItems =
			this.hmma00108Logic.getHaUserRowList( companyCd, this.haUserGrpCd );
		if( null != this.haUserRowItems && 0 < this.haUserRowItems.size() ) {
			this.belongUser = true;
		} else {
			this.belongUser = false;
		}

		// 権限を設定するサービスリスト取得
		this.funcItems =
			this.hmma00108Logic.getSrvFuncList( this.hansokuUserDto.getCompanyCd() );

		//POSの契約有無
		this.contractPosFlg = false;
		for (ServiceFuncInfoDto serviceFuncInfoDto : this.funcItems) {
			if (HmConst.SERVICE_CD_POS.equals(serviceFuncInfoDto.getServiceCd()) || HmConst.SERVICE_CD_POS_PORTAL.equals(serviceFuncInfoDto.getServiceCd())) {
				this.contractPosFlg = true;
				break;
			}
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

		// 現在登録されている権限を設定
		this.funcItems =
			this.hmma00108Logic.setHaUserFunc( this.haUserGrpCd, this.hansokuUserDto.getCompanyCd(), this.funcItems );

		this.allchk = this.hmma00108Logic.isAllFuncAuth();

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
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo( final HaUserGroupDto dto ) throws IOException {

		this.companyCd = dto.getCompanyCd();
		this.haUserGrpNameInput = dto.getHaUserGrpName();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.regDateStr = dto.getRegDate().toString();
		this.updUser = dto.getUpdUser();
		this.timestamp = dto.getTimestamp();
		this.timestampStr = dto.getTimestamp().toString();
	}

	/**
	 * 更新
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100,pageNum00106,sortType00106,pageLimit00106")
	public Class doUpdate() throws IOException {

		this.hmma00108Logic.doUpdate( this, this.hansokuUserDto );

		// 一覧画面に遷移
		return Hmma00106Page.class;
	}

	/**
	 * 一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100,pageNum00106,sortType00106,pageLimit00106")
	public Class doHmma00106() {

		return Hmma00106Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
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
