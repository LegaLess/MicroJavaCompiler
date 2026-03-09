package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class SemanticAnalyzer extends VisitorAdaptor {
	
	// Obj nodes saved from symbol table
	private Obj curProg;
	private Obj curMeth;
//	private Obj curDesignatorMeth;
	private Obj curEnumObj;
	
	// Struct nodes saved from symbol table
	private Struct curType;
	private Struct constantType;
	private final Struct boolType = Tab.find("bool").getType();
	private Struct rightEnumStruct;
	private Struct leftEnumStruct;

	
	// Other
	
	private int conValue;
	private boolean mainDeclared;
	private final int SET_FORMAL_PAR = 1;
	private ArrayList<Integer> enumFieldsValue = new ArrayList<Integer>();
	private boolean returnNeeded = false;
	private boolean returnHappend = false;
	private ArrayList<Integer> curCaseConstants = new ArrayList<Integer>();
	private boolean forConditionExists = false;
	private int insideFor = 0;
	private int insideSwitch = 0;
	private Stack<ArrayList<Struct>> recActPars = new Stack<>();
	
	// Number of global variables for CodeGenerator
	private int nVars;
	
	public int getnVars() {
		return nVars;
	}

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
			curType = Tab.noType;
		} else if (typeObj.getKind() != Obj.Type){
			report_error("Neodgovarajuci tip podatka: " + type.getI1(), type);
			curType = Tab.noType;
		} else {
			curType = typeObj.getType();
		}
		type.struct = curType;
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
			if (constantType.assignableTo(curType)) {				
				conObj = Tab.insert(Obj.Con, conDecl.getI1(), curType);
				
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
			varObj = Tab.insert(Obj.Var, varPrimitive.getI1(), curType);
		} else {
			report_error("Dvostruka deklaracija varijable " + varPrimitive.getI1(), varPrimitive);
		}
	}
	
	@Override
	public void visit(VarDecl_array varArray) {
		Obj varObj = Tab.currentScope().findSymbol(varArray.getI1());
		if (varObj == null) {		
			varObj = Tab.insert(Obj.Var, varArray.getI1(), new Struct(Struct.Array, curType));
		} else {
			report_error("Dvostruka deklaracija varijable " + varArray.getI1(), varArray);
		}
	}
	
	// Enum declaration
	@Override
	public void visit(EnumName enumName) {
		Obj enumObj = Tab.currentScope().findSymbol(enumName.getI1());
		if (enumObj == null) {	
			enumObj = Tab.insert(Obj.Type, enumName.getI1(), new Struct(Struct.Enum));
			
			curEnumObj = enumObj;
			Tab.openScope();
		} else {
			report_error("Dvostruka deklaracija enum-a " + enumName.getI1(), enumName);
		}
	}
	
	@Override
	public void visit(EnumFieldValue enumFieldValue) {
		conValue = enumFieldValue.getN1();
		if(enumFieldsValue.contains(conValue)) {
			report_error("Vrednosti polja u enum moraju biti jedinstvena", enumFieldValue);
		} else {			
			enumFieldsValue.add(conValue);
		}
	}
	
	// If no numerical constant is given,
	// give the field the value of previous field incremented by 1
	// MOZDA OVO PREBACITI U ENUMFIELDDECL PREKO INSTANCEOF
	@Override
	public void visit(EnumFieldAss_epsilon enumFieldAss_epsilon) {
		conValue = (enumFieldsValue.size() == 0) ? 0 : conValue + 1;
		
		if(enumFieldsValue.contains(conValue)) {
			report_error("Vrednosti polja u enum moraju biti jedinstvena", enumFieldAss_epsilon);
		} else {			
			enumFieldsValue.add(conValue);
		}
	}
	
	@Override
	public void visit(EnumFieldDecl enumFieldDecl) {
		Obj enumFieldObj = Tab.currentScope().findSymbol(enumFieldDecl.getI1());
		if (enumFieldObj == null) {	
			enumFieldObj = Tab.insert(Obj.Con, enumFieldDecl.getI1(), Tab.intType);
			
			enumFieldObj.setAdr(conValue);

		} else {
			report_error("Dvostruka deklaracija enum-a " + enumFieldDecl.getI1(), enumFieldDecl);
		}
	}
	
	@Override
	public void visit(EnumDecl enumDecl) {
		Tab.chainLocalSymbols(curEnumObj);
		Tab.closeScope();
		enumFieldsValue.clear();
	}
	
	// Method declaration
	@Override
	public void visit(MethodReturn_void retVoidMeth) {
		curType = Tab.noType;
	}
	
	@Override
	public void visit(MethodName methodName) {
		if (methodName.getI1().equals("main") && curType.equals(Tab.noType) ) mainDeclared = true;
		
		if(curType.getKind() != Struct.None) returnNeeded = true;
		
		curMeth = Tab.insert(Obj.Meth, methodName.getI1(), curType);
		methodName.obj = curMeth;
		Tab.openScope();
	}
	
	@Override
	public void visit(FormParmDecl_primitive fpPrimitive) {
		if (curMeth.getName().equals("main")) {
			report_error("Main ne sme da ima formalne parametre ", fpPrimitive);
		} else {
			Obj varObj = Tab.currentScope().findSymbol(fpPrimitive.getI2());
			if (varObj == null) {
				varObj = Tab.insert(Obj.Var, fpPrimitive.getI2(), curType);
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
				varObj = Tab.insert(Obj.Var, fpArray.getI2(), new Struct(Struct.Array, curType));
				varObj.setFpPos(SET_FORMAL_PAR);
				curMeth.setLevel(curMeth.getLevel() + 1);
			} else {
				report_error("Dvostruka deklaracija varijable " + fpArray.getI2(), fpArray);
			}			
		}
	}
	
	@Override 
	public void visit(MethodDecl methodDecl) {
		if(returnNeeded) {
			if(!returnHappend) report_error("Mora postojati naredba return kod non-void metoda", methodDecl);
		}
		returnNeeded = false;
		returnHappend = false;
		
		Tab.chainLocalSymbols(curMeth);
		Tab.closeScope();
		curMeth = null;
	}
	
	// Moze ovo i lepse
	// Designator
	@Override
	public void visit(DesignatorName desName) {
		if (desName.getParent() instanceof Designator_array ||
				desName.getParent() instanceof Designator_array_len) {			
			Obj arrObj = Tab.find(desName.getI1());
			if (desName.equals(Tab.noObj)) {
				report_error("Koriscenje nedefinisanog niza " + desName.getI1(), desName);
				desName.obj = Tab.noObj;
			} else if (arrObj.getKind() != Obj.Var || arrObj.getType().getKind() != Struct.Array ) {
				report_error("Pogresna promenljiva " + desName.getI1(), desName);
				desName.obj = Tab.noObj;
			}
			else {
				desName.obj = arrObj;
			}
		} else if (desName.getParent() instanceof Designator_enum) {
			Obj enumObj = Tab.find(desName.getI1());
			if (desName.equals(Tab.noObj)) {
				report_error("Koriscenje nedefinisanog enum-a " + desName.getI1(), desName);
				desName.obj = Tab.noObj;
			} else if (enumObj.getKind() != Obj.Type || enumObj.getType().getKind() != Struct.Enum ) {
				report_error("Pogresna promenljiva " + desName.getI1(), desName);
				desName.obj = Tab.noObj;
			}
			else {
				desName.obj = enumObj;
			}
		}
	}
	
	@Override
	public void visit(Designator_enum desEnum) {
		Obj enumObj = Tab.find(desEnum.getDesignatorName().getI1());
		String fieldName = desEnum.getI2();
		Obj fieldObj = null;
		
		
		if (enumObj != null) {
			Collection<Obj> enumLocalSymbols = enumObj.getLocalSymbols();
			rightEnumStruct = enumObj.getType();
			
			for (Obj enumFieldObj : enumLocalSymbols) {
				if (enumFieldObj.getName().equals(fieldName)) fieldObj = enumFieldObj;
			}
			
			if (fieldObj != null) {
				desEnum.obj = fieldObj;
			} else {				
				report_error("Nepostojece polje u datom enum", desEnum);
				desEnum.obj = Tab.noObj;
			}
			
		} else {
			report_error("Nedefinisani enum", desEnum);
			desEnum.obj = Tab.noObj;
		}
	}
	
	@Override
	public void visit(Designator_array_len desArrLen) {
		if(desArrLen.getDesignatorName().obj.getType().getKind() == Struct.Array) {
			desArrLen.obj = new Obj(Obj.Con, desArrLen.getDesignatorName().obj.getName() + " length", Tab.intType);
		} else {
			report_error("Polje length moze da se koristi samo kod array", desArrLen);
			desArrLen.obj = Tab.noObj;
		}
	}
	
	@Override
	public void visit(Designator_array desArr) {
		Obj arrObj = desArr.getDesignatorName().obj;
		if (arrObj == Tab.noObj) {
			desArr.obj = Tab.noObj;
			
			if (desArr.getExpr().struct.equals(Tab.intType)) {
				report_error("Index niza nije int ", desArr);
			}
		} else {
			desArr.obj = new Obj(Obj.Elem, arrObj.getName() + " elem", arrObj.getType().getElemType());
			report_info("Pristup elementu niza: " + arrObj.getName() + 
					" [Kind: " + arrObj.getKind() + ", " +
					" Name: " + arrObj.getName() + ", " +
					" Type: " + arrObj.getType().getKind() + ", " +
					" Adr: " + arrObj.getAdr() + ", " +
					" Level: " + arrObj.getLevel() + ", " +
					" fpPos: " + arrObj.getFpPos() + "]", desArr);
		}
	}
	
	@Override
	public void visit(Designator_ident desVar) {
		Obj varObj = Tab.find(desVar.getI1());
		if (varObj.equals(Tab.noObj)) {
			
			report_error("Koriscenje nedefinisane promenljive ili funkcije " + desVar.getI1(), desVar);
			desVar.obj = Tab.noObj;
		} else if (varObj.getKind() != Obj.Var && varObj.getKind() != Obj.Con && varObj.getKind() != Obj.Meth) {
//			if (varObj.getKind() == Obj.Meth) curDesignatorMeth = varObj;
			
			report_error("Pogresna promenljiva " + desVar.getI1(), desVar);
			desVar.obj = Tab.noObj;
		}
		else {
			desVar.obj = varObj;
			if (varObj.getType().getKind() != Struct.Enum) {
			} else {
//				desVar.obj = new Obj(Obj.Var, varObj.getName() + " field", Tab.intType);
				leftEnumStruct = varObj.getType();
			}
			
//			desVar.obj = varObj.getType().getKind() != Struct.Enum ? varObj : new Obj(Obj.Var, varObj.getName() + " field", Tab.intType);
		}
	}
	
	
	
	
	// Factor
	@Override
	public void visit(Factor_des factorDes) {
		factorDes.struct = factorDes.getDesignator().obj.getType();
		Obj symObj = factorDes.getDesignator().obj;
		
		if (symObj.getFpPos() == 1) {
			report_info("Koriscenje formalnog parametra " + symObj.getName() + " funkcije " + curMeth.getName() + 
					" [Kind: " + symObj.getKind() + ", " +
					" Name: " + symObj.getName() + ", " +
					" Type: " + symObj.getType().getKind() + ", " +
					" Adr: " + symObj.getAdr() + ", " +
					" Level: " + symObj.getLevel() + ", " +
					" fpPos: " + symObj.getFpPos() + "]", factorDes);
		} else if (symObj.getKind() == Obj.Var && symObj.getLevel() == 0) {
			report_info("Pristup globalnoj promenljivi " + symObj.getName() + 
					" [Kind: " + symObj.getKind() + ", " +
					" Name: " + symObj.getName() + ", " +
					" Type: " + symObj.getType().getKind() + ", " +
					" Adr: " + symObj.getAdr() + ", " +
					" Level: " + symObj.getLevel() + ", " +
					" fpPos: " + symObj.getFpPos() + "]", factorDes);
		} else if (symObj.getKind() == Obj.Var && symObj.getLevel() == 1) {
			report_info("Pristup lokalnoj promenljivi " + symObj.getName() + 
					" [Kind: " + symObj.getKind() + ", " +
					" Name: " + symObj.getName() + ", " +
					" Type: " + symObj.getType().getKind() + ", " +
					" Adr: " + symObj.getAdr() + ", " +
					" Level: " + symObj.getLevel() + ", " +
					" fpPos: " + symObj.getFpPos() + "]", factorDes);
		} else if (symObj.getKind() == Obj.Var) {
			report_info("Pristup simbolickoj konstanti " + symObj.getName() + 
					" [Kind: " + symObj.getKind() + ", " +
					" Name: " + symObj.getName() + ", " +
					" Type: " + symObj.getType().getKind() + ", " +
					" Adr: " + symObj.getAdr() + ", " +
					" Level: " + symObj.getLevel() + ", " +
					" fpPos: " + symObj.getFpPos() + "]", factorDes);
		}
	}
	
	@Override
	public void visit(Factor_call factorCall) {
		if(factorCall.getDesignator().obj.getKind() != Obj.Meth) {
			report_error("Pogresan poziv metode", factorCall);
			factorCall.struct = Tab.noType;
		} else {
			factorCall.struct = factorCall.getDesignator().obj.getType();
			
			if (factorCall.getDesignator().obj.getKind() == Obj.Meth) {
				ArrayList<Struct> fpList = new ArrayList<Struct>();
				
				for (Obj localObj : factorCall.getDesignator().obj.getLocalSymbols()) {
					if (localObj.getKind() == Obj.Var && localObj.getFpPos() == 1 ||
							localObj.getKind() == Obj.Var && localObj.getFpPos() == 0 && (
									factorCall.getDesignator().obj.getName() == "chr" || 
									factorCall.getDesignator().obj.getName() == "ord" ||
									factorCall.getDesignator().obj.getName() == "len")) {
						fpList.add(localObj.getType());
					}
				}
				
				if (fpList.size() == recActPars.peek().size()) {
					for(int i = 0; i < fpList.size(); i++) {
						Struct fpStruct = fpList.get(i);
						Struct apStruct = recActPars.peek().get(i);
						
						if (!apStruct.assignableTo(fpStruct)) report_error("[Factor_call] Pogresan tip argumenta funkcije " + 
								factorCall.getDesignator().obj.getName(), factorCall);
					}
					
					Obj symObj = factorCall.getDesignator().obj;
					report_info("Poziv globalne funkcije " + symObj.getName() + 
							" [Kind: " + symObj.getKind() + ", " +
							" Name: " + symObj.getName() + ", " +
							" Type: " + symObj.getType().getKind() + ", " +
							" Adr: " + symObj.getAdr() + ", " +
							" Level: " + symObj.getLevel() + ", " +
							" fpPos: " + symObj.getFpPos() + "]", factorCall);
				} else {
					report_error("[Factor_call] Pogresan broj parametra u pozivu funkcije " + 
								factorCall.getDesignator().obj.getName(), factorCall);
				}
			} else {
				report_error("[Factor_call] Pogresan poziv metode ", factorCall);
			}
			
			recActPars.pop();
		}
	}
	
	@Override
	public void visit(Factor_new_array factorNewArray) {
		if(factorNewArray.getExpr().struct.equals(Tab.intType)) {
			factorNewArray.struct = new Struct(Struct.Array, curType);
		} else {
			report_error("Broj elemenata niza nije int", factorNewArray);
			factorNewArray.struct = Tab.noType;
		}
	}
	
	@Override
	public void visit(Factor_expr factorExpr) {
		factorExpr.struct = factorExpr.getExpr().struct;
	}
	
	@Override
	public void visit(Factor_num factNum) {
		factNum.struct = Tab.intType;
	}
	
	@Override
	public void visit(Factor_char factChar) {
		factChar.struct = Tab.charType;
	}
	
	@Override
	public void visit(Factor_bool factBool) {
		factBool.struct = boolType;
	}
	
	@Override
	public void visit(Factor fact) {
		if (fact.getUnaryMinus() instanceof UnaryMinus_yes) {
			if(fact.getFactors().struct.equals(Tab.intType)) {
				fact.struct = Tab.intType;
			} else {
				fact.struct = Tab.noType;
				report_error("Negiranje radi samo za int", fact);
			}
		} else {
			fact.struct = fact.getFactors().struct;
		}
	}
	
	// Mulop
	@Override
	public void visit(MulopRec_factor mulopRecFactor) {
		mulopRecFactor.struct = mulopRecFactor.getFactor().struct;
	}
	
	@Override
	public void visit(MulopRec_rec mulopRec) {
		if (mulopRec.getMulopRec().struct.equals(Tab.intType) &&
				mulopRec.getFactor().struct.equals(Tab.intType) || 
				(mulopRec.getMulopRec().struct.getKind() == Struct.Enum &&
						mulopRec.getFactor().struct.equals(Tab.intType)) ||
				(mulopRec.getMulopRec().struct.equals(Tab.intType) &&
						mulopRec.getFactor().struct.getKind() == Struct.Enum)) {
			mulopRec.struct = Tab.intType;
		} else {
			report_error("[MulopRec_rec] Nisu svi faktori u izrazu tipa int", mulopRec);
			mulopRec.struct = Tab.noType;
		}
	}
	
	//Addop
	@Override
	public void visit(AddopRec_term addopRecTerm) {
		addopRecTerm.struct = addopRecTerm.getTerm().struct;
	}
	
	@Override
	public void visit(AddopRec_rec addopRec) {
		if (addopRec.getAddopRec().struct.equals(Tab.intType) &&
			addopRec.getTerm().struct.equals(Tab.intType) || 
			(addopRec.getAddopRec().struct.getKind() == Struct.Enum &&
					addopRec.getTerm().struct.equals(Tab.intType)) ||
			(addopRec.getAddopRec().struct.equals(Tab.intType) &&
					addopRec.getTerm().struct.getKind() == Struct.Enum)) {
			addopRec.struct = Tab.intType;
		} else {
			report_error("[AddopRec_rec] Nisu svi faktori u izrazu tipa int", addopRec);
			addopRec.struct = Tab.noType;
		}
	}
	
	// Term
	@Override
	public void visit(Term term) {
		term.struct = term.getMulopRec().struct;
	}
	
	// Expr
	@Override
	public void visit(NonTernaryExpr nonTExpr) {
		nonTExpr.struct = nonTExpr.getAddopRec().struct;
	}
	
	@Override
	public void visit(Expr_nonternary exprNonT) {
		exprNonT.struct = exprNonT.getNonTernaryExpr().struct;
	}
	
	@Override
	public void visit(Expr_ternary exprT) {
		if(exprT.getExpr().struct.equals(exprT.getExpr1().struct)) {
			exprT.struct = exprT.getExpr().struct;
		} else {
			report_error("Izrazi unutar ternarnog operatora moraju biti istog tipa", exprT);
			exprT.struct = Tab.noType;
		}
	}
	
	// Designator statement
	// Treba proveriti u runtime da li u dati enum moze da se dodeli vrednost koja je u enum
	@Override
	public void visit(DesignatorStatement_ass desStAss) {
		Struct left = desStAss.getDesignator().obj.getType();
		Struct right = desStAss.getExpr().struct;
		
		if (leftEnumStruct == rightEnumStruct) {			
			if ((desStAss.getDesignator().obj.getKind() == Obj.Var ||
					desStAss.getDesignator().obj.getKind() == Obj.Elem) &&
					left != null && right != null) {
				
				if (!right.assignableTo(left) &&
						!(left.getKind() == Struct.Enum && right.getKind() == Struct.Int)) {
					report_error("Dodela nije moguca ne kompatibilni tipovi", desStAss);
				}
			} else {
				report_error("Dodela nije moguca, leva strana nije promenljiva ili element niza", desStAss);
			}
		} else {
			report_error("Nemoguca dodela iz razlicitih enum-a", desStAss);
		}
		
	}
	
	@Override
	public void visit(DesignatorStatement_inc desStInc) {
		if (desStInc.getDesignator().obj.getKind() == Obj.Var || 
			desStInc.getDesignator().obj.getKind() == Obj.Elem) {
			
			if (!desStInc.getDesignator().obj.getType().equals(Tab.intType)) {
				report_error("[DesignatorStatement_inc] Promenljiva nije tipa int", desStInc);
			}
		} else {
			report_error("Inkrement nedozvoljen", desStInc);
		}
	}
	
	@Override
	public void visit(DesignatorStatement_dec desStDec) {
		if (desStDec.getDesignator().obj.getKind() == Obj.Var || 
				desStDec.getDesignator().obj.getKind() == Obj.Elem) {
			
			if (!desStDec.getDesignator().obj.getType().equals(Tab.intType)) {
				report_error("[DesignatorStatement_dec] Promenljiva nije tipa int", desStDec);
			}
		} else {
			report_error("Dekrement nedozvoljen", desStDec);
		}
	}
	
	@Override
	public void visit(NewActParList_epsilon newAPL) {
		recActPars.add(new ArrayList<Struct>());
	}
	
	@Override
	public void visit(ActPar actPar) {
		recActPars.peek().add(actPar.getExpr().struct);
	}
	
	@Override
	public void visit(ActPars_newactparlist eps) {
		recActPars.add(new ArrayList<Struct>());
	}
	
	@Override
	public void visit(DesignatorStatement_call desStCall) {
		if (desStCall.getDesignator().obj.getKind() == Obj.Meth) {
			ArrayList<Struct> fpList = new ArrayList<Struct>();
			
			for (Obj localObj : desStCall.getDesignator().obj.getLocalSymbols()) {
				if (localObj.getKind() == Obj.Var && localObj.getFpPos() == 1 ||
						localObj.getKind() == Obj.Var && localObj.getFpPos() == 0 && (
								desStCall.getDesignator().obj.getName() == "chr" || 
								desStCall.getDesignator().obj.getName() == "ord" ||
								desStCall.getDesignator().obj.getName() == "len")) {
					fpList.add(localObj.getType());
				}
			}
			
			if (fpList.size() == recActPars.peek().size()) {
				for(int i = 0; i < fpList.size(); i++) {
					Struct fpStruct = fpList.get(i);
					Struct apStruct = recActPars.peek().get(i);
					
					if (!apStruct.assignableTo(fpStruct)) report_error("[DesignatorStatement_call] Pogresan tip argumenta funkcije " + 
																	desStCall.getDesignator().obj.getName(), desStCall);
				}
				
				Obj symObj = desStCall.getDesignator().obj;
				
				report_info("Poziv globalne funkcije " + symObj.getName() + 
						" [Kind: " + symObj.getKind() + ", " +
						" Name: " + symObj.getName() + ", " +
						" Type: " + symObj.getType().getKind() + ", " +
						" Adr: " + symObj.getAdr() + ", " +
						" Level: " + symObj.getLevel() + ", " +
						" fpPos: " + symObj.getFpPos() + "]", desStCall);
			} else {
				report_error("[DesignatorStatement_call] Pogresan broj parametra u pozivu funkcije " + 
								desStCall.getDesignator().obj.getName(), desStCall);
			}
		} else {
			report_error("[DesignatorStatement_call] Pogresan poziv metode " + 
						desStCall.getDesignator().obj.getName(), desStCall);
		}
		
		recActPars.pop();
	}
	
	// Condition, CondTerm, CondFact
	@Override
	public void visit(CondFact_single condFactSingle) {
		if (condFactSingle.getNonTernaryExpr().struct.equals(boolType)) {
			condFactSingle.struct = boolType;
		} else {
			condFactSingle.struct = Tab.noType;
			report_error("Izraz nije tipa bool", condFactSingle);
		}
	}
	
	@Override
	public void visit(CondFact_two condFactTwo) {
		Struct left = condFactTwo.getNonTernaryExpr().struct;
		Struct right = condFactTwo.getNonTernaryExpr1().struct;
		
		condFactTwo.struct = boolType;
		if (left.compatibleWith(right)) {
			
			if (left.isRefType() && right.isRefType()) {
				
				if (!(condFactTwo.getRelop() instanceof Relop_eq) &&
					!(condFactTwo.getRelop() instanceof Relop_neq)) {
					condFactTwo.struct = Tab.noType;
					report_error("Pogresno pordjenje za tipove class ili array", condFactTwo);
				}
			}
		} else {
			condFactTwo.struct = Tab.noType;
			report_error("Izrazi nisu uporedivi", condFactTwo);			
		}
	}
	
	@Override
	public void visit(CondFactRec_rec condFactRec) {
		Struct left = condFactRec.getCondFactRec().struct;
		Struct right = condFactRec.getCondFact().struct;
		if (left.equals(boolType) && right.equals(boolType)) {
			condFactRec.struct = boolType;
		} else {
			condFactRec.struct = Tab.noType;
		}
	}
	
	@Override
	public void visit(CondFactRec_condfact condFactFact) {
		condFactFact.struct = condFactFact.getCondFact().struct;
	}
	
	@Override
	public void visit(CondTermRec_rec condTermRec) {
		Struct left = condTermRec.getCondTermRec().struct;
		Struct right = condTermRec.getCondTerm().struct;
		if (left.equals(boolType) && right.equals(boolType)) {
			condTermRec.struct = boolType;
		} else {
			condTermRec.struct = Tab.noType;
		}
	}
	
	@Override
	public void visit(CondTerm condTerm) {
		condTerm.struct = condTerm.getCondFactRec().struct;
	}
	
	@Override
	public void visit(CondTermRec_condterm condTermTerm) {
		condTermTerm.struct = condTermTerm.getCondTerm().struct;
	}
	
	@Override
	public void visit(Condition cond) {
		cond.struct = cond.getCondTermRec().struct;
	}
	
	// Statement
	@Override
	public void visit(Statement_if stmtIf) {
		if (!stmtIf.getCondition().struct.equals(boolType)) {
			report_error("Uslov unutar if nije bool", stmtIf);
		}
	}
	
	@Override
	public void visit(Statement_break stmtBreak) {
		if (insideFor == 0 && insideSwitch == 0) {
			report_error("Break moze da se koristi samo u for i switch", stmtBreak);
		}
	}
	
	@Override
	public void visit(Statement_continue stmtContinue) {
		if (insideFor == 0) {
			report_error("continue moze da se koristi samo u for", stmtContinue);
		}
	}
	
	// RETURN
	
	@Override
	public void visit(ExprRet_yes exprRet) {
		exprRet.struct = exprRet.getExpr().struct;
	}
	
	@Override
	public void visit(Statement_return stmtRet) {
		returnHappend = true;
		
		if (stmtRet.getExprRet() instanceof ExprRet_yes) {
			if(curMeth.getType().getKind() != stmtRet.getExprRet().struct.getKind()) {
				report_error("Pogresan tip u pozivu return", stmtRet);
			}
		} else {
			if(curMeth.getType().getKind() != Struct.None) {
				report_error("Metoda nije void", stmtRet);
			}
		}
	}
	
	@Override
	public void visit(Statement_read stmtRead) {
		Struct desType = stmtRead.getDesignator().obj.getType();
		if(stmtRead.getDesignator().obj.getKind() == Obj.Var || 
				stmtRead.getDesignator().obj.getKind() == Obj.Elem) {
			
			if(!desType.equals(Tab.intType) &&
					!desType.equals(Tab.charType) &&
					!desType.equals(boolType)) {
				report_error("Pogresan tip parametra funkcije read", stmtRead);
			}
		} else {
			report_error("Parametar funkcije read pogresan", stmtRead);
		}
	}
	
	@Override
	public void visit(Statement_print stmtPrint) {
		if(!stmtPrint.getExpr().struct.equals(Tab.intType) &&
				!stmtPrint.getExpr().struct.equals(Tab.charType) &&
				!stmtPrint.getExpr().struct.equals(boolType) &&
				!(stmtPrint.getExpr().struct.getKind() == Struct.Enum)) {
			report_error("Pogresan tip parametra funkcije print", stmtPrint);
		}
	}
	
	// CASE
	@Override
	public void visit(CaseDeclRec_yes caseDeclYes) {
		insideSwitch++;
	}
	
	@Override
	public void visit(CaseDeclRec_epsilon caseDeclNo) {
		insideSwitch++;
	}
	
	@Override
	public void visit(CaseNum casenum) {
		if (!curCaseConstants.contains(casenum.getN1())) {			
			curCaseConstants.add(casenum.getN1());
		} else {
			report_error("Case grana sa tom int konstantom vec postoji", casenum);
		}
	}
	
	@Override
	public void visit(Statement_switch stmtSwitch) {
		if (stmtSwitch.getExpr().struct.getKind() != Struct.Int) {			
			report_error("Izraz unutar switch-a mora biti int", stmtSwitch);
		}
		
		insideSwitch--;
	}
	
	// FOR
	
	@Override
	public void visit(ForCondition_yes forCondYes) {
		forCondYes.struct = forCondYes.getCondition().struct;
		insideFor++;
		forConditionExists = true;
	}
	
	// Ne svidja mi se ovo bas mozda bi trebalo popraviti
	@Override
	public void visit(ForCondition_epsilon forCondNo) {
		insideFor++;
		forConditionExists = false;
	}
	
	@Override
	public void visit(Statement_for stmtFor) {
		if (forConditionExists) {			
			if (!stmtFor.getForCondition().struct.equals(boolType)) {
				report_error("Uslov unutar for-a mora biti bool", stmtFor);
			}
		}
		
		insideFor--;
	}
	
	@Override
	public void visit(Program prog) {
		nVars = Tab.currentScope.getnVars();
		Tab.chainLocalSymbols(curProg);
		Tab.closeScope();
		
		if (mainDeclared == false) {
			report_error("Nije deklarisana main metoda", prog);
		}
	}
}
