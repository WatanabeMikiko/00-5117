/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AfterFollowMailTemplateDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 営業分析　スーパークラス
 * @author ootsubo
 *
 */
public abstract class Hmma022Page extends HmmaPage{

	/*----------------------------------------------*/
	/* 店舗グループ									*/
	/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	public String schTenpoGroup;
	/**
	 * 検索条件項目（店舗グループリスト）
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;

	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;

	/**
	 * 選択店舗グループ名
	 */
	@SubapplicationScope
	public String selectTenpoGroupName;

	/**
	 * 選択店舗グループ区分
	 */
	@PageScope
	public String selectTenpoGroupKbn;

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 * @author shimajiri;2010/08/10
	 */
	@RedirectScope
	public String schTenpoGroupRedirect;

	/**
	 * tempフォルダー
	 */
	@PageScope
	public String tmpFolder = "";

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 分析区分[一人当たり単価]
	 */
	protected final String ANA_KBN_UNIT_PRICE = "1";
	/**
	 * 分析区分[一人当たり注文商品数]
	 */
	protected final String ANA_KBN_ORDER_CNT = "2";
	/**
	 * 分析区分[客席回転数]
	 */
	protected final String ANA_KBN_SEAT_CNT = "3";
	/**
	 * 分析区分[平均入客数]
	 */
	protected final String ANA_KBN_HEAD_COUNT_AVG = "4";
	/**
	 * 分析区分[平均売上高]
	 */
	protected final String ANA_KBN_SALES_TOTAL = "5";
	/**
	 * 分析区分[一組当たり単価]
	 */
	protected final String ANA_KBN_UNIT_PRICE_GROUP = "6";
	/**
	 * 分析区分[一組当たり注文商品数]
	 */
	protected final String ANA_KBN_ORDER_CNT_GROUP = "7";
	/*---新規客---*/
	/**
	 * 分析区分[客数]
	 */
	protected final String ANA_KBN_NEW_HEAD_COUNT = "8";
	/**
	 * 分析区分[売上]
	 */
	protected final String ANA_KBN_NEW_TOTAL = "9";
	/**
	 * 分析区分[単価]
	 */
	protected final String ANA_KBN_NEW_UNIT_TOTAL = "10";
	/**
	 * 分析区分[注文数]
	 */
	protected final String ANA_KBN_NEW_ORDER = "11";

	/*---リピート客---*/
	/**
	 * 分析区分[客数]
	 */
	protected final String ANA_KBN_REPEAT_HEAD_CNT = "12";
	/**
	 * 分析区分[売上]
	 */
	protected final String ANA_KBN_REPEAT_TOTAL = "13";
	/**
	 * 分析区分[単価]
	 */
	protected final String ANA_KBN_REPEAT_UNIT_TOTAL = "14";
	/**
	 * 分析区分[注文数]
	 */
	protected final String ANA_KBN_REPEAT_ORDER_CNT = "15";

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* アフターフォロー分析 						*/
	/*----------------------------------------------*/

