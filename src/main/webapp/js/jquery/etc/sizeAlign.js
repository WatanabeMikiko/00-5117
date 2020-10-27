(function($){
	/**
	 * 複数要素の幅を平均値で揃える
	 */
	$.fn.avgWidth = function(){
		var w = 0;
		$(this).each(function(){
			w += $(this).width();
		});
		if(w == 0 || $(this).length == 0)return $(this).width(0);
		return $(this).width(w / $(this).length);
	}
	
	/**
	 * 複数要素の高さを平均値で揃える
	 */
	$.fn.avgHeight = function(){
		var h = 0;
		$(this).each(function(){
			h += $(this).height();
		});
		if(h == 0 || $(this).length == 0)return $(this).height(0);
		return $(this).height(h / $(this).length);
	}
	
	/**
	 * 複数要素の幅と高さを平均値で揃える
	 */
	$.fn.avgSize = function(){
		return $(this).avgWidth().avgHeight();
	}
	
	/**
	 * 複数要素の幅を一番大きいやつに合わせる
	 */
	$.fn.maxWidth = function(){
		var w = 0;
		$(this).each(function(){
			if(w < $(this).width()) w = $(this).width();
		});
		return $(this).width(w);
	}
	
	/**
	 * 複数要素の高さを一番大きいやつに合わせる
	 */
	$.fn.maxHeight = function(){
		var h = 0;
		$(this).each(function(){
			if(h < $(this).height()) h = $(this).height();
		});
		return $(this).height(h);
	}
	
	/**
	 * 複数要素の幅と高さを一番大きいやつに合わせる
	 */
	$.fn.maxSize = function(){
		return $(this).maxWidth().maxHeight();
	}
	
})(jQuery);
