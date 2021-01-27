package jp.co.groony.hm.batch.statical;


import org.seasar.framework.container.S2Container;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;


/**
 * スタティックタスクのスーパークラス
 *
 * @author T.Anzawa
 *
 */
public abstract class HmSTask{

	/**
	 * S2コンテナ
	 */
	private S2Container container;

	/**
	 * エクスパンド向けカスタマイズパラメータ値
	 */
	public Boolean customizeExpandFlg;

	/**
	 * コンポーネントの取得
	 * ※コンテナを意識させないように、一応ラップする。自動設定が使えるので不要だった。
	 *
	 * @param compornentName : コンポーネント名
	 */
	public Object getCompornent(String compornentName){

		if(GrStr.isBlank(compornentName)) return null;

      	//コンポーネントの取得
        return this.container.getComponent(compornentName);
	}

    /**
     * バッチ処理の実行
     * ※子クラスで実装する
     */
    public void executeTask() throws Exception {}


    public void setContainer(S2Container container) {
		this.container = container;
	}

	/**
	 * @return container
	 */
	public S2Container getContainer() {
		return container;
	}

	/**
	 * PostgreSQLのメジャーバージョンを返す
	 *
	 * @param hmProp
	 * @return
	 */
	public int getPostgreSqlVersion(HmProp hmProp) {
		try {
			String resultString = hmProp.rPropStr(HmConst.DB_VERSION);
			if (resultString == null) {
				return 8;
			} else {
				return Integer.parseInt(resultString);
			}
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * データベースのバージョンが9未満(8.x)であるかを判断 [事実上8.xの場合のみtrue]
	 *
	 * @return
	 */
	public boolean isDbVerUnder9() {
		int resultVar = this.getPostgreSqlVersion(new HmProp());
		if (resultVar < 8) {
			return false;
		} else {
			if (resultVar < 9) {
				return true;
			}
		}
		return false;
	}

	public void executeTask(String companyCd,String haUserId,String fromDate,String toDate) throws Exception{}
}
