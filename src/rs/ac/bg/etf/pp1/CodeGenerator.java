package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Stack;

import rs.ac.bg.etf.pp1.ast.*;
import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class CodeGenerator extends VisitorAdaptor {
	private int mainPc;
	private int chrPc;
	private int ordPc;
	private int lenPc;
	
	private Stack<Integer> nextORAddressFixup = new Stack<Integer>();
	private Stack<Integer> thenBranchAddressFixup = new Stack<Integer>();
	
	// Moraju biti stek ako se desi ugnjezdavanje if-ova jer ce u slucaju 1 fixup vrednosti
	// spoljasnji else ce preusmeriti tok koji treba da ide na unutrasnji else, na njega
	private Stack<Integer> endIfAddressFixup = new Stack<Integer>();
	private Stack<Integer> elseBranchAddressFixup = new Stack<Integer>();
	
	// For
	private Stack<Integer> forStatementsBeginFixup = new Stack<Integer>();
	private Stack<Integer> forConditionBeginFixup = new Stack<Integer>();
	private Stack<Integer> forDesignatorRepeatBeginFixup = new Stack<Integer>();
	
	// Break
	private Stack<ArrayList<Integer>> breakExitAddr = new Stack<ArrayList<Integer>>();
	
	// Case
	
	CaseNumCounter cnc = new CaseNumCounter();
	private Stack<Integer> caseNextCaseFixup = new Stack<Integer>();
	private Stack<Integer> caseSkipJumpFixup = new Stack<Integer>();
	private int curCaseNum = 0;
	private int insideSwitch = 0;
	
	public int getMainPc() {
		return mainPc;
	}
	
	// Helper funkcije
	private void generateChr() {
		chrPc = Code.pc;
		Code.put(Code.enter);
		Code.put(1);
		Code.put(0);
		Code.put(Code.load_n);
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	private void generateOrd() {
		ordPc = Code.pc;
		Code.put(Code.enter);
		Code.put(1);
		Code.put(0);
		Code.put(Code.load_n);
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	private void generateLen() {
		lenPc = Code.pc;
		Code.put(Code.enter);
		Code.put(1);
		Code.put(0);
		Code.put(Code.load_n);
		Code.put(Code.arraylength);
		Code.put(Code.exit);
		Code.put(Code.return_);
		
	}
	
	// Standardne metode
	
	@Override
	public void visit(ProgName progName) {
		generateChr();
		generateOrd();
		generateLen();
	}
	
	// Method

	@Override
	public void visit(MethodName methName) {
		methName.obj.setAdr(Code.pc);
		if (methName.getI1().equals("main")) {
			mainPc = Code.pc;
		}
		
		Code.put(Code.enter);
		Code.put(methName.obj.getLevel());
		Code.put(methName.obj.getLocalSymbols().size());
	}
	
	@Override
	public void visit(MethodDecl methDecl) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	// Statements
	
	@Override
	public void visit(PrintSecondParam_yes printSecondYes) {
		Code.loadConst(printSecondYes.getN1());
	}
	
	@Override
	public void visit(PrintSecondParam_epsilon printSecondNo) {
		Code.loadConst(0);
	}
	
	@Override
	public void visit(Statement_return stmtReturn) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(Statement_print stmtPrint) {
		if (stmtPrint.getExpr().struct.equals(Tab.charType)) Code.put(Code.bprint);
		else Code.put(Code.print);
	}
	
	@Override
	public void visit(Statement_read stmtRead) {
		if (stmtRead.getDesignator().obj.getType().equals(Tab.charType)) Code.put(Code.bread);
		else Code.put(Code.read);
		
		Code.store(stmtRead.getDesignator().obj);
	}
	
	// Ternary expression
	
	@Override
	public void visit(TernaryElseBegin ternElseBegin) {
		Code.putJump(0);
		endIfAddressFixup.add(Code.pc - 2);
		
		Code.fixup(elseBranchAddressFixup.pop());
	}
	
	@Override
	public void visit(Expr_ternary exprTern) {
		Code.fixup(endIfAddressFixup.pop());
	}
	
	// Designator statements
	
	@Override
	public void visit(DesignatorStatement_ass dstmtAss) {
		Code.store(dstmtAss.getDesignator().obj);
	}
	
	@Override
	public void visit(DesignatorStatement_call dstmtCall) {
		// Offset mora ovde da se racuna da se ne bi pc inkrementirao zbog call instrukcije
		Obj methObj = dstmtCall.getDesignator().obj;
		int offset;
		
		if (methObj.getName().equals("chr")) {
			methObj.setAdr(chrPc - Code.pc);
		} else if (methObj.getName().equals("ord")) {
			methObj.setAdr(ordPc - Code.pc);
		} else if (methObj.getName().equals("len")) {
			methObj.setAdr(lenPc - Code.pc);
		} 
		
		offset = methObj.getAdr() - Code.pc;
		
		Code.put(Code.call);
		Code.put2(offset);
		
		if (dstmtCall.getDesignator().obj.getType() != Tab.noType) Code.put(Code.pop);
	}
	
	@Override
	public void visit(DesignatorStatement_inc dstmtInc) {
		if (dstmtInc.getDesignator() instanceof Designator_array) Code.put(Code.dup2);
		
		Code.load(dstmtInc.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.store(dstmtInc.getDesignator().obj);
	}
	
	@Override
	public void visit(DesignatorStatement_dec dstmtDec) {
		if (dstmtDec.getDesignator() instanceof Designator_array) Code.put(Code.dup2);
		
		Code.load(dstmtDec.getDesignator().obj);
		Code.loadConst(-1);
		Code.put(Code.add);
		Code.store(dstmtDec.getDesignator().obj);
	}
	
	// Factors
	
	@Override
	public void visit(DesignatorName desName) {
		if (desName.obj.getType().getKind() != Struct.Enum) Code.load(desName.obj);
	}
	
	@Override
	public void visit(Designator_enum desEnum) {
		if (desEnum.obj.getType().getKind() != Struct.Enum) {
			Collection<Obj> enumFeilds = desEnum.obj.getLocalSymbols();
			
			for (Obj enumField : enumFeilds) {
				if (enumField.getName() == desEnum.getI2()) {
					Code.load(enumField);
				}
			}
		}
	}
	
	@Override
	public void visit(Designator_array_len desArrLen) {
		Code.put(Code.arraylength);
	}
	
	@Override
	public void visit(Factor factor) {
		if (factor.getUnaryMinus() instanceof UnaryMinus_yes) Code.put(Code.neg);
	}
	
	@Override
	public void visit(Factor_new_array factorNewArr) {
		Code.put(Code.newarray);
		if (factorNewArr.getType().struct.equals(Tab.intType)) Code.put(1);
		else Code.put(0);
	}
	
	@Override
	public void visit(Factor_des factorDes) {
		if (!(factorDes.getDesignator() instanceof Designator_array_len)) Code.load(factorDes.getDesignator().obj);
	}
	
	@Override
	public void visit(Factor_call factorCall) {
		// Offset mora ovde da se racuna da se ne bi pc inkrementirao zbog call instrukcije
		Obj methObj = factorCall.getDesignator().obj;
		int offset;
		
		if (methObj.getName().equals("chr")) {
			methObj.setAdr(chrPc);
		} else if (methObj.getName().equals("ord")) {
			methObj.setAdr(ordPc);
		} else if (methObj.getName().equals("len")) {
			methObj.setAdr(lenPc);
		} 
		
		offset = methObj.getAdr() - Code.pc;
		
		Code.put(Code.call);
		Code.put2(offset);
	}
	
	@Override
	public void visit(Factor_num factorNum) {
		Code.loadConst(factorNum.getN1());
	}
	
	@Override
	public void visit(Factor_char factorChar) {
		Code.loadConst(factorChar.getC1());
	}
	
	@Override
	public void visit(Factor_bool factorBool) {
		Code.loadConst(factorBool.getB1());
	}
	
	@Override
	public void visit(AddopRec_rec addopRec) {
		if (addopRec.getAddop() instanceof Addop_plus) Code.put(Code.add);
		else Code.put(Code.sub);
	}
	
	@Override
	public void visit(MulopRec_rec mulopRec) {
		if (mulopRec.getMulop() instanceof Mulop_mul) Code.put(Code.mul);
		else if (mulopRec.getMulop() instanceof Mulop_div) Code.put(Code.div);
		else Code.put(Code.rem);
	}
	
	// Map relop to cond from jump instruction
	
	private int mapRelopCond(Relop relop) {
		if (relop instanceof Relop_eq) 			return Code.eq;
		else if (relop instanceof Relop_neq) 	return Code.ne;
		else if (relop instanceof Relop_lt) 	return Code.lt;
		else if (relop instanceof Relop_lte) 	return Code.le;
		else if (relop instanceof Relop_gt) 	return Code.gt;
		else 									return Code.ge;
	}
		
	// Conditions

	@Override
	public void visit(CondFact_single condFactSingle) {
		Code.loadConst(0); 
		Code.putFalseJump(Code.ne, 0); // Skoci na sledeci OR ako je poredjenje false
		nextORAddressFixup.add(Code.pc - 2);
	}
	
	@Override
	public void visit(CondFact_two condFactTwo) {
		Code.putFalseJump(mapRelopCond(condFactTwo.getRelop()), 0); // Skoci na sledeci OR ako je poredjenje false
		nextORAddressFixup.add(Code.pc - 2);
	}
	
	@Override
	public void visit(CondTerm condTerm) {
		Code.putJump(0); // Skoci na then granu
		thenBranchAddressFixup.add(Code.pc - 2);
		
		// Sledeci OR krece odavde
		
		while (!nextORAddressFixup.empty()) {
			Code.fixup(nextORAddressFixup.pop());
		}
	}
	
	@Override
	public void visit(Condition condition) {
		Code.putJump(0); // Skoci na else
		elseBranchAddressFixup.add(Code.pc - 2);
		
		while (!thenBranchAddressFixup.empty()) {
			Code.fixup(thenBranchAddressFixup.pop());
		}
	}
	
	@Override
	public void visit(BeginElse beginElse) {
		Code.putJump(0); // Skoci na kraj if-a
		endIfAddressFixup.add(Code.pc -2);
		
		Code.fixup(elseBranchAddressFixup.pop()); // Izvrsi else
		
	}
	
	@Override
	public void visit(ElseStatement_epsilon noElse) {
		Code.putJump(0); // Skoci na kraj if-a
		endIfAddressFixup.add(Code.pc -2);
		
		Code.fixup(elseBranchAddressFixup.pop()); // Izadji iz if-a jer nema else
	}
	
	@Override
	public void visit(Statement_if stmtIf) {
		Code.fixup(endIfAddressFixup.pop());
	}
	
	// Continue
	
	@Override
	public void visit(Statement_continue stmtCon) {
		if (insideSwitch > 0) {
			Code.put(Code.pop);
			insideSwitch--;
		}
		if (!forDesignatorRepeatBeginFixup.empty()) Code.putJump(forDesignatorRepeatBeginFixup.peek());
		else if (!forConditionBeginFixup.empty()) Code.putJump(forConditionBeginFixup.peek());
		else Code.putJump(forStatementsBeginFixup.peek());
	}
	
	// Break
	
	@Override
	public void visit(Statement_break stmtBreak) {
		Code.putJump(0);
		breakExitAddr.peek().add(Code.pc - 2);
	}
	
	// For loop
	
	@Override
	public void visit(ForEnter forEnter) {
		breakExitAddr.add(new ArrayList<Integer>());
	}
	
	@Override
	public void visit(ForConditionBegin forCondBegin) {
		forConditionBeginFixup.add(Code.pc);
	}
	
	@Override
	public void visit(ForCondition_yes forCond) {
		Code.putJump(0);
		forStatementsBeginFixup.add(Code.pc - 2);
	}

//	@Override
//	public void visit(ForCondition_epsilon forCond) {
//		Code.putJump(0);
//		forStatementsBeginFixup.add(Code.pc - 2);
//	}
	
	@Override
	public void visit(ForRepeatBegin forRepeatDes) {
		forDesignatorRepeatBeginFixup.add(Code.pc);
	}
	
	@Override
	public void visit(ForDesignatorStatementRepeat_yes forDesignatorRepeat) {
		if (!forConditionBeginFixup.empty()) Code.putJump(forConditionBeginFixup.pop());
	}
	
//	@Override
//	public void visit(ForDesignatorStatementRepeat_epsilon forDesignatorRepeat) {
//		Code.putJump(forConditionBeginFixup.pop());
//	}
	
	@Override
	public void visit(ForStatementsRepeatBegin forStatementRepeat) {
		if (!forStatementsBeginFixup.empty()) Code.fixup(forStatementsBeginFixup.pop());
		else forStatementsBeginFixup.add(Code.pc);
	}
	
	
	@Override
	public void visit(Statement_for stmtFor) {
		if (!forDesignatorRepeatBeginFixup.empty()) Code.putJump(forDesignatorRepeatBeginFixup.pop());
		else if (!forConditionBeginFixup.empty()) Code.putJump(forConditionBeginFixup.pop());
		else Code.putJump(forStatementsBeginFixup.pop());
		
		Code.fixup(elseBranchAddressFixup.pop());
		
		ArrayList<Integer> breakFixes = breakExitAddr.pop();
		for (int breakAdr : breakFixes) {
			Code.fixup(breakAdr);
		}
	}
	
	// Switch
	
	@Override
	public void visit(SwitchEnter switchEnter) {
		breakExitAddr.add(new ArrayList<Integer>());
		insideSwitch++;
		
		switchEnter.getParent().traverseBottomUp(cnc); // Prebroj koliko case ima u switch i u poslednjem ne generisi jump
		curCaseNum = 0;
	}
	
	@Override
	public void visit(CaseNum caseNum) {
		curCaseNum++;
		Code.put(Code.dup); 				// Dupliraj expr da bi mogao sledeci case da ga proveri
		Code.loadConst(caseNum.getN1());
		Code.putFalseJump(Code.eq, 0);
		if (!caseSkipJumpFixup.empty()) Code.fixup(caseSkipJumpFixup.pop());
		caseNextCaseFixup.add(Code.pc - 2);
	}
	
	@Override
	public void visit(CaseStatements caseStmt) {
		if (curCaseNum < cnc.caseCount) {			
			Code.putJump(0);
			caseSkipJumpFixup.add(Code.pc - 2);
		}
		
		Code.fixup(caseNextCaseFixup.pop());
	}
	
	@Override
	public void visit(Statement_switch stmtSwitch) {
		if (!caseNextCaseFixup.empty()) Code.fixup(caseNextCaseFixup.pop());
		
		ArrayList<Integer> breakFixes = breakExitAddr.pop();
		for (int breakAdr : breakFixes) {
			Code.fixup(breakAdr);
		}
		
		insideSwitch--;
		Code.put(Code.pop);
	}
	
}
