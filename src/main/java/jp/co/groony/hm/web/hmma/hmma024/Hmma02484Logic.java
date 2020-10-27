/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.util.FacesMessageHelper;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CourseTicketsAvailablePriceNewDao;
import jp.co.groony.hm.dao.GoodsGoodsPriceNewDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.ProcessDetailsMoneyDivisionNewDao;
import jp.co.groony.hm.dto.CourseTicketsAvailablePriceNewDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGoodsPriceNewDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.ProcessDetailsMoneyDivisionNewDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 新商品金額登録画面
 * @author kakuta
 *
 */
public class Hmma02484Logic extends Hmma024Logic {

	private static final float DOC_A4_WIDTH 		= 595f;		// A4用紙 幅
	private static final float DOC_A4_HEIGHT 		= 842f;		// A4用紙 高さ
	private static final float DOC_MARGIN_LEFT		= 50f;		// Document Margin Left
	private static final float DOC_MARGIN_RIGHT		= 50f;		// Document Margin Right
	private static final float DOC_MARGIN_TOP		= 50f;		// Document Margin Top
	private static final float DOC_MARGIN_BOTTOM	= 50f;		// Document Margin Bottom
	private static final float REPORT_TABLE_WIDTH 	= 500f;		// Table幅
	private static final float HEADER_HEIGTH		= 22f;		// Header 高さ
	private static final float COVER_TITLE_WIDTH	= 500f;		// 表紙 テーブル幅

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * ゴシック25pt(太字)
	 */
	private Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
	private Font font_header;
	/**
	 * ゴシック8pt
	 */
	private Font font_gm;
	/**
	 * ゴシック15pt
	 */
	private Font font_g15;
	/**
	 * 明朝15pt
	 */
	private Font font_m15;

    /*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 消費税増税の商品金額事前変更DAO
	 */
	public transient GoodsGoodsPriceNewInputDao goodsGoodsPriceNewInputDao;

	/**
	 * 新商品金額DAO
	 */
	public transient GoodsGoodsPriceNewDao goodsGoodsPriceNewDao;

	/**
	 * 新工程詳細金額分配率DAO
	 */
	public transient ProcessDetailsMoneyDivisionNewDao processDetailsMoneyDivisionNewDao;

	/**
	 * 新コースチケット利用額DAO
	 */
	public transient CourseTicketsAvailablePriceNewDao courseTicketsAvailablePriceNewDao;

	/**
	 * バリデーション違反を検出した場合に メッセージを設定するためのヘルパー
	 */
	public transient FacesMessageHelper facesMessageHelper;

	/**
	 * 商品個別消費税DAO
	 */
	public GoodsTaxDao goodsTaxDao;

