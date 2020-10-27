/**
 *
 */
package jp.co.groony.hm;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dao.LmAccessLogDao;
import jp.co.groony.hm.dto.LmAccessLogDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.util.LabelHelper;

/**
 * 画面ロジッククラスのシステム階層スーパークラス
 * @author T.Anzawa
 *
 */
public abstract class HmLogic {

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * ラベルヘルパー
	 */
	public LabelHelper labelHelper;
	
	/**
	 * ライブメンバーズアクセスログDAO
	 */
	public transient LmAccessLogDao lmAccessLogDao;

	/**
	 * コンストラクタ
	 * @param hmProp
	 */
	public HmLogic() {
		super();
		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

	}

	/**
	 * timestamp -> Date
	 * @param val
	 * @return
	 */
	protected Date timestamp2Date(Timestamp val) {
		try {
			return GrDate.timestampToDate(val);
		} catch (ParseException e) {
			return null;
		}
	}

	/**
	 * PostgreSQLのメジャーバージョンを返す
	 *
	 * @param hmProp
	 * @return
	 */
	public int getPostgreSqlVersion(HmProp hmProp) {
		try {
			String resultString = hmProp.rPropStr(HmConst.DB_VERSION);
			if (resultString == null) {
				return 8;
			} else {
				return Integer.parseInt(resultString);
			}
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * データベースのバージョンが9未満(8.x)であるかを判断 [事実上8.xの場合のみtrue]
	 *
	 * @return
	 */
	public boolean isDbVerUnder9() {
		int resultVar = this.getPostgreSqlVersion(this.hmProp);
		if (resultVar < 8) {
			return false;
		} else {
			if (resultVar < 9) {
				return true;
			}
		}
		return false;
	}

	/**
	 * ライブメンバーズアクセスログ登録
	 * @author kakuta
	 * 
	 * @param companyCd 会社コード
	 * @param lmType LM種別(1:PC、2:Mobile、3:アプリ)
	 * @param request リクエスト
	 * @param userAgent ユーザエージェント
	 */
	public void insLmAccessLog(Integer companyCd, int lmType, HttpServletRequest request, String userAgent) {
		
		Timestamp sysTimestamp = GrDate.getSysTimestamp();
		String sessionId = request.getRequestedSessionId();

		if (sessionId == null) {
			sessionId = request.getSession().getId();
		}
		
		if (!this.lmAccessLogDao.isSessionId(sessionId, sysTimestamp)) {
			LmAccessLogDto lmAccessLogDto = new LmAccessLogDto();
			lmAccessLogDto.setCompanyCd(companyCd);
			lmAccessLogDto.setLmType(lmType);
			lmAccessLogDto.setSessionId(sessionId);
			lmAccessLogDto.setUserAgent(userAgent);
			lmAccessLogDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
			lmAccessLogDto.setRegDate(sysTimestamp);
			lmAccessLogDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
			lmAccessLogDto.setTimestamp(sysTimestamp);
			this.lmAccessLogDao.insert(lmAccessLogDto);
		}
	}
}
