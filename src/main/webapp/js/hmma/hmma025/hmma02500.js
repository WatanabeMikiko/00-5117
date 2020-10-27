
/**
 * RFMグループコードを設定
 */
function linkSubmitHmma02501(rfgCd){
	document.getElementById("rfgCd").value = rfgCd;
	document.getElementById("doHmma02501").click();
}

/**
 * 散布図のタブ　クリック時動作
 */
function selectTabScatterPlot(){
	document.getElementById("tableScatterPlot").style.display = "";
	document.getElementById("tableMatrixChart").style.display = "none";
	document.getElementById("tableProcessDiagram").style.display = "none";
	
	document.getElementById("tabScatterPlot").className = "stay";
	document.getElementById("tabMatrixChart").className = "";
	document.getElementById("tabProcessDiagram").className = "";
}

/**
 * マトリクス図のタブ　クリック時動作
 */
function selectTabMatrixChart(){
	document.getElementById("tableScatterPlot").style.display = "none";
	document.getElementById("tableMatrixChart").style.display = "";
	document.getElementById("tableProcessDiagram").style.display = "none";
	
	document.getElementById("tabScatterPlot").className = "";
	document.getElementById("tabMatrixChart").className = "stay";
	document.getElementById("tabProcessDiagram").className = "";
}

/**
 * プロセス図のタブ　クリック時動作
 */
function selectTabProcessDiagram(){
	document.getElementById("tableScatterPlot").style.display = "none";
	document.getElementById("tableMatrixChart").style.display = "none";
	document.getElementById("tableProcessDiagram").style.display = "";
	
	document.getElementById("tabScatterPlot").className = "";
	document.getElementById("tabMatrixChart").className = "";
	document.getElementById("tabProcessDiagram").className = "stay";
}