	/**
	 * 来店時期開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@Required(target="doSerch02230")
	@SubapplicationScope
	public Timestamp comingStoreStart;

	/**
	 * 来店時期終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@Required(target="doSerch02230")
	@SubapplicationScope
	public Timestamp comingStoreEnd;

	/**
	 * 送信アカウント
	 */
	@SubapplicationScope
	@Required(target="doHmma02233")
	@Email(target="doHmma02233", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doHmma02233")
	public String afmFromMadd;

	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	@Required(target="doHmma02233")
	@Length(maximum=100, target="doHmma02233")
	public String afmFromName;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	@Required(target="doHmma02233")
	public String afmTextMethod;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String afmTextFormat;

	/**
	 * タイトル
	 */
	@SubapplicationScope
	@Required(target="doHmma02237")
	@Length(maximum=200, target="doHmma02237")
	public String afmTitle;

	/**
	 * 本文
	 */
	@SubapplicationScope
	@Required(target="doHmma02237")
	@Length(maximum=18000, target="doHmma02237")
	public String afmText;

	/**
	 * 署名
	 */
	@SubapplicationScope
	@Length(maximum=3000, target="doHmma02237")
	public String afmSign;

	/**
	 * 本文(Text作業用)
	 */
	@SubapplicationScope
	public String afmTextText;

	/**
	 * 本文(Html作業用)
	 */
	@SubapplicationScope
	public String afmTextHtml;

	/**
	 * 署名(Text作業用)
	 */
	@SubapplicationScope
	public String afmSignText;

	/**
	 * 署名(Html作業用)
	 */
	@SubapplicationScope
	public String afmSignHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String afmTempDir;

	/**
	 * 添付ファイルフラグ
	 */
	@SubapplicationScope
	public boolean afmFileFlag;

	/**
	 * メール画像名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileHtmlImgNameItems;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg;

	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlgOffsetTop;

	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * アフターフォローメールテンプレート番号
	 */
	@SubapplicationScope
	public Integer afmtNo;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;

	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;

	/**
	 * テンプレート名（チェック用）
	 */
	@PageScope
	public String chkAfmtName;

	/*--------------------------------------------------*/
	/* 画面保持項目 アフターフォローメールテンプレート	*/
	/*--------------------------------------------------*/

	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit02241;

	/**
	 * テンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schAfmtName;

	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02241;

	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02241;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * アンケート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02225;
	/**
	 * アンケート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02225;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* アフターフォロー分析 						*/
	/*----------------------------------------------*/
	/**
	 * 「1. 送信対象の確認」のリンクを有効にするか否か
	 */
	@SubapplicationScope
	public boolean hmma02231Flg = false;
	/**
	 * 「2. 送信元情報の入力」のリンクを有効にするか否か
	 */
	@SubapplicationScope
	public boolean hmma02232Flg = false;
	/**
	 * 「3. 本文の作成」のリンクを有効にするか否か
	 */
	@SubapplicationScope
	public boolean hmma02233Flg = false;
	/**
	 * 「4. 送信内容の確認」のリンクを有効にするか否か
	 */
	@SubapplicationScope
	public boolean hmma02238Flg = false;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 分析開始年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeStaRedirect;

	/**
	 * 分析終了年月日（他サブアプリケーション遷移用）
	 */
	@RedirectScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEndRedirect;

	/**
	 * アフターフォローメールテンプレートDAO
	 */
	public AfterFollowMailTemplateDao afterFollowMailTemplateDao;

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループ処理（店舗単独時：false  店舗グループ時：true）
	 */
	protected void tenpoGroup(boolean groupFlg){
		//店舗グループリスト取得
		this.schTenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroupLis(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,									//所属権限グループ表示（グループ単位の時true）
					groupFlg, 									//権限内店舗グループ表示（グループ単位の時true）
					true);										//権限内単独店舗表示
		//店舗グループ初期値セット(リスト存在する場合)
		if( GrStr.isBlank(this.schTenpoGroup) && this.schTenpoGroupItems.size() >= 1 )
			this.schTenpoGroup = this.schTenpoGroupItems.get(0).getValue();
		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		//権限店舗グループ区分セット
		if( this.schTenpoGroupItems.size() >= 1 )
			this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

	}

	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	protected void initTenpoGroup(boolean groupFlg){

		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,										//所属権限グループ表示
					groupFlg, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}

		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}

		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();

		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

