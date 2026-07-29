package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nEditProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditProcessor.kt\nandroidx/compose/ui/text/input/EditProcessor\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n33#2,6:183\n1#3:189\n*S KotlinDebug\n*F\n+ 1 EditProcessor.kt\nandroidx/compose/ui/text/input/EditProcessor\n*L\n115#1:183,6\n*E\n"})
public final class jo4 {
    public static final int c = 8;

    @dza
    public v3g a = new v3g(jz.emptyAnnotatedString(), e6g.b.m1558getZerod9O1mEE(), (e6g) null, (oo3) null);

    @dza
    public mo4 b = new mo4(this.a.getAnnotatedString(), this.a.m4833getSelectiond9O1mEE(), (oo3) null);

    public static final class a extends ah8 implements gm6<go4, CharSequence> {
        public final /* synthetic */ go4 a;
        public final /* synthetic */ jo4 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(go4 go4Var, jo4 jo4Var) {
            super(1);
            this.a = go4Var;
            this.b = jo4Var;
        }

        @Override // defpackage.gm6
        @dza
        public final CharSequence invoke(@dza go4 go4Var) {
            return (this.a == go4Var ? " > " : fw8.c) + this.b.toStringForLog(go4Var);
        }
    }

    private final String generateBatchErrorMessage(List<? extends go4> list, go4 go4Var) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Error while applying EditCommand batch to buffer (length=" + this.b.getLength$ui_text_release() + ", composition=" + this.b.m3295getCompositionMzsxiRA$ui_text_release() + ", selection=" + ((Object) e6g.m1556toStringimpl(this.b.m3296getSelectiond9O1mEE$ui_text_release())) + "):");
        t08.checkNotNullExpressionValue(sb, "append(value)");
        sb.append('\n');
        t08.checkNotNullExpressionValue(sb, "append('\\n')");
        d92.joinTo(list, sb, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new a(go4Var, this));
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String toStringForLog(go4 go4Var) {
        if (go4Var instanceof ec2) {
            StringBuilder sb = new StringBuilder();
            sb.append("CommitTextCommand(text.length=");
            ec2 ec2Var = (ec2) go4Var;
            sb.append(ec2Var.getText().length());
            sb.append(", newCursorPosition=");
            sb.append(ec2Var.getNewCursorPosition());
            sb.append(')');
            return sb.toString();
        }
        if (go4Var instanceof jne) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SetComposingTextCommand(text.length=");
            jne jneVar = (jne) go4Var;
            sb2.append(jneVar.getText().length());
            sb2.append(", newCursorPosition=");
            sb2.append(jneVar.getNewCursorPosition());
            sb2.append(')');
            return sb2.toString();
        }
        if (!(go4Var instanceof ine) && !(go4Var instanceof gy3) && !(go4Var instanceof hy3) && !(go4Var instanceof rne) && !(go4Var instanceof cl5) && !(go4Var instanceof gn0) && !(go4Var instanceof dka) && !(go4Var instanceof yx3)) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Unknown EditCommand: ");
            String simpleName = sdd.getOrCreateKotlinClass(go4Var.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "{anonymous EditCommand}";
            }
            sb3.append(simpleName);
            return sb3.toString();
        }
        return go4Var.toString();
    }

    @dza
    public final v3g apply(@dza List<? extends go4> list) {
        go4 go4Var;
        Exception e;
        try {
            int size = list.size();
            int i = 0;
            go4Var = null;
            while (i < size) {
                try {
                    go4 go4Var2 = list.get(i);
                    try {
                        go4Var2.applyTo(this.b);
                        i++;
                        go4Var = go4Var2;
                    } catch (Exception e2) {
                        e = e2;
                        go4Var = go4Var2;
                        throw new RuntimeException(generateBatchErrorMessage(list, go4Var), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            iz annotatedString$ui_text_release = this.b.toAnnotatedString$ui_text_release();
            long jM3296getSelectiond9O1mEE$ui_text_release = this.b.m3296getSelectiond9O1mEE$ui_text_release();
            e6g e6gVarM1541boximpl = e6g.m1541boximpl(jM3296getSelectiond9O1mEE$ui_text_release);
            e6gVarM1541boximpl.m1557unboximpl();
            e6g e6gVar = e6g.m1552getReversedimpl(this.a.m4833getSelectiond9O1mEE()) ? null : e6gVarM1541boximpl;
            v3g v3gVar = new v3g(annotatedString$ui_text_release, e6gVar != null ? e6gVar.m1557unboximpl() : f6g.TextRange(e6g.m1550getMaximpl(jM3296getSelectiond9O1mEE$ui_text_release), e6g.m1551getMinimpl(jM3296getSelectiond9O1mEE$ui_text_release)), this.b.m3295getCompositionMzsxiRA$ui_text_release(), (oo3) null);
            this.a = v3gVar;
            return v3gVar;
        } catch (Exception e4) {
            go4Var = null;
            e = e4;
        }
    }

    @dza
    public final mo4 getMBuffer$ui_text_release() {
        return this.b;
    }

    @dza
    public final v3g getMBufferState$ui_text_release() {
        return this.a;
    }

    public final void reset(@dza v3g v3gVar, @k1b u4g u4gVar) {
        boolean zAreEqual = t08.areEqual(v3gVar.m4832getCompositionMzsxiRA(), this.b.m3295getCompositionMzsxiRA$ui_text_release());
        boolean z = true;
        boolean z2 = false;
        if (!t08.areEqual(this.a.getAnnotatedString(), v3gVar.getAnnotatedString())) {
            this.b = new mo4(v3gVar.getAnnotatedString(), v3gVar.m4833getSelectiond9O1mEE(), (oo3) null);
        } else if (e6g.m1546equalsimpl0(this.a.m4833getSelectiond9O1mEE(), v3gVar.m4833getSelectiond9O1mEE())) {
            z = false;
        } else {
            this.b.setSelection$ui_text_release(e6g.m1551getMinimpl(v3gVar.m4833getSelectiond9O1mEE()), e6g.m1550getMaximpl(v3gVar.m4833getSelectiond9O1mEE()));
            z2 = true;
            z = false;
        }
        if (v3gVar.m4832getCompositionMzsxiRA() == null) {
            this.b.commitComposition$ui_text_release();
        } else if (!e6g.m1547getCollapsedimpl(v3gVar.m4832getCompositionMzsxiRA().m1557unboximpl())) {
            this.b.setComposition$ui_text_release(e6g.m1551getMinimpl(v3gVar.m4832getCompositionMzsxiRA().m1557unboximpl()), e6g.m1550getMaximpl(v3gVar.m4832getCompositionMzsxiRA().m1557unboximpl()));
        }
        if (z || (!z2 && !zAreEqual)) {
            this.b.commitComposition$ui_text_release();
            v3gVar = v3g.m4828copy3r_uNRQ$default(v3gVar, (iz) null, 0L, (e6g) null, 3, (Object) null);
        }
        v3g v3gVar2 = this.a;
        this.a = v3gVar;
        if (u4gVar != null) {
            u4gVar.updateState(v3gVar2, v3gVar);
        }
    }

    @dza
    public final v3g toTextFieldValue() {
        return this.a;
    }
}
