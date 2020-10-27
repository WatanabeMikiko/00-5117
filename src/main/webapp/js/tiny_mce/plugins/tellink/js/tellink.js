tinyMCEPopup.requireLangPack();

var TellinkDialog = {
	init : function(ed) {
		tinyMCEPopup.resizeToInnerSize();
	},

	teladd : function() {
		var ed = tinyMCEPopup.editor, dom = ed.dom;

		if(document.getElementById('telNo').value != ""){
			var tel = document.getElementById('telNo').value;
			
			if(tel.substring(0,1) == '-'){
				document.getElementById("telNoerror").innerHTML = "電話番号が不正です。";
				return ;
			}
			
			if(tel.match(/[-][-]/)){
				document.getElementById("telNoerror").innerHTML = "電話番号が不正です。";
				return ;
			}
		
			if(tel.substring(tel.length-1,tel.length) == '-'){
				document.getElementById("telNoerror").innerHTML = "電話番号が不正です。";
				return ;
			}
			
			if(tel.replace(/-/g,"").match(/[^0-9]{1,}/)){
				if(tel.replace(/-/g,"").match(/[0-9]{1,}/)){
					document.getElementById("telNoerror").innerHTML = "数値のみ入れてください。";
				}else{
					document.getElementById("telNoerror").innerHTML = "数値を入れてください。";
				}
			return;
			}
			ed.selection.setContent("<A HREF='tel:"+tel+"'>"+ed.selection.getContent({format : 'text'})+"</A>");
		}else{
			document.getElementById("telNoerror").innerHTML = "電話番号を入れてください。";
			return;
		}

		tinyMCEPopup.close();
	},
	
	cancel : function() {
		var ed = tinyMCEPopup.editor, dom = ed.dom;
		tinyMCEPopup.close();
	}

};

tinyMCEPopup.onInit.add(TellinkDialog.init, TellinkDialog);
