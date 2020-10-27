/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BeautyContractDetailsDto;
import jp.co.groony.hm.dto.BeautyContractTitleDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 契約書タイトルのメンテナンス
 * @author T.Ohuchi
 *
 */
public class Hmma090G5Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 選択肢
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer tenpoGroup;

	/**
	 * 所属店舗
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dispOrderForIns;
	/**
	 * タイトル名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String titleNameForIns;

	/**
	 * タイトルリスト項目コード（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public Integer titleCategoryCd;

	/**
	 * タイトル出力区分　出力する/出力しない（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String titleNameUseKbnForIns;

	/**
	 * タイトル 出力する/出力しない（追加用）
	 */
	@PageScope
	public boolean kobetuTitleDspKbnForIns;

	/**
	 *  タイトルリストインデックス
	 */
	@SubapplicationScope
	public int beautyContractTitleDtoIndex;

////一覧/////
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * タイトルリスト項目（タイトル名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String titleCategoryName;
	/**
	 * タイトルリスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer titleDspOrder;

	/**
	 *  タイトル 出力する/出力しない（一覧用）
	 */
	@Required(target="doUpdate")
	@PageScope
	public boolean dspUseKbn;

	@PageScope
	public boolean catalogNameUseKbn;

	/**
	 * タイトルリスト
	 */
	@SubapplicationScope
	public List<BeautyContractTitleDto> beautyContractTitleDtoItems;

	public String[]  beautyContractTitleDto;

	/*----------------------------------------------*/
	/*PDF印刷										*/
	/*----------------------------------------------*/

		/**
		 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
		 */
		@PageScope
		public boolean pdfPrintFlg = false;
		/**
		 * ユーザデータURL（PDF印刷）
		 */
		@PageScope
		public String hmDataUrl = "";
		/**
		 * 契約書出力フォルダー(PDF印刷)
		 */
		@PageScope
		public String workFolder = "";



	/*----------------------------------------------*/
	/* 画面出力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090G5Logic hmma090G5Logic;
	/**
	 * 画面ID
	 */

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

		//PDFフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.workFolder)) {
			this.workFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}


		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090G5Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090G5Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090G5Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗の設定

		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), false, false, true);
		}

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
		//権限設定
		this.setAuthority();

		//契約書タイトルリストの取得
		this.beautyContractTitleDtoItems = this.hmma090G5Logic.getBeautyContractTitleDtoList(this.getHansokuUserDto().getCompanyCd());

		if( null != this.beautyContractTitleDtoItems && 0 < this.beautyContractTitleDtoItems.size()){
			for(BeautyContractTitleDto BeautyContractTitleDto : this.beautyContractTitleDtoItems){
				//項目出力区分
				if(BeautyContractTitleDto.isDspUseKbn()){
					// 項目出力区分 出力する：1
					BeautyContractTitleDto.setDspKbn(Hmma090G5Logic.BEAUTY_TITLE_USEKBN_01);
				}else{
					// 項目出力区分 出力しない:0
					BeautyContractTitleDto.setDspKbn(Hmma090G5Logic.BEAUTY_TITLE_USEKBN_00);
				}
			}
		}

		return null;
	}

	/**
	 * 設定
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class doHmma090G6() {

		if( null == this.beautyContractTitleDtoItems.get( beautyContractTitleDtoIndex ) ) {
			return null;
		}
		BeautyContractTitleDto beautyContractTitle =
			this.beautyContractTitleDtoItems.get( beautyContractTitleDtoIndex );

		this.officeCd = beautyContractTitle.getOfficeCd();
		this.ofName = beautyContractTitle.getOfName();
		this.titleNameUseKbnForIns = "0";

		return Hmma090G6Page.class;
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma090G6LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090G5Form:beautyContractTitleDtoItems:" + this.beautyContractTitleDtoIndex + ":doHmma090G6');";

	}

	/**
	 * 追加
	 */
	public Class doInsert(){

		//項目出力区分
		if(this.kobetuTitleDspKbnForIns){
			// 項目出力区分 出力する：1
			this.titleNameUseKbnForIns = Hmma090G5Logic.BEAUTY_TITLE_USEKBN_01 ;
		}else{
			// 項目出力区分 出力しない:0
			this.titleNameUseKbnForIns = Hmma090G5Logic.BEAUTY_TITLE_USEKBN_00 ;
		}

		for(BeautyContractTitleDto BeautyContractTitleDto : this.beautyContractTitleDtoItems){

			// データ　チェック
			Integer countData = this.hmma090G5Logic.beautyContractTitleDao.selectByTitleCount(
					BeautyContractTitleDto.getCompanyCd(), BeautyContractTitleDto.getOfficeCd(),
					this.dispOrderForIns );

			if(0 < countData){
				Object[] args = { "重複した出力順の契約書タイトル情報は追加"};
				throw new SRuntimeException( "Wapp1916", args );
			}
		}

		//登録
		this.hmma090G5Logic.insBeautyContractTitle(this);

		FacesMessageUtil.addInfoMessage("Iapp1957"); // [契約書タイトル情報を追加しました]

		//入力領域のクリア
		this.dispOrderForIns = null;
		this.titleNameForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {


		//既存契約書タイトル情報を取得
		List<BeautyContractTitleDto> wkbeautyContractTitleItems = this.hmma090G5Logic.getBeautyContractTitleDtoList(this.getHansokuUserDto().getCompanyCd());

		//変更されている場合のみ更新
		if(null != wkbeautyContractTitleItems){
			for(BeautyContractTitleDto wkBeautyContractTitleDto : wkbeautyContractTitleItems){
				int i = 0;
				boolean bl = this.beautyContractTitleDtoItems.get(i).dspUseKbn;
				i ++;

				for(BeautyContractTitleDto BeautyContractTitleDto : this.beautyContractTitleDtoItems){

					if( wkBeautyContractTitleDto.getCompanyCd().equals(BeautyContractTitleDto.getCompanyCd()) &&
						wkBeautyContractTitleDto.getOfficeCd().equals(BeautyContractTitleDto.getOfficeCd()) &&
						wkBeautyContractTitleDto.getTitleCategoryCd().equals(BeautyContractTitleDto.getTitleCategoryCd()) &&
						(!wkBeautyContractTitleDto.getTitleCategoryName().equals(BeautyContractTitleDto.getTitleCategoryName()) ||
						 !wkBeautyContractTitleDto.getTitleDspOrder().equals(BeautyContractTitleDto.getTitleDspOrder()) ||
						  wkBeautyContractTitleDto.isDspUseKbn() != BeautyContractTitleDto.isDspUseKbn() )
					){

						// 同一出力順データ　チェック
						if( !wkBeautyContractTitleDto.getTitleDspOrder().equals(BeautyContractTitleDto.getTitleDspOrder()) ){
							Integer countData = this.hmma090G5Logic.beautyContractTitleDao.selectByTitleCount(
									BeautyContractTitleDto.getCompanyCd(), BeautyContractTitleDto.getOfficeCd(),
									BeautyContractTitleDto.getTitleDspOrder() );
							if(0 < countData){
								Object[] args = { "重複した出力順の契約書タイトル情報は変更"};
								throw new SRuntimeException( "Wapp1916", args );
							}
						}

						//項目出力区分
						if(BeautyContractTitleDto.isDspUseKbn()){
							// 項目出力区分 出力する：1
							BeautyContractTitleDto.setDspKbn(Hmma090G5Logic.BEAUTY_TITLE_USEKBN_01);
						}else{
							// 項目出力区分 出力しない:0
							BeautyContractTitleDto.setDspKbn(Hmma090G5Logic.BEAUTY_TITLE_USEKBN_00);
						}

						//更新
						this.hmma090G5Logic.updBeautyContractTitle(BeautyContractTitleDto,this.getHansokuUserDto().getHaUserId());
					}
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1959"); // [契約書タイトル情報を保存しました]

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?>  doDelete() {

		//契約書タイトル情報削除時、契約書項目情報存在チェック
		// データ　チェック
		Integer countData = this.hmma090G5Logic.beautyContractTitleDao.selectBydetailsCount(
				this.beautyContractTitleDtoItems.get(this.beautyContractTitleDtoIndex).getCompanyCd(),
				this.beautyContractTitleDtoItems.get(this.beautyContractTitleDtoIndex).getOfficeCd(),
				this.beautyContractTitleDtoItems.get(this.beautyContractTitleDtoIndex).getTitleCategoryCd() );

		if(0 < countData){
			Object[] args = { ""};
			throw new SRuntimeException( "Wapp1918", args ); //[削除できません。契約条項情報が登録されています。]
		}

		//削除
		this.hmma090G5Logic.delBeautyContractTitle(this.beautyContractTitleDtoItems.get(this.beautyContractTitleDtoIndex));
		FacesMessageUtil.addInfoMessage("Iapp1958"); // [契約書タイトル情報を削除しました]

		return null;
	}

	/**
	 * 契約書印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPrint() throws Exception{
		this.printPdfList() ;

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getTitleTypeDelLinkOnclick(){
		return "linktitleTypeDelRow('"+ this.beautyContractTitleDtoIndex +"');";


	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((beautyContractTitleDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 空サブミット用のダミー
	 * @return
	 */
	public Class<?> doReflesh() {
		return null;
	}

	/**
	 * 契約書印刷
	 * @return
	 * @throws Exception
	 */
	public void printPdfList() throws Exception{
		this.pdfPrintFlg = false;

		//契約書タイトル情報取得

		List<BeautyContractDetailsDto> btconDto = this.hmma090G5Logic.beautyContractDetailsDao.selectBeautyContractDto(
				this.beautyContractTitleDtoItems.get(this.beautyContractTitleDtoIndex).getCompanyCd(),
				this.beautyContractTitleDtoItems.get(this.beautyContractTitleDtoIndex).getOfficeCd(),
				this.beautyContractTitleDtoItems.get(this.beautyContractTitleDtoIndex).getTitleCategoryCd(), "1", "1" );

		if ( null != btconDto && 0 < btconDto.size()) {

			//入力中の一時データを注文リスト明細リストの形に変換してPDFを作成する
			this.hmma090G5Logic.createContractListPdf( btconDto, this.workFolder);

			this.pdfPrintFlg = true;

			this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		}else{
			// 出力対象のデータなし
			FacesMessageUtil.addInfoMessage("Iapp1963"); // [PDF出力対象の契約条項情報は存在しません。]
		}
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
