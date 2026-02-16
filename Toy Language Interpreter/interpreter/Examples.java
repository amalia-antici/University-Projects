package interpreter;
import model.expression.ArithExp;
import model.expression.ConstantValue;
import model.expression.VariableExp;
import model.type.IntType;
import model.statement.*;
import model.type.*;
import model.values.*;
import model.expression.*;

public class Examples {
    public static Stmt example1()
    {
        //int v; v=2; x=v+5; Print(x);
        return new CompStmt(
                new VarDecl("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ConstantValue(new IntValue(2))),
                        new CompStmt(
                                new VarDecl("x", new IntType()),
                                new CompStmt(
                                        new AssignStmt("x", new ArithExp(
                                                new VariableExp("v"),
                                                new ConstantValue(new IntValue(5)),
                                                ArithExp.Operator.ADD)
                                                    ),
                                        new PrintStmt(new VariableExp("x"))
                                            )
                                    )
                            )
                            );
    }

    public static Stmt example2()
    {
        //bool x; x=true; int y; if (x) then y=1, else y=2; Print(y)

//        return new CompStmt( new VarDecl("x", new BoolType()),
//                new CompStmt(
//                        new AssignStmt("x", new ConstantValue(new BoolValue(true))),
//                        new CompStmt(
//                                new VarDecl("y", new IntType()),
//                                new CompStmt(
//                                        new IfStmt(
//                                                new VariableExp("x"),
//                                                new AssignStmt("y", new ConstantValue(new IntValue(1))),
//                                                new AssignStmt("y", new ConstantValue(new IntValue(2)))
//                                        ),
//                                        new PrintStmt(new VariableExp("y"))
//                                )
//                        )
//                )
//        );
        //int x; x=5; int y; if (x) then y=1 else y=2 print(y)
        return new CompStmt( new VarDecl("x", new IntType()),
                new CompStmt(
                        new AssignStmt("x", new ConstantValue(new IntValue(5))),
                        new CompStmt(
                                new VarDecl("y", new IntType()),
                                new CompStmt(
                                        new IfStmt(
                                                new VariableExp("x"),
                                                new AssignStmt("y", new ConstantValue(new IntValue(1))),
                                                new AssignStmt("y", new ConstantValue(new IntValue(2)))
                                        ),
                                        new PrintStmt(new VariableExp("y"))
                                )
                        )
                )
        );
    }

    public static Stmt example3()
    {
        //bool a; bool b; a=true; b=false; bool c; c=a||b; print(c);
        return new CompStmt(new VarDecl("a",new BoolType()),
                            new CompStmt(new VarDecl("b", new BoolType()),
                                    new CompStmt(new AssignStmt("a", new ConstantValue(new BoolValue(true))),
                                                 new CompStmt(new AssignStmt("b", new ConstantValue(new BoolValue(false))),
                                                         new CompStmt(new VarDecl("c", new BoolType()),
                                                                 new CompStmt(new AssignStmt("c", new LogicExp(new VariableExp("a"),new VariableExp("b"),LogicExp.Operator.OR )),
                                                                         new PrintStmt(new VariableExp("c"))
                                                                                )
                                                                 )
                                                         )
                                            )
                                        )

                            );
    }

