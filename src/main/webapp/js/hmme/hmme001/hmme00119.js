var successUrl = document.getElementById('successUrl').value;
var failureUrl = document.getElementById('failureUrl').value;
var incompleteUrl = document.getElementById('incompleteUrl').value;
var paymentLanguage = document.getElementById('paymentLanguage').value;
var options = {
	onSuccess: function() {
		location.href = successUrl;
	},
	onFailure: function() {
		location.href = failureUrl;
	},
	onIncomplete: function() {
		location.href = incompleteUrl;
	},
	language: paymentLanguage
};
var paymentKey = document.getElementById('paymentKey').value;
pop.pay(paymentKey, options);
