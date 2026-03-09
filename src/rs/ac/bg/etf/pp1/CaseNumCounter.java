package rs.ac.bg.etf.pp1;

import rs.ac.bg.etf.pp1.ast.CaseNum;
import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;

public class CaseNumCounter extends VisitorAdaptor {
	
	int caseCount = 0;
	
	@Override
	public void visit(CaseNum caseNum) {
		caseCount++;
	}
	
}