	/**
	 * POS管理(会社単位)DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectCount(final Hmma02484Page page) {

		Integer officeCd = null;
		if (GrStr.isNumeric(page.schOfficeCd02484)) officeCd = Integer.valueOf(page.schOfficeCd02484);

		return this.goodsGoodsPriceNewInputDao.selectCount(
				page.getHansokuUserDto().getCompanyCd(), page.selectSalesKbnTab02484,
				page.schGoodsName02484, page.schGoodsGroup02484, officeCd);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsGoodsPriceNewDto> selectList(final Hmma02484Page page){

		Integer schOfficeCd = null;
		if (GrStr.isNumeric(page.schOfficeCd02484)) schOfficeCd = Integer.valueOf(page.schOfficeCd02484);

		List<GoodsGoodsPriceNewInputDto> ggpniList =
			this.goodsGoodsPriceNewInputDao.selectList(
				page.getHansokuUserDto().getCompanyCd(),
				page.selectSalesKbnTab02484, page.schGoodsName02484, page.schGoodsGroup02484, schOfficeCd,
				page.sortType02484,
				(page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1));

		return this.getGoodsGoodsPriceNewList(ggpniList, page.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * 商品一覧作成
	 * @param
	 * @return
	 */
	public List<GoodsGoodsPriceNewDto> getGoodsGoodsPriceNewList(List<GoodsGoodsPriceNewInputDto> ggpniList, Integer companyCd){

		List<GoodsTaxDto> goodsTaxList = this.goodsTaxDao.selectListByCompanyCd(companyCd);

		String goodsId = null;
		Integer officeCd = null;
		List<GoodsGoodsPriceNewDto> ggpnList = new ArrayList<GoodsGoodsPriceNewDto>();
		//新商品金額DTO
		GoodsGoodsPriceNewDto ggpnDto = null;
		//新コースチケット利用額DTO
		CourseTicketsAvailablePriceNewDto ctapnDto = null;
		//工程詳細金額分配率DTO
		ProcessDetailsMoneyDivisionNewDto pdmdnDto = null;
		for (GoodsGoodsPriceNewInputDto ggpniDto:ggpniList) {
			//新商品金額DTO作成
			if (ggpnDto == null || goodsId == null || !goodsId.equals(ggpniDto.getGdsGoodsId())
					|| officeCd == null || !officeCd.equals(ggpniDto.getOfficeCd())) {
				goodsId = ggpniDto.getGdsGoodsId();
				officeCd = ggpniDto.getOfficeCd();
				ggpnDto = new GoodsGoodsPriceNewDto();
				ggpnDto.setProcessDetailsMoneyDivisionNewItems(new ArrayList<ProcessDetailsMoneyDivisionNewDto>());
				ggpnDto.setCourseTicketsAvailablePriceNewItems(new ArrayList<CourseTicketsAvailablePriceNewDto>());
				ggpnList.add(ggpnDto);
				//店舗毎設定の店舗コード==0は商品テーブル設定用(商品明細テーブルの設定(価格、原価)は行わない)
				if(ggpniDto.getOfficeCd() == 0 && HmConst.REGISTER_UNIT.equals(ggpniDto.getGdsGoodsPriceFlg())) {
					ggpnDto.setGoodsDetailsTableFlag(false);
				}else {
					ggpnDto.setGoodsDetailsTableFlag(true);
				}
				//店舗毎設定の店舗コード!=0は商品明細テーブル設定用(商品テーブルの設定(消費税)は行わない)
				if(ggpniDto.getOfficeCd() != 0 && HmConst.REGISTER_UNIT.equals(ggpniDto.getGdsGoodsPriceFlg())) {
					ggpnDto.setGoodsTableFlag(false);
				}else {
					ggpnDto.setGoodsTableFlag(true);
				}
				/*
				 * テーブル項目
				 */
				//会社コード
				ggpnDto.setCompanyCd(ggpniDto.getCompanyCd());
				//商品ID
				ggpnDto.setGoodsId(ggpniDto.getGdsGoodsId());
				//店舗コード
				ggpnDto.setOfficeCd(ggpniDto.getOfficeCd());
				//新商品金額(税込)
				if(ggpnDto.isGoodsDetailsTableFlag()) {
					ggpnDto.setGoodsPriceNew(ggpniDto.getGoodsPriceNew());
				}else {
					ggpnDto.setGoodsPriceNew(null);
				}

				/*
				 * 表示項目
				 */
				//商品区分
				ggpnDto.setSalesKbn(ggpniDto.getGdsSalesKbn());
				//チケット（回数券）区分
				ggpnDto.setTicketKbn(ggpniDto.getGdsTicketKbn());
				//商品区分名
				if (HmConst.GOODS_SALES_KBN_TECH.equals(ggpniDto.getGdsSalesKbn())) {
					if (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(ggpniDto.getGdsTicketKbn())) {
						ggpnDto.setSalesKbnName("技術");
					} else if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(ggpniDto.getGdsTicketKbn())) {
						ggpnDto.setSalesKbnName("コースチケット");
					}
				} else if (HmConst.GOODS_SALES_KBN_SELL.equals(ggpniDto.getGdsSalesKbn())) {
					ggpnDto.setSalesKbnName("店販");
				}
				//商品名
				ggpnDto.setGoodsName(ggpniDto.getGdsGoodsName());
				//商品グループ
				ggpnDto.setGoodsGroup(ggpniDto.getGoodsGroup());
				//商品グループ名
				ggpnDto.setGoodsGroupName(ggpniDto.getGoodsGroupName());
				//店舗コード
				ggpnDto.setOfficeCd(ggpniDto.getOfficeCd());
				//店舗名
				ggpnDto.setOfName(ggpniDto.getOfName());
				//商品金額フラグ
				ggpnDto.setGoodsPriceFlg(ggpniDto.getGdsGoodsPriceFlg());
				//旧商品金額(税込)
				ggpnDto.setGoodsPriceOld(ggpniDto.getGddGoodsPrice());
				//旧商品個別消費税コード
				ggpnDto.setGoodsTaxCdOld(ggpniDto.getGdsGoodsTaxCd());
				//旧商品個別消費税コード表示名
				String goodsTaxCdOldDispName = null;
				if(ggpnDto.getGoodsTaxCdOld() == null) {
					goodsTaxCdOldDispName = "消費税";
				}else {
					for(GoodsTaxDto goodsTax : goodsTaxList) {
						if(GrNumeric.compareInteger(goodsTax.getGoodsTaxCd(), ggpnDto.getGoodsTaxCdOld())) {
							goodsTaxCdOldDispName = goodsTax.getGoodsTaxName();
							break;
						}
					}
				}
				ggpnDto.setGoodsTaxCdOldDispName(goodsTaxCdOldDispName);
				//新商品個別消費税コード
				if(ggpnDto.isGoodsTableFlag()) {
					ggpnDto.setGoodsTaxCdNew(ggpniDto.getGoodsTaxCdNew());
				}else {
					ggpnDto.setGoodsTaxCdNew(null);
				}
				//旧商品原価
				ggpnDto.setGoodsCostOld(ggpniDto.getGddGoodsCost());
				//新商品原価
				if(ggpnDto.isGoodsDetailsTableFlag()) {
					ggpnDto.setGoodsCostNew(ggpniDto.getGoodsCostNew());
				}else {
					ggpnDto.setGoodsCostNew(null);
				}
			}
			//新コースチケット利用額DTO作成
			if (HmConst.GOODS_SALES_KBN_TECH.equals(ggpniDto.getGdsSalesKbn())
					&& HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(ggpniDto.getGdsTicketKbn())) {
				ctapnDto = new CourseTicketsAvailablePriceNewDto();
				ggpnDto.getCourseTicketsAvailablePriceNewItems().add(ctapnDto);
				/*
				 * テーブル項目
				 */
				//会社コード
				ctapnDto.setCompanyCd(ggpniDto.getCompanyCd());
				//商品ID
				ctapnDto.setGoodsId(ggpniDto.getGdsGoodsId());
				//回目
				ctapnDto.setRoundNo(ggpniDto.getRoundNo());
				//新利用金額
				ctapnDto.setAvailablePriceNew(ggpniDto.getAvailablePriceNew());

				/*
				 * 表示項目
				 */
				//施術名称
				ctapnDto.setCtdName(ggpniDto.getCtdName());
				//施術時間
				ctapnDto.setWorkingMins(ggpniDto.getWorkingMins());
				//旧利用金額
				ctapnDto.setAvailablePriceOld(ggpniDto.getAvailablePrice());
			}
			//工程詳細金額分配率DTO作成
			if (ggpniDto.getProcessId() != null && ggpniDto.getProcessId() > 0) {
				pdmdnDto = new ProcessDetailsMoneyDivisionNewDto();
				ggpnDto.getProcessDetailsMoneyDivisionNewItems().add(pdmdnDto);
				/*
				 * テーブル項目
				 */
				//会社コード
				pdmdnDto.setCompanyCd(ggpniDto.getCompanyCd());
				//店舗コード
				pdmdnDto.setOfficeCd(ggpniDto.getOfficeCd());
				//商品ID
				pdmdnDto.setGoodsId(ggpniDto.getGdsGoodsId());
				//工程ID
				pdmdnDto.setProcessId(ggpniDto.getProcessId());
				//新金額分配率
				pdmdnDto.setMoneyDivisionNew(ggpniDto.getMoneyDivisionNew());

				/*
				 * 表示項目
				 */
				//表示順序
				pdmdnDto.setPdDispOrder(ggpniDto.getPdDispOrder());
				//工程名称
				pdmdnDto.setProcessName(ggpniDto.getProcessName());
				//金額分配率区分
				pdmdnDto.setMoneyDivisionKbn(ggpniDto.getMoneyDivisionKbn());
				//旧金額分配率
				pdmdnDto.setMoneyDivisionOld(ggpniDto.getMoneyDivision());
			}
		}

