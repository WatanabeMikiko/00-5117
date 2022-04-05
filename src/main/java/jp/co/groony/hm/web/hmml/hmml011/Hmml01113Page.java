package jp.co.groony.hm.web.hmml.hmml011;

import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

/**
 * 初回訪問時の動機
 * 
 * @author Sumukha
 */
public class Hmml01113Page extends Hmml011Page {

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * メールアドレス区分リスト
	 */
	@PageScope
	public List<FormListDto> kyaDoukiCdItems;

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * メールアドレス区分 バリデータはダイナミックバリデータで設定する
	 */
	@PageScope
	public String makKbn;

	/**
	 * 来店動機コード
	 */
	@PageScope
	public String kyaDoukiCd;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml01113Logic hmml01113Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	public Class<?> initialize() {

		this.kyaDoukiCdItems = this.hmCommonLogic.getFormList(this.kokyakuDto.getCompanyCd(), HmConst.HCD_RAITEN_CD);
		this.kyaDoukiCd = this.kokyakuDto.getKyaDouki();

		return null;
	}

	public Class<?> prerender() {

		if (!this.isKokyaku()) {
			throw new SRuntimeException("Eapp5001");
		}

		return null;
	}

	/**
	 * 進む
	 * 
	 * @return
	 */
	public Class<?> doNext() {

		this.kokyakuDto.setKyaDouki(this.kyaDoukiCd);

		return Hmml01108Page.class;
	}

	/**
	 * 進む
	 * 
	 * @return
	 */
	public Class<?> doConfirm() {

		this.kokyakuDto.setKyaDouki(this.kyaDoukiCd);

		return Hmml01109Page.class;
	}

	/**
	 * 戻る
	 * 
	 * @return
	 */
	public Class<?> doBack() {

		this.kokyakuDto.setMakKbn(this.makKbn);

		return Hmml01107Page.class;
	}

}
