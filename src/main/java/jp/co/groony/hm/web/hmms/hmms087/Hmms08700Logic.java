/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms087;

import java.net.URLDecoder;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.ListUnsubscribeParameterDto;
import jp.co.groony.util.GrAes;

/**
 * マーケティングメール ワンクリック購読解除 ロジッククラス
 * @author m.sano
 */
public class Hmms08700Logic extends Hmms087Logic {

	/*----------------------------------------------*/
	/* 変数											*/
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08700Logic.class);

	/**
	 * 顧客 DAO
	 */
	public KokyakuDao kokyakuDao;

	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	/**
	 * マーケティングメール購読解除
	 * @param param リクエストのckmパラメータ文字列
	 * @throws Exception
	 */
	public void unsubscribeMarketingMail(final String param) throws Exception {
		String key = this.hmCommonLogic.getStrParam(null, null, HmConst.LIST_UNSUBSCRIBE_URI_ENCODE_KEY);
		String decodedParam;
		try {
			decodedParam = GrAes.decrypt(param, GrAes.createKey(key));
		} catch(Exception e) {
			writeInfoLogDecodeError(param);
			throw(e);
		}

		ListUnsubscribeParameterDto lupDto = ListUnsubscribeParameterDto.createLupDtoWithSubscriberInfoString(decodedParam);

		if (lupDto != null) {
			// 当該顧客が存在すればメール購読フラグをfalseに設定する（顧客が存在しない場合変更しない）（メールアドレスが一致しない場合変更しない）
			if (HmConst.LIST_UNSUBSCRIBE_MAILTYPE_MG.equals(lupDto.getMailType())) {
				final Boolean mgFlg = false;
				Integer updatedCount = this.kokyakuDao.updateMgFlg(lupDto.getCompanyCd(), lupDto.getKokyakuCd(), lupDto.getKyaMailAddress(), mgFlg, "system");
				writeInfoLogSuccess(lupDto, updatedCount);
			} else if (HmConst.LIST_UNSUBSCRIBE_MAILTYPE_AF.equals(lupDto.getMailType())) {
				final Boolean afmailFlg = false;
				Integer updatedCount = this.kokyakuDao.updateAfmailFlg(lupDto.getCompanyCd(), lupDto.getKokyakuCd(), lupDto.getKyaMailAddress(), afmailFlg, "system");
				writeInfoLogSuccess(lupDto, updatedCount);
			} else if (HmConst.LIST_UNSUBSCRIBE_MAILTYPE_NL.equals(lupDto.getMailType())) {
				final Boolean nlmailFlg = false;
				Integer updatedCount = this.kokyakuDao.updateNlmailFlg(lupDto.getCompanyCd(), lupDto.getKokyakuCd(), lupDto.getKyaMailAddress(), nlmailFlg, "system");
				writeInfoLogSuccess(lupDto, updatedCount);
			} else {
				// もしメール種別が一致しなかった場合パラメータ不正とみなす
				writeInfoLogInvalidParameter(decodedParam);
			}
		}
		else {
			writeInfoLogInvalidParameter(decodedParam);
		}
	}

	/**
	 * 正常終了ログ出力
	 * @param lupDto 購読者特定情報DTO
	 * @param updatedCount DB更新された行数
	 */
	private void writeInfoLogSuccess(final ListUnsubscribeParameterDto lupDto, Integer updatedCount) {
		logger.info("hmms08700(ワンクリック購読解除) update "
				+ updatedCount.toString()
				+ " 件 会社コード:"
				+ lupDto.getCompanyCd().toString()
				+ " 顧客コード:"
				+ lupDto.getKokyakuCd().toString()
				+ " メール種別:"
				+ lupDto.getMailType()
				+ " 顧客メールアドレス:"
				+ lupDto.getKyaMailAddress());
	}

	/**
	 * 異常終了ログ出力(暗号化解除失敗)
	 * @param encParam 暗号化されたckmパラメータ
	 */
	private void writeInfoLogDecodeError(String encParam) {
		logger.info("hmms08700(ワンクリック購読解除) パラメータ暗号化解除失敗のため処理不可 encParam=" + encParam + ")");
	}

	/**
	 * 異常終了ログ出力(平文パラメータ分解失敗)
	 * @param plainParam
	 */
	private void writeInfoLogInvalidParameter(String plainParam) {
		logger.info("hmms08700(ワンクリック購読解除) パラメータ形式不正のため処理不可 plainParam=" + plainParam + ")");
	}
}
