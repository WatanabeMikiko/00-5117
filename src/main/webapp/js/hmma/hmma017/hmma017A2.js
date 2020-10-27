$(document).ready(function(){
	if ($("#cancelCreditFlag").val() == "true")  {
		$("#cancelCreditFlag").val("false");
		alert("売掛入金をクレジットカード決裁等で処理されている場合は、別途、クレジットカード会社・決済代行会社に売掛入金処理（＝売上処理）の返品・取消をご連絡ください。 ");
	}
});
