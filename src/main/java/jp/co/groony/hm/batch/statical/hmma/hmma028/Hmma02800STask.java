package jp.co.groony.hm.batch.statical.hmma.hmma028;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationChangeLogDao;
import jp.co.groony.hm.dao.ReservationChangeLogSendDao;
import jp.co.groony.hm.dao.ReservationDetailsChangeLogDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsChangeLogDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationChangeLogDto;
import jp.co.groony.hm.dto.ReservationChangeLogSendDto;
import jp.co.groony.hm.dto.ReservationDetailsChangeLogDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsChangeLogDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;




/**
 * 予約変更履歴バッチ
 * メール配信
 * 登録から3ヶ月経過した履歴の削除
 *
 * @author ikemoto
 *
 */
public abstract class Hmma02800STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma02800STask.class);

	/**
	 * パラメータマスタ（会社単位）DAO
	 */
	public CParamMastDao cParamMastDao;

    /**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;

    /**
	 * 予約変更履歴DAO
	 */
	public ReservationChangeLogDao reservationChangeLogDao;

    /**
	 * 予約履歴 メール配信済みDAO
	 */
	public ReservationChangeLogSendDao reservationChangeLogSendDao;

    /**
	 * 予約変更履歴（明細）DAO
	 */
	public ReservationDetailsChangeLogDao reservationDetailsChangeLogDao;

    /**
	 * 予約変更履歴（販売済コースチケット明細）DAO
	 */
	public SalesCourseTicketsDetailsChangeLogDao salesCourseTicketsDetailsChangeLogDao;

	/**
	 * メール送信クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * システム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;


    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {

			//予約変更履歴機能設定の取得
			List<CParamMastDto> cParamMastDtoList = this.cParamMastDao.selectByParamCdValue(HmConst.CUSTOMIZE_RESERVATION_CHANGE_LOG, HmConst.PARAM_ON);
			if (cParamMastDtoList != null) {

    			//本システムのSMTPサーバ情報を設定
    			this.hmMailSender.setSmtpSvrInfo();

    			//送信者アドレス
    			String fromMadd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");

				//会社ごと
    			for (CParamMastDto cParamMastDto : cParamMastDtoList) {
    				/** # 2825 ryu_noguchi add start	 */
    				// メール送信設定の取得
    				List<CParamMastDto> cParamMstDtoForSendMailList =
    						this.cParamMastDao.selectByParamCdValue(HmConst.RESERVATION_CHANGE_LOG_SEND_MAIL, HmConst.PARAM_ON);
    				if(cParamMstDtoForSendMailList != null) {
    				/** # 2825 ryu_noguchi add end		 */
	        			//送信先
	    				List<String> sendToList = new ArrayList<String>();
	
	    				//契約の担当者を送信先に追加
	        			HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectAdminUser(cParamMastDto.getCompanyCd());
	        			if (hansokuUserDto != null && !GrStr.isBlank(hansokuUserDto.getHaUserMail())) {
	        				sendToList.add(GrStr.trim(hansokuUserDto.getHaUserMail()));
	        			}
	    				//追加の宛先を送信先に追加
	        			CParamMastDto mailAddParamDto = this.cParamMastDao.selectById(cParamMastDto.getCompanyCd(), HmConst.RESERVATION_CHANGE_LOG_SEND_MAIL_ADDRESS_ADD);
	        			if (mailAddParamDto != null && !GrStr.isBlank(mailAddParamDto.getParamValue())) {
	
	    					String[] mailAddressAry = mailAddParamDto.getParamValue().split(",");
	    					if (mailAddressAry != null && mailAddressAry.length > 0) {
	    						for (String mailAddress : mailAddressAry) {
	    							sendToList.add(GrStr.trim(mailAddress));
	    						}
	    					}
	        			}
	
	        			if (sendToList.size() > 0) {
	
	        				//店舗ごと
	        				List<OfficeDto> officeDtoList = this.officeDao.selectByCoCd(cParamMastDto.getCompanyCd());
	        				if (officeDtoList != null) {
	        					for (OfficeDto officeDto : officeDtoList) {
	
	        						try {
	
	            						this.sendLog(officeDto, sendToList, fromMadd);
	            						Thread.sleep(500);
	
	        						} catch (Exception e) {
	        							this.exceptionPrint(e);
	        						}
	        					}
	        				}
	        			}
	    			}
				}
			}
			//登録から3ヶ月経過した履歴の削除
			reservationChangeLogDao.delete_3months_ago();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

    /**
     * 変更履歴のメール配信
     *
     * @param officeDto
     * @param sendToList
     * @param fromMadd
     * @throws InterruptedException
     */
    public void sendLog(OfficeDto officeDto, List<String> sendToList, String fromMadd) throws Exception {

    	String titleText = "";
    	String bodyText = "";
    	NumberFormat nfCur = NumberFormat.getCurrencyInstance();

    	//メール未配信履歴
    	List<ReservationChangeLogDto> reservationChangeLogDtoList = this.reservationChangeLogDao.selectUnsentMail(officeDto.getCompanyCd(), officeDto.getOfficeCd());
    	if (reservationChangeLogDtoList != null && reservationChangeLogDtoList.size() > 0) {

    		//タイトル
    		titleText = "予約変更履歴 " + officeDto.getOfName();

    		//本文
    		bodyText = "店舗名\n" + officeDto.getOfName() + "\n";
			bodyText += "--------------------------------------\n\n";
			for (ReservationChangeLogDto reservationChangeLogDto : reservationChangeLogDtoList) {
				//商品
				List<ReservationDetailsChangeLogDto> detailsDtoList =
					this.reservationDetailsChangeLogDao.selectDetails(reservationChangeLogDto.getCompanyCd(), reservationChangeLogDto.getOfficeCd(), reservationChangeLogDto.getTermId(),
							reservationChangeLogDto.getReservationCd(), reservationChangeLogDto.getReservationChangeLogNo(), reservationChangeLogDto.getOperationTermId());
				//コース
				List<SalesCourseTicketsDetailsChangeLogDto> courseTicketsDtoList =
					this.salesCourseTicketsDetailsChangeLogDao.selectCourseTickets(reservationChangeLogDto.getCompanyCd(), reservationChangeLogDto.getOfficeCd(), reservationChangeLogDto.getTermId(),
							reservationChangeLogDto.getReservationCd(), reservationChangeLogDto.getReservationChangeLogNo(), reservationChangeLogDto.getOperationTermId());

				//変更なら一つ前の履歴と比較
				if (2 == reservationChangeLogDto.getOperationKbn()) {

					//前回の履歴番号
					Integer preReservationChangeLogNo = reservationChangeLogDto.getReservationChangeLogNo()-1;

					//前回予約履歴
					ReservationChangeLogDto preReservationChangeLogDto = this.reservationChangeLogDao.selectByKey(officeDto.getCompanyCd(), officeDto.getOfficeCd(), reservationChangeLogDto.getTermId(),
    							reservationChangeLogDto.getReservationCd(), preReservationChangeLogNo);
					if (preReservationChangeLogDto == null) {
						continue;
					}

    				//前回商品履歴
    				List<ReservationDetailsChangeLogDto> preDetailsDtoList =
    					this.reservationDetailsChangeLogDao.selectDetails(preReservationChangeLogDto.getCompanyCd(), preReservationChangeLogDto.getOfficeCd(), preReservationChangeLogDto.getTermId(),
    							preReservationChangeLogDto.getReservationCd(), preReservationChangeLogDto.getReservationChangeLogNo(), preReservationChangeLogDto.getOperationTermId());
    				//前回コース履歴
    				List<SalesCourseTicketsDetailsChangeLogDto> preCourseTicketsDtoList =
    					this.salesCourseTicketsDetailsChangeLogDao.selectCourseTickets(preReservationChangeLogDto.getCompanyCd(), preReservationChangeLogDto.getOfficeCd(), preReservationChangeLogDto.getTermId(),
    							preReservationChangeLogDto.getReservationCd(), preReservationChangeLogDto.getReservationChangeLogNo(), preReservationChangeLogDto.getOperationTermId());

    				//予約内容
    				bodyText += this.out_reservation(reservationChangeLogDto, detailsDtoList, courseTicketsDtoList, nfCur);


    				//変更内容
    				bodyText += "以下の変更が行われました。\n\n";

            		//予約日時の変更有り
            		boolean change_datetime_flg = false;
        			//予約日
        			if (!GrDate.timestampToStr(reservationChangeLogDto.getReservationDate(), "yyyyMMdd").equals(GrDate.timestampToStr(preReservationChangeLogDto.getReservationDate(), "yyyyMMdd"))) {
        				change_datetime_flg = true;

        			//開始時間
        			} else if (!GrDate.timestampToStr(reservationChangeLogDto.getReservationStartTime(), "HHmm").equals(GrDate.timestampToStr(preReservationChangeLogDto.getReservationStartTime(), "HHmm"))) {
        				change_datetime_flg = true;

        			//終了時間
        			} else if (!GrDate.timestampToStr(reservationChangeLogDto.getReservationEndTime(), "HHmm").equals(GrDate.timestampToStr(preReservationChangeLogDto.getReservationEndTime(), "HHmm"))) {
        				change_datetime_flg = true;
        			}
        			if (change_datetime_flg) {
        				bodyText += "・予約日時\n";
                		bodyText += this.out_reservationDateTime(preReservationChangeLogDto);
        				bodyText += "↓\n";
                		bodyText += this.out_reservationDateTime(reservationChangeLogDto);
        				bodyText += "\n";
        			}

        			/** # 2825 ryu_noguchi add start	 */
        			// 担当者の変更有り
        			boolean change_tantou_flg = false;
        			if(!reservationChangeLogDto.getTantouId().equals(preReservationChangeLogDto.getTantouId())) {
        				change_tantou_flg = true;
        			}
        			if(change_tantou_flg) {
        				bodyText += "・施術担当者\n";
        				if (!GrStr.isBlank(preReservationChangeLogDto.getTantouId())) {
        					bodyText += GrStr.nullChanged(preReservationChangeLogDto.getTantouName(), "") + "\n";
        				} else {
        					bodyText += "指名無し" + "\n";
        				}

        				bodyText += "↓\n";
        				if (!GrStr.isBlank(reservationChangeLogDto.getTantouId())) {
        					bodyText += GrStr.nullChanged(reservationChangeLogDto.getTantouName(), "") + "\n";
        				} else {
        					bodyText += "指名無し" + "\n";
        				}

        				bodyText += "\n";
        			}
        			/** # 2825 ryu_noguchi add end		 */


    				//商品追加
        			boolean out_add_flg = false;
    				for (ReservationDetailsChangeLogDto detailsChangeLogDto : detailsDtoList) {
    					//前回予約に存在しない
    					boolean exists_flg = false;
    					for (ReservationDetailsChangeLogDto preDetailsChangeLogDto : preDetailsDtoList) {
    						//同じ商品
                			if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId())) {
                			//if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId()) && detailsChangeLogDto.getReservationOtherGoodsNo().equals(preDetailsChangeLogDto.getReservationOtherGoodsNo())) {
    							exists_flg = true;
    						}
    					}
    					if (!exists_flg) {
    						if (!out_add_flg) {
    							bodyText += "・予約サービス\n";
    							bodyText += "[追加]\n";
    						}
    						out_add_flg = true;
        					bodyText += this.out_goods(detailsChangeLogDto, nfCur);
    					}
    				}
    				if (out_add_flg) {
						bodyText += "\n";
    				}

    				//商品削除
        			boolean out_del_flg = false;
					for (ReservationDetailsChangeLogDto preDetailsChangeLogDto : preDetailsDtoList) {
						//今回予約に存在しない
    					boolean exists_flg = false;
						for (ReservationDetailsChangeLogDto detailsChangeLogDto : detailsDtoList) {
							//同じ商品
                			if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId())) {
                			//if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId()) && detailsChangeLogDto.getReservationOtherGoodsNo().equals(preDetailsChangeLogDto.getReservationOtherGoodsNo())) {
    							exists_flg = true;
    						}
						}
    					if (!exists_flg) {
    						if (!out_del_flg) {
    							if (!out_add_flg) {
    								bodyText += "・予約サービス\n";
    							}
    							bodyText += "[削除]\n";
    						}
    						out_del_flg = true;
        					bodyText += this.out_goods(preDetailsChangeLogDto, nfCur);
    					}
					}
    				if (out_del_flg) {
						bodyText += "\n";
    				}

    				//商品変更
					boolean out_change_flg = false;
					for (ReservationDetailsChangeLogDto preDetailsChangeLogDto : preDetailsDtoList) {
    					boolean change_goods_flg = false;
						for (ReservationDetailsChangeLogDto detailsChangeLogDto : detailsDtoList) {
							//同じ商品
                			if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId())) {
                			//if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId()) && detailsChangeLogDto.getReservationOtherGoodsNo().equals(preDetailsChangeLogDto.getReservationOtherGoodsNo())) {

                            	//予約時商品金額(税込)
                				if (!GrNumeric.compareInteger(detailsChangeLogDto.getReservationGoodsPrice(), preDetailsChangeLogDto.getReservationGoodsPrice())) {
                    				change_goods_flg = true;

                				//価格入力フラグ
                				} else if (detailsChangeLogDto.getReservationPriceInputFlg() != preDetailsChangeLogDto.getReservationPriceInputFlg()) {
                    				change_goods_flg = true;

                            	//数量
                				} else if (!detailsChangeLogDto.getReservationGoodsAmount().equals(preDetailsChangeLogDto.getReservationGoodsAmount())) {
                    				change_goods_flg = true;

                            	//商品名
                				} else if (!detailsChangeLogDto.getGoodsName().equals(preDetailsChangeLogDto.getGoodsName())) {
                    				change_goods_flg = true;

                				}

        						//変更有り
        						if (change_goods_flg) {
        							if (!out_change_flg) {
            							if (!out_add_flg && !out_del_flg) {
            								bodyText += "・予約サービス\n";
            							}
            							bodyText += "[変更]\n";
        							}
        							out_change_flg = true;
                					bodyText += this.out_goods(preDetailsChangeLogDto, nfCur);
                					bodyText += "↓\n";
                					bodyText += this.out_goods(detailsChangeLogDto, nfCur);
                					bodyText += "\n";
        						}
                				break;
                			}
						}
					}
    				if (out_change_flg) {
						bodyText += "\n";
    				}

    				//コースチケット追加
        			out_add_flg = false;
    				for (SalesCourseTicketsDetailsChangeLogDto courseTicketsDto : courseTicketsDtoList) {
    					//前回予約に存在しない
    					boolean exists_flg = false;
    					for (SalesCourseTicketsDetailsChangeLogDto preCourseTicketsDto : preCourseTicketsDtoList) {
            				//同じコースチケット
                			if (courseTicketsDto.getSalesCourseTicketsNo().equals(preCourseTicketsDto.getSalesCourseTicketsNo()) && courseTicketsDto.getSalesRoundNo().equals(preCourseTicketsDto.getSalesRoundNo())
                					&& courseTicketsDto.getGoodsId().equals(preCourseTicketsDto.getGoodsId())) {
                				exists_flg = true;
                				break;
                			}
    					}
    					if (!exists_flg) {
    						if (!out_add_flg) {
    							bodyText += "・予約コースチケット利用\n";
    							bodyText += "[追加]\n";
    						}
    						out_add_flg = true;
            				bodyText += this.out_courseTickets(courseTicketsDto);

    					}
    				}
    				if (out_add_flg) {
						bodyText += "\n";
    				}

    				//コースチケット削除
        			out_del_flg = false;
					for (SalesCourseTicketsDetailsChangeLogDto preCourseTicketsDto : preCourseTicketsDtoList) {
						//今回予約に存在しない
    					boolean exists_flg = false;
    					for (SalesCourseTicketsDetailsChangeLogDto courseTicketsDto : courseTicketsDtoList) {
    						//同じ商品
                			if (courseTicketsDto.getSalesCourseTicketsNo().equals(preCourseTicketsDto.getSalesCourseTicketsNo()) && courseTicketsDto.getSalesRoundNo().equals(preCourseTicketsDto.getSalesRoundNo())
                					&& courseTicketsDto.getGoodsId().equals(preCourseTicketsDto.getGoodsId())) {
    							exists_flg = true;
    						}
						}
    					if (!exists_flg) {
    						if (!out_del_flg) {
        						if (!out_add_flg) {
        							bodyText += "・予約コースチケット利用\n";
        						}
    							bodyText += "[削除]\n";
    						}
    						out_del_flg = true;
            				bodyText += this.out_courseTickets(preCourseTicketsDto);
    					}
					}
    				if (out_del_flg) {
						bodyText += "\n";
    				}

    			//新規、削除
    			} else if (1 == reservationChangeLogDto.getOperationKbn() || 3 == reservationChangeLogDto.getOperationKbn()) {

    				//予約内容
    				bodyText += this.out_reservation(reservationChangeLogDto, detailsDtoList, courseTicketsDtoList, nfCur);

    			}

				//区切り
				bodyText += "--------------------------------------\n";

				//メール送信済みに登録
				ReservationChangeLogSendDto reservationChangeLogSendDto = new ReservationChangeLogSendDto();
            	reservationChangeLogSendDto.setCompanyCd(reservationChangeLogDto.getCompanyCd());
            	reservationChangeLogSendDto.setOfficeCd(reservationChangeLogDto.getOfficeCd());
            	reservationChangeLogSendDto.setTermId(reservationChangeLogDto.getTermId());
            	reservationChangeLogSendDto.setReservationCd(reservationChangeLogDto.getReservationCd());
            	reservationChangeLogSendDto.setReservationChangeLogNo(reservationChangeLogDto.getReservationChangeLogNo());
            	reservationChangeLogSendDto.setOperationTermId(reservationChangeLogDto.getOperationTermId());
            	reservationChangeLogSendDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
            	reservationChangeLogSendDto.setRegDate(GrDate.getSysTimestamp());
            	reservationChangeLogSendDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
            	reservationChangeLogSendDto.setTimestamp(GrDate.getSysTimestamp());
				this.reservationChangeLogSendDao.insert(reservationChangeLogSendDto);

				Thread.sleep(100);
			}

			bodyText += "以上\n";

			//送信情報設定
			this.hmMailSender.setSendMailInfo(titleText, bodyText, sendToList, fromMadd, "パワーナレッジ", null, null, null);
			//送信
			this.hmMailSender.sendSimpleMail();

			clog.info("送信完了 会社コード:" + officeDto.getCompanyCd() + " 店舗コード：" + officeDto.getOfficeCd());

    	} else {
			clog.info("送信無し 会社コード:" + officeDto.getCompanyCd() + " 店舗コード：" + officeDto.getOfficeCd());
    	}

    }

    /**
     * 予約内容の出力
     *
     * @param reservationChangeLogDto
     * @param detailsDtoList
     * @param courseTicketsDtoList
     * @param nfCur
     * @return
     */
    private String out_reservation(ReservationChangeLogDto reservationChangeLogDto,
    		List<ReservationDetailsChangeLogDto> detailsDtoList, List<SalesCourseTicketsDetailsChangeLogDto> courseTicketsDtoList, NumberFormat nfCur) {

    	String bodyText = "";
		//新規
		if (1 == reservationChangeLogDto.getOperationKbn()) {
			bodyText += "【新規登録】予約番号：" + reservationChangeLogDto.getReservationCd() +
			//bodyText += "【新規登録】予約番号：" + reservationChangeLogDto.getReservationCd() + " 履歴回数：" + reservationChangeLogDto.getReservationChangeLogNo() +
				" 操作端末：" + out_operationTerm(reservationChangeLogDto.getOperationTermId()) + "\n";
			bodyText += "\n";
			bodyText += "・登録日時、登録者\n";

		//変更
		} else if (2 == reservationChangeLogDto.getOperationKbn()) {
			bodyText += "【変更】予約番号：" + reservationChangeLogDto.getReservationCd() +
			//bodyText += "【変更】予約番号：" + reservationChangeLogDto.getReservationCd() + " 履歴回数：" + reservationChangeLogDto.getReservationChangeLogNo() +
				" 操作端末：" + out_operationTerm(reservationChangeLogDto.getOperationTermId()) + "\n";
			bodyText += "\n";
			bodyText += "・変更日時、変更者\n";

		//削除
		} else {
			bodyText += "【削除】予約番号：" + reservationChangeLogDto.getReservationCd() +
			//bodyText += "【削除】予約番号：" + reservationChangeLogDto.getReservationCd() + " 履歴回数：" + reservationChangeLogDto.getReservationChangeLogNo() +
				" 操作端末：" + out_operationTerm(reservationChangeLogDto.getOperationTermId()) + "\n";
			bodyText += "\n";
			bodyText += "・削除日時、削除者\n";
		}
		bodyText += GrDate.timestampToStr(reservationChangeLogDto.getRegDate(), "yyyy年MM月dd日 HH時mm分") + " ";
		if (reservationChangeLogDto.getRegUserName() != null) {
			bodyText += reservationChangeLogDto.getRegUserName();
		} else {
			bodyText += "お客様";
		}
		bodyText += "\n";

		bodyText += "\n";
		bodyText += "・予約日時\n";
		bodyText += this.out_reservationDateTime(reservationChangeLogDto);
		bodyText += "\n";
		bodyText += "・顧客名\n";
		bodyText += GrStr.nullChanged(reservationChangeLogDto.getKyaNameSei(), "") + " " + GrStr.nullChanged(reservationChangeLogDto.getKyaNameMei(), "") + "\n";
		bodyText += "\n";
		bodyText += "・施術担当者\n";
		if (!GrStr.isBlank(reservationChangeLogDto.getTantouId())) {
			bodyText += GrStr.nullChanged(reservationChangeLogDto.getTantouName(), "") + "\n";
		} else {
			bodyText += "指名無し" + "\n";
		}
		bodyText += "\n";

		//予約サービス
		if (detailsDtoList != null && detailsDtoList.size() > 0) {
			bodyText += "・予約サービス\n";
			for (ReservationDetailsChangeLogDto reservationDetailsChangeLogDto : detailsDtoList) {

				//商品の出力
				bodyText += this.out_goods(reservationDetailsChangeLogDto, nfCur);
			}
			bodyText += "\n";
		}

		//予約コースチケット利用
		if (courseTicketsDtoList != null && courseTicketsDtoList.size() > 0) {
			bodyText += "・予約コースチケット利用\n";
			for (SalesCourseTicketsDetailsChangeLogDto salesCourseTicketsDetailsChangeLogDto : courseTicketsDtoList) {

				//コースチケットの出力
				bodyText += this.out_courseTickets(salesCourseTicketsDetailsChangeLogDto);
			}
			bodyText += "\n";
		}

		return bodyText;
    }

    /**
     * 予約日時の出力
     *
     * @param reservationChangeLogDto
     * @return
     */
    private String out_reservationDateTime(ReservationChangeLogDto reservationChangeLogDto) {

		return GrDate.timestampToStr(reservationChangeLogDto.getReservationDate(), "yyyy年MM月dd日") + " " +
			GrDate.timestampToStr(reservationChangeLogDto.getReservationStartTime(), "HH時mm分") + "－" +
			GrDate.timestampToStr(reservationChangeLogDto.getReservationEndTime(), "HH時mm分") + "\n";
    }

    /**
     * 商品の出力
     *
     * @param reservationDetailsChangeLogDto
     * @param nfCur
     * @return
     */
    private String out_goods(ReservationDetailsChangeLogDto reservationDetailsChangeLogDto, NumberFormat nfCur) {

		//金額
		String price = "";
		if (reservationDetailsChangeLogDto.getReservationPriceInputFlg()) {
			price = "会計時に入力";
		} else {
			if (reservationDetailsChangeLogDto.getReservationGoodsPrice() != null) {
				price = nfCur.format(reservationDetailsChangeLogDto.getReservationGoodsPrice()) + "円";
			} else {
				price = "\0円";
			}
		}
		//数量
		String amount = "";
		if (reservationDetailsChangeLogDto.getReservationGoodsAmount() != null) {
			amount = reservationDetailsChangeLogDto.getReservationGoodsAmount() + "個";
		} else {
			amount = "1個";
		}

		return reservationDetailsChangeLogDto.getGoodsName() + " " + price + " " + amount + "\n";
    }

    /**
     * コースチケットの出力
     *
     * @param salesCourseTicketsDetailsChangeLogDto
     * @return
     */
    private String out_courseTickets(SalesCourseTicketsDetailsChangeLogDto salesCourseTicketsDetailsChangeLogDto) {

		return salesCourseTicketsDetailsChangeLogDto.getGoodsName() + " " +
			salesCourseTicketsDetailsChangeLogDto.getSalesRoundNo() + "." +
			GrStr.nullChanged(salesCourseTicketsDetailsChangeLogDto.getCtdName(), "") + "\n";
    }

    /**
     * 操作端末
     *
     * @param operationTermId
     * @return
     */
    private String out_operationTerm(String operationTermId) {

    	if ("0".equals(operationTermId)) {
    		return "バックエンド";
    	} else {
    		return "POS";
    	}
    }

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }
}
