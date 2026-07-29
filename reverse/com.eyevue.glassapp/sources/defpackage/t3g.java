package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,694:1\n1223#2,6:695\n175#3,8:701\n175#3,8:709\n175#3,8:717\n*S KotlinDebug\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldStateKt\n*L\n621#1:695,6\n643#1:701,8\n667#1:709,8\n689#1:717,8\n*E\n"})
public final class t3g {

    public static final class a extends ah8 implements dm6<s3g> {
        public final /* synthetic */ String a;
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, long j) {
            super(0);
            this.a = str;
            this.b = j;
        }

        @Override // defpackage.dm6
        @dza
        public final s3g invoke() {
            return new s3g(this.a, this.b, (oo3) null);
        }
    }

    @dza
    public static final s3g TextFieldState(@dza v3g v3gVar) {
        return new s3g(v3gVar.getText(), v3gVar.m4833getSelectiond9O1mEE(), (oo3) null);
    }

    public static final void clearText(@dza s3g s3gVar) {
        d2g d2gVarStartEdit = s3gVar.startEdit();
        try {
            e2g.delete(d2gVarStartEdit, 0, d2gVarStartEdit.getLength());
            e2g.placeCursorAtEnd(d2gVarStartEdit);
            s3gVar.commitEdit(d2gVarStartEdit);
        } finally {
            s3gVar.finishEditing();
        }
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: rememberTextFieldState-Le-punE, reason: not valid java name */
    public static final s3g m4467rememberTextFieldStateLepunE(@k1b String str, long j, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            j = f6g.TextRange(str.length());
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1125389485, i, -1, "androidx.compose.foundation.text.input.rememberTextFieldState (TextFieldState.kt:620)");
        }
        Object[] objArr = new Object[0];
        s3g.b bVar = s3g.b.a;
        boolean z = ((((i & 14) ^ 6) > 4 && jm2Var.changed(str)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && jm2Var.changed(j)) || (i & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new a(str, j);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        s3g s3gVar = (s3g) egd.rememberSaveable(objArr, (o3e) bVar, (String) null, (dm6) objRememberedValue, jm2Var, 48, 4);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return s3gVar;
    }

    public static final void setTextAndPlaceCursorAtEnd(@dza s3g s3gVar, @dza String str) {
        d2g d2gVarStartEdit = s3gVar.startEdit();
        try {
            d2gVarStartEdit.replace(0, d2gVarStartEdit.getLength(), str);
            e2g.placeCursorAtEnd(d2gVarStartEdit);
            s3gVar.commitEdit(d2gVarStartEdit);
        } finally {
            s3gVar.finishEditing();
        }
    }

    public static final void setTextAndSelectAll(@dza s3g s3gVar, @dza String str) {
        d2g d2gVarStartEdit = s3gVar.startEdit();
        try {
            d2gVarStartEdit.replace(0, d2gVarStartEdit.getLength(), str);
            e2g.selectAll(d2gVarStartEdit);
            s3gVar.commitEdit(d2gVarStartEdit);
        } finally {
            s3gVar.finishEditing();
        }
    }
}
