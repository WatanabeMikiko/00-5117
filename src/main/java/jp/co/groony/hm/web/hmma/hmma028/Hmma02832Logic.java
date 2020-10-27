package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;

import jp.co.groony.hm.web.hmma.logic.ContractPdfLogic;

import com.lowagie.text.DocumentException;

/**
 * 予約管理-新規顧客ダイアログ ロジック
 * @author shirokawa
 */
public class Hmma02832Logic extends Hmma028Logic {

	/**
	 * 契約書PDFロジック
	 */
	public ContractPdfLogic contractPdfLogic;

	/**
	 * PDF作成
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param pdfKbn
	 * @return
	 * @throws IOException 
	 * @throws DocumentException 
	 */
	public String createPdf(Integer companyCd, Integer officeCd, String termId, Long reservationCd, String pdfKbn) throws IOException, DocumentException{

		if(pdfKbn.equals(Hmma02832Page.PDF_KBN_OUTLINE)){
			return this.contractPdfLogic.createPdfOutline(companyCd, officeCd, termId, reservationCd);
		}else if(pdfKbn.equals(Hmma02832Page.PDF_KBN_CLAUSE)){
			return this.contractPdfLogic.createPdfClause(companyCd, officeCd, termId, reservationCd);
		}

		return null;
	}

}
