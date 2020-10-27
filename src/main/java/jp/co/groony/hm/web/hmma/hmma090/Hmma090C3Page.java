/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.ByteLength;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

/**
 * メンテナンス　年代種別設定
 * @author mcea-yamada
 */
public class Hmma090C3Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 年代種別コード（登録用）
	 */
	@PageScope
	@Required(target="doInsert")
	@ByteLength(maximum=2, target="doInsert")
	@RegularExpression(messageId="Eapp0027",pattern = HmConst.PATTERN_HNKAKU_EISUJI , target="doInsert")
	public String consumerKbnCdIns;

	/**
	 * 年代種別名称（登録用）
	 */
	@PageScope
	@Required(target="doInsert")
	@ByteLength(maximum=100, target="doInsert")
	public String consumerKbnNameIns;

	/**
	 * 年代リスト（登録用）
	 */
	@PageScope
	public List<FormListDto> generationCdInsItems;

	/**
	 * 年代（登録用）
	 */
	@PageScope
	@Required(target="doInsert")
	public String generationCdIns;

	/**
	 * 性別リスト（登録用）
	 */
	@PageScope
	public List<FormListDto> sexInsItems;

	/**
	 * 性別（登録用）
	 */
	@PageScope
	@Required(target="doInsert")
	public String sexIns;

	/**
	 * 表示順（登録用）
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target="doInsert")
	@RegularExpression(messageId="Wapp0010",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
	public Integer dspOrderIns;

	/**
	 * 年代種別リスト
	 */
	@PageScope
	public List<ConsumerKbnDto> consumerItems;

	/**
	 * リストインデックス
	 */
	@PageScope
	public int consumerIndex;

	/**
	 * 年代種別コード
	 */
	@PageScope
	@Required(target="doUpdate")
	@ByteLength(maximum=2, target="doUpdate")
	@RegularExpression(messageId="Eapp0027",pattern = HmConst.PATTERN_HNKAKU_EISUJI , target="doUpdate")
	public String consumerKbnCd;

	/**
	 * 年代種別名称
	 */
	@PageScope
	@Required(target="doUpdate")
	@ByteLength(maximum=100, target="doUpdate")
	public String consumerKbnName;

	/**
	 * 年代リスト
	 */
	@PageScope
	public List<FormListDto> generationCdItems;

	/**
	 * 年代
	 */
	@PageScope
	@Required(target="doUpdate")
	public String generationCd;

	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> sexItems;

	/**
	 * 性別
	 */
	@PageScope
	@Required(target="doUpdate")
	public String sex;

	/**
	 * 表示順
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target="doUpdate")
	@RegularExpression(messageId="Wapp0010",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
	public Integer dspOrder;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 年代種別番号
	 */
	@PageScope
	public Integer consumerKbnNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090C3Logic hmma090C3Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090C3";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090C3Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		// 年代リストを取得する
		this.generationCdInsItems = hmma090C3Logic.selectListGeneration(this.hansokuUserDto.getCompanyCd());
		this.generationCdItems = this.generationCdInsItems;

		// 性別リストを取得する
		this.sexInsItems = hmma090C3Logic.selectListSex();
		this.sexItems  = this.sexInsItems;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		// 年代種別を取得する
		this.consumerItems = this.hmma090C3Logic.selectListConsumerKbn(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 追加
	 */
	public Class doInsert(){

		// 入力チェック
		validateInsert();

		ConsumerKbnDto dtoConsumerKbn = new ConsumerKbnDto();
		dtoConsumerKbn.setConsumerKbnNo(this.hmma090C3Logic.getSeqConsumerKbn());
		dtoConsumerKbn.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
		dtoConsumerKbn.setConsumerKbnCd(this.consumerKbnCdIns);
		dtoConsumerKbn.setConsumerKbnName(consumerKbnNameIns);
		dtoConsumerKbn.setGenerationCd(this.generationCdIns);
		dtoConsumerKbn.setSex(this.sexIns);
		dtoConsumerKbn.setDspOrder(this.dspOrderIns);
		dtoConsumerKbn.setRegUser(this.getHansokuUserDto().getHaUserId());
		dtoConsumerKbn.setRegDate(GrDate.getSysTimestamp());
		dtoConsumerKbn.setUpdUser(this.getHansokuUserDto().getHaUserId());
		dtoConsumerKbn.setUpdDate(GrDate.getSysTimestamp());

		this.hmma090C3Logic.insertConsumerKbn(dtoConsumerKbn);

		//入力領域のクリア
		this.consumerKbnCdIns = null;
		this.consumerKbnNameIns = null;
		this.generationCdIns = null;
		this.sexIns = null;
		this.dspOrderIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		// 入力チェック
		validateUpdate();

		// 最新の顧客種別を取得する
		List<ConsumerKbnDto> lstLastConsumerKbn = this.hmma090C3Logic.selectListConsumerKbn(this.getHansokuUserDto().getCompanyCd());

		ConsumerKbnDto lastConKbn = null;
		for(ConsumerKbnDto dtoConsumerKbn : this.consumerItems) {
			lastConKbn = null;
			// チェック対象のDTOを検索する
			for(ConsumerKbnDto consumerKbn : lstLastConsumerKbn) {
				if(dtoConsumerKbn.getConsumerKbnNo().equals(consumerKbn.getConsumerKbnNo())) {
					lastConKbn = consumerKbn;
				}
			}
			// 裏で消された
			if(null == lastConKbn) continue;

			// 変更されているときのみ更新
			if(isModify(dtoConsumerKbn, lastConKbn)) {
				dtoConsumerKbn.setUpdUser(this.hansokuUserDto.getHaUserId());
				dtoConsumerKbn.setUpdDate(GrDate.getSysTimestamp());

				this.hmma090C3Logic.updateConsumerKbn(dtoConsumerKbn);
			}
		}

		return null;
	}

	/**
	 * 修正されたか判断する
	 * @param newDto
	 * @param oldDto
	 * @return
	 */
	private boolean isModify(ConsumerKbnDto newDto, ConsumerKbnDto oldDto) {
		if(!oldDto.getConsumerKbnCd().equals(newDto.getConsumerKbnCd())) return true;
		if(!oldDto.getConsumerKbnName().equals(newDto.getConsumerKbnName())) return true;
		if(!oldDto.getGenerationCd().equals(newDto.getGenerationCd())) return true;
		if(!oldDto.getSex().equals(newDto.getSex())) return true;
		if(!oldDto.getDspOrder().equals(newDto.getDspOrder())) return true;
		return false;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		// 削除
		this.hmma090C3Logic.deleteConsumerKbn(this.consumerItems.get(this.consumerIndex));

		return null;
	}

	/**
	 * 登録時入力チェック
	 */
	private void validateInsert() {

		List<ConsumerKbnDto> lstLastConsumerKbn = this.hmma090C3Logic.selectListConsumerKbn(this.getHansokuUserDto().getCompanyCd());

		Integer count = lstLastConsumerKbn.size();
		Integer maxCount = hmCommonLogic.getIntegerParam(null, null, "hmma090C3.insert.max");
		// 件数チェック
		if(count >= maxCount) {
			List<Object> obj = new ArrayList<Object>();
			obj.add(maxCount.toString());
			throw new SRuntimeException("Wapp5007",obj.toArray());
		}

		// 顧客種別
		validateConsumerKbnCd(this.consumerKbnCdIns, null);
		// 年代、性別入力チェック
		validateGenSex(this.generationCdIns, this.sexIns, null);
	}

	/**
	 * 更新時入力チェック
	 */
	private void validateUpdate() {
		List<ConsumerKbnDto> lstLastConsumerKbn = this.hmma090C3Logic.selectListConsumerKbn(this.getHansokuUserDto().getCompanyCd());

		Integer count = lstLastConsumerKbn.size();
		Integer maxCount = hmCommonLogic.getIntegerParam(null, null, "hmma090C3.insert.max");
		// 件数チェック
		if(count > maxCount) {
			List<Object> obj = new ArrayList<Object>();
			obj.add(maxCount.toString());
			throw new SRuntimeException("Wapp5007",obj.toArray());
		}

		for(ConsumerKbnDto dtoConsumerKbn : this.consumerItems) {
			Integer[] excludNo =  new Integer[] {dtoConsumerKbn.getConsumerKbnNo()};
			// 顧客種別
			validateConsumerKbnCd(dtoConsumerKbn.getConsumerKbnCd(), excludNo);
			// 年代、性別入力チェック
			validateGenSex(dtoConsumerKbn.getGenerationCd(), dtoConsumerKbn.getSex(), excludNo);
		}
	}

	/**
	 * 種別入力チェック
	 */
	private void validateConsumerKbnCd(String consumerKbnCd, Integer[] aryExcludeNo) {

		for(ConsumerKbnDto dtoConsumerKbn : this.consumerItems) {
			// 除外する番号判定
			if(null != aryExcludeNo
					&& Arrays.asList(aryExcludeNo).contains(dtoConsumerKbn.getConsumerKbnNo())) continue;

			if(consumerKbnCd.equals(dtoConsumerKbn.getConsumerKbnCd())) {
				throw new SRuntimeException("Eapp1938");
			}
		}
	}

	/**
	 * 年代、性別入力チェック
	 * @param generationCd
	 * @param sex
	 * @param aryExcludeNo
	 */
	private void validateGenSex(String generationCd, String sex, Integer[] aryExcludeNo) {

		for(ConsumerKbnDto dtoConsumerKbn : this.consumerItems) {
			// 除外する番号判定
			if(null != aryExcludeNo
					&& Arrays.asList(aryExcludeNo).contains(dtoConsumerKbn.getConsumerKbnNo())) continue;

			if(generationCd.equals(dtoConsumerKbn.getGenerationCd())
					&& sex.equals(dtoConsumerKbn.getSex())) {
				throw new SRuntimeException("Eapp1938");
			}

			if(HmConst.SEX_MAN.equals(sex) || HmConst.SEX_WOMAN.equals(sex)) {
				if(generationCd.equals(dtoConsumerKbn.getGenerationCd())
						&& HmConst.SEX_OTHER.equals(dtoConsumerKbn.getSex())) {
					throw new SRuntimeException("Eapp1938");
				}
			} else {
				if(generationCd.equals(dtoConsumerKbn.getGenerationCd())
						&& ( HmConst.SEX_MAN.equals(dtoConsumerKbn.getSex()) || HmConst.SEX_WOMAN.equals(dtoConsumerKbn.getSex()))) {
					throw new SRuntimeException("Eapp1938");
				}
			}
		}
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (this.consumerIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 更新
	 * @return
	 */
	public String getupdateLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma090C3Form:consumerItems:"+this.consumerIndex+":doUpdate');";
	}

	/**
	 * 削除
	 * @return
	 */
	public String getdeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma090C3Form:consumerItems:"+this.consumerIndex+":doDelete');";
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
