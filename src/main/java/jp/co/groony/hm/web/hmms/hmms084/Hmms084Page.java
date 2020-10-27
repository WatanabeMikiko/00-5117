package jp.co.groony.hm.web.hmms.hmms084;

import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.faces.context.FacesContext;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.log4j.Logger;

import jp.co.groony.hm.web.hmms.HmmsPage;

/**
 * リンクス向けアプリページ スーパークラス
 * @author sekihara
 */
public abstract class Hmms084Page extends HmmsPage {
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms084Page.class);
	/**
	 * メソッドID　vck
	 */
	protected static final String METHOD_ID_VCK = "vck";
	/**
	 * メソッドID　sli
	 */
	protected static final String METHOD_ID_SLI = "sli";

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * バージョン情報取得ロジック
	 */
	public transient VerInfoConfirmationLogic verInfoConfirmationLogic;
	/**
	 * エラーレスポンス生成ロジック
	 */
	public transient ErrResposeCreatorLogic errResposeCreatorLogic;

	/**
	 * レスポンス結果出力
	 */
	protected void responseWrite(Object ret) throws Exception {
		// 処理結果出力。
		PrintWriter printWriter = this.response.getWriter();
		printWriter.print(ret);
	}

	/**
	 * レスポンス出力完了通知
	 */
	protected void responseComplete() {
		// レスポンス出力が完了したことを通知する。
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();
	}

	/**
	 * 全パラメータをログ出力用にStringにする
	 * @return
	 */
	protected String getParameterLog() {

		String log = "request parameter\n";

		Map map = this.request.getParameterMap();
		Iterator iterator = map.keySet().iterator();
		while (iterator.hasNext()) {
			String name = (String) iterator.next();
			log += name + ":";
			String[] valArray = (String[]) map.get(name);
			for (String val : valArray) {
				log += val + ",";
			}
			log += "\n";
		}
		return log;
	}
	/**
	 * エラーレスポンスクラス作成
	 * @param resultCode
	 * @param message
	 * @param result
	 * @return
	 */
	protected ErrResposeCreatorLogic createErrResponseLogic(int resultCode, String message, String result) {
		errResposeCreatorLogic.setResultcode(resultCode);
		errResposeCreatorLogic.setMessage(message);
		errResposeCreatorLogic.setResult(result);
		return errResposeCreatorLogic;
	}

	/**
	 * リクエストデータ解析
	 * @throws Exception
	 *
	 */
	protected void analyzeRequest() throws Exception {
		logger.info(String.format("■□■ リクエスト情報解析 【START】 [CLASS:%1$s METHOD:%2$s LINE:%3$d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		// メソッドタイプ
		logger.info(String.format("●[METHOD]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", request.getMethod(), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		// リクエストURL
		logger.info(String.format("●[URL]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", request.getRequestURL().toString(), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		// CONTENT_TYPE出力
		logger.info(String.format("●[CONTENT_TYPE]=%1$s [CLASS:%2$s METHOD:%3$s LINE:%4$d]", request.getContentType(), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));

		// ヘッダー情報ログ出力
		loggingHeader();
		// multipart判定
		if (ServletFileUpload.isMultipartContent(request)) {
			// multipart/form-dataの場合、リクエスト情報をattributeに設定
			multiPartDataToAttribute();
		}
		// リクエストパラメータログ出力
		loggingParameter();
		// 属性ログ出力
		loggingAttribute();
		logger.info(String.format("■□■ リクエスト情報解析 【END】 [CLASS:%1$s METHOD:%2$s LINE:%3$d] ■□■", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
	}

	/**
	 * 属性値ログ出力
	 */
	private void loggingAttribute() {
		// ATTRIBUTE名称出力
		Enumeration<?> attributeNames = request.getAttributeNames();
		while (attributeNames.hasMoreElements()) {
			String attributeName = (String) attributeNames.nextElement();
			logger.info(String.format("●[ATTRIBUTE]%1$s=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", attributeName, request.getAttribute(attributeName), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		}
	}

	/**
	 * リクエストパラメータログ出力
	 */
	private void loggingParameter() {
		// PARAMETER名称出力
		Enumeration<?> parameterNames = request.getParameterNames();
		while (parameterNames.hasMoreElements()) {
			String parameterName = (String) parameterNames.nextElement();
			logger.info(String.format("●[PARAMETER]%1$s=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", parameterName, request.getParameter(parameterName), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		}
	}

	/**
	 * ヘッダー情報ログ出力
	 */
	private void loggingHeader() {
		// ヘッダー名称出力
		Enumeration<?> headerNames = request.getHeaderNames();
		while (headerNames.hasMoreElements()) {
			String headerName = (String) headerNames.nextElement();
			Enumeration<?> headers = request.getHeaders(headerName);
			while (headers.hasMoreElements()) {
				String header = (String) headers.nextElement();
				logger.info(String.format("●[HEADER]%1$s=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", headerName, header, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			}
		}
	}

	/**
	 * multipart/form-dataのリクエスト情報をattributeに設定
	 * @throws FileUploadException
	 * @throws UnsupportedEncodingException
	 */
	@SuppressWarnings("unchecked")
	private void multiPartDataToAttribute() throws FileUploadException, UnsupportedEncodingException {
		// multipart判定出力
		logger.info(String.format("★MULTIPART/FORMDATA [CLASS:%1$s METHOD:%2$s LINE:%3$d]", getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
		Map<String, Object> parameterMap = new HashMap<String, Object>();
		FileItemFactory factory = new DiskFileItemFactory();
		ServletFileUpload upload = new ServletFileUpload( factory );
		List<FileItem> uploadItems = upload.parseRequest(request);
		List<Object> paramList = null;
		for(FileItem uploadItem : uploadItems){
			if(uploadItem.isFormField()){
				// Form入力値系
				if (!parameterMap.containsKey(uploadItem.getFieldName())) {
					paramList = new ArrayList<Object>();
					paramList.add(uploadItem.getString("UTF-8"));
					parameterMap.put(uploadItem.getFieldName(), paramList);
				} else {
					paramList = (List<Object>) parameterMap.get(uploadItem.getFieldName());
					paramList.add(uploadItem.getString("UTF-8"));
				}
			} else {
				// ファイル系
				if (!parameterMap.containsKey(uploadItem.getFieldName())) {
					paramList = new ArrayList<Object>();
					paramList.add(uploadItem);
					parameterMap.put(uploadItem.getFieldName(), paramList);
				} else {
					paramList = (List<Object>) parameterMap.get(uploadItem.getFieldName());
					paramList.add(uploadItem);
				}
			}
		}

		for (Entry<String, Object> entry : parameterMap.entrySet()) {
//		    	logger.info(String.format("[CLASS:%3$s METHOD:%4$s LINE:%5$d][MULTIPART/FORMDATA]%1$s=%2$s", entry.getKey(), entry.getValue(), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			List<Object> values = (List<Object>) entry.getValue();
			Object value = null;
			if (null != values) {
				if (values.size() == 1) {
					value = values.get(0);
				} else {
					value = (Object[]) values.toArray(new Object[values.size()]);
				}
			}
			// 属性に追加 TODO:リクエストパラメータは変更できない？
			request.setAttribute(entry.getKey(), value);
			if (value instanceof Object[]) {
				Object[] valueArray = (Object[]) value;
				for (Object object : valueArray) {
					logger.info(String.format("●[MULTIPART/FORMDATA]%1$s=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", entry.getKey(), object.toString(), getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
				}
			} else {
				logger.info(String.format("●[MULTIPART/FORMDATA]%1$s=%2$s [CLASS:%3$s METHOD:%4$s LINE:%5$d]", entry.getKey(), value, getStackTraceElement().getClassName(), getStackTraceElement().getMethodName(), getStackTraceElement().getLineNumber()));
			}

		}
	}

	protected static StackTraceElement getStackTraceElement() {
        return Thread.currentThread().getStackTrace()[2];
    }
}
