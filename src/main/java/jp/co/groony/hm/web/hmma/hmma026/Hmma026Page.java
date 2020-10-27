/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma022.Hmma02200Page;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 自動マーケティング　スーパークラス
 * @author shirokawa
 *
 */
public abstract class Hmma026Page extends HmmaPage{


	protected static final Integer CONSUMER_KBN_BR_SIZE = 5;

/*----------------------------------------------*/
/* 店舗グループ									*/
/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	@Required
	public String schTenpoGroup;

	/**
	 * 除外商品一覧
	 */
	@SubapplicationScope
	public String excludeGoodsId;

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
	 *
	 * @author shimajiri;2010/12/17
	 */
	@RedirectScope
	public String schTenpoGroupRedirect;

	/**
	 * 商品共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* RF分析顧客一覧画面(HMMA02501)パラメータ		*/
/*----------------------------------------------*/
	/**
	 * 選択中分析設定（エリア）
	 */
	@SubapplicationScope
	public String analyzeTargetArea;
	/**
	 * 選択中配信設定（性別）
	 */
	@SubapplicationScope
	public String analyzeTargetSex;
	/**
	 * 選択中分析設定（担当）
	 */
	@SubapplicationScope
	public String analyzeTargetTantou;
	/**
	 * 選択中分析設定（職業）
	 */
	@SubapplicationScope
	public String analyzeTargetJob;
	/**
	 * 選択中分析設定（年代）
	 */
	@SubapplicationScope
	public String analyzeTargetGene;

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/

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
	protected void setTenpoGroupName() {
		//選択店舗グループ名・区分取得
		if( !GrStr.isBlank(this.schTenpoGroup) ){
			TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
			//選択店舗グループ名設定
			this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
			//選択店舗グループ区分設定
			this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
			// 店舗指定の場合、指定店舗で取り扱っていない商品を抽出
			if (!HmConst.TENPO_GROUP_NAME_ALL.equals(this.selectTenpoGroupName)) {
				ArrayList<Integer> tenpoGroupNoList = new ArrayList<Integer>();
				tenpoGroupNoList.add(new Integer(selTenpoGroupDto.getTenpoGroupNo()));
				try {
					this.excludeGoodsId = goodsLogic.getGoodsExcludeShop(this.getHansokuUserDto().getCompanyCd(), tenpoGroupNoList);
				} catch (Exception e) {
				}
			}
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
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void dlAttachFile( final String fileName, final String attachFilePath ) throws IOException {

		this.dlFile( fileName, attachFilePath );
	}

	/**
	 * 各画面共通営業分析TOPへの画面遷移
	 * @return
	 */
	public Class<?> doHmma02200()throws Exception{
		return Hmma02200Page.class;
	}

	/**
	 * ニュースレターテンプレート一覧遷移
	 * @return
	 */
	public Class<?> doFinishHmma02620() {

		return Hmma02620Page.class;
	}

	/**
	 * 署名一覧遷移
	 * @return
	 */
	public Class<?> doFinishHmma02617() {

		return Hmma02617Page.class;
	}




}
