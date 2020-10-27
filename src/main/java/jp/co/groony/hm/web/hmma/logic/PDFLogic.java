/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.math.BigDecimal;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * PDF共通ロジック
 * @author ikemoto
 *
 */
public class PDFLogic{

	/**
	 *  サーブレッドコンテキスト
	 */
	protected ServletContext sc;

	/**
	 *  PDFの出力先
	 */
	protected HttpServletResponse response;

	/**
	 * HttpServletRequest
	 */
	protected HttpServletRequest request;

	/**
	 * 用紙サイズ横
	 */
    protected float wakuX = 0;

	/**
	 * 用紙サイズ縦
	 */
    protected float wakuY = 0;

	/**
	 * PDF(72dpi)とWindows(96dpi)の画面解像度の違いを補正する。
	 */
    protected float imgRate = 72.0f / 96.0f;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * mm単位をピクセル単位に変更
	 * @param mmVal
	 * @return
	 */
	public float mmToPx(float mmVal) {
		//A4 This is the a4 format 595.0,842.0 209.90277,297.03888
		//A4サイズの比率から取得
		float su = (mmVal*595.0f) / 209.90277f;
		//float su = (mmVal*842.0f) / 297.03888f;
		BigDecimal bi = new BigDecimal(String.valueOf(su));

        //小数第一位で四捨五入
		return bi.setScale(0,BigDecimal.ROUND_HALF_UP).intValue();
	}

	/**
	 * xy座標から印字範囲に変換
	 * 引数がmm単位
	 *
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 * @return
	 */
	public float[] xyToRange(float x, float y, float width, float height, boolean sealFlag) {

		float range[] = new float[4];

        //llx
		if(sealFlag){
			range[0] = mmToPx(x);
		}else{
			range[0] = mmToPx(x)+mmToPx(x)/18;
		}
        //lly
        if(sealFlag){
        	range[1] = wakuY-(mmToPx(y)+mmToPx(height));
        }else{
        	range[1] = wakuY-(mmToPx(y)+mmToPx(height))+mmToPx(y)/18;
        }
        //urx
        range[2] = mmToPx(width) + range[0];
        //ury
        range[3] = mmToPx(height) + range[1];

		return range;

	}

	/**
	 * @param response 設定する response
	 */
	public void setResponse(HttpServletResponse response) {
		this.response = response;
	}

	/**
	 * @param sc 設定する sc
	 */
	public void setSc(ServletContext sc) {
		this.sc = sc;
	}

	/**
	 * @param request セットする request
	 */
	public void setRequest(HttpServletRequest request) {
		this.request = request;
	}

}
