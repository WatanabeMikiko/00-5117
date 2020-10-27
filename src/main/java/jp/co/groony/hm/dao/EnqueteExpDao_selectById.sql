SELECT
	*,
	GET_ITEM_NAME('0130000004'/* HmConst.HCD_ENQ_TOTALING_STS*/, enq.enq_totaling_status) AS enqTotalingStatusName,
	CASE
		WHEN senq.senq_send_status IS NULL
			THEN GET_ITEM_NAME('0130000003'/* HmConst.HCD_SENQ_SEND_STS*/, '0')
		ELSE
			GET_ITEM_NAME('0130000003'/* HmConst.HCD_SENQ_SEND_STS*/, senq.senq_send_status)
	END AS senqSendStatusName,
	CASE
		WHEN CURRENT_TIMESTAMP < enq.enq_open_datetime
			THEN '1'/* HmConst.ENQ_OPEN_STS_BEFORE*/
		WHEN ((enq.enq_open_datetime <= CURRENT_TIMESTAMP) AND (CURRENT_TIMESTAMP <= enq_close_datetime))
			THEN '2'/* HmConst.ENQ_OPEN_STS_IN*/
		WHEN enq_close_datetime < CURRENT_TIMESTAMP
			THEN '3'/* HmConst.ENQ_OPEN_STS_END*/
		ELSE NULL
	END AS enqOpenSts,
	CASE
		WHEN CURRENT_TIMESTAMP < enq.enq_open_datetime
			THEN GET_ITEM_NAME('0130000001'/* HmConst.HCD_ENQ_OPEN_STS*/, '1'/* HmConst.ENQ_OPEN_STS_BEFORE*/)
		WHEN ((enq.enq_open_datetime <= CURRENT_TIMESTAMP) AND (CURRENT_TIMESTAMP <= enq_close_datetime))
			THEN GET_ITEM_NAME('0130000001'/* HmConst.HCD_ENQ_OPEN_STS*/, '2'/* HmConst.ENQ_OPEN_STS_IN*/)
		WHEN enq_close_datetime < CURRENT_TIMESTAMP
			THEN GET_ITEM_NAME('0130000001'/* HmConst.HCD_ENQ_OPEN_STS*/, '3'/* HmConst.ENQ_OPEN_STS_END*/)
		ELSE NULL
	END AS enqOpenStsName
FROM
	enquete enq LEFT OUTER JOIN send_enquete senq ON enq.enq_no = senq.enq_no
WHERE
	enq.company_cd = /*companyCd*/
	and enq.enq_no = /*enqNo*/'2'
;