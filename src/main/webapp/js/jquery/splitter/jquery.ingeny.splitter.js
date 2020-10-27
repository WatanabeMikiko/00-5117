/**
 * Ingeny Splitter 0.3 | jQuery Plugin
 *
 * Copybottom (c) 2008 Dejapong L. Suwaratana
 * http://www.dejapong.com
 *
 * Dual licensed under the MIT and GPL licenses:
 *   http://www.opensource.org/licenses/mit-license.php
 *   http://www.gnu.org/licenses/gpl.html
 *   
 * THIS VERSION IS STILL EYTREMELY ALPHA. IT'S WORKING FAIRLY WELL, BUT IT STILL HAS SOME BUGS 
 * AND THE CODING IS JUST AWFUL, IT NEEDS TO BE OPTIMIZED AND COULD BE A LOT SMALLER IN A LOT 
 * OF PLACES.     
 */

(function ($) {

    
    /*
        dropHeight() : Internal function, gets the top and the parent height, then 
        sets the height to fill between those two. If screen is true, it drops to the bottom 
        of the screen. 
    */
    
    function dropHeight(element,offsetHeight){
		// 以下4行コメント化
		//offsetHeight == undefined ? offsetHeight = 0 : null;
        //wheight = $(window).height();
        //wtop = $(element).offset().top + offsetHeight; 
        //$(element).height(wheight-wtop); 
    }
    

    /*
        dropToFloor() : call this to drop an element to the bottom of the screen 
        regardless of its top offset: 
        example ("#divid").dropToFloor(); 
    */
    
    $.fn.dropToFloor = function(offsetHeight){
        element = this;
        
        $(window).bind('resize',function(){
            dropHeight(element,offsetHeight); 
               
        });   
        $(window).resize();
    }
        
    $.fn.splitter = function(options){
        pane = this;
        minheight = options.minheight;
        maxheight = options.maxheight;
        defheight = options.defheight;
        collapse = options.collapse;
        
        //make sure all children float nicely
        $(this).find("div").css({
            "margin":"0",
            "padding":"0",
            "overflow":"auto"
        });
       
       //create our overlay select (we use a select instead of a div for I)
        $(this).parent().append("<div id=\"sliderOverlay\" style=\"position:absolute;top:0px;left:0px;\"></div>");
    	$("#sliderOverlay").hide();
    	
        dropHeight(pane);
        
        $(window).bind('resize',function(){
            handleResize(pane,minheight,defheight);
        });   
        $(window).resize();
        
        // move the splitter
    	$(this).find(".splitterBar").mousedown(function (e) { // 元 find(".splitter")
            splitterBar = this;	// 元 splitter = this;
            topDiv = $(splitter).prev('div');
            bottomDiv = $(splitter).next('div');	
            oBottom = bottomDiv.offset().top + bottomDiv.outerHeight();	
            
            $(splitter).mouseup(function(){
                stopDrag();
            });
			//以下1行コメント化
            //$(splitter).css({'zIndex':"900","position":"relative"});
            $("#sliderOverlay").css({"height":"100%","width":"100%"}).show();
            $("#sliderOverlay").bind('mousemove', function (e) {
    		      startDrag(e,splitter);               
    		});
            $("select").bind('mousemove', function (e) {
    		      startDrag(e,splitter);               
    		});
    		    		
  	         
    		$('body').css('cursor', 'n-resize');
    		e.preventDefault();
    	});
    	
    	//collapse
    	jQuery.each(collapse,function(k,v){
    	   
            if ( v =="top"){
                splitter = $("#"+k).next(".splitter")
                splitter.css({"background":"#dfe0d8"});

// ootsubo ダブルクリック時処理
            	splitter.dblclick(function () {
            	    stopDrag();
                    topDiv = $(this).prev('div');
                    bottomDiv = $(this).next('div');	
                    if (topDiv.height() > 0){
                        $(this).css({"background":"#dfe0d8"});
                        topDiv.animate({height:"0"},400);
                        bottomDiv.animate({height: (bottomDiv.height() + topDiv.height()  ) },400);
                    }else{
                        $(this).css({"background":"#dfe0d8"});
                        bottomDiv.animate({height: (bottomDiv.height() - defheight[k]  ) },400); 
                        topDiv.animate({height: defheight[k]},400);
                                           
                    }
                });            
            }
            
            if (v == "bottom"){
                splitter =  $("#"+k).prev(".splitter");
                splitter.css({"background":"#dfe0d8"});
                
// ootsubo ダブルクリック時処理
                splitter.dblclick(function () {
                    topDiv = $(this).prev('div');
                    bottomDiv = $(this).next('div');	
                    if (bottomDiv.height() > 0){
                        $(this).css({"background":"#dfe0d8"});
                        bottomDiv.animate({height:"0"},400);
                        topDiv.animate({height: (topDiv.height() + bottomDiv.height()  ) },400);
                    }else{
                        $(this).css({"background":"#dfe0d8"});
                        topDiv.animate({height: (topDiv.height() - defheight[k]  ) },400); 
                        bottomDiv.animate({height: defheight[k]},400);                  
                    }
                }); 
            }

        });
    
    	$("#sliderOverlay").bind('mouseup',function(){
            stopDrag();
        }); 
    	$("select").bind('mouseup',function(){
            stopDrag();
        });         
                

    }
    function stopDrag(){
            $("select").unbind('mousemove');
            $("#sliderOverlay").unbind('mousemove');
            $("#sliderOverlay").css({"height":"0","width":"0"}).hide();
            $('body').css('cursor', 'default');
    }
    function startDrag(e,splitter){
        bottomHeight =  oBottom - e.pageY - $(splitter).outerHeight();
        topHeight =   e.pageY - topDiv.offset().top;
        deselectForIE();
        
        lid = topDiv.attr("id");
        rid = bottomDiv.attr("id");
        minheight[lid] ? topMin = minheight[lid] : topMin = 10;
        minheight[rid] ? bottomMin = minheight[rid] : bottomMin = 10;
        maxheight[lid] ? topMax = maxheight[lid] : topMax = 2000;
        maxheight[rid] ? bottomMax = maxheight[rid] : bottomMax = 2000;
        
        if (bottomHeight >= bottomMin && topHeight >= topMin && bottomHeight <= bottomMax && topHeight <= topMax){
            bottomDiv.height(bottomHeight);
            topDiv.height(topHeight);
        }else{
            if (bottomHeight < bottomMin){
                bottomDiv.height(bottomMin);
                topDiv.height(topHeight - (bottomMin - bottomHeight) ) ;    
            }
            if (topHeight < topMin){
                topDiv.height(topMin);
                bottomDiv.height(bottomHeight - (topMin - topHeight) ) ;                    
            }
            if (bottomHeight > bottomMax){
                bottomDiv.height(bottomMax);
                topDiv.height(topHeight - (bottomMax - bottomHeight)) ;                    
            }  
            if (topHeight > topMax){
                topDiv.height(topMax);
                bottomDiv.height(bottomHeight - (topMax - topHeight) ) ;                    
            }    
                            
        }
    }
    
    function handleResize(pane,minheight,defheight){
        //get the height of our panes div
        parentheight = $(pane).innerHeight();
        unset = new Array();
        usedHeight = 0;
        

        $("#" + pane.attr("id") + " > div").each(function(){
            //resize each div
            if ($(this).hasClass('splitter')){
                usedHeight += $(this).outerHeight(); 
            }else{
                //if the default height is set:
                if (defheight[this.id]){
                    $("#"+this.id).height(defheight[this.id]);
                    usedHeight += defheight[this.id];              
                }else{
                    unset[unset.length] = this.id;
                }              
            }
            dropHeight(this);
        });
                    
        availableheight = parentheight - usedHeight;
        splitheight = Math.floor(availableheight / unset.length) -1;
        splitheight < 10 ? splitheight = 10 : null;
        
        jQuery.each(unset,function(i){
            $("#"+this).height(splitheight);
        });  
    }
    
    //hashimoto
    function deselectForIE() {
	var selection = document.selection.createRange();
	selection.setEndPoint("EndToStart", selection);
	selection.select();
}



})(jQuery);