/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.math.BigDecimal;

import jp.co.groony.util.GrStr;


/**
 * 初診率・継続率分析DTO (KEIZカスタマイズ)
 * @author nishiki
 *
 */
public class PersistencyRateDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1124745714383871818L;
	
	/**
	 * ラベル
	 */
	private String label;
	
	/**
	 * 新患-対象
	 */
	private Long sinkanTaisho;
	
	/**
	 * 新患-戻り
	 */
	private Long sinkanModori;
	
	/**
	 * 新患-比率
	 */
	private BigDecimal sinkanHiritu;
	
	/**
	 * 新患-全体
	 */
	private BigDecimal sinkanZentai;
	
	/**
	 * 再診-対象
	 */
	private Long saisinTaisho;
	
	/**
	 * 再診-戻り
	 */
	private Long saisinModori;
	
	/**
	 * 再診-比率
	 */
	private BigDecimal saisinHiritu;
	
	/**
	 * 再診-全体
	 */
	private BigDecimal saisinZentai;
	
	/**
	 * 再来-対象
	 */
	private Long sairaiTaisho;
	
	/**
	 * 再来-戻り
	 */
	private Long sairaiModori;
	
	/**
	 * 再来-比率
	 */
	private BigDecimal sairaiHiritu;
	
	/**
	 * 再来-全体
	 */
	private BigDecimal sairaiZentai;
	
	
	/**
	 * @return label
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * @param label 設定する label
	 */
	public void setLabel(String label) {
		this.label = label;
	}
	
	/**
	 * @return sinkanTaisho
	 */
	public Long getSinkanTaisho() {
		return sinkanTaisho;
	}

	/**
	 * @param sinkanTaisho 設定する sinkanTaisho
	 */
	public void setSinkanTaisho(Long sinkanTaisho) {
		this.sinkanTaisho = sinkanTaisho;
	}
	
	/**
	 * @return sinkanModori
	 */
	public Long getSinkanModori() {
		return sinkanModori;
	}

	/**
	 * @param sinkanModori 設定する sinkanModori
	 */
	public void setSinkanModori(Long sinkanModori) {
		this.sinkanModori = sinkanModori;
	}
	
	/**
	 * @return sinkanHiritu
	 */
	public BigDecimal getSinkanHiritu() {
		return sinkanHiritu;
	}

	/**
	 * @param sinkanHiritu 設定する sinkanHiritu
	 */
	public void setSinkanHiritu(BigDecimal sinkanHiritu) {
		this.sinkanHiritu = sinkanHiritu;
	}
	
	/**
	 * @return sinkanZentai
	 */
	public BigDecimal getSinkanZentai() {
		return sinkanZentai;
	}

	/**
	 * @param sinkanZentai 設定する sinkanZentai
	 */
	public void setSinkanZentai(BigDecimal sinkanZentai) {
		this.sinkanZentai = sinkanZentai;
	}
	
	/**
	 * @return saisinTaisho
	 */
	public Long getSaisinTaisho() {
		return saisinTaisho;
	}

	/**
	 * @param saisinTaisho 設定する saisinTaisho
	 */
	public void setSaisinTaisho(Long saisinTaisho) {
		this.saisinTaisho = saisinTaisho;
	}
	
	/**
	 * @return saisinModori
	 */
	public Long getSaisinModori() {
		return saisinModori;
	}

	/**
	 * @param saisinModori 設定する saisinModori
	 */
	public void setSaisinModori(Long saisinModori) {
		this.saisinModori = saisinModori;
	}
	
	/**
	 * @return saisinHiritu
	 */
	public BigDecimal getSaisinHiritu() {
		return saisinHiritu;
	}

	/**
	 * @param saisinHiritu 設定する saisinHiritu
	 */
	public void setSaisinHiritu(BigDecimal saisinHiritu) {
		this.saisinHiritu = saisinHiritu;
	}
	
	/**
	 * @return saisinZentai
	 */
	public BigDecimal getSaisinZentai() {
		return saisinZentai;
	}

	/**
	 * @param saisinZentai 設定する saisinZentai
	 */
	public void setSaisinZentai(BigDecimal saisinZentai) {
		this.saisinZentai = saisinZentai;
	}

	/**
	 * @return sairaiTaisho
	 */
	public Long getSairaiTaisho() {
		return sairaiTaisho;
	}

	/**
	 * @param sairaiTaisho 設定する sairaiTaisho
	 */
	public void setSairaiTaisho(Long sairaiTaisho) {
		this.sairaiTaisho = sairaiTaisho;
	}
	
	/**
	 * @return sairaiModori
	 */
	public Long getSairaiModori() {
		return sairaiModori;
	}

	/**
	 * @param sairaiModori 設定する sairaiModori
	 */
	public void setSairaiModori(Long sairaiModori) {
		this.sairaiModori = sairaiModori;
	}
	
	/**
	 * @return sairaiHiritu
	 */
	public BigDecimal getSairaiHiritu() {
		return sairaiHiritu;
	}

	/**
	 * @param sairaiHiritu 設定する sairaiHiritu
	 */
	public void setSairaiHiritu(BigDecimal sairaiHiritu) {
		this.sairaiHiritu = sairaiHiritu;
	}
	
	/**
	 * @return sairaiZentai
	 */
	public BigDecimal getSairaiZentai() {
		return sairaiZentai;
	}

	/**
	 * @param sairaiZentai 設定する sairaiZentai
	 */
	public void setSairaiZentai(BigDecimal sairaiZentai) {
		this.sairaiZentai = sairaiZentai;
	}
	
	
	
	/**
	 * @return sinkanHiritu
	 */
	public String getSinkanHirituDisp() {
		if (sinkanHiritu != null) {
			String retS = GrStr.fractionSpace(this.sinkanHiritu.toString(), 1, "", false);
			if(!retS.contains(".")){
				retS = retS + ".0";
			}
			return retS;
		}
		return null;
	}
	/**
	 * @return sinkanZentai
	 */
	public String getSinkanZentaiDisp() {
		if (sinkanZentai != null) {
			String retS = GrStr.fractionSpace(this.sinkanZentai.toString(), 1, "", false);
			if(!retS.contains(".")){
				retS = retS + ".0";
			}
			return retS;
		}
		return null;
	}
	
	/**
	 * @return saisinHiritu
	 */
	public String getSaisinHirituDisp() {
		if (saisinHiritu != null) {
			String retS = GrStr.fractionSpace(this.saisinHiritu.toString(), 1, "", false);
			if(!retS.contains(".")){
				retS = retS + ".0";
			}
			return retS;
		}
		return null;
	}
	/**
	 * @return saisinZentai
	 */
	public String getSaisinZentaiDisp() {
		if (saisinZentai != null) {
			String retS = GrStr.fractionSpace(this.saisinZentai.toString(), 1, "", false);
			if(!retS.contains(".")){
				retS = retS + ".0";
			}
			return retS;
		}
		return null;
	}
	
	/**
	 * @return sairaiHiritu
	 */
	public String getSairaiHirituDisp() {
		if (sairaiHiritu != null) {
			String retS = GrStr.fractionSpace(this.sairaiHiritu.toString(), 1, "", true);
			if(!retS.contains(".")){
				retS = retS + ".0";
			}
			return retS;
		}
		return null;
	}
	/**
	 * @return saisinZentai
	 */
	public String getSairaiZentaiDisp() {
		if (sairaiZentai != null) {
			String retS = GrStr.fractionSpace(this.sairaiZentai.toString(), 1, "", true);
			if(!retS.contains(".")){
				retS = retS + ".0";
			}
			return retS;
		}
		return null;
	}
	
}