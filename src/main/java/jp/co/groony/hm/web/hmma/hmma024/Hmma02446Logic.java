/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OrderListDao;
import jp.co.groony.hm.dao.OrderListDetailsDao;
import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OrderListDetailsDto;
import jp.co.groony.hm.dto.OrderListDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 注文リスト一覧 ロジック
 * @author shirokawa
 *
 */
public class Hmma02446Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 販促ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 注文リストDAO
	 */
	public OrderListDao orderListDao;

	/**
	 * 注文リスト明細DAO
	 */
	public OrderListDetailsDao orderListDetailsDao;

	/**
	 * ＴｏＤｏリスト管理テーブルDAO
	 */
	public TodoListDao todoListDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * オフィスコードから注文リストの件数を取得
	 */
	public int selectCntByOfficeCd(Integer companyCd, Integer officeCd){
		return this.orderListDao.selectCntByOfficeCd(companyCd, officeCd);
	}

	/**
	 * オフィスコードから注文リスト一覧を取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<OrderListDto> selectByOfficeCd(Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt){
		//リスト取得
		List<OrderListDto> orderList = this.orderListDao.selectByOfficeCd(companyCd, officeCd, dispCntFrom, dispCnt);

		//承認者名を設定する
		for(OrderListDto orderItem : orderList){
			if (null != orderItem.getRegUser()) {
				HansokuUserDto hansokuUser = this.hansokuUserDao.selectById2(companyCd, orderItem.getRegUser()) ;
				if (null != hansokuUser) {
					String userName = hansokuUser.getHaUserName() ;
					orderItem.setTantouName(userName) ;
				}
			}
			if (null != orderItem.getAuthUser()) {
				if ( true == orderItem.getAuthUser().equals(HmConst.SKIP_AUTH_USER_ID) ) {
					orderItem.setAuthUserName("(承認スキップ)") ;
				} else {
					HansokuUserDto hansokuUser = this.hansokuUserDao.selectById2(companyCd, orderItem.getAuthUser()) ;
					if (null != hansokuUser) {
						String userName = hansokuUser.getHaUserName() ;
						orderItem.setAuthUserName(userName) ;
					}
				}
			}
		}

		return orderList ;
	}

	/**
	 * 注文リスト削除
	 * @param orderListItems
	 * @return
	 */
	public int deleteOrderList(List<OrderListDto> orderListItems){

		int delCnt = 0;
		for(OrderListDto olDto : (List<OrderListDto>) orderListItems){
			//削除チェックありなら削除
			if(olDto.isDelflg()){
				try{
					//DB削除
					delCnt += this.orderListDao.delete(olDto);
					// 商品対象
					this.delAuthMode(olDto.getCompanyCd(), olDto.getOfficeCd(), olDto.getOrderListNo()) ;
				}catch(NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					delCnt = 0;	//初期化
					List<Object> olist = new ArrayList<Object>();
					olist.add("[注文リストNO=" + olDto.getOrderListNo().toString() + "]");
					throw new SRuntimeException("Wapp0007", olist.toArray());
				}
			}
		}
		return delCnt;
	}

	/**
	 * 削除に伴った承認モードを解除する
	 * @param orderListNo
	 * @param reqUserId
	 * @return
	 */
	private Integer delAuthMode(Integer companyCd, Integer officeCd, Integer orderListNo){
		// 注文の承認ユーザーを解除する
		// 注文管理では注文リストで上記管理を行うため注文管理一覧側への変更処理は不要

		// Todoリスト削除
		Integer todoKbn	= HmConst.TODO_KBN_IN_AUTH ;
		Integer todoId	= orderListNo;
		this.todoListDao.deleteTodoData(companyCd, officeCd, todoKbn, todoId, null);

		// 注文リストより承認者情報を削除する
		int cnt = this.orderListDao.updateUnsetAuthMode(companyCd, officeCd, orderListNo, null);

		return cnt ;
	}

	/**
	 * 注文リストNOから注文リスト明細を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param orderListNo
	 * @return
	 */
	public List<OrderListDetailsDto> selectOrderListDetails(Integer companyCd, Integer officeCd, Integer orderListNo, boolean inputFlg){
		return this.orderListDetailsDao.selectByOrderListNo(companyCd, officeCd, orderListNo, inputFlg, 0, 0);
	}

	/**
	 * 在庫管理テーブルのカラム情報を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<Map<String, String>> getColumnInfo(){
		return this.orderListDetailsDao.getColumnInfo();
	}
}
