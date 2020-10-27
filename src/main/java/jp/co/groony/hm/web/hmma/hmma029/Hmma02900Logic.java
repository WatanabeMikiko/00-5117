/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.HmmaLogic;


/**
 * 店舗選択ウィンドウ ロジック
 * @author shirokawa
 *
 */
public class Hmma02900Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupExpDao tenpoGroupExpDao;

	/**
	 * 編集店舗グループリスト
	 */
	private List<TenpoGroupExpListDto> tgelItems;

	/**
	 * 処理待ち店舗グループリスト
	 */
	private List<TenpoGroupExpDto> tgeStockItems;

	/**
	 * 店舗グループの構造の最大階層
	 */
	private Integer maxTgeHierarchyLevel;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 所属店舗グループからの表示用店舗グループ構造を作成
	 *
	 */
	public List<TenpoGroupExpListDto> selectTenpoGroupList(Integer companyCd,String haUserId){

		//所属店舗グループ取得
		TenpoGroupExpDto tgeDto = this.tenpoGroupExpDao.selectSyozokuTenpoGroupExp(companyCd, haUserId,9);//暫定

		//所属店舗グループの階層に1を設定
		tgeDto.setTgeHierarchyLevel(1);
		//最大階層にも1を設定
		this.maxTgeHierarchyLevel = 1;

		//処理待ちリストを作成
		this.tgeStockItems = new ArrayList<TenpoGroupExpDto>();

		//処理待ちリストに所属店舗グループを設定
		this.tgeStockItems.add(tgeDto);

		//処理待ち店舗グループリスト繰り返し処理
		while(this.tgeStockItems.size() != 0)this.tenpogroupLoop();

		//編集リストに対して後処理を行う
		for(TenpoGroupExpListDto tgelDto : this.tgelItems){
			//横線行の場合
			if(tgelDto.isTgelBorderModeFlg()){
				//横線数分の空の店舗グループリストを作成し設定
				List<TenpoGroupExpDto> tgeItems = new ArrayList<TenpoGroupExpDto>();
				for(int index = 0 ; index < (this.maxTgeHierarchyLevel - tgelDto.getTgelBorderHierarchyLevel() + 1 ) ; index++){
					TenpoGroupExpDto addTgeDto = new TenpoGroupExpDto();
					addTgeDto.setRegUser("");//項目をなにかいれないと1件として認識しないため設定
					tgeItems.add(addTgeDto);
				}
				tgelDto.setTgeItems(tgeItems);
			}
		}

		return this.tgelItems;
	}

	/**
	 * 処理待ち店舗グループリスト繰り返し処理
	 *
	 */
	private void tenpogroupLoop(){

		//処理待ち店舗グループの最終エントリが単独店舗の場合
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(this.getLastTgeStock().getTenpoGroupKbn())){

			//縦幅数に1を設定
			this.getLastTgeStock().setTgeRowCnt(1);
			//横線数に0を設定
			this.getLastTgeStock().setTgeBorderCnt(0);
			//店舗グループをリストに追加（新しい行）
			this.firstAddTenpoGroupExp(this.getLastTgeStock(),true);
			//店舗グループを処理待ちリストから削除
			this.removeLastTgeStock();

			return;
		}else{
		//処理待ち店舗グループの最終エントリがグループの場合
			//子の店舗グループが追加済み
			if(this.getLastTgeStock().isChildAddFlg()){

				//店舗グループをリストに追加（新しい行）
				this.firstAddTenpoGroupExp(this.getLastTgeStock(),false);
				//店舗グループを処理待ちリストから削除
				this.removeLastTgeStock();

				return;
			}else{
			//子の店舗グループがまだ追加されていない時
				//直下の子の店舗グループ取得
				List<TenpoGroupExpDto> koTgeItems = this.tenpoGroupExpDao.selectGroupTenpoByTenpoGroup(this.getLastTgeStock().getCompanyCd(),this.getLastTgeStock().getTenpoGroupNo(),9);//暫定

				//子の店舗グループがない場合、単独店舗と同処理
				if(koTgeItems.size() == 0){

					//縦幅数に1を設定
					this.getLastTgeStock().setTgeRowCnt(1);
					//横線数に0を設定
					this.getLastTgeStock().setTgeBorderCnt(0);
					//店舗グループをリストに追加（新しい行）
					this.firstAddTenpoGroupExp(this.getLastTgeStock(),true);
					//店舗グループを処理待ちリストから削除
					this.removeLastTgeStock();

					return;

				}else{
				//子の店舗グループがある場合

					//取得した子の店舗グループに親の階層+1を設定
					for(TenpoGroupExpDto koTgeDto : koTgeItems)koTgeDto.setTgeHierarchyLevel(this.getLastTgeStock().getTgeHierarchyLevel() + 1 );
					//最大階層更新
					if(this.getLastTgeStock().getTgeHierarchyLevel() + 1 > this.maxTgeHierarchyLevel)this.maxTgeHierarchyLevel = this.getLastTgeStock().getTgeHierarchyLevel() + 1;
					//子店舗グループ追加済みフラグオン
					this.getLastTgeStock().setChildAddFlg(true);
					//子店舗グループを処理待ちリストに追加
					this.tgeStockItems.addAll(koTgeItems);

					return;
				}
			}
		}

	}

	/**
	 * 編集店舗グループリストの先頭に店舗グループを追加
	 * @param newLine
	 */
	private void firstAddTenpoGroupExp(TenpoGroupExpDto addTgeDto,boolean newLine){

		//新しい行に追加する場合
		if(newLine){

			//店舗グループリストのリストを作成
			TenpoGroupExpListDto tgelDto = new TenpoGroupExpListDto();
			//作成したリストの先頭に追加
			tgelDto.firstAddTenpoGroupExp(addTgeDto);
			//編集店舗グループリストがnullの場合作成
			if(this.tgelItems == null)this.tgelItems = new ArrayList<TenpoGroupExpListDto>();
			//編集店舗グループリストに作成した店舗グループリストのリストを先頭に追加
			this.tgelItems.add(0,tgelDto);

			//横線追加処理フラグ
			boolean borderAddFlg = false;
			//横線追加処理階層
			Integer borderHierarchyLevel = 0;

			//親店舗グループに対して処理
			for(TenpoGroupExpDto tgeStockDto :this.tgeStockItems){
				//まだ横線追加が行われていない親（直上以外の親含む）の場合
				if(!tgeStockDto.isBorderAddFlg() && tgeStockDto.isChildAddFlg()){

					//まだ横線追加が行われていない親（直上以外の親含む）の最も上層の親に対して横線追加処理を行う（最も上層の親＝処理待ちリストの先頭の親のためループ処理で最初に出現した親に対してのみ処理を行えばよい）
					if(!borderAddFlg){
						//横線行のリストを追加
						TenpoGroupExpListDto borderTgelDto = new TenpoGroupExpListDto();
						//横線フラグオン
						borderTgelDto.setTgelBorderModeFlg(true);
						//処理対象の親の店舗グループと同階層を設定
						borderTgelDto.setTgelBorderHierarchyLevel(tgeStockDto.getTgeHierarchyLevel());
						//編集リストの2番目に設定（子の店舗グループの下に横線を追加するため、上記処理で追加した子の店舗グループの直下に横線を設定）
						this.tgelItems.add(1,borderTgelDto);
						//横線追加処理を行った階層を設定
						borderHierarchyLevel = tgeStockDto.getTgeHierarchyLevel();
						//横線追加処理フラグオン
						borderAddFlg = true;
					}
					//横線追加処理を行った親店舗グループと子の店舗グループの間に別な親店舗グループが存在する場合もあり、その親店舗グループにも横線追加済みフラグをオンにする
					tgeStockDto.setBorderAddFlg(true);
				}
			}

			//横線追加処理を行っている場合
			if(borderAddFlg){
				//横線追加処理を行った親店舗グループの直上の親店舗グループに対して処理
				for(int index = this.tgeStockItems.size() - 1; index >= 0 ; index--){
					if(borderHierarchyLevel > this.tgeStockItems.get(index).getTgeHierarchyLevel() ){
						//縦幅数に1（横線分）加算
						this.tgeStockItems.get(index).addTgeRowCnt(1);
						//横線数に1加算
						this.tgeStockItems.get(index).addTgeBorderCnt(1);
//						borderHierarchyLevel = this.tgeStockItems.get(index).getTgeHierarchyLevel();
						break;
					}
				}
			}

		}else{
		//既存行に追加する場合
			//編集店舗グループリストをの先頭を取得
			TenpoGroupExpListDto tgelDto = this.tgelItems.get(0);
			//取得したリストの先頭に店舗グループを追加
			tgelDto.firstAddTenpoGroupExp(addTgeDto);
			//編集店舗グループリストの先頭を戻す
			this.tgelItems.set(0,tgelDto);
		}

	}


	/**
	 * 処理待ち店舗グループの最終エントリを取得
	 * @return
	 */
	private TenpoGroupExpDto getLastTgeStock(){
		return this.tgeStockItems.get(this.tgeStockItems.size() -1);
	}

	/**
	 * 処理待ち店舗グループの最終エントリ削除
	 *
	 */
	private void removeLastTgeStock(){

		//最終エントリの縦幅数取得
		Integer rowcnt = this.getLastTgeStock().getTgeRowCnt();
		//最終エントリの縦幅数内の横線数取得
		Integer bordercnt = this.getLastTgeStock().getTgeBorderCnt();

		//最終エントリ削除
		this.tgeStockItems.remove(this.tgeStockItems.size() -1);

		//削除した最終エントリの親にあたる店舗グループに縦幅数と横線数を加算する
		for(int index = this.tgeStockItems.size() - 1; index >= 0 ; index--){
			if(this.tgeStockItems.get(index).isChildAddFlg()){
				this.tgeStockItems.get(index).addTgeRowCnt(rowcnt);
				this.tgeStockItems.get(index).addTgeBorderCnt(bordercnt);
				break;
			}
		}
	}

}
