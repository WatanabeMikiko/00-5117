/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.AcroFields;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfStamper;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OrderListDetailsDto;
import jp.co.groony.hm.dto.OrderListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SupplierDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;
import jp.co.groony.util.GrZip;

/**
 * 注文リスト閲覧
 * @author shirokawa
 *
 */
public class Hmma02448Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 注文リストNO
	 */
	@SubapplicationScope
	public Integer orderListNo;

	/**
	 * 注文リスト明細一覧
	 */
	@PageScope
	public List<OrderListDetailsDto> orderListDetailsItems;

	/**
	 * 注文リスト明細インデックス
	 */
	@PageScope
	public Integer orderListDetailsIndex;

	/**
	 * 商品コード
	 */
	@PageScope
	public String goodsCd;

	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 在庫数
	 */
	@PageScope
	public Integer goodsStockCnt;

	/**
	 * 注文数
	 */
	@PageScope
	public Integer orderCnt;

	/**
	 * 変更前の注文数
	 */
	@PageScope
	public Integer beforeOrderCnt;

	/**
	 * 仕入先名
	 */
	@PageScope
	public String supplierName;

	/**
	 * 仕入先名フリガナ
	 */
	@PageScope
	public String supplierNameKana;

	/**
	 * 仕入先電話番号
	 */
	@PageScope
	public String supplierTel;

	/**
	 * 仕入先FAX番号
	 */
	@PageScope
	public String supplierFax;

	/**
	 * 仕入先メールアドレス
	 */
	@PageScope
	public String supplierMailAddress;

	/**
	 * 仕入先住所
	 */
	@PageScope
	public String supplierAddress;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02448Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02448Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 注文商品原価
	 */
	@PageScope
	public Double orderGoodsCost;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 注文リスト
	 */
	@SubapplicationScope
	public OrderListDto orderListDto;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 再描画時の表示メッセージID
	 */
	@SubapplicationScope
	public String infoMessageId ;

	/**
	 * 注文数編集可能フラグ
	 */
	@PageScope
	public boolean editFlag;

	/**
	 * 注文数変更後のダイアログ表示フラグ
	 */
	@PageScope
	public boolean printAlertFlag;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page02448;

	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg02448;

	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum02448;

	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg02448;

	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg02448;

	@PageScope
	public Boolean	authReplyFlg ;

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
	 * チャートtempフォルダー(PDF印刷)
	 */
	@PageScope
	public String tmpFolder = "";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02448Logic hmma02448Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02448";

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma02448Page.class);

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)+ File.separator + "temp" + File.separator +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		//店舗グループNOが設定されていない場合はエラーにする
		if(this.schTenpoGroup == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗グループ取得
		TenpoGroupDto tgDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
		//店舗グループが取得できなかった場合はエラーにする
		if(tgDto == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗名取得
		this.selectTenpoGroupName = tgDto.getTenpoGroupName();

		//注文リストNOがURLパラメータ指定の場合（todoリスト画面からの呼び出し時）は強制的に指定注文リストNOの注文リスト情報に切り替える
		String val = this.request.getParameter("orderListNo");
		if (val != null) {
			//会社コード取得
			Integer companyCd = this.getHansokuUserDto().getCompanyCd() ;
			//オフィスコード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			//注文リスト情報取得
			this.orderListDto = this.hmma02448Logic.getOrderListDto(companyCd, officeCd, orderListNo) ;	// orderListNoとvalは同じ値となっている
		}

		//注文リストが設定されていない場合はエラーにする
		if(this.orderListDto == null || this.orderListDto.getOrderListNo() == null) {
			if (this.orderListNo != null) {
				//会社コード取得
				Integer companyCd = this.getHansokuUserDto().getCompanyCd() ;
				//オフィスコード取得
				Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
				//注文リスト情報取得
				this.orderListDto = this.hmma02448Logic.getOrderListDto(companyCd, officeCd, orderListNo) ;
			} else {
				throw new Exception(this.labelHelper.getLabelValue("E0000001"));
			}
		}

		if (this.orderListNo != null && this.orderListNo != this.orderListDto.getOrderListNo()) {
			if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02448.html")){
				//会社コード取得
				Integer companyCd = this.getHansokuUserDto().getCompanyCd() ;
				//オフィスコード取得
				Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
				//注文リスト情報取得
				this.orderListDto = this.hmma02448Logic.getOrderListDto(companyCd, officeCd, orderListNo) ;
			}
		}

		if (null != this.orderListDto) {
			// 注文管理番号を記録する
			this.orderListNo = this.orderListDto.getOrderListNo();
		} else {
			FacesMessageUtil.addErrorMessage("Eapp1301");
			return null;
		}

		// 承認有無により承認ボタン表示有無制御を行う
		Timestamp authDate	= this.orderListDto.getAuthDate();
		String authUser		= this.orderListDto.getAuthUser();
		String loginUser	= this.getHansokuUserDto().getHaUserId();
		if (false == loginUser.equals(authUser) || null != authDate ) {
			// 注文内容へ承認済の場合
			this.authReplyFlg = false ;
		} else {
			// 注文内容へ承認未の場合
			this.authReplyFlg = true ;
		}

		this.serch(true);

		if ( null != this.infoMessageId ) {
			FacesMessageUtil.addInfoMessage(this.infoMessageId);
			this.infoMessageId = null ;
		}

		this.printAlertFlag = false;

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){
			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02448Items){
				this.pageLimit02448Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}
		}

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 承認確認
	 * @return
	 * @throws Exception
	 */
	public Class<?> doAuthReply() {

		//会社コード取得
		Integer companyCd = this.getHansokuUserDto().getCompanyCd() ;

		//オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 承認ユーザ設定
		this.hmma02448Logic.confAuthMode(companyCd, officeCd, this.orderListNo, this.getHansokuUserDto().getHaUserId()) ;

		// 入庫データ設定
		//this.hmma02448Logic.setGooodsInManagementList(this.orderListDetailsItems, HmConst.POS_SERVER_TERM_ID, this.getHansokuUserDto().getHaUserId()) ;
		//this.orderListDetailsItemsだと1画面に表示されているデータしか対象にならないので全件再取得
		List<OrderListDetailsDto> orderListDetailsDtoList = this.hmma02448Logic.selectOrderListDetails(this.orderListDto.getCompanyCd(), this.orderListDto.getOfficeCd(), this.orderListDto.getOrderListNo(), true, 0, 0);
		this.hmma02448Logic.setGooodsInManagementList(orderListDetailsDtoList, HmConst.POS_SERVER_TERM_ID, this.getHansokuUserDto().getHaUserId()) ;
		orderListDetailsDtoList = null;

		// 注文リスト追加対象選択の取消し
		this.hmma02448Logic.updateResetGoodsOrderTarget(this.request.getRequestedSessionId(), companyCd, officeCd) ;

		// 再描画後のメッセージＩＤの設定
		this.infoMessageId = "Iapp1248" ;

		return Hmma02446Page.class;
	}

	/**
	 * 注文リスト印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPrint() throws Exception{
		this.pdfPrintFlg = false;

		Integer orderNo = Integer.valueOf(this.orderListNo) ;
		this.printPdfSheet(orderNo) ;

		return null;
	}

	/**
	 * 注文票印刷
	 * @param orderNo
	 * @return
	 * @throws Exception
	 */
	public void printPdfSheet(Integer orderNo) throws Exception{
		//
		// 基本情報を取得する
		//
		Integer companyCd	= this.getHansokuUserDto().getCompanyCd();
		Integer officeCd	= this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		List<OrderListDetailsDto> orderListDetailsItems = this.hmma02448Logic.selectOrderListDetails(companyCd, officeCd, orderNo, true, 0, 0);

		//
		// 仕入先ごとにリストを分離する（前提条件：orderListDetailsItemsが仕入先でORDER BYされている事）
		//
		Map<Integer, List<OrderListDetailsDto>> orderListBySupplier = new HashMap<Integer, List<OrderListDetailsDto>>() ;
		Integer nowSupplierCd	= -1 ;
		Integer nextSupplierCd	=  0 ;
		List<OrderListDetailsDto> data = new ArrayList<OrderListDetailsDto>() ;
		for(OrderListDetailsDto orderListDetailsItem : orderListDetailsItems) {
			// 次の仕入先コードを取得する
			nextSupplierCd = orderListDetailsItem.getSupplierCd() ;

			// 仕入先コードの変化をチェックする
			if ( false == nowSupplierCd.equals(nextSupplierCd) ) {
				// 仕入先が切り替わった場合
				if ( 0 < nowSupplierCd ) {
					// 仕入れコードに対応つけて注文リストを設定する
					orderListBySupplier.put(nowSupplierCd, data) ;
					if (orderListBySupplier.containsKey(nextSupplierCd)) {
						// 注文リストを取得する
						data = orderListBySupplier.get(nextSupplierCd);
					} else {
						// 新しい注文リストを作成する
						data = new ArrayList<OrderListDetailsDto>() ;
					}
				}
				// 仕入先が切り替える
				nowSupplierCd = nextSupplierCd ;
			}

			// 仕入先未指定の場合は処理対象から除外する
			if (null == nextSupplierCd) {
				continue ;
			} else {
				// 注文情報を注文リストへ追加する
				data.add(orderListDetailsItem) ;
			}
		}

		if (0 < data.size()) {
			orderListBySupplier.put(nowSupplierCd, data) ;
		}

		// 自会社情報の取得
		CompanyDto myCompany	= this.hmma02448Logic.getCompanyInfo(companyCd) ;

		// 自店舗情報の取得
//		OfficeDto myOffice		= this.hmma02446Logic.getOfficeInfo(companyCd, officeCd) ;

		//
		// 注文票を作成する
		//
//		String templateFileName = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + "template" + File.separator + "order_template01.pdf" ;
		GrFile.del( this.tmpFolder );
		GrFile.makeDirectory( this.tmpFolder );
		String templateFileName = application.getRealPath("/view/hmma/hmma024/order_template01.pdf");
		try {
			for (Map.Entry<Integer, List<OrderListDetailsDto>> entry : orderListBySupplier.entrySet()) {
				//PDFを読む
				Integer i = 1 ;	// 商品リスト番号として利用（注文票中Noとして掲載）

				// 処理対象仕入先を特定する（キーを取得）
				Integer supplierCd					= entry.getKey();
				// 処理対象仕入先情報を取得する
				SupplierDto supplierDto = this.hmma02448Logic.getSupplierInfo(this.getHansokuUserDto().getCompanyCd(), supplierCd);

				// 注文票ページ数の初期化
				Integer currentPage = 1 ;
				// 仕入先単位を管理する（次仕入先の注文票作成タイミング有無：true:現仕入先継続 false:次仕入先切替）
				boolean supplierContinue = true ;
				do {	// 複数ページ注文票作成用ループ
					// 注文票のファイル名を決定する
					PdfReader reader	= new PdfReader(templateFileName);
					PdfStamper stamper	= new PdfStamper(reader, new FileOutputStream(this.tmpFolder + File.separator + "order_" + String.format("%1$04d",supplierCd) + "_" + String.format("%1$02d", currentPage) + ".pdf"));

					//
					// ヘッダ情報を掲載する
					//

					//AcroForm取得
					AcroFields form = stamper.getAcroFields();
					// 商品リストを取得する
					List<OrderListDetailsDto> orderList	= entry.getValue();
					// 掲載する商品の数を求める
					Integer goodsCount = orderList.size() ;
					// ページ掲載有無を判定する
					if (HmConst.ORDER_SHEET_GOODS_MAX_COUNT < goodsCount) {
						// 一枚の注文票に掲載可能な商品の最大数を超えている場合
						Integer maxPage = (int)Math.ceil(goodsCount / HmConst.ORDER_SHEET_GOODS_MAX_COUNT) + 1;
						form.setField("page_current",		Integer.toString(currentPage));
						form.setField("page_max",			"/" + maxPage);
					}
					Date todayDate				= new Date();
					SimpleDateFormat dateFormat	= new SimpleDateFormat("yy");
					String yearDate				= dateFormat.format(todayDate) ;
					dateFormat.applyPattern("yyyy'-'MM'-'dd") ;
					String orderDate			= dateFormat.format(todayDate) ;
					form.setField("order_number",		"ON" + yearDate + "-" + String.format("%1$04d",companyCd) + String.format("%1$04d",officeCd) + "-" + String.format("%1$05d",orderNo));
					form.setField("order_date",			orderDate);

					form.setField("supplier_name",		supplierDto.getSupplierName());
					form.setField("supplier_address",	supplierDto.getSupplierAddress());

					form.setField("order_name",			myCompany.getCoSyaMei());
					if (null != myCompany.getCoPostNo1()) form.setField("order_postcode",		"〒" + myCompany.getCoPostNo1());
					form.setField("order_address",		GrStr.nullChanged(myCompany.getCoAddress1(), "") + GrStr.nullChanged(myCompany.getCoAddress2(), "") + GrStr.nullChanged(myCompany.getCoAddress3(), ""));
					if (null != myCompany.getCoTel1()) form.setField("order_tel",			"Tel:\t" + myCompany.getCoTel1());
					if (null != myCompany.getCoFax1()) form.setField("order_fax",			"Fax:\t" + myCompany.getCoFax1());

					//
					// 商品リストを掲載する
					//
					for ( ; i <= goodsCount ; i++) {
						OrderListDetailsDto orderItem = orderList.get(i-1) ;
						String no = String.format("%1$02d",((i-1) % HmConst.ORDER_SHEET_GOODS_MAX_COUNT)+1) ;
						form.setField("goods_count"	+ no,	no);
						form.setField("goods_code"	+ no,	orderItem.getGoodsCd());
						form.setField("goods_name"	+ no,	orderItem.getGoodsName());
						form.setField("goods_num"	+ no,	Integer.toString(orderItem.getOrderCnt()));
						form.setField("goods_price"	+ no,	Double.toString(orderItem.getOrderGoodsCost()));
						form.setField("goods_subtotal"	+ no,	Double.toString(orderItem.getOrderCnt() * orderItem.getOrderGoodsCost()));

						if ( 0 == (i % HmConst.ORDER_SHEET_GOODS_MAX_COUNT) ) {
							i++ ;
							currentPage++ ;
							break ;
						}
					}
					//クローズ
					stamper.close();
					reader.close();

					// 同仕入先処理継続有無を判定する
					if (goodsCount < i ) {
						supplierContinue = false ;
					}
				} while(supplierContinue) ;
			}
		} catch (IOException e) {
			clog.error( "在庫管理 >> 注文書ＰＤＦ作成時エラー発生[" + "tmpFolder:" + this.tmpFolder + ", templateFileName:" + templateFileName + "]");
			e.printStackTrace();
		} catch (DocumentException e) {
			clog.error( "在庫管理 >> 注文書ＰＤＦ作成時エラー発生[" + "tmpFolder:" + this.tmpFolder + ", templateFileName:" + templateFileName + "]");
			e.printStackTrace();
		}

		//
		// 注文票郡をダウンロードする
		//

		// 注文票ファイル郡をアーカイブ化する
		String attachFilePath	=
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			this.getHansokuUserDto().getHaUserId() ;
		GrFile.del( attachFilePath );
		GrFile.makeDirectory( attachFilePath );

		String downloadFileName	= "OrderSheetList_" + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + ".zip" ;
		// 既に存在している場合は圧縮ファイル生成は行わない。
		try {
			File root  = new File( this.tmpFolder );
			GrZip.createZip(
					this.tmpFolder,
					attachFilePath + File.separator + downloadFileName,
					root.list() );
		} catch (IOException e) {
			clog.error( "在庫管理 >> 注文書アーカイブ化時エラー発生[" + "tmpFolder:" + this.tmpFolder + ", attachFilePath:" + attachFilePath + ", downloadFileName:" + downloadFileName + ", user.dir:" + System.getProperty("user.dir") + "]");
			e.printStackTrace();
		}

		// アーカイブファイルをダウンロードする
		this.dlFile( downloadFileName, attachFilePath );

		// 注文書ファイル出力作業用ディレクトリ削除
		GrFile.del(this.tmpFolder);

		// アーカイブファイル削除
		GrFile.del(attachFilePath + File.separator + downloadFileName);

		// アーカイブ用ディレクトリ削除
		GrFile.del( attachFilePath );
	}

	/**
	 * 商品一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() {
		return Hmma02400Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 * @return
	 */
	public Class<?> doSelectPageLimit() {

		FormListDto formListDto =
			this.pageLimit02448Items.get( this.pageLimit02448Index );

		this.pageLimit02448 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 注文リスト一覧に戻る
	 * @return
	 */
	public Class<?> doHmma02446(){
		return Hmma02446Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {

		this.page = this.page02448 == null ? 0 : this.page02448;
		this.clkPrevFlg = this.clkPrevFlg02448 == null ? false : this.clkPrevFlg02448;
		this.clkNextFlg = this.clkNextFlg02448 == null ? false : this.clkNextFlg02448;
		this.clkLastFlg = this.clkLastFlg02448 == null ? false : this.clkLastFlg02448;
		this.lastPageNum = this.lastPageNum02448 == null ? 0 : this.lastPageNum02448;

		this.page02448 = null;
		this.clkPrevFlg02448 = null;
		this.clkNextFlg02448 = null;
		this.clkLastFlg02448 = null;
		this.lastPageNum02448 = null;

	}

	/**
	 * 注文リスト一覧取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02448Logic.selectCntOrderListDetails(this.orderListDto.getCompanyCd(), this.orderListDto.getOfficeCd(), this.orderListDto.getOrderListNo(), true);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.orderListDetailsItems = this.hmma02448Logic.selectOrderListDetails(this.orderListDto.getCompanyCd(), this.orderListDto.getOfficeCd(), this.orderListDto.getOrderListNo(), true, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		//注文数編集可能フラグを設定
		this.editFlag = false;
		if(!this.authReplyFlg) {
			String authUser		= this.orderListDto.getAuthUser();
			String loginUser	= this.getHansokuUserDto().getHaUserId();
			if(loginUser.equals(authUser)//承認者が自分の場合
					|| (HmConst.SKIP_AUTH_USER_ID.equals(authUser) && loginUser.equals(this.orderListDto.getReqUser()))//承認スキップで依頼者が自分の場合
					) {
				for(OrderListDetailsDto orderListDetails : this.orderListDetailsItems) {
					if(orderListDetails.getGimdOfficeCd() != null && orderListDetails.getGimdTermId() != null && orderListDetails.getGimdGoodsInNo() != null) {
						if(this.hmma02448Logic.checkGoodsInManagementDetails(orderListDetails.getCompanyCd(),
								orderListDetails.getGimdOfficeCd(), orderListDetails.getGimdTermId(), orderListDetails.getGimdGoodsInNo()) ) {
							orderListDetails.setBeforeOrderCnt(orderListDetails.getOrderCnt());
							this.editFlag = true;
						}
					}
				}
			}
		}

	}

	/**
	 * 不足数を求める
	 * @param gioitDto
	 * @return
	 */
	private Integer calculateGoodsStockShortCnt(OrderListDetailsDto oldDto){
		//null対策
		if(oldDto.getGoodsStockCnt() == null || oldDto.getGoodsProperStockCnt() == null)return 0;

		//適正在庫数-在庫数=不足数
		Integer shortCnt = oldDto.getGoodsProperStockCnt() - oldDto.getGoodsStockCnt();
		//マイナスの場合0
		if(shortCnt < 0)return 0;

		return shortCnt;
	}

	/**
	 * 注文数更新
	 * @return
	 */
	public Class<?> doUpdateOrderCnt(){

		List<String> updateFailedGoodsNameList = new ArrayList<String>();

		this.hmma02448Logic.updateOrderCnt(this.orderListDetailsItems, this.getHansokuUserDto().getHaUserId(), updateFailedGoodsNameList);

		if(updateFailedGoodsNameList != null && updateFailedGoodsNameList.size() > 0) {
			String updateFailedGoodsNameMessage = new String();
			boolean firstFlag = true;
			for(String updateFailedGoodsName : updateFailedGoodsNameList) {
				if(firstFlag) {
					firstFlag = false;
				}else {
					updateFailedGoodsNameMessage += "、";
				}
				updateFailedGoodsNameMessage += updateFailedGoodsName;
			}
			FacesMessageUtil.addWarnMessage("Wapp124a", new String[]{updateFailedGoodsNameMessage});
		}

		this.printAlertFlag = true;

		return null;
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

	/**
	 * 不足数
	 * @return
	 */
	public String getGoodsStockShortCnt(){
		Integer shortCnt = 0 ;
		if (null != this.orderListDetailsItems && null != this.orderListDetailsIndex) {
			shortCnt = this.calculateGoodsStockShortCnt(this.orderListDetailsItems.get(this.orderListDetailsIndex));
		}

		if(shortCnt == 0)return "";
		else return shortCnt.toString();
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02448 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02448;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02448;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02448 = pageLimit;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getOrderListDetailsRowStyleClass() {
		return (this.orderListDetailsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 商品名のマスのクラス指定
	 * @return
	 */
	public String getGoodsNameTdStyleClass(){
		if(HmConst.GOODS_SALES_KBN_SELL.equals(this.orderListDetailsItems.get(this.orderListDetailsIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.orderListDetailsItems.get(this.orderListDetailsIndex).getGoodsSalesKbn())){
			return "nowrap itemTxtUses";
		}
		return "";
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_SELL.equals(this.orderListDetailsItems.get(this.orderListDetailsIndex).getGoodsSalesKbn())){
			return "icoItemGoods";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.orderListDetailsItems.get(this.orderListDetailsIndex).getGoodsSalesKbn())){
			return "icoItemUses";
		}
		return "";
	}

	/**
	 * 商品グループのアイコンのクラス指定
	 * @return
	 */
	public String getGoodsGroupSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_SELL.equals(this.orderListDetailsItems.get(this.orderListDetailsIndex).getGoodsSalesKbn())){
			return "icoItemGroup";
		}
		else if(HmConst.GOODS_SALES_KBN_WORK.equals(this.orderListDetailsItems.get(this.orderListDetailsIndex).getGoodsSalesKbn())){
			return "icoItemGroupUses";
		}
		return "";
	}

	/**
	 * 仕入先リンクのオンクリック
	 * @return
	 */
	public String getSupplierLinkOnclick(){
		if(this.orderListDetailsItems.get(this.orderListDetailsIndex).getSupplierCd() == null)return "";
		return "supplierDialog(" + this.orderListDetailsIndex.toString() + ");";
	}

	/**
	 * 在庫数と不足数のグラフの緑部分のstyle
	 * @return
	 */
	public String getStockGraphGreenStyle(){
		OrderListDetailsDto oldDto = this.orderListDetailsItems.get(this.orderListDetailsIndex);

		if(oldDto.getGoodsStockCnt() <= 0){
			if(oldDto.getGoodsStockCnt() >= oldDto.getGoodsProperStockCnt())return "width:125px;";
			else return "width:0px;";
		}

		Float stockCnt = oldDto.getGoodsStockCnt().floatValue();
		Float shortCnt = calculateGoodsStockShortCnt(oldDto).floatValue();

		Integer width = Float.valueOf((stockCnt / (stockCnt + shortCnt)) * Float.valueOf(125)).intValue();

		return "width:" + width.toString() + "px;";
	}

	/**
	 * 在庫数と不足数のグラフの緑部分と赤部分の境界線のstyle
	 * @return
	 */
	public String getStockGraphBarStyle(){
		OrderListDetailsDto oldDto = this.orderListDetailsItems.get(this.orderListDetailsIndex);

		if(oldDto.getGoodsStockCnt() <= 0)return "display:none;";

		Float stockCnt = oldDto.getGoodsStockCnt().floatValue();
		Float shortCnt = calculateGoodsStockShortCnt(oldDto).floatValue();

		Integer width = Float.valueOf((stockCnt / (stockCnt + shortCnt)) * Float.valueOf(125)).intValue();

		if(width == 0 || width == 125)return "display:none;";

		return "left:" + width.toString() + "px;";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024OrderCntCheck('02448','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024OrderCntCheck('02448','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmitOrderCntCheck('includeChildBody:hmma02448Form:pageLimit02448Items:" + this.pageLimit02448Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02448Items.get( this.pageLimit02448Index );

		if( null == this.pageLimit02448 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02448 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 「承認確認」ボタンのの有効無効化
	 * @return
	 */
	public boolean isAuthReplyFlg(){
		if (null != this.authReplyFlg ) {
			return this.authReplyFlg ;
		} else {
			return false ;
		}
	}

	/**
	 * 明細の注文数の編集可否
	 * @return
	 */
	public boolean isDetailsEdit() {
		//注文数編集可能フラグがtrueかつ変更前の注文数がnullじゃない場合編集可能
		return this.editFlag && this.beforeOrderCnt != null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

}