		//選択店舗グループ区分設定
		this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();

	}

	/**
	 * 店舗グループ名・区分設定処理
	 */
	protected void setTenpoGroupName(){
		//選択店舗グループ名・区分取得
		if( !GrStr.isBlank(this.schTenpoGroup) ){
			TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
			//選択店舗グループ名設定
			this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
			//選択店舗グループ区分設定
			this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
		}

	}

	/**
	 * 分析期間入力チェック
	 * 　チェック項目
	 * 　１．開始日が終了日よりも過去日で入力されているかどうか
	 * 　２．分析最大期間を超過しているかどうか
	 */
	protected void analyzeValidation(final Timestamp analyzeSta,final Timestamp analyzeEnd) {

		//開始日入力チェック
		if(analyzeSta == null){
			throw new SRuntimeException("Eapp1221");
		}

		//終了日入力チェック
		if(analyzeEnd == null){
			throw new SRuntimeException("Eapp1222");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr( analyzeSta, "yyyyMMdd" );
		final long staLong = Long.valueOf( staStr );
		final String endStr = GrDate.timestampToStr( analyzeEnd, "yyyyMMdd" );
		final long endLong = Long.valueOf( endStr );
		if( staLong > endLong ) {
			throw new SRuntimeException( "Iapp1221" );
		}

		// 終了日に未来日が入力された場合はエラー
		final String nowtimeStr = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
		final long nowtimeLong = Long.valueOf( nowtimeStr );
		if( endLong > nowtimeLong ) {
			throw new SRuntimeException( "Iapp1223" );
		}

		// 分析を行う限界の期間(月単位)を取得
		final Integer limitMonth =
			this.hmCommonLogic.getIntegerParam( null, null, "analyze.limit.month" );
		if( null == limitMonth || 0 == limitMonth) {
			// 限界期間が設定されていない場合はエラーなし
			return;
		}
		// 開始日付から分析期間の限界の日時を取得
		final Calendar staCal = Calendar.getInstance();
		staCal.setTime( analyzeSta );
		staCal.add( Calendar.MONTH, limitMonth );
		final java.util.Date limitDate = staCal.getTime();
		final String limitDateStr = GrDate.dateToStr( limitDate, "yyyyMMdd" );
		final long limitDateLong = Long.valueOf( limitDateStr );
		// 分析最大期間を超過している場合は入力エラー
		if( limitDateLong <= endLong ) {
			final List<Integer> li = new ArrayList<Integer>();
			li.add( limitMonth );
			throw new SRuntimeException( "Iapp1222", li.toArray() );
		}
	}

	/**
	 * 一意の添付ファイル名を返す
	 * ※ファイル名が重複した場合は末尾に連番を振る
	 * @param fileName
	 * @return
	 */
	protected String getAttachFileName( final String fileName, final List<String> attachFileNameList )
	throws IOException {

		String extNew = GrFile.getExtention( fileName );
		String noExtNameNew = GrFile.getNoExtencionFileName( fileName );

		Integer max = null;
		for( String oldFileName : attachFileNameList ) {

			String extOld = GrFile.getExtention( oldFileName );
			String noExtNameOld = GrFile.getNoExtencionFileName( oldFileName );

			if( -1 < noExtNameOld.indexOf( noExtNameNew )
					&& extNew.equals( extOld ) ) {

				String numStr =
					noExtNameOld.substring( noExtNameNew.length() );

				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}

				// 末尾の文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {

					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}

		if( null != max ) {
			max++;
			String retName = noExtNameNew + max.toString() + "." + extNew;
			return retName;
		} else {
			return fileName;
		}
	}

	/**
	 * 各画面共通営業分析TOPへの画面遷移
	 * @author shimajiri;2010/07/30
	 * @return
	 */
	public Class doHmma02200()throws Exception{

		return Hmma02200Page.class;
	}

	/**
	 * レコメンド分析へ遷移（客層別注文傾向）
	 */
	public Class doHmma02203() {
		return Hmma02203Page.class;
	}

	/**
	 * 商品グループ別購買層分析へ遷移
	 */
	public Class doHmma02226() {
		return Hmma02226Page.class;
	}

	/**
	 * 売上動向分析への遷移
	 * @return
	 */
	public Class doHmma02219() {

		return Hmma02219Page.class;
	}

	/**
	 * 再来店分析への遷移
	 * @return
	 */
	public Class doHmma02206() {

		return Hmma02206Page.class;
	}

	/**
	 * クーポン分析への遷移
	 * @return
	 */
	public Class<Hmma02212Page> doHmma02212() {

		return Hmma02212Page.class;
	}

	/**
	 * 再来店分析への遷移
	 * @return
	 */
	public Class<Hmma02252Page> doHmma02252() {

		return Hmma02252Page.class;
	}

	/**
	 * 来店動機別反響分析への遷移
	 * @return
	 */
	public Class<Hmma02253Page> doHmma02253() {

		return Hmma02253Page.class;
	}

	/**
	 * 初診率・継続率分析への遷移
	 * @return
	 */
	public Class<Hmma022J1Page> doHmma022J1() {

		return Hmma022J1Page.class;
	}

	/**
	 * リピート率集計へ遷移
	 * 葉山一色様カスタマイズ
	 */
	public Class<Hmma02271Page> doHmma02271() {

		return Hmma02271Page.class;
	}

	/**
	 * 予約一覧へ遷移
	 * AMサロン様カスタマイズ
	 */
	public Class<Hmma02272Page> doHmma02272() {

		return Hmma02272Page.class;
	}
	
	/*----------------------------------------------*/
	/* アフターフォロー分析							*/
	/*----------------------------------------------*/

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void dlAttachFile( final String fileName, final String attachFilePath ) throws IOException {

		this.dlFile( fileName, attachFilePath );
	}

	/**
	 * アフターフォロー分析へ遷移
	 */
	public Class doHmma02230() {
		return Hmma02230Page.class;
	}

	/**
	 * 配信対象の選択への遷移
	 * @return
	 */
	public Class doHmma02231() {
		return Hmma02231Page.class;
	}

	/**
	 * 送信元情報の入力への遷移
	 * @return
	 */
	public Class doHmma02232() {
		return Hmma02232Page.class;
	}

	/**
	 * 新規・テンプレート選択への遷移
	 * @return
	 */
	public Class doHmma02233() {
		return Hmma02233Page.class;
	}

	/**
	 * テンプレート選択への遷移
	 * @return
	 */
	public Class doHmma02234() {

		//書式の設定
		this.afmTextMethod = HmConst.AFM_TEXT_METHOD_TEMPLATE;

		return Hmma02234Page.class;
	}

	/**
	 * 形式選択への遷移
	 * @return
	 * @throws IOException
	 */
	public Class doHmma02235() throws IOException {

		//書式の設定
		this.afmTextMethod = HmConst.AFM_TEXT_METHOD_NEW;

		return Hmma02235Page.class;
	}

	/**
	 * 本文の作成への遷移
	 * @return
	 */
	public Class doHmma02236() {
		return Hmma02236Page.class;
	}

	/**
	 * 添送信内容確認への遷移
	 * @return
	 * @throws IOException
	 */
	public Class doHmma02237() throws IOException {
		return Hmma02237Page.class;
	}

	/**
	 * 送信内容確認への遷移
	 * @return
	 */
	public Class doHmma02238() {
		return Hmma02238Page.class;
	}

	/**
	 * テンプレート保存への遷移
	 * @return
	 */
	public Class doHmma02239() {
		return Hmma02239Page.class;
	}

	/**
	 * テンプレート管理への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="analyzeSta,analyzeEnd")
	public Class doHmma02241() {
		return Hmma02241Page.class;
	}

	/**
	 * 署名一覧への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="analyzeSta,analyzeEnd")
	public Class doHmma02245() {
		return Hmma02245Page.class;
	}

	/**
	 * アフターフォローメール一覧への遷移
	 * @return
	 */
	public Class doHmma02250() {
		return Hmma02250Page.class;
	}

	/**
	 * テンプレート名存在チェック
	 * @return
	 * 		true  : 同一のテンプレート名あり
	 * 		false : 同一のテンプレート名なし
	 */
	public boolean ajaxChkAfmtName(){

		if(null == this.chkAfmtName) throw new SRuntimeException("Eapp0001");

		//存在チェック
		int cnt = this.afterFollowMailTemplateDao.selectByCompanyCdAfmtNameCount(this.hansokuUserDto.getCompanyCd(), this.chkAfmtName);

		if (cnt > 0) return true;
		return false;
	}

	/**
	 * 継続率表－日別への遷移
	 * @return
	 */
	public Class doHmma02260() {
		return Hmma02260Page.class;
	}

	/**
	 * 継続率表－週別への遷移
	 * @return
	 */
	public Class doHmma02261() {
		return Hmma02261Page.class;
	}

	/**
	 * 継続率表－月別への遷移
	 * @return
	 */
	public Class doHmma02262() {
		return Hmma02262Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * step2のパン屑クラス
	 * @return　
	 */
	public String getstep2PanClass() {

		if (this.hmma02232Flg) {
			return "stepEnd";
		} else {
			return "stepOff";
		}
	}

	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {

		if (this.hmma02232Flg && this.hmma02233Flg) {
			return "../../../img/hmma/step/step_end_end.gif";
		} else if (this.hmma02232Flg && !this.hmma02233Flg) {
			return "../../../img/hmma/step/step_end_off.gif";
		} else {
			return "../../../img/hmma/step/step_off_off_.gif";
		}
	}

	/**
	 * step3のパン屑クラス
	 * @return　
	 */
	public String getstep3PanClass() {

		if (this.hmma02233Flg) {
			return "stepEnd";
		} else {
			return "stepOff";
		}
	}

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {

		if (this.hmma02233Flg && this.hmma02238Flg) {
			return "../../../img/hmma/step/step_end_end.gif";
		} else if (this.hmma02233Flg && !this.hmma02238Flg) {
			return "../../../img/hmma/step/step_end_off.gif";
		} else {
			return "../../../img/hmma/step/step_off_off_.gif";
		}
	}
	/**
	 * step4のパン屑クラス
	 * @return　
	 */
	public String getstep4PanClass() {

		if (this.hmma02238Flg) {
			return "stepEnd";
		} else {
			return "stepOff";
		}
	}

	/**
	 * テンポラリフォルダ(tmpFolder)にパスを設定
	 * @author kakuta
	 *
	 */
	protected void setTmpFolder() {

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}
	}
}
