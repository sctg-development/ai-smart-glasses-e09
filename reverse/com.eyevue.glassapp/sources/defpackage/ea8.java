package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJsonTreeReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonTreeReader.kt\nkotlinx/serialization/json/internal/JsonTreeReader\n+ 2 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n*L\n1#1,121:1\n27#1,25:122\n27#1,25:147\n513#2,3:172\n*S KotlinDebug\n*F\n+ 1 JsonTreeReader.kt\nkotlinx/serialization/json/internal/JsonTreeReader\n*L\n19#1:122,25\n24#1:147,25\n64#1:172,3\n*E\n"})
public final class ea8 {

    @dza
    public final f2 a;
    public final boolean b;
    public final boolean c;
    public int d;

    @si3(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", i = {}, l = {BuiltinOperator.MATRIX_SET_DIAG}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends jpd implements an6<pk3<u1h, a88>, u1h, uy2<? super a88>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public a(uy2<? super a> uy2Var) {
            super(3, uy2Var);
        }

        @Override // defpackage.an6
        public final Object invoke(pk3<u1h, a88> pk3Var, u1h u1hVar, uy2<? super a88> uy2Var) {
            a aVar = ea8.this.new a(uy2Var);
            aVar.b = pk3Var;
            return aVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                pk3 pk3Var = (pk3) this.b;
                byte bPeekNextToken = ea8.this.a.peekNextToken();
                if (bPeekNextToken == 1) {
                    return ea8.this.readValue(true);
                }
                if (bPeekNextToken == 0) {
                    return ea8.this.readValue(false);
                }
                if (bPeekNextToken != 6) {
                    if (bPeekNextToken == 8) {
                        return ea8.this.readArray();
                    }
                    f2.fail$default(ea8.this.a, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new bg8();
                }
                ea8 ea8Var = ea8.this;
                this.a = 1;
                obj = ea8Var.readObject(pk3Var, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return (a88) obj;
        }
    }

    @si3(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", i = {0, 0, 0, 0}, l = {24}, m = "readObject", n = {"$this$readObject", "this_$iv", "result$iv", "key$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int m;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return ea8.this.readObject(null, this);
        }
    }

    public ea8(@dza p78 p78Var, @dza f2 f2Var) {
        t08.checkNotNullParameter(p78Var, "configuration");
        t08.checkNotNullParameter(f2Var, "lexer");
        this.a = f2Var;
        this.b = p78Var.isLenient();
        this.c = p78Var.getAllowTrailingComma();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a88 readArray() {
        byte bConsumeNextToken = this.a.consumeNextToken();
        if (this.a.peekNextToken() == 4) {
            f2.fail$default(this.a, "Unexpected leading comma", 0, null, 6, null);
            throw new bg8();
        }
        ArrayList arrayList = new ArrayList();
        while (this.a.canConsumeValue()) {
            arrayList.add(read());
            bConsumeNextToken = this.a.consumeNextToken();
            if (bConsumeNextToken != 4) {
                f2 f2Var = this.a;
                boolean z = bConsumeNextToken == 9;
                int i = f2Var.a;
                if (!z) {
                    f2.fail$default(f2Var, "Expected end of the array or comma", i, null, 4, null);
                    throw new bg8();
                }
            }
        }
        if (bConsumeNextToken == 8) {
            this.a.consumeNextToken((byte) 9);
        } else if (bConsumeNextToken == 4) {
            if (!this.c) {
                q88.invalidTrailingComma(this.a, "array");
                throw new bg8();
            }
            this.a.consumeNextToken((byte) 9);
        }
        return new k78(arrayList);
    }

    private final a88 readDeepRecursive() {
        return (a88) ok3.invoke(new nk3(new a(null)), u1h.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object readObject(defpackage.pk3<defpackage.u1h, defpackage.a88> r21, defpackage.uy2<? super defpackage.a88> r22) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea8.readObject(pk3, uy2):java.lang.Object");
    }

    private final i98 readObjectImpl(dm6<? extends a88> dm6Var) {
        byte bConsumeNextToken = this.a.consumeNextToken((byte) 6);
        if (this.a.peekNextToken() == 4) {
            f2.fail$default(this.a, "Unexpected leading comma", 0, null, 6, null);
            throw new bg8();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (this.a.canConsumeValue()) {
            String strConsumeStringLenient = this.b ? this.a.consumeStringLenient() : this.a.consumeString();
            this.a.consumeNextToken((byte) 5);
            linkedHashMap.put(strConsumeStringLenient, dm6Var.invoke());
            bConsumeNextToken = this.a.consumeNextToken();
            if (bConsumeNextToken != 4) {
                if (bConsumeNextToken == 7) {
                    break;
                }
                f2.fail$default(this.a, "Expected end of the object or comma", 0, null, 6, null);
                throw new bg8();
            }
        }
        if (bConsumeNextToken == 6) {
            this.a.consumeNextToken((byte) 7);
        } else if (bConsumeNextToken == 4) {
            if (!this.c) {
                q88.invalidTrailingComma$default(this.a, null, 1, null);
                throw new bg8();
            }
            this.a.consumeNextToken((byte) 7);
        }
        return new i98(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n98 readValue(boolean z) {
        String strConsumeStringLenient = (this.b || !z) ? this.a.consumeStringLenient() : this.a.consumeString();
        return (z || !t08.areEqual(strConsumeStringLenient, "null")) ? new y88(strConsumeStringLenient, z, null, 4, null) : f98.INSTANCE;
    }

    @dza
    public final a88 read() {
        byte bPeekNextToken = this.a.peekNextToken();
        if (bPeekNextToken == 1) {
            return readValue(true);
        }
        if (bPeekNextToken == 0) {
            return readValue(false);
        }
        if (bPeekNextToken == 6) {
            int i = this.d + 1;
            this.d = i;
            a88 deepRecursive = i == 200 ? readDeepRecursive() : readObject();
            this.d--;
            return deepRecursive;
        }
        if (bPeekNextToken == 8) {
            return readArray();
        }
        f2.fail$default(this.a, "Cannot read Json element because of unexpected " + g2.tokenDescription(bPeekNextToken), 0, null, 6, null);
        throw new bg8();
    }

    private final a88 readObject() {
        byte bConsumeNextToken = this.a.consumeNextToken((byte) 6);
        if (this.a.peekNextToken() != 4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (this.a.canConsumeValue()) {
                String strConsumeStringLenient = this.b ? this.a.consumeStringLenient() : this.a.consumeString();
                this.a.consumeNextToken((byte) 5);
                linkedHashMap.put(strConsumeStringLenient, read());
                bConsumeNextToken = this.a.consumeNextToken();
                if (bConsumeNextToken != 4) {
                    if (bConsumeNextToken == 7) {
                        break;
                    }
                    f2.fail$default(this.a, "Expected end of the object or comma", 0, null, 6, null);
                    throw new bg8();
                }
            }
            if (bConsumeNextToken == 6) {
                this.a.consumeNextToken((byte) 7);
            } else if (bConsumeNextToken == 4) {
                if (this.c) {
                    this.a.consumeNextToken((byte) 7);
                } else {
                    q88.invalidTrailingComma$default(this.a, null, 1, null);
                    throw new bg8();
                }
            }
            return new i98(linkedHashMap);
        }
        f2.fail$default(this.a, "Unexpected leading comma", 0, null, 6, null);
        throw new bg8();
    }
}
