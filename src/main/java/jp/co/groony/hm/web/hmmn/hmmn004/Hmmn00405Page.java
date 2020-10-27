/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesDailySummaryTaskDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrDate;

/**
 * 日別売上集計バッチ制御一覧ページ
 * @author kakuta
 */
public class Hmmn00405Page extends HmmnPage{


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 会社コード(抽出条件)
	 */
	@PageScope
	public Integer extCompanyCd;
	/**
	 * 店舗コード(抽出条件)
	 */
	@PageScope
	public Integer extOfficeCd;
	/**
	 * 対象営業日(抽出条件)
	 */
	@PageScope
	public String extOpenDate;
	/**
	 * 処理ステータス(抽出条件)
	 */
	@PageScope
	public String extProcStat;
	/**
	 * 会社コード(登録項目)
	 */
	@PageScope
	@Required(target = "doInsert")
	public Integer insCompanyCd;
	/**
	 * 店舗コード(登録項目)
	 */
	@PageScope
	@Required(target = "doInsert")
	public Integer insOfficeCd;
	/**
	 * 対象営業日(登録項目)
	 */
	@PageScope
	@Required(target = "doInsert")
	public String insOpenDate;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 日別売上集計バッチ制御Index
	 */
	@PageScope
	public int sdstIndex;
	/**
	 * 日別売上集計バッチ制御リスト
	 */
	@PageScope
	public List<SalesDailySummaryTaskDto> sdstItems;
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
	/**
	 * 会社名
	 */
	@PageScope
	public String coSyaMei;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * 営業所名
	 */
	@PageScope
	public String ofName;
	/**
	 * 処理NO
	 */
	@PageScope
	public Integer procNo;
	/**
	 * 対象営業日
	 */
	@PageScope
	public String openDate;
	/**
	 * 処理ステータス
	 */
	@PageScope
	@Required
	public String procStat;
	/**
	 * 処理日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp procDate;
	/**
	 * 処理結果メッセージ
	 */
	@PageScope
	public String procResultMsg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 処理ステータス
	 */
	@SubapplicationScope
	public List<FormListDto> extProcStatItems;
	/**
	 * 処理ステータス
	 */
	@SubapplicationScope
	public List<FormListDto> procStatItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00405Logic hmmn00405Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() {
		this.extProcStatItems = new ArrayList<FormListDto>();
		this.extProcStatItems.add(new FormListDto("未処理", "0"));
		this.extProcStatItems.add(new FormListDto("処理中", "3"));
		this.extProcStatItems.add(new FormListDto("処理済", "1"));
		this.extProcStatItems.add(new FormListDto("エラー", "2"));

		this.doExtract();

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * データ抽出
	 * @return
	 */
	public Class<?> doExtract() {

		this.sdstItems = this.hmmn00405Logic.getList(this.extCompanyCd, this.extOfficeCd,
				this.extOpenDate, this.extProcStat);
		this.allDataCnt = this.sdstItems.size();

		return null;
	}

	/**
	 * データ登録
	 * @return
	 */
	public Class<?> doInsert() {

		if (!this.hmmn00405Logic.isCompanyCd(this.insCompanyCd)) {
    		throw new SRuntimeException("Eapp0059");
		}
		if (!this.hmmn00405Logic.isOfficeCd(this.insCompanyCd, this.insOfficeCd)) {
    		throw new SRuntimeException("Eapp0060");
		}
		if (GrDate.strToTimestamp(this.insOpenDate, "yyyyMMdd") == null) {
    		throw new SRuntimeException("Eapp0061");
		}

		int cnt = this.hmmn00405Logic.insert(this.insCompanyCd, this.insOfficeCd, this.insOpenDate,
				this.tantouEigyouDto.getTaEigyoCd());
		if (cnt == 0) {
    		throw new SRuntimeException("Eapp0061");
		}
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp000a", olist.toArray());

		this.doExtract();

		return null;
	}

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSdstRowStyleClass() {
		return (sdstIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_WHITE;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		return HmConst.HMMN_LAYOUT_HTML;
	}

	/**
	 * 処理ステータス（表示用）
	 * @return
	 */
	public String getProcStatDisp() {

		if ("3".equals(this.procStat)) {
			return "処理中";
		}
		if ("1".equals(this.procStat)) {
			return "処理済";
		}
		if ("2".equals(this.procStat)) {
			return "エラー";
		}
		return "未処理";
	}
}
