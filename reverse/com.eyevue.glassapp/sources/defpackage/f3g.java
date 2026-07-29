package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/TextFieldPreparedSelection\n+ 2 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n74#2,5:438\n80#2:444\n74#2,7:445\n1#3:443\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/TextFieldPreparedSelection\n*L\n412#1:438,5\n412#1:444\n416#1:445,7\n*E\n"})
public final class f3g extends ls0<f3g> {
    public static final int m = 8;

    @dza
    public final v3g k;

    @k1b
    public final e5g l;

    public /* synthetic */ f3g(v3g v3gVar, pib pibVar, e5g e5gVar, d6g d6gVar, int i, oo3 oo3Var) {
        this(v3gVar, (i & 2) != 0 ? pib.a.getIdentity() : pibVar, e5gVar, (i & 8) != 0 ? new d6g() : d6gVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    private final int jumpByPagesOffset(e5g e5gVar, int i) {
        ocd zero;
        ri8 innerTextFieldCoordinates = e5gVar.getInnerTextFieldCoordinates();
        if (innerTextFieldCoordinates != null) {
            ri8 decorationBoxCoordinates = e5gVar.getDecorationBoxCoordinates();
            zero = decorationBoxCoordinates != null ? ri8.localBoundingBoxOf$default(decorationBoxCoordinates, innerTextFieldCoordinates, false, 2, null) : null;
            if (zero == null) {
                zero = ocd.e.getZero();
            }
        } else {
            zero = ocd.e.getZero();
        }
        ocd cursorRect = e5gVar.getValue().getCursorRect(getOffsetMapping().originalToTransformed(e6g.m1548getEndimpl(this.k.m4833getSelectiond9O1mEE())));
        return getOffsetMapping().transformedToOriginal(e5gVar.getValue().m1243getOffsetForPositionk4lQ0M(oib.Offset(cursorRect.getLeft(), cursorRect.getTop() + (v3f.m4815getHeightimpl(zero.m3560getSizeNHjbRc()) * i))));
    }

    @k1b
    public final List<go4> deleteIfSelectedOr(@dza gm6<? super f3g, ? extends go4> gm6Var) {
        if (!e6g.m1547getCollapsedimpl(m3146getSelectiond9O1mEE())) {
            return t82.listOf((Object[]) new go4[]{new ec2("", 0), new rne(e6g.m1551getMinimpl(m3146getSelectiond9O1mEE()), e6g.m1551getMinimpl(m3146getSelectiond9O1mEE()))});
        }
        go4 go4VarInvoke = gm6Var.invoke(this);
        if (go4VarInvoke != null) {
            return s82.listOf(go4VarInvoke);
        }
        return null;
    }

    @dza
    public final v3g getCurrentValue() {
        return this.k;
    }

    @k1b
    public final e5g getLayoutResultProxy() {
        return this.l;
    }

    @dza
    public final v3g getValue() {
        return v3g.m4828copy3r_uNRQ$default(this.k, getAnnotatedString(), m3146getSelectiond9O1mEE(), (e6g) null, 4, (Object) null);
    }

    @dza
    public final f3g moveCursorDownByPage() {
        e5g e5gVar;
        if (getText$foundation_release().length() > 0 && (e5gVar = this.l) != null) {
            f(jumpByPagesOffset(e5gVar, 1));
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final f3g moveCursorUpByPage() {
        e5g e5gVar;
        if (getText$foundation_release().length() > 0 && (e5gVar = this.l) != null) {
            f(jumpByPagesOffset(e5gVar, -1));
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public f3g(@dza v3g v3gVar, @dza pib pibVar, @k1b e5g e5gVar, @dza d6g d6gVar) {
        super(v3gVar.getAnnotatedString(), v3gVar.m4833getSelectiond9O1mEE(), e5gVar != null ? e5gVar.getValue() : null, pibVar, d6gVar, null);
        this.k = v3gVar;
        this.l = e5gVar;
    }
}
