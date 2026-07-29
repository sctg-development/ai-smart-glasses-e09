package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFixupList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/changelist/FixupList\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Operations.kt\nandroidx/compose/runtime/changelist/Operations\n+ 4 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertNodeFixup\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 6 Operation.kt\nandroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup\n+ 7 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateNode\n*L\n1#1,91:1\n4551#2,7:92\n4551#2,7:184\n166#3,5:99\n174#3,2:107\n173#3:109\n177#3,25:115\n203#3:141\n166#3,5:142\n174#3,2:149\n173#3:151\n177#3,25:157\n203#3:183\n166#3,5:191\n174#3,2:198\n173#3:200\n177#3,25:206\n203#3:232\n563#4:104\n564#4:105\n565#4:106\n50#5,5:110\n56#5:140\n50#5,5:152\n56#5:182\n50#5,5:201\n56#5:231\n595#6:147\n596#6:148\n433#7:196\n434#7:197\n*S KotlinDebug\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/changelist/FixupList\n*L\n46#1:92,7\n71#1:184,7\n58#1:99,5\n58#1:107,2\n58#1:109\n58#1:115,25\n58#1:141\n64#1:142,5\n64#1:149,2\n64#1:151\n64#1:157,25\n64#1:183\n78#1:191,5\n78#1:198,2\n78#1:200\n78#1:206,25\n78#1:232\n59#1:104\n60#1:105\n61#1:106\n58#1:110,5\n58#1:140\n64#1:152,5\n64#1:182\n78#1:201,5\n78#1:231\n65#1:147\n66#1:148\n79#1:196\n80#1:197\n*E\n"})
public final class gr5 extends mpb {
    public static final int d = 8;

    @dza
    public final lpb b = new lpb();

    @dza
    public final lpb c = new lpb();

    public final void clear() {
        this.c.clear();
        this.b.clear();
    }

    public final void createAndInsertNode(@dza dm6<? extends Object> dm6Var, int i, @dza ao aoVar) {
        lpb lpbVar = this.b;
        yob.n nVar = yob.n.d;
        lpbVar.pushOp(nVar);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), dm6Var);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl, yob.q.m5504constructorimpl(0), i);
        int i2 = 1;
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(1), aoVar);
        if (!(lpbVar.h == lpbVar.createExpectedArgMask(nVar.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(nVar.getObjects()))) {
            StringBuilder sb = new StringBuilder();
            int ints = nVar.getInts();
            int i3 = 0;
            int i4 = 0;
            while (i4 < ints) {
                if (((i2 << i4) & lpbVar.h) != 0) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(nVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i4)));
                    i3++;
                }
                i4++;
                i2 = 1;
            }
            String string = sb.toString();
            t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder();
            int objects = nVar.getObjects();
            int i5 = 0;
            int i6 = 0;
            while (i6 < objects) {
                if (((1 << i6) & lpbVar.i) != 0) {
                    if (i3 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(nVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i6)));
                    i5++;
                }
                i6++;
                lpbVar = lpbVar;
            }
            String string2 = sb2.toString();
            t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            gqc.throwIllegalStateException("Error while pushing " + nVar + ". Not all arguments were provided. Missing " + i3 + " int arguments (" + string + ") and " + i5 + " object arguments (" + string2 + ").");
        }
        lpb lpbVar2 = this.c;
        yob.u uVar = yob.u.d;
        lpbVar2.pushOp(uVar);
        lpb lpbVarM3115constructorimpl2 = lpb.c.m3115constructorimpl(lpbVar2);
        lpb.c.m3120setIntA6tL2VI(lpbVarM3115constructorimpl2, yob.q.m5504constructorimpl(0), i);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl2, yob.t.m5515constructorimpl(0), aoVar);
        if (lpbVar2.h == lpbVar2.createExpectedArgMask(uVar.getInts()) && lpbVar2.i == lpbVar2.createExpectedArgMask(uVar.getObjects())) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        int ints2 = uVar.getInts();
        int i7 = 0;
        for (int i8 = 0; i8 < ints2; i8++) {
            if (((1 << i8) & lpbVar2.h) != 0) {
                if (i7 > 0) {
                    sb3.append(", ");
                }
                sb3.append(uVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i8)));
                i7++;
            }
        }
        String string3 = sb3.toString();
        t08.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder();
        int objects2 = uVar.getObjects();
        int i9 = 0;
        int i10 = 0;
        while (i10 < objects2) {
            if (((1 << i10) & lpbVar2.i) != 0) {
                if (i7 > 0) {
                    sb4.append(", ");
                }
                sb4.append(uVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i10)));
                i9++;
            }
            i10++;
            lpbVar2 = lpbVar2;
        }
        String string4 = sb4.toString();
        t08.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + uVar + ". Not all arguments were provided. Missing " + i7 + " int arguments (" + string3 + ") and " + i9 + " object arguments (" + string4 + ").");
    }

    public final void endNodeInsert() {
        if (!this.c.isNotEmpty()) {
            qm2.composeImmediateRuntimeError("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.c.popInto(this.b);
    }

    public final void executeAndFlushAllPendingFixups(@dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
        if (!this.c.isEmpty()) {
            qm2.composeImmediateRuntimeError("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.b.executeAndFlushAllPendingOperations(l40Var, g5fVar, bgdVar);
    }

    public final int getSize() {
        return this.b.getSize();
    }

    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    public final boolean isNotEmpty() {
        return this.b.isNotEmpty();
    }

    @Override // defpackage.mpb
    @dza
    public String toDebugString(@dza String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("FixupList instance containing " + getSize() + " operations");
        if (sb.length() > 0) {
            sb.append(":\n" + this.b.toDebugString(str));
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final <V, T> void updateNode(V v, @dza wm6<? super T, ? super V, u1h> wm6Var) {
        lpb lpbVar = this.b;
        yob.g0 g0Var = yob.g0.d;
        lpbVar.pushOp(g0Var);
        lpb lpbVarM3115constructorimpl = lpb.c.m3115constructorimpl(lpbVar);
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, yob.t.m5515constructorimpl(0), v);
        int iM5515constructorimpl = yob.t.m5515constructorimpl(1);
        t08.checkNotNull(wm6Var, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        lpb.c.m3121setObjectDKhxnng(lpbVarM3115constructorimpl, iM5515constructorimpl, (wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2));
        if (lpbVar.h == lpbVar.createExpectedArgMask(g0Var.getInts()) && lpbVar.i == lpbVar.createExpectedArgMask(g0Var.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = g0Var.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & lpbVar.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(g0Var.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = g0Var.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & lpbVar.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(g0Var.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + g0Var + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }
}
