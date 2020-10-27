/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ステップメール一覧
 *
 * @author ikemoto
 *
 */
public class Hmma00557Page extends Hmma005Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ一覧のIndex
	 */
	@PageScope
	public int stmgIndex;
	/**
	 * 配信メルマガ一覧
	 */
	@PageScope
	public List<StepSendMailMagazineDto> stmgItems;
	/**
	 * 配信メルマガ一覧項目（配信ステータス名称）
	 */
	@PageScope
	public String stmgSendStatusName;
	/**
	 * 配信メルマガ一覧項目（配信日）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp stmgSendDatetime;
	/**
	 * 配信メルマガ一覧項目（配信メルマガタイトル）
	 */
	@PageScope
	public String stmgTitle;

	/**
	 * 配信メルマガ一覧項目（配信元アドレス）
	 */
	@PageScope
	public String mgFromMadd;

	/**
	 * 配信メルマガ一覧項目（差出人）
	 */
	@PageScope
	public String mgFromName;

	/**
	 * 店舗リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> schStmgOfficeCdItems;

	/**
	 * メルマガ配信ステータスリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> schStmgSendStatusItems;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00557Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00557Index;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;

	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp timestamp;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ一覧項目（削除チェック）
	 */
	@PageScope
	public boolean stmgDelflg;
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

	/**
	 * 配信メルマガ一覧画面の配信メルマガタイトル【検索キー】
	 */
	@SubapplicationScope
	public String schStmgTitle;
	/**
	 * 配信メルマガ一覧画面の配信ステータス【検索キー】
	 */
	@SubapplicationScope
	public String schStmgSendStatus;
	/**
	 * 配信メルマガ一覧画面の店舗【検索キー】
	 */
	@SubapplicationScope
	public Integer schStmgOfficeCd;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00557;
	/**
	 * 配信メルマガ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00557;
	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00557;



	/**
	 * 配信メルマガ一覧項目（配信メルマガ番号）
	 */
	@PageScope
	public Integer stmgNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ステップ項目
	 */
	@SubapplicationScope
	public Integer stmgStepItemCd;

	/**
	 * 配信条件日数
	 */
	@SubapplicationScope
	public Integer stmgStepDay;

	/**
	 * ステップメールの登録店舗
	 */
	@SubapplicationScope
	public Integer stmgOfficeCd;

	/**
	 * ステップメール特定商品
	 */
	@SubapplicationScope
	public List<StepMailGoodsRankDto> stepMailGoodsRankItems;

	/**
	 * 閲覧可能店舗
	 * メールの検索条件に使用
	 *
	 */
	@PageScope
	public List<Integer> permitOfficeCdList;


	/**
	 * 誕生月ステップメール登録数（単独店舗）
	 */
	@PageScope
	public Long stepMailBirthdayCnt;

	/**
	 * 特定商品ステップメール登録数（単独店舗）
	 */
	@PageScope
	public Long stepMailGoodsCnt;

	/**
	 * 新規来店ステップメール登録数（単独店舗）
	 */
	@PageScope
	public Long stepMailFirstSalesCnt;

	/**
	 * 2回目来店ステップメール登録数（単独店舗）
	 */
	@PageScope
	public Long stepMailSecondSalesCnt;

	/**
	 * 3回目来店ステップメール登録数（単独店舗）
	 */
	@PageScope
	public Long stepMailThirdSalesCnt;

	/**
	 * 4回目以降来店ステップメール登録数（単独店舗）
	 */
	@PageScope
	public Long stepMailFourthSalesCnt;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00557;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00557;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00557;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00557;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00557;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00557Logic hmma00557Logic;

	/**
	 * 画面ID
	 */
	protected static final String PAGE_ID = "hmma_hmma005_hmma00557";

	/**
	 * 限定検索設定
	 */
	@PageScope
	public boolean isLimitedDisplayKokyaku1;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 限定検索設定を取得する
		this.isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());

		//配信顧客のクリア
		this.session.removeAttribute(Hmma00557Page.SELECTED_KOKYAKU_LIST_KEY);

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00557Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//メルマガ配信ステータスリスト（プルダウン）の設定
		this.schStmgSendStatusItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_STATUS);

		//店舗リスト（プルダウン）の設定
		this.schStmgOfficeCdItems = hmma00557Logic.selectCoGrp(this.getHansokuUserDto().getTenpoGroupNo());

		//初期検索
		if(GrStr.isBlank(this.sortType00557)){
			//デフォルトソートは配信日（降順）
			this.sortType00557 = HmConst.SORT_SMG_SENDDATE_DESC;
		}

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.regMailMagazineInit(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId(), this.request.getRequestedSessionId(), this.hmProp);

		//ログイン者の所属店舗グループによりを閲覧可能な店舗をメールの条件に追加
		this.permitOfficeCdList = new ArrayList<Integer>();
	    for(FormListDto formListDto : this.schStmgOfficeCdItems) {
	    	this.permitOfficeCdList.add(Integer.parseInt(formListDto.getValue()));
	    }

		//ユーザテンポラリフォルダの削除
		String smgtmpDir =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + hansokuUserDto.getHaUserId();
		GrFile.del(smgtmpDir);

		this.smgSerch(false);

    	//ログイン者が単独店舗に所属している場合、各ステップメールの登録数を設定
    	this.setStepMailCnt();

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * ログイン者が単独店舗に所属している場合、各ステップメールの登録数を設定
	 */
	private void setStepMailCnt() {

        this.stepMailBirthdayCnt = null;
        this.stepMailGoodsCnt = null;
        this.stepMailFirstSalesCnt = null;
        this.stepMailSecondSalesCnt = null;
        this.stepMailThirdSalesCnt = null;
        this.stepMailFourthSalesCnt = null;

		//ログイン者の所属が単独店舗なら各メールの登録数を取得
		Integer belongOfficeCd = getBelongOfficeCd();
		if (belongOfficeCd != null) {

            this.stepMailBirthdayCnt = 0L;
            this.stepMailGoodsCnt = 0L;
            this.stepMailFirstSalesCnt = 0L;
            this.stepMailSecondSalesCnt = 0L;
            this.stepMailThirdSalesCnt = 0L;
            this.stepMailFourthSalesCnt = 0L;

			List<Map> stepItemCntMap = hmma00557Logic.selectStepItemCnt(hansokuUserDto.getCompanyCd(), belongOfficeCd);
			if (stepItemCntMap != null) {

				for(Map map : stepItemCntMap) {
					switch ((Integer)map.get("stmgstepitemcd")) {
                      case 1: this.stepMailBirthdayCnt = (Long)map.get("count"); break;
                      case 2: this.stepMailGoodsCnt = (Long)map.get("count"); break;
                      case 3: this.stepMailFirstSalesCnt = (Long)map.get("count"); break;
                      case 4: this.stepMailSecondSalesCnt = (Long)map.get("count"); break;
                      case 5: this.stepMailThirdSalesCnt = (Long)map.get("count"); break;
                      case 6: this.stepMailFourthSalesCnt = (Long)map.get("count"); break;
                    }
				}
			}
			stepItemCntMap = null;
		}
	}

	/**
	 * 誕生月メール作成
	 *
	 * ログイン者の所属が全店ならば、店舗選択画面を表示
	 * ログイン者の所属が単独店舗ならば、ステップメールの作成開始
	 *
	 * @return
	 */
	public Class<?> doBirthdayMail() {

		this.stmgStepItemCd = HmConst.STEP_MAIL_BIRTHDAY;
		this.stmgStepDay = null;

		this.stmgOfficeCd = this.getBelongOfficeCd();

		//所属店舗が無ければ店舗選択画面へ遷移
		if (this.stmgOfficeCd == null) {

			return Hmma00558Page.class;

		//単独店舗ならば、ステップメール作成開始
		} else {

			return Hmma00509Page.class;
		}

	}

	/**
	 * 特定商品購入後メール作成
	 *
	 * ログイン者の所属が全店ならば、店舗選択画面を表示
	 * ログイン者の所属が単独店舗ならば、ステップメールの作成開始
	 *
	 * @return
	 */
	public Class<?> doGoodsMail() {

		this.stmgStepItemCd = HmConst.STEP_MAIL_GOODS;
		this.stmgStepDay = null;

		this.stmgOfficeCd = this.getBelongOfficeCd();

		//特定商品優先順の初期化
		this.stepMailGoodsRankItems = null;

		//所属店舗が無ければ店舗選択画面へ遷移
		if (this.stmgOfficeCd == null) {

			return Hmma00558Page.class;

		//単独店舗ならば、ステップメール作成開始
		} else {

			return Hmma00561Page.class;
		}

	}

	/**
	 * 新規来店後メール作成
	 *
	 * @return
	 */
	public Class<?> doSalesMail1() {

		return doSalesMail(HmConst.STEP_MAIL_FIRST_SALES);
	}

	/**
	 * 2回目来店後メール作成
	 *
	 * @return
	 */
	public Class<?> doSalesMail2() {

		return doSalesMail(HmConst.STEP_MAIL_SECOND_SALES);
	}

	/**
	 * 3回目来店後メール作成
	 *
	 * @return
	 */
	public Class<?> doSalesMail3() {

		return doSalesMail(HmConst.STEP_MAIL_THIRD_SALES);
	}

	/**
	 * 4回目以降来店後メール作成
	 *
	 * @return
	 */
	public Class<?> doSalesMail4() {

		return doSalesMail(HmConst.STEP_MAIL_FOURTH_SALES);
	}

	/**
	 * 来店後メール作成
	 *
	 * ログイン者の所属が全店ならば、店舗選択画面を表示
	 * ログイン者の所属が単独店舗ならば、ステップメールの作成開始
	 *
	 * @return
	 */
	private Class<?> doSalesMail(Integer stmgStepItemCd) {

		this.stmgStepItemCd = stmgStepItemCd;
		this.stmgStepDay = null;

		this.stmgOfficeCd = this.getBelongOfficeCd();

		//特定商品優先順の初期化
		this.stepMailGoodsRankItems = null;

		//所属店舗が無ければ店舗選択画面へ遷移
		if (this.stmgOfficeCd == null) {

			return Hmma00558Page.class;

		//単独店舗ならば、ステップメール作成開始
		} else {

			return Hmma00509Page.class;
		}

	}

	/**
	 * 特定商品の優先順設定
	 *
	 * ログイン者の所属が全店ならば、店舗選択画面を表示
	 * ログイン者の所属が単独店舗ならば、優先順設定
	 *
	 * @return
	 */
	public Class<?> doGoodsRank() {

		this.stmgStepItemCd = null;
		this.stmgStepDay = null;

		this.stmgOfficeCd = this.getBelongOfficeCd();

		//特定商品優先順の初期化
		this.stepMailGoodsRankItems = null;

		//所属店舗が無ければ店舗選択画面へ遷移
		if (this.stmgOfficeCd == null) {

			return Hmma00558Page.class;

		//単独店舗ならば、ステップメール作成開始
		} else {

			return Hmma00563Page.class;
		}

	}

	/**
	/**
	 * ログイン者の所属する店舗コードを取得
	 * 全店所属の場合はNULL
	 *
	 * @return
	 */
	private Integer getBelongOfficeCd() {

		//ログイン者の所属店舗グループ取得
		TenpoGroupDto tenpoGroupDto = this.hmma00557Logic.selectTenpoGroupById(this.hansokuUserDto.getTenpoGroupNo());

		if (tenpoGroupDto == null) {
			return null;
		}

		//全店所属ならば、所属店舗無し
		if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
			tenpoGroupDto = null;
			return null;

		//単独店舗ならば、所属店舗コードを返す
		} else if (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())) {

			tenpoGroupDto = null;
			OfficeDto officeDto = this.hmma00557Logic.selectOfficeByTenpoGroupNo(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getTenpoGroupNo());
			if (officeDto != null) {
    			return officeDto.getOfficeCd();
			} else {

				return null;
			}

		//店舗選択へ遷移
		} else {

			return null;
		}
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class<?> doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smgSerch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00557Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00557 == null ? 0 : this.page00557;
		this.clkPrevFlg = this.clkPrevFlg00557 == null ? false : this.clkPrevFlg00557;
		this.clkNextFlg = this.clkNextFlg00557 == null ? false : this.clkNextFlg00557;
		this.clkLastFlg = this.clkLastFlg00557 == null ? false : this.clkLastFlg00557;
		this.lastPageNum = this.lastPageNum00557 == null ? 0 : this.lastPageNum00557;

		this.page00557 = null;
		this.clkPrevFlg00557 = null;
		this.clkNextFlg00557 = null;
		this.clkLastFlg00557 = null;
		this.lastPageNum00557 = null;
	}

	/**
	 * 配信日ソートボタン処理
	 * @return
	 */
	public Class<?> doSmgSendDatetimeSort() {

		// データ検索
		this.sortType00557 = true == HmConst.SORT_SMG_SENDDATE_ASC.equals( this.sortType00557 ) ? HmConst.SORT_SMG_SENDDATE_DESC : HmConst.SORT_SMG_SENDDATE_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 配信日ソート（昇順）表示・非表示
	 * @return
	 */
	public String getSmgSendDatetimeSortAscStyle(){

		return true == HmConst.SORT_SMG_SENDDATE_ASC.equals( this.sortType00557 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 配信日ソート（降順）表示・非表示
	 * @return
	 */
	public String getSmgSendDatetimeSortDescStyle(){

		return true == HmConst.SORT_SMG_SENDDATE_DESC.equals( this.sortType00557 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガタイトルソートボタン処理
	 * @return
	 */
	public Class<?> doSmgTitleSort() {

		// データ検索
		this.sortType00557 = true == HmConst.SORT_SMG_TITLE_ASC.equals( this.sortType00557 ) ? HmConst.SORT_SMG_TITLE_DESC : HmConst.SORT_SMG_TITLE_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * メルマガタイトルソート（昇順）表示・非表示
	 * @return
	 */
	public String getSmgTitleSortAscStyle(){

		return true == HmConst.SORT_SMG_TITLE_ASC.equals( this.sortType00557 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガタイトルソート（降順）表示・非表示
	 * @return
	 */
	public String getSmgTitleSortDescStyle(){

		return true == HmConst.SORT_SMG_TITLE_DESC.equals( this.sortType00557 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ステップメール項目ソートボタン処理
	 * @return
	 */
	public Class<?> doSmgItemCdSort() {

		// データ検索
		this.sortType00557 = true == HmConst.SORT_STMG_ITEM_CD_ASC.equals( this.sortType00557 ) ? HmConst.SORT_STMG_ITEM_CD_DESC : HmConst.SORT_STMG_ITEM_CD_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * ステップメール項目ソート（昇順）表示・非表示
	 * @return
	 */
	public String getSmgItemCdSortAscStyle(){

		return true == HmConst.SORT_STMG_ITEM_CD_ASC.equals( this.sortType00557 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ステップメール項目ソート（降順）表示・非表示
	 * @return
	 */
	public String getSmgItemCdSortDescStyle(){

		return true == HmConst.SORT_STMG_ITEM_CD_DESC.equals( this.sortType00557 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗ソートボタン処理
	 * @return
	 */
	public Class<?> doSmgOfficeSort() {

		// データ検索
		this.sortType00557 = true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType00557 ) ? HmConst.SORT_STMG_OFFICE_NAME_DESC : HmConst.SORT_STMG_OFFICE_NAME_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 店舗ソート（昇順）表示・非表示
	 * @return
	 */
	public String getSmgOfficeSortAscStyle(){

		return true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType00557 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗ソート（降順）表示・非表示
	 * @return
	 */
	public String getSmgOfficeSortDescStyle(){

		return true == HmConst.SORT_STMG_OFFICE_NAME_DESC.equals( this.sortType00557 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smgSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma00557Logic.selectSmgDataCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.stmgItems = this.hmma00557Logic.selectSmgPage(this);

	}

	/**
	 * メルマガ削除フラグ更新ボタン処理
	 * @return
	 */
	public Class<?> doUpdSmgDelflg() throws IOException {

		//メルマガ削除フラグの更新
		int delTrueCnt = this.hmma00557Logic.deleteStepMail(this.stmgItems, hansokuUserDto.getHaUserId());
		List<Object> olist = new ArrayList<Object>();
		olist.add(delTrueCnt);
		FacesMessageUtil.addInfoMessage("Iapp0010", olist.toArray());
		//再検索
		this.smgSerch(false);

    	//ログイン者が単独店舗に所属している場合、各ステップメールの登録数を設定
    	this.setStepMailCnt();

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00557Items.get( this.pageLimit00557Index );

		this.pageLimit00557 = formListDto.getValue();

		//再検索
		this.smgSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00557Form:pageLimit00557Items:" + this.pageLimit00557Index + ":doSelectPageLimit');";
	}

	/**
	 * 配信ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSmgSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smgSendStatus_" + this.stmgItems.get(this.stmgIndex).getStmgSendStatus() + ".gif";

		return ret;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('00557','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00557','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00557Items.get( this.pageLimit00557Index );

		if( null == this.pageLimit00557 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00557 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00557 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00557;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00557;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00557 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSmgrowStyleClass() {
		return (stmgIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ステップメール（誕生月）否か
	 * @return
	 */
	public boolean isStepMailBirthday() {

		if (HmConst.STEP_MAIL_BIRTHDAY.equals(this.stmgItems.get( this.stmgIndex ).getStmgStepItemCd())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（特定商品）否か
	 * @return
	 */
	public boolean isStepMailGoods() {

		if (HmConst.STEP_MAIL_GOODS.equals(this.stmgItems.get( this.stmgIndex ).getStmgStepItemCd())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（新規来店）否か
	 * @return
	 */
	public boolean isStepMailFirstSales() {

		if (HmConst.STEP_MAIL_FIRST_SALES.equals(this.stmgItems.get( this.stmgIndex ).getStmgStepItemCd())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（2回目来店）否か
	 * @return
	 */
	public boolean isStepMailSecondSales() {

		if (HmConst.STEP_MAIL_SECOND_SALES.equals(this.stmgItems.get( this.stmgIndex ).getStmgStepItemCd())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（3回目来店）否か
	 * @return
	 */
	public boolean isStepMailThirdSales() {

		if (HmConst.STEP_MAIL_THIRD_SALES.equals(this.stmgItems.get( this.stmgIndex ).getStmgStepItemCd())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（4回目来店）否か
	 * @return
	 */
	public boolean isStepMailFourthSales() {

		if (HmConst.STEP_MAIL_FOURTH_SALES.equals(this.stmgItems.get( this.stmgIndex ).getStmgStepItemCd())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 配信日時がNULL
	 * @return
	 */
	public boolean isNullStmgSendDatetime() {

		if (this.stmgItems.get( this.stmgIndex ).getStmgSendDatetime() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ログイン者の所属が単独店舗
	 */
	public boolean isUserBelongOffice() {

		//ログイン者の所属店舗グループ取得
		TenpoGroupDto tenpoGroupDto = this.hmma00557Logic.selectTenpoGroupById(this.hansokuUserDto.getTenpoGroupNo());

		if (tenpoGroupDto == null) {
			return false;
		}

		//全店所属ならば、所属店舗無し
		if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
			tenpoGroupDto = null;
			return false;

		//単独店舗
		} else if (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())) {

			tenpoGroupDto = null;
			return true;
		//店舗グループ
		} else {

			tenpoGroupDto = null;
			return false;
		}

	}

	/**
	 * 配信中なら削除不可
	 * @return
	 */
	public boolean getstmgDelflgDisabled() {

		if (HmConst.SMG_SEND_STATUS_IN.equals(this.stmgItems.get( this.stmgIndex ).getStmgSendStatus())
				|| HmConst.SMG_SEND_STATUS_INRE.equals(this.stmgItems.get( this.stmgIndex ).getStmgSendStatus())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 誕生月ステップメール登録数（単独店舗）が最大
	 * @return
	 */
	public boolean isMaxCntStepMailBirthday() {

		if (stepMailBirthdayCnt != null && stepMailBirthdayCnt >= 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 特定商品ステップメール登録数（単独店舗）が最大
	 * @return
	 */
	public boolean isMaxCntStepMailGoods() {

		if (stepMailGoodsCnt != null && stepMailGoodsCnt >= 10) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 新規来店ステップメール登録数（単独店舗）が最大
	 * @return
	 */
	public boolean isMaxCntStepMailFirstSales() {

		if (stepMailFirstSalesCnt != null && stepMailFirstSalesCnt >= 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 2回目来店ステップメール登録数（単独店舗）が最大
	 * @return
	 */
	public boolean isMaxCntStepMailSecondSales() {

		if (stepMailSecondSalesCnt != null && stepMailSecondSalesCnt >= 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 3回目来店ステップメール登録数（単独店舗）が最大
	 * @return
	 */
	public boolean isMaxCntStepMailThirdSales() {

		if (stepMailThirdSalesCnt != null && stepMailThirdSalesCnt >= 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 4回目以降来店ステップメール登録数（単独店舗）が最大
	 * @return
	 */
	public boolean isMaxCntStepMailFourthSales() {

		if (stepMailFourthSalesCnt != null && stepMailFourthSalesCnt >= 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 特定商品ステップメール未登録
	 * @return
	 */
	public boolean isExistsStepMailGoods() {

		if (stepMailGoodsCnt == null) {
			return true;
		}

		if (stepMailGoodsCnt != null && stepMailGoodsCnt > 0) {
			return true;
		} else {
			return false;
		}
	}

}