    public static Stmt example4()
    {
        //( ( varf->String ) | ( varf=src\files\test.in | ( openRFile ( varf ) | ( ( varc->Int ) | ( readFile (varf, varc ) | ( print( varc ) | ( readFile (varf, varc ) | ( print( varc ) | closeRFile ( varf ) ) ) ) ) ) ) ) )
        return new CompStmt(
            new VarDecl("varf", new StringType()),
            new CompStmt(
                    new AssignStmt("varf", new ConstantValue(new StringValue("src\\files\\test.in"))),
                    new CompStmt(
                            new openRFile(new VariableExp("varf")),
                            new CompStmt(
                                    new VarDecl("varc", new IntType()),
                                    new CompStmt(
                                            new readFile(new VariableExp("varf"), "varc"),
                                            new CompStmt(
                                                    new PrintStmt(new VariableExp("varc")),
                                                    new CompStmt(
                                                            new readFile(new VariableExp("varf"), "varc"),
                                                            new CompStmt(
                                                                    new PrintStmt(new VariableExp("varc")),
                                                                    new closeRFile(new VariableExp("varf"))
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            )
    );
    }

    public static Stmt example5()
    {
//        //int a; a=3+6; int b; b=10; string result; if (b==a) then result="yes!" else result="no!; print(result)
//        return new CompStmt(
//                new VarDecl("a", new IntType()),
//                new CompStmt(
//                        new AssignStmt("a", new ArithExp(
//                                new ConstantValue(new IntValue(3)),
//                                new ConstantValue(new IntValue(6)),
//                                ArithExp.Operator.ADD)),
//                        new CompStmt(
//                                new VarDecl("b", new IntType()),
//                                new CompStmt(
//                                        new AssignStmt("b", new ConstantValue(new IntValue(10))),
//                                        new CompStmt(
//                                                new VarDecl("result", new StringType()),
//                                                new CompStmt(
//                                                        new IfStmt(
//                                                                new RelExp(
//                                                                        new VariableExp("b"),
//                                                                        new VariableExp("a"),
//                                                                        RelExp.Operator.EQUAL),
//                                                                new AssignStmt("result", new ConstantValue(new StringValue("yes!"))),
//                                                                new AssignStmt("result", new ConstantValue(new StringValue("no!")))
//                                                        ),
//                                                        new PrintStmt(new VariableExp("result"))
//                                                )
//                                        )
//                                )
//                        )
//                )
//        );

        //string a; a="hei"; int b; b=10; string result; if (b==a) then result="yes!" else result="no!; print(result)
        return new CompStmt(
                new VarDecl("a", new StringType()),
                new CompStmt(
                        new AssignStmt("a", new ConstantValue(new StringValue("hei"))),
                        new CompStmt(
                                new VarDecl("b", new IntType()),
                                new CompStmt(
                                        new AssignStmt("b", new ConstantValue(new IntValue(10))),
                                        new CompStmt(
                                                new VarDecl("result", new StringType()),
                                                new CompStmt(
                                                        new IfStmt(
                                                                new RelExp(
                                                                        new VariableExp("b"),
                                                                        new VariableExp("a"),
                                                                        RelExp.Operator.EQUAL),
                                                                new AssignStmt("result", new ConstantValue(new StringValue("yes!"))),
                                                                new AssignStmt("result", new ConstantValue(new StringValue("no!")))
                                                        ),
                                                        new PrintStmt(new VariableExp("result"))
                                                )
                                        )
                                )
                        )
                )
        );

    }
    public static Stmt example1WithHeap()
    {
        //Ref int v; new(v,2); Ref int x; new(x,5+2); Print(rH(x));
        return new CompStmt(new VarDecl("v", new RefType(new IntType())),
                new CompStmt(new NewStmt("v", new ConstantValue(new IntValue(2))),
                        new CompStmt(new VarDecl("x", new RefType(new IntType())),
                                new CompStmt(new NewStmt("x", new ArithExp(new ConstantValue(new IntValue(5)),
                                                                                    new ConstantValue(new IntValue(2)),
                                                                                            ArithExp.Operator.ADD)),
                                    new PrintStmt(new ReadHeapExpr(new VariableExp("x"))))

                                )
                                )
                        );
    }
    public static Stmt example2WithHeap()
    {
        //Ref int v;new(v,20);Ref Ref int a; new(a,v); new(v,30);print(rH(rH(a)))

        return new CompStmt(
                new VarDecl("v", new RefType(new IntType())),
                new CompStmt(new NewStmt("v", new ConstantValue(new IntValue(20))),
                             new CompStmt(new VarDecl("a",new RefType(new RefType(new IntType()))),
                                          new CompStmt(new NewStmt("a",new VariableExp("v")),
                                                        new CompStmt(new NewStmt("v", new ConstantValue(new IntValue(30))),
                                                                     new PrintStmt(new ReadHeapExpr(new ReadHeapExpr(new VariableExp("a"))))
                                                    )
                                            )
                                )
                        )
        );
    }
    public static Stmt example3WithHeap()
    {
        //Ref string a; new(a,"hello");Ref string b; new(b,"hola"); new(a,"bonjour");print(a);print(b);
//        return new CompStmt(new VarDecl("a", new RefType(new StringType())),
//                            new CompStmt(new NewStmt("a", new ConstantValue(new StringValue("hello"))),
//                                         new CompStmt(new VarDecl("b", new RefType(new StringType())),
//                                                       new CompStmt(new NewStmt("b", new ConstantValue(new StringValue("hola"))),
//                                                                    new CompStmt(new NewStmt("a", new ConstantValue(new StringValue("bonjour"))),
//                                                                                 new CompStmt(new PrintStmt(new VariableExp("a")),
//                                                                                              new PrintStmt(new VariableExp("b"))
//                                                                                         )
//                                                                            )
//                                                       )
//
//
//                                                 )
//                                    )
//
//        );


        //Ref string a; new(a,"hello");Ref string b; new(b,2); new(a,"bonjour");print(a);print(b);
        return new CompStmt(new VarDecl("a", new RefType(new StringType())),
                new CompStmt(new NewStmt("a", new ConstantValue(new StringValue("hello"))),
                        new CompStmt(new VarDecl("b", new RefType(new StringType())),
                                new CompStmt(new NewStmt("b", new ConstantValue(new IntValue(2))),
                                        new CompStmt(new NewStmt("a", new ConstantValue(new StringValue("bonjour"))),
                                                new CompStmt(new PrintStmt(new VariableExp("a")),
                                                        new PrintStmt(new VariableExp("b"))
                                                )
                                        )
                                )


                        )
                )

        );
    }
    public static Stmt example4WithHeap()
    {
        //Ref int v; new(v,3); while(rH(v)>0) writeHeap(v,rH(v)-1); print(rH(v))
        return new CompStmt(new VarDecl("v", new RefType(new IntType())),
                            new CompStmt(new NewStmt("v", new ConstantValue(new IntValue(3))),
                                         new CompStmt(new WhileStmt(new RelExp(
                                                                        new ReadHeapExpr(new VariableExp("v")),
                                                                        new ConstantValue(new IntValue(0)),
                                                                        RelExp.Operator.BIGGER),
                                        new WriteHeapStmt("v", new ArithExp(
                                                        new ReadHeapExpr(new VariableExp("v")),
                                                        new ConstantValue(new IntValue(1)),
                                                        ArithExp.Operator.SUBTRACT)
                                        )),
                                new PrintStmt(new ReadHeapExpr(new VariableExp("v")))
                        )
                )
        );
    }

    public static Stmt example1WithFork()
    {
        //int v; Ref int a; v=10; new(a,22)
        //fork(wH(a,30);v=32;print(v); print(rH(a)));
        //print(v);print(rH(a))

//        return new CompStmt(new VarDecl("v", new IntType()),
//                            new CompStmt(new VarDecl("a", new RefType(new IntType())),
//                                        new CompStmt(new AssignStmt("v", new ConstantValue(new IntValue(10))),
//                                                     new CompStmt(new NewStmt("a", new ConstantValue(new IntValue(22))),
//                                                                  new CompStmt(new ForkStmt(new CompStmt(new WriteHeapStmt("a", new ConstantValue(new IntValue(30))),
//                                                                                                         new CompStmt(new AssignStmt("v", new ConstantValue(new IntValue(32))),
//                                                                                                                      new CompStmt(new PrintStmt(new VariableExp("v")),
//                                                                                                                                    new PrintStmt(new ReadHeapExpr(new VariableExp("a")))
//                                                                                                                                    )
//                                                                                                                     )
//                                                                                                        )
//                                                                                            ),
//
//                                                                        new CompStmt(new PrintStmt(new VariableExp("v")),
//                                                                                    new PrintStmt(new ReadHeapExpr(new VariableExp("a")))
//                                                                                    )
//                                                                            )
//                                                                 )
//                                                    )
//                                        )
//                            );


        //int v; int a; v=10; new(a,22)
        //fork(wH(a,30);v=32;print(v); print(rH(a)));
        //print(v);print(rH(a))

        //a of type int instead of type ref int
        return new CompStmt(new VarDecl("v", new IntType()),
                new CompStmt(new VarDecl("a", new IntType()),
                        new CompStmt(new AssignStmt("v", new ConstantValue(new IntValue(10))),
                                new CompStmt(new NewStmt("a", new ConstantValue(new IntValue(22))),
                                        new CompStmt(new ForkStmt(new CompStmt(new WriteHeapStmt("a", new ConstantValue(new IntValue(30))),
                                                new CompStmt(new AssignStmt("v", new ConstantValue(new IntValue(32))),
                                                        new CompStmt(new PrintStmt(new VariableExp("v")),
                                                                new PrintStmt(new ReadHeapExpr(new VariableExp("a")))
                                                        )
                                                )
                                        )
                                        ),

                                                new CompStmt(new PrintStmt(new VariableExp("v")),
                                                        new PrintStmt(new ReadHeapExpr(new VariableExp("a")))
                                                )
                                        )
                                )
                        )
                )
        );
    }

    public static Stmt example2WithFork()
    {
        // int x; Ref int b;
        //x=5; new(b, 15);
        //fork(wH(b, 20); x=99; print(x); print(rH(b)));
        //print(x); print(rH(b));
        return new CompStmt(new VarDecl("x", new IntType()),
                            new CompStmt(new VarDecl("b", new RefType(new IntType())),
                                         new CompStmt(new AssignStmt("x", new ConstantValue(new IntValue(5))),
                                                      new CompStmt(new NewStmt("b", new ConstantValue(new IntValue(15))),
                                                                    new CompStmt(new ForkStmt(new CompStmt(new WriteHeapStmt("b", new ConstantValue(new IntValue(20))),
                                                                                                            new CompStmt(new AssignStmt("x",  new ConstantValue(new IntValue(99))),
                                                                                                                        new CompStmt(new PrintStmt(new VariableExp("x")),
                                                                                                                                    new PrintStmt(new ReadHeapExpr(new VariableExp("b")))
                                                                                                                                    )
                                                                                                                        )

                                                                                                            )
                                                                                                ),
                                                                                new CompStmt(new PrintStmt(new VariableExp("x")),
                                                                                             new PrintStmt(new ReadHeapExpr(new VariableExp("b"))))

                                                                    )

                                                      )

                                         )
                            )
        );
    }
    public static Stmt example1WithTypecheck()
    {
        //int v; v=true; print(v);
        return new CompStmt(new VarDecl("v", new IntType()),
                        new CompStmt(new AssignStmt("v", new ConstantValue(new BoolValue(true))),
                                    new PrintStmt(new VariableExp("v"))

                        )
        );
    }

    public static Stmt example2WithTypecheck()
    {
        // string f; f = "test.in";int i; i = 1; while (i > 0) openRFile(i);

        return new CompStmt(new VarDecl("f", new StringType()),
                            new CompStmt(new AssignStmt("f", new ConstantValue(new StringValue("test.in"))),
                                        new CompStmt(new VarDecl("i", new IntType()),
                                                     new CompStmt(new AssignStmt("i", new ConstantValue(new IntValue(1))),
                                                                    new WhileStmt(new RelExp( new VariableExp("i"),
                                                                                                new ConstantValue(new IntValue(0)),
                                                                                                    RelExp.Operator.BIGGER
                                                                                             ),
                                                                new openRFile(new VariableExp("i"))
                                                )
                                        )
                                )
                        )
                );
    }
    public static Stmt exampleSwitch()
    {
        //int a; int b; int c;
        //a=1;b=2;c=5;
        //(switch(a*10)
        // (case (b*c) : print(a);print(b))
        // (case (10) : print(100);print(200))
        // (default : print(300)));
        //print(300)
        return new CompStmt(new VarDecl("a", new IntType()),
                            new CompStmt(new VarDecl("b", new IntType()),
                                        new CompStmt(new VarDecl("c", new IntType()),
                                                    new CompStmt(new AssignStmt("a", new ConstantValue(new IntValue(1))),
                                                                new CompStmt(new AssignStmt("b", new ConstantValue(new IntValue(2))),
                                                                            new CompStmt(new AssignStmt("c", new ConstantValue(new IntValue(5))),
                                                                                         new CompStmt(new SwitchStmt(new ArithExp(new VariableExp("a"), new ConstantValue(new IntValue(10)), ArithExp.Operator.MULTIPLY),
                                                                                                                    new ArithExp(new VariableExp("b"), new VariableExp("c"), ArithExp.Operator.MULTIPLY),
                                                                                                                    new ConstantValue(new IntValue(10)),
                                                                                                                    new CompStmt(new PrintStmt(new VariableExp("a")), new PrintStmt(new VariableExp("b"))),
                                                                                                                    new CompStmt(new PrintStmt(new ConstantValue(new IntValue(10))), new PrintStmt(new ConstantValue(new IntValue(200)))),
                                                                                                                    new PrintStmt(new ConstantValue(new IntValue(300)))
                                                                                                 ), new PrintStmt(new ConstantValue(new IntValue(300))))
                                                                                    )
                                                                        )
                                                            )
                                                )
                                    )
                );
    }

}