		return ggpnList;
	}

	/**
	 * 新商品金額保存
	 * @param  ページクラス
	 */
	public void savePriceNew(final Hmma02484Page page) {

		String goodsId = null;
		Integer goodsPriceNew = 0;
		boolean courseTicketAddFlg = false;
		for (GoodsGoodsPriceNewDto ggpnDto: page.goodsGoodsPriceNewItems) {
			if (goodsId == null || !goodsId.equals(ggpnDto.getGoodsId())) {
				goodsId =ggpnDto.getGoodsId();
				//新商品金額 削除
				this.goodsGoodsPriceNewDao.deleteByGoodsId(ggpnDto.getCompanyCd(), ggpnDto.getGoodsId());
				//新工程詳細金額分配率 削除
				this.processDetailsMoneyDivisionNewDao.deleteByGoodsId(ggpnDto.getCompanyCd(), ggpnDto.getGoodsId());
				//新コースチケット利用額 削除
				this.courseTicketsAvailablePriceNewDao.deleteByGoodsId(ggpnDto.getCompanyCd(), ggpnDto.getGoodsId());
			}
			//一括
			if (HmConst.REGISTER_ALL.equals(ggpnDto.getGoodsPriceFlg())) {
				goodsPriceNew = 0;
				courseTicketAddFlg = false;
				//新コースチケット利用額 更新
				for (CourseTicketsAvailablePriceNewDto ctapnDto: ggpnDto.getCourseTicketsAvailablePriceNewItems()) {
					if (ctapnDto.getAvailablePriceNew() == null) {
						goodsPriceNew += ctapnDto.getAvailablePriceOld();
						continue;
					}
					ctapnDto.setRegUser(page.getHansokuUserDto().getHaUserId());
					ctapnDto.setRegDate(GrDate.getSysTimestamp());
					ctapnDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					ctapnDto.setTimestamp(GrDate.getSysTimestamp());
					this.courseTicketsAvailablePriceNewDao.insert(ctapnDto);
					courseTicketAddFlg = true;
					goodsPriceNew += ctapnDto.getAvailablePriceNew();
				}
				if (courseTicketAddFlg) {
					ggpnDto.setGoodsPriceNew(goodsPriceNew);
				}
				//新工程詳細金額分配率 更新
				for (ProcessDetailsMoneyDivisionNewDto pdmdnDto: ggpnDto.getProcessDetailsMoneyDivisionNewItems()) {
					if (pdmdnDto.getMoneyDivisionNew() == null) {
						continue;
					}
					pdmdnDto.setRegUser(page.getHansokuUserDto().getHaUserId());
					pdmdnDto.setRegDate(GrDate.getSysTimestamp());
					pdmdnDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					pdmdnDto.setTimestamp(GrDate.getSysTimestamp());
					this.processDetailsMoneyDivisionNewDao.insert(pdmdnDto);
				}
				if (ggpnDto.getGoodsPriceNew() == null && ggpnDto.getGoodsTaxCdNew() == null && ggpnDto.getGoodsCostNew() == null) {
					continue;
				}
				//新商品金額 更新
				ggpnDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				ggpnDto.setRegDate(GrDate.getSysTimestamp());
				ggpnDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				ggpnDto.setTimestamp(GrDate.getSysTimestamp());
				this.goodsGoodsPriceNewDao.insert(ggpnDto);
			//店舗ごと
			} else if (HmConst.REGISTER_UNIT.equals(ggpnDto.getGoodsPriceFlg())) {
				//新工程詳細金額分配率 更新
				for (ProcessDetailsMoneyDivisionNewDto pdmdnDto: ggpnDto.getProcessDetailsMoneyDivisionNewItems()) {
					if (pdmdnDto.getMoneyDivisionNew() == null) {
						continue;
					}
					pdmdnDto.setRegUser(page.getHansokuUserDto().getHaUserId());
					pdmdnDto.setRegDate(GrDate.getSysTimestamp());
					pdmdnDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					pdmdnDto.setTimestamp(GrDate.getSysTimestamp());
					this.processDetailsMoneyDivisionNewDao.insert(pdmdnDto);
				}
				if (ggpnDto.getGoodsPriceNew() == null && ggpnDto.getGoodsTaxCdNew() == null && ggpnDto.getGoodsCostNew() == null) {
					continue;
				}
				//新商品金額 更新
				ggpnDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				ggpnDto.setRegDate(GrDate.getSysTimestamp());
				ggpnDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				ggpnDto.setTimestamp(GrDate.getSysTimestamp());
				this.goodsGoodsPriceNewDao.insert(ggpnDto);
			}
		}
		page.moveAlertFlg = false;
	}

	/**
	 * 入力値チェック
	 * @author kakuta
	 *
	 * @param page
	 * @return
	 */
	public int validate(Hmma02484Page page) {
		int errCnt = 0;
		int idx = 0;
		Integer moneyDivisionSum = 0;
		boolean processDetailsAddFlg = false;
		for (GoodsGoodsPriceNewDto ggpnDto: page.goodsGoodsPriceNewItems) {
			moneyDivisionSum = 0;
			processDetailsAddFlg = false;
			//新工程詳細金額分配率
			for (ProcessDetailsMoneyDivisionNewDto pdmdnDto: ggpnDto.getProcessDetailsMoneyDivisionNewItems()) {
				if (HmConst.MONEY_DIVISION_PERCENT.equals(pdmdnDto.getMoneyDivisionKbn())) {
					break;
				}
				if (pdmdnDto.getMoneyDivisionNew() != null) {
					moneyDivisionSum += pdmdnDto.getMoneyDivisionNew();
					processDetailsAddFlg = true;
					continue;
				}
				if (pdmdnDto.getMoneyDivisionOld() != null) {
					moneyDivisionSum += pdmdnDto.getMoneyDivisionOld();
					processDetailsAddFlg = true;
					continue;
				}
			}
			if (processDetailsAddFlg) {
				if (ggpnDto.getGoodsPriceNew() != null) {
					if (!moneyDivisionSum.equals(ggpnDto.getGoodsPriceNew())) {
						facesMessageHelper.addErrorMessage(
								"includeChildBody:hmma02484Form:goodsGoodsPriceNewItems:" + idx + ":goodsPriceNew",
								"Eapp1266");
						errCnt++;
					}
				} else {
					if (!moneyDivisionSum.equals(ggpnDto.getGoodsPriceOld())) {
						facesMessageHelper.addErrorMessage(
								"includeChildBody:hmma02484Form:goodsGoodsPriceNewItems:" + idx + ":goodsPriceNew",
								"Eapp1267");
						errCnt++;
					}
				}
			}
			idx++;
		}
		return errCnt;
	}

	/**
	 * PDFファイルの作成(PDFの原点は左下、単位は pixel、解像度は 72dpi(1 inch = 25.4mm)
	 *
	 * @param Hmma02484Pageクラス page
	 * @param 作成者 userName
	 *
	 * @return テンプフォルダパス(絶対パス)
	 * @throws IOException
	 */
	public String createPdf(Hmma02484Page page, String userName) throws Exception{

		List<GoodsTaxDto> goodsTaxList = this.goodsTaxDao.selectListByCompanyCd(page.getHansokuUserDto().getCompanyCd());

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + page.tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		Document doc = new Document(PageSize.A4, DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1, DOC_MARGIN_BOTTOM);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "goods_list.pdf"));
		pdfwriter.setBoxSize("art", new Rectangle( DOC_A4_WIDTH, DOC_A4_HEIGHT ));

		//(ゴシック25pt(太字)
		font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),25,Font.BOLD);
		//(ゴシック15pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15,Font.BOLD);
		//ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8);
		//ゴシック15pt
		font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
		//明朝15pt
		font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);

		// 文章出力開始。
		doc.open();

		String title = "消費税増税の商品金額事前変更 商品一覧";
		String reportDate =
			GrDate.dateToStr(GrDate.getSysDate(), "yyyy/MM/dd") + "(" + GrDate.getDayOfWeek(GrDate.getSysDate()) + ")";

		// ヘッダー設定
		HeaderFooter headerFooter = new HeaderFooter();
		pdfwriter.setPageEvent(headerFooter);
		headerFooter.setHeader(title);

		// 表紙
		PdfPTable htable = new PdfPTable(2);
		int htable1_width[] = {30,70};
		htable.setWidths(htable1_width);
		// 表紙タイトル
		PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", font_title));
		htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htCell1.setColspan(2);
		htCell1.setBorderColor(new BaseColor(255, 255, 255));
		htable.addCell(htCell1);
		// 作成日
		PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
		hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell1);
		PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrStr.trim( reportDate ), font_m15));
		htable.addCell(hcell2);
		// 作成者
		PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
		hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell3);
		PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim( userName ), font_m15));
		htable.addCell(hcell4);

		// 表の幅
		htable.setTotalWidth(COVER_TITLE_WIDTH);
		// rowStart - 書き始める0から始まる行目
		// rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
		// xPos - 書かれるテーブルの左上の x 座標
		// yPos - 書かれるテーブルの左上の y 座標
		htable.writeSelectedRows(0, -1, (DOC_A4_WIDTH - COVER_TITLE_WIDTH) / 2 , 600, pdfwriter.getDirectContent());

		doc.resetPageCount();

		// 改ページ
		doc.newPage();

