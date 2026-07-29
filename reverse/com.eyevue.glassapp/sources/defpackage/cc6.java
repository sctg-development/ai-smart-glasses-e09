package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class cc6 extends e.d implements sn2, zgb {

    @k1b
    public vec.a X;
    public boolean Y;
    public final boolean Z;

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.h<vec> a;
        public final /* synthetic */ cc6 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gdd.h<vec> hVar, cc6 cc6Var) {
            super(0);
            this.a = hVar;
            this.b = cc6Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.a = tn2.currentValueOf(this.b, wec.getLocalPinnableContainer());
        }
    }

    private final vec retrievePinnableContainer() {
        gdd.h hVar = new gdd.h();
        ahb.observeReads(this, new a(hVar, this));
        return (vec) hVar.a;
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.Z;
    }

    @Override // defpackage.zgb
    public void onObservedReadsChanged() {
        vec vecVarRetrievePinnableContainer = retrievePinnableContainer();
        if (this.Y) {
            vec.a aVar = this.X;
            if (aVar != null) {
                aVar.release();
            }
            this.X = vecVarRetrievePinnableContainer != null ? vecVarRetrievePinnableContainer.pin() : null;
        }
    }

    @Override // androidx.compose.ui.e.d
    public void onReset() {
        vec.a aVar = this.X;
        if (aVar != null) {
            aVar.release();
        }
        this.X = null;
    }

    public final void setFocus(boolean z) {
        if (z) {
            vec vecVarRetrievePinnableContainer = retrievePinnableContainer();
            this.X = vecVarRetrievePinnableContainer != null ? vecVarRetrievePinnableContainer.pin() : null;
        } else {
            vec.a aVar = this.X;
            if (aVar != null) {
                aVar.release();
            }
            this.X = null;
        }
        this.Y = z;
    }
}
