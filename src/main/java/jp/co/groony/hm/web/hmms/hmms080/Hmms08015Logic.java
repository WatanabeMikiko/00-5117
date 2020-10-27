package jp.co.groony.hm.web.hmms.hmms080;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.logic.MedicalIntervalManageLogic;
import net.arnx.jsonic.JSON;

/**
 * 最低施術間隔（日数）の確認 ロジッククラス
 *
 * @author t.kitagawa
 *
 */
public class Hmms08015Logic extends Hmms080Logic {

	/**
	 * 施術間隔管理Logic
	 */
	public MedicalIntervalManageLogic medicalIntervalManageLogic;

	/**
	 * POS端末に反映する対象データのJSONデータを生成
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param goodsId 商品ID
	 * @param ticketSalesOfficeCd チケット購入店舗コード
	 * @param ticketSalesTermId チケット購入端末ＩＤ
	 * @param salesCourseTicketsNo コースチケット番号
	 * @param roundNo 回目
	 * @param requestDate 予約日(yyyyMMdd)
	 * @return
	 * @throws Exception
	 */
	public String createJsonData(Integer companyCd, String kaiinNo, String goodsId, String requestDate) throws ParseException {
		// 予約商品に関する最低施術間隔（日数）のチェックを行う
		String limitDate = null;
		limitDate = this.medicalIntervalManageLogic.checkMedicalInterval(companyCd, kaiinNo, goodsId, requestDate);

		// チェック結果を返却
		List<String> result = new ArrayList<String>();
		result.add(limitDate);
		return JSON.encode(result);
	}
}
