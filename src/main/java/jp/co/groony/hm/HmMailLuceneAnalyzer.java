/**
 * 
 */
package jp.co.groony.hm;

import java.io.Reader;

import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.ngram.NGramTokenizer;

/**
 * Analyzer カスタマイズクラス
 * @author ootsubo
 *
 */
public class HmMailLuceneAnalyzer extends Analyzer {    
	
	private int minGram;    
	private int maxGram;    
	
	public HmMailLuceneAnalyzer() {        
	}    
	
	public HmMailLuceneAnalyzer(int minGram, int maxGram) {        
		this.minGram = minGram;        
		this.maxGram = maxGram;    
	}    
	
	@Override    
	public TokenStream tokenStream(String fieldName, Reader reader) {        
		return new NGramTokenizer(reader, minGram, maxGram);    
	}
}