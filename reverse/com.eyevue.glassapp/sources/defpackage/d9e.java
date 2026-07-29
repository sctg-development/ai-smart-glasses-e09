package defpackage;

import androidx.compose.foundation.l;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class d9e extends e.d implements qee {

    @dza
    public l X;
    public boolean Y;

    @k1b
    public cs5 Z;
    public boolean g1;
    public boolean h1;

    public static final class a extends ah8 implements dm6<Float> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Float invoke() {
            return Float.valueOf(d9e.this.getState().getValue());
        }
    }

    public static final class b extends ah8 implements dm6<Float> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Float invoke() {
            return Float.valueOf(d9e.this.getState().getMaxValue());
        }
    }

    public d9e(@dza l lVar, boolean z, @k1b cs5 cs5Var, boolean z2, boolean z3) {
        this.X = lVar;
        this.Y = z;
        this.Z = cs5Var;
        this.g1 = z2;
        this.h1 = z3;
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        afe.setTraversalGroup(dfeVar, true);
        p8e p8eVar = new p8e(new a(), new b(), this.Y);
        if (this.h1) {
            afe.setVerticalScrollAxisRange(dfeVar, p8eVar);
        } else {
            afe.setHorizontalScrollAxisRange(dfeVar, p8eVar);
        }
    }

    @k1b
    public final cs5 getFlingBehavior() {
        return this.Z;
    }

    public final boolean getReverseScrolling() {
        return this.Y;
    }

    @dza
    public final l getState() {
        return this.X;
    }

    public final boolean isScrollable() {
        return this.g1;
    }

    public final boolean isVertical() {
        return this.h1;
    }

    public final void setFlingBehavior(@k1b cs5 cs5Var) {
        this.Z = cs5Var;
    }

    public final void setReverseScrolling(boolean z) {
        this.Y = z;
    }

    public final void setScrollable(boolean z) {
        this.g1 = z;
    }

    public final void setState(@dza l lVar) {
        this.X = lVar;
    }

    public final void setVertical(boolean z) {
        this.h1 = z;
    }
}
