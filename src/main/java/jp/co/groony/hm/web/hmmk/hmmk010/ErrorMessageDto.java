package jp.co.groony.hm.web.hmmk.hmmk010;

import java.io.Serializable;

/**
 * エラーメッセージDTO
 * @author shirokawa
 */
public class ErrorMessageDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2731369618428453076L;

	private String messageId;
	private Object[] args;

	/**
	 * @return messageId
	 */
	public String getMessageId() {
		return messageId;
	}
	/**
	 * @param messageId セットする messageId
	 */
	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}
	/**
	 * @return args
	 */
	public Object[] getArgs() {
		return args;
	}
	/**
	 * @param args セットする args
	 */
	public void setArgs(Object[] args) {
		this.args = args;
	}

}
