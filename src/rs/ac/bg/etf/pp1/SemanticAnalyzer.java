package rs.ac.bg.etf.pp1;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class SemanticAnalyzer extends VisitorAdaptor {
	
	// Obj nodes saved from symbol table
	private Obj curProg;
	private Obj curMeth;
	
	// Struct nodes saved from symbol table
	private Struct currentType;
	private Struct constantType;
	private final Struct boolType = Tab.find("bool").getType();

	
	// Other
	
	private int conValue;
	private boolean mainDeclared;
	private final int SET_FORMAL_PAR = 1;
	
	// Logging errors
	
	Logger log = Logger.getLogger(getClass());
	private boolean errorDetected = false;

	public void report_error(String message, SyntaxNode info) {
		errorDetected = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.error(msg.toString());
	}
	
	// Info logging
	public void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message); 
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.info(msg.toString());
	}
	
	public boolean noErrors() {
		return !errorDetected;
	}
	
	// Semantic Analysis
	@Override
	public void visit(ProgName progname) {
		curProg = Tab.insert(Obj.Prog, progname.getI1(), Tab.noType);
		curProg.setAdr(-1);
		curProg.setLevel(-1);
		Tab.openScope();
	}
	
	// Getting types
	@Override
	public void visit(Type type) {
		
		Obj typeObj = Tab.find(type.getI1());
		if (typeObj == Tab.noObj) {
			report_error("Nepostojeci tip podatka: " + type.getI1(), type);
			currentType = Tab.noType;
		} else if (typeObj.getKind() != Obj.Type){
			report_error("Neodgovarajuci tip podatka: " + type.getI1(), type);
			currentType = Tab.noType;
		} else {
			currentType = typeObj.getType();
		}
	}
	
	@Override
	public void visit(TypeConstant_num numC) {
		conValue = numC.getN1();
		constantType = Tab.intType;
	}
	
	@Override
	public void visit(TypeConstant_char charC) {
		conValue = charC.getC1();
		constantType = Tab.charType;
	}
	
	@Override
	public void visit(TypeConstant_bool boolC) {
		conValue = boolC.getB1();
		constantType = boolType;
	}
	
	// Const declaration
	@Override
	public void visit(ConDecl conDecl) {
		Obj conObj = Tab.currentScope().findSymbol(conDecl.getI1());
		if (conObj == null) {		
			if (constantType == currentType) {				
				conObj = Tab.insert(Obj.Con, conDecl.getI1(), currentType);
				
				conObj.setAdr(conValue);
			} else {
				report_error("Pogresan tip konstante ", conDecl);
			}
		} else {
			report_error("Dvostruka deklaracija konstante " + conDecl.getI1(), conDecl);
		}
	}
	
	// Var declaration
	@Override
	public void visit(VarDecl_primitive varPrimitive) {
		Obj varObj = Tab.currentScope().findSymbol(varPrimitive.getI1());
		if (varObj == null) {		
			varObj = Tab.insert(Obj.Var, varPrimitive.getI1(), currentType);
		} else {
			report_error("Dvostruka deklaracija varijable " + varPrimitive.getI1(), varPrimitive);
		}
	}
	
	@Override
	public void visit(VarDecl_array varArray) {
		Obj varObj = Tab.currentScope().findSymbol(varArray.getI1());
		if (varObj == null) {		
			varObj = Tab.insert(Obj.Var, varArray.getI1(), new Struct(Struct.Array, currentType));
		} else {
			report_error("Dvostruka deklaracija varijable " + varArray.getI1(), varArray);
		}
	}
	
	// Method declaration
	@Override
	public void visit(MethodReturn_void retVoidMeth) {
		currentType = Tab.noType;
	}
	
	@Override
	public void visit(MethodName methodName) {
		if (methodName.getI1().equals("main") && currentType.equals(Tab.noType) ) mainDeclared = true;
		
		curMeth = Tab.insert(Obj.Meth, methodName.getI1(), currentType);
		Tab.openScope();
	}
	
	@Override
	public void visit(FormParmDecl_primitive fpPrimitive) {
		if (curMeth.getName().equals("main")) {
			report_error("Main ne sme da ima formalne parametre ", fpPrimitive);
		} else {
			Obj varObj = Tab.currentScope().findSymbol(fpPrimitive.getI2());
			if (varObj == null) {
				varObj = Tab.insert(Obj.Var, fpPrimitive.getI2(), currentType);
				varObj.setFpPos(SET_FORMAL_PAR);
				curMeth.setLevel(curMeth.getLevel() + 1);
			} else {
				report_error("Dvostruka deklaracija varijable " + fpPrimitive.getI2(), fpPrimitive);
			}			
		}
	}
	
	@Override
	public void visit(FormParmDecl_array fpArray) {
		if (curMeth.getName().equals("main")) {
			report_error("Main ne sme da ima formalne parametre ", fpArray);
		} else {
			Obj varObj = Tab.currentScope().findSymbol(fpArray.getI2());
			if (varObj == null) {		
				varObj = Tab.insert(Obj.Var, fpArray.getI2(), new Struct(Struct.Array, currentType));
				varObj.setFpPos(SET_FORMAL_PAR);
				curMeth.setLevel(curMeth.getLevel() + 1);
			} else {
				report_error("Dvostruka deklaracija varijable " + fpArray.getI2(), fpArray);
			}			
		}
	}
	
	@Override 
	public void visit(MethodDecl methodDecl) {
		Tab.chainLocalSymbols(curMeth);
		Tab.closeScope();
		curMeth = null;
	}
	
	@Override
	public void visit(Program prog) {
		Tab.chainLocalSymbols(curProg);
		Tab.closeScope();
		
		if (mainDeclared == false) {
			report_error("Nije deklarisana main metoda", prog);
		}
	}
}
