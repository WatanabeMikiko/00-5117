package jp.co.groony.hm.web.hmms.hmms083;

import jp.co.groony.hm.web.hmms.HmmsLogic;

/**
 * 電子カルテ 同期処理 ロジック スーパークラス
 */
public class Hmms083Logic extends HmmsLogic {

	protected enum DownloadStatus {
		Success,
		NoneTarget,
		SystemError
	}
}