//------------------------------------------------------------------------------------

		PdfPCell cellBlank = createDataNoOutputCell();

		// 売上集計
		PdfPTable table = new PdfPTable(10);
		int table_width[] = {4,10,6,6,5,5,4,4,5,5};
		table.setWidths(table_width);
		table.setTotalWidth(REPORT_TABLE_WIDTH);

		PdfPCell hCell1 = createTitleCell("商品区分");
		table.addCell(hCell1);
		PdfPCell hCell2 = createTitleCell("商品名");
		table.addCell(hCell2);
		PdfPCell hCell3 = createTitleCell("商品グループ");
		table.addCell(hCell3);
		PdfPCell hCell4 = createTitleCell("店舗名");
		table.addCell(hCell4);
		PdfPCell hCell5 = createTitleCell("旧商品金額");
		table.addCell(hCell5);
		PdfPCell hCell6 = createTitleCell("新商品金額");
		table.addCell(hCell6);
		PdfPCell hCell7 = createTitleCell("旧課税種別");
		table.addCell(hCell7);
		PdfPCell hCell8 = createTitleCell("新課税種別");
		table.addCell(hCell8);
		PdfPCell hCell9 = createTitleCell("旧商品原価");
		table.addCell(hCell9);
		PdfPCell hCell10 = createTitleCell("新商品原価");
		table.addCell(hCell10);

		Integer schOfficeCd = null;
		if (GrStr.isNumeric(page.schOfficeCd02484)) schOfficeCd = Integer.valueOf(page.schOfficeCd02484);

		List<GoodsGoodsPriceNewInputDto> ggpniList =
			this.goodsGoodsPriceNewInputDao.selectList(
				page.getHansokuUserDto().getCompanyCd(),
				page.selectSalesKbnTab02484, page.schGoodsName02484, page.schGoodsGroup02484, schOfficeCd,
				page.sortType02484,
				0, 0);

		List<GoodsGoodsPriceNewDto> ggpnList =this.getGoodsGoodsPriceNewList(ggpniList, page.getHansokuUserDto().getCompanyCd());

		// 商品繰り返し
		for(GoodsGoodsPriceNewDto ggpnDto: ggpnList) {
			// 商品区分
			PdfPCell dCell11 = createDataFieldCell(ggpnDto.getSalesKbnName());
			table.addCell(dCell11);
			// 商品名
			PdfPCell dCell12 = createDataFieldCell(ggpnDto.getGoodsName(), 21);
			table.addCell(dCell12);
			// 商品グループ
			PdfPCell dCell13 = createDataFieldCell(ggpnDto.getGoodsGroupName(), 12);
			table.addCell(dCell13);
			// 店舗名
			PdfPCell dCell14 = createDataFieldCell(ggpnDto.getOfficeName(), 12);
			table.addCell(dCell14);
			// 旧商品金額
			if(ggpnDto.isGoodsDetailsTableFlag()) {
				PdfPCell dCell15 = createDataAmountCell(ggpnDto.getGoodsPriceOld());
				table.addCell(dCell15);
			}else {
				table.addCell(cellBlank);
			}
			// 新商品金額
			if(ggpnDto.isGoodsDetailsTableFlag()) {
				PdfPCell dCell16 = createDataAmountCell(ggpnDto.getGoodsPriceNew());
				table.addCell(dCell16);
			}else {
				table.addCell(cellBlank);
			}
			// 旧課税種別
			if(ggpnDto.isGoodsTableFlag()) {
				PdfPCell dCell17 = createDataFieldCell(ggpnDto.getGoodsTaxCdOldDispName());
				table.addCell(dCell17);
			}else {
				table.addCell(cellBlank);
			}
			// 新課税種別
			if(ggpnDto.isGoodsTableFlag()) {
				String goodsTaxCdNewDispName = "";
				if(ggpnDto.getGoodsTaxCdNew() != null) {
					if(ggpnDto.getGoodsTaxCdNew() == 0) {
						goodsTaxCdNewDispName = "消費税";
					}else {
						for(GoodsTaxDto goodsTax : goodsTaxList) {
							if(GrNumeric.compareInteger(goodsTax.getGoodsTaxCd(), ggpnDto.getGoodsTaxCdNew())) {
								goodsTaxCdNewDispName = goodsTax.getGoodsTaxName();
								break;
							}
						}
					}
				}
				PdfPCell dCell18 = createDataFieldCell(goodsTaxCdNewDispName);
				table.addCell(dCell18);
			}else {
				table.addCell(cellBlank);
			}
			// 旧商品原価
			if(ggpnDto.isGoodsDetailsTableFlag()) {
				PdfPCell dCell19 = createDataAmountCell(ggpnDto.getGoodsCostOld());
				table.addCell(dCell19);
			}else {
				table.addCell(cellBlank);
			}
			// 新商品原価
			if(ggpnDto.isGoodsDetailsTableFlag()) {
				PdfPCell dCell20 = createDataAmountCell(ggpnDto.getGoodsCostNew());
				table.addCell(dCell20);
			}else {
				table.addCell(cellBlank);
			}

			//工程詳細金額分配率繰り返し
			for(ProcessDetailsMoneyDivisionNewDto pdmdnDto: ggpnDto.getProcessDetailsMoneyDivisionNewItems()) {
				// 商品区分(ブランク)
				PdfPCell dCell21 = createDataNoOutputCell();
				table.addCell(dCell21);
				//表示順序 + 「.」+ 工程名称
				PdfPCell dCell22 = createDataFieldCell(pdmdnDto.getPdDispOrder().toString() + "." + GrStr.nullChanged(pdmdnDto.getProcessName(), ""), 21);
				table.addCell(dCell22);
				// 商品グループ(ブランク)
				PdfPCell dCell23 = createDataNoOutputCell();
				table.addCell(dCell23);
				// 店舗名(ブランク)
				PdfPCell dCell24 = createDataNoOutputCell();
				table.addCell(dCell24);
				// 旧金額分配率
				PdfPCell dCell25;
				// 新金額分配率
				PdfPCell dCell26;
				if (HmConst.MONEY_DIVISION_PRICE.equals(pdmdnDto.getMoneyDivisionKbn())) {
					dCell25 = createDataAmountCell(pdmdnDto.getMoneyDivisionOld());
					dCell26 = createDataAmountCell(pdmdnDto.getMoneyDivisionNew());
				} else {
					dCell25 = createDataPercentCell(pdmdnDto.getMoneyDivisionOld());
					dCell26 = createDataNoOutputCell();
				}
				table.addCell(dCell25);
				table.addCell(dCell26);
				// 旧課税種別(ブランク)
				table.addCell(cellBlank);
				// 新課税種別(ブランク)
				table.addCell(cellBlank);
				// 旧商品原価(ブランク)
				table.addCell(cellBlank);
				// 新商品原価(ブランク)
				table.addCell(cellBlank);
			}
			//新コースチケット利用額繰り返し
			for(CourseTicketsAvailablePriceNewDto ctapnDto: ggpnDto.getCourseTicketsAvailablePriceNewItems()) {
				// 商品区分(ブランク)
				PdfPCell dCell31 = createDataNoOutputCell();
				table.addCell(dCell31);
				// 回目 + 「.」 + 施術名称
				PdfPCell dCell32 = createDataFieldCell(ctapnDto.getRoundNo().toString() + "." + GrStr.nullChanged(ctapnDto.getCtdName(), ""), 21);
				table.addCell(dCell32);
				// 商品グループ(ブランク)
				PdfPCell dCell33 = createDataNoOutputCell();
				table.addCell(dCell33);
				// 店舗名(ブランク)
				PdfPCell dCell34 = createDataCell(String.valueOf(GrDate.TimestampToMinute(ctapnDto.getWorkingMins())) + "分");
				table.addCell(dCell34);
				// 旧利用金額
				PdfPCell dCell35 = createDataAmountCell(ctapnDto.getAvailablePriceOld());
				table.addCell(dCell35);
				// 新利用金額
				PdfPCell dCell36 = createDataAmountCell(ctapnDto.getAvailablePriceNew());
				table.addCell(dCell36);
				// 旧課税種別(ブランク)
				table.addCell(cellBlank);
				// 新課税種別(ブランク)
				table.addCell(cellBlank);
				// 旧商品原価(ブランク)
				table.addCell(cellBlank);
				// 新商品原価(ブランク)
				table.addCell(cellBlank);
			}
		}

		int lineStart = 0;
		int lineSize = 30;
		while ( lineStart < table.size() ) {
			table.writeSelectedRows(lineStart, lineStart + lineSize, (DOC_A4_WIDTH - REPORT_TABLE_WIDTH) / 2 , (DOC_A4_HEIGHT - HEADER_HEIGTH - DOC_MARGIN_TOP), pdfwriter.getDirectContent());
			lineStart = lineStart + lineSize;
			doc.newPage();
		}

		doc.close();

		return dir;
	}

	/**
	 * HeaderFooter
	 *
	 */
	class HeaderFooter extends PdfPageEventHelper {

		int pagenumber = -1;
		Phrase header = null;

		public void setHeader(String h) {
			pagenumber = -1;
			header = new Phrase(h, font_header);
		}

		@Override
		public void onEndPage(PdfWriter writer, Document document) {

			pagenumber++;

			if (pagenumber < 1)
				return;

			PdfPTable table = new PdfPTable(1);
			table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
			table.setLockedWidth(true);
			table.getDefaultCell().setFixedHeight(HEADER_HEIGTH);
			table.getDefaultCell().setBorder(Rectangle.TOP + Rectangle.BOTTOM);
			table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(header);
			table.writeSelectedRows(0, -1, DOC_MARGIN_LEFT, DOC_A4_HEIGHT - (DOC_MARGIN_TOP / 2), writer.getDirectContent());

			Phrase page = new Phrase(String.format("-- %d --", writer.getPageNumber()));

			ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, page, DOC_A4_WIDTH / 2, DOC_MARGIN_BOTTOM / 2, 0);
		}
	}

	/**
	 * 表タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createTitleCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		BaseColor fieldColor = new BaseColor(0xd5,0xd5,0xd5);
		cell.setBackgroundColor(fieldColor);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * データ項目タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataFieldCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		return cell;
	}

	/**
	 * データ項目タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataFieldCell(String str, int cutSize) {
		String outputStr = str;

		if (str != null && str.length() > cutSize)
			outputStr = outputStr.substring(0, cutSize) + "…";

		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		return cell;
	}

	/**
	 * データ項目セル(金額)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataAmountCell(Integer num) {
		Integer outputNum = num;
		if(null == outputNum) return createDataCell("");

		String outputStr = convNumberFormat(outputNum) + "円";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(パーセント)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataPercentCell(Integer num) {
		Integer outputFloat = num;
		if(null == outputFloat) return createDataCell("");

		String outputStr = outputFloat.toString() + "％";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * 数値フォーマット(負数記号は▲を使用)
	 * @param 変換元数値
	 * @return フォーマット後の文字列
	 */
	public String convNumberFormat(Integer val) {

		boolean minusFlg = false;

		if(0 > val) {
			minusFlg = true;
			val = val * -1;
		}

		NumberFormat numFormat = NumberFormat.getNumberInstance();

		String outputStr;

		if(minusFlg)
			outputStr = "▲" + numFormat.format(val);
		else
			outputStr = numFormat.format(val);

		return outputStr;
	}

	/**
	 * データ項目セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * 出力対象外データ項目セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataNoOutputCell() {
		PdfPCell cell = new PdfPCell(new Phrase( "", font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * 商品個別消費税（会社単位）リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getGoodsTaxItems(Integer companyCd){

		// フォームリスト生成
		List <FormListDto> formListItems = new ArrayList<FormListDto>();

		// 商品個別消費税リスト生成
		List<GoodsTaxDto> goodsTaxItems = this.goodsTaxDao.selectListByCompanyCd(companyCd);

		// 先頭を空白に設定
		formListItems.add(new FormListDto("消費税", "0"));

		// 商品個別消費税リストをフォームリスト型に変換
		for( GoodsTaxDto dto : (List<GoodsTaxDto>) goodsTaxItems ){
			formListItems.add(new FormListDto(dto.getGoodsTaxName(), dto.getGoodsTaxCd().toString()));
		}

		// フォーム型商品個別消費税リストを返す
		return formListItems;
	}

	/**
	 * 新商品金額適用済か？
	 * @param companyCd
	 * @return
	 */
	public boolean isApplyNewPrice(Integer companyCd) {
		return this.posSystemManageCompanyDao.selectApplyNewPrice(companyCd);
	}

}
