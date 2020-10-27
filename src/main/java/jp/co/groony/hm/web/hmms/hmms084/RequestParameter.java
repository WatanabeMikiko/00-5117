package jp.co.groony.hm.web.hmms.hmms084;

import jp.co.groony.util.GrStr;

import org.apache.commons.fileupload.FileItem;

public class RequestParameter {

	/**
	 * トークン
	 */
	protected String token;

	/**
	 * 取得件数
	 */
	protected String limit;

	/**
	 * オフセット
	 */
	protected String offset;

	/**
	 * 店舗コード
	 */
	protected String tenpoCd;

	/**
	 * メンバーID(SNS)
	 */
	protected String userId;

	/**
	 * 会員ID(予約)
	 */
	protected Integer memberId;

	/**
	 * 会社コード
	 */
	protected String companyCd;

	/**
	 * チケットID
	 */
	protected String ticketId;
	/**
	 * 対象日
	 */
	protected String targetDate;
	/**
	 * 明細ID
	 */
	protected String detailId;
	/**
	 * 更新タイプ
	 */
	protected String updateType;
	/**
	 * 更新タイプ(複数)
	 */
	protected String[] updateTypes;
	/**
	 * 更新項目
	 */
	protected String updateItem;
	/**
	 * 更新項目(複数)
	 */
	protected String[] updateItems;
	/**
	 * 更新値
	 */
	protected String updateValue;
	/**
	 * 更新値(複数)
	 */
	protected String[] updateValues;
	/**
	 * 日付か曜日
	 */
	protected String dateOrDayOfTheWeek;
	/**
	 * 時刻か時間帯
	 */
	protected String timeOrTimeZone;
	/**
	 * 投稿ID
	 */
	protected String postId;
	/**
	 * 投稿ID(複数)
	 */
	protected String[] postIds;
	/**
	 * ファイルID
	 */
	protected String fileId;
	/**
	 * ファイルID(複数)
	 */
	protected String[] fileIds;
	/**
	 * ファイルタイプ
	 */
	protected String fileType;
	/**
	 * ファイルタイプ(複数)
	 */
	protected String[] fileTypes;
	/**
	 * 更新値(ファイル系)
	 */
	protected FileItem fileItem;
	/**
	 * 更新値(ファイル系複数)
	 */
	protected FileItem[] fileItems;
	/**
	 * 削除対象ファイル名
	 * @return
	 */
	protected String deleteFileName;

	protected Integer getLimitInt() {
		return convertStrParamToInt(limit);
	}
	protected Integer getOffsetInt() {
		return convertStrParamToInt(offset);
	}
	protected Integer getTenpoCdInt() {
		return convertStrParamToInt(tenpoCd);
	}
	protected Integer getCompnayCdInt() {
		return  GrStr.isNumeric(companyCd) ? Integer.parseInt(companyCd) : null;
	}
	protected Integer getUserIdInt() {
		return convertStrParamToInt(userId);
	}
	protected Integer getTicketIdInt() {
		return convertStrParamToInt(ticketId);
	}
	protected Integer getDetailIdInt() {
		return convertStrParamToInt(detailId);
	}
	protected Integer getPostIdInt() {
		return convertStrParamToInt(postId);
	}
	protected Integer getFileIdInt() {
		return convertStrParamToInt(fileId);
	}

	/**
	 * パラメータ無し、null、空欄、0はNULLに変換して返す
	 * @param param
	 * @return
	 */
	protected Integer convertStrParamToInt(String param) {
		Integer paramInt =  GrStr.isNumeric(param) ? Integer.parseInt(param) : null;
		// パラメータ無し、null、空欄、0は未指定(左記該当する場合、ここでNULLを設定してSQL側でNULLの場合に条件に加えないようにする)
		paramInt = (paramInt == null || paramInt == 0) ? null : paramInt;
		return paramInt;
	}

}
