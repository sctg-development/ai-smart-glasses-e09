package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class omc implements nw2 {
    public final String a;
    public final a b;
    public final uw c;
    public final jx<PointF, PointF> d;
    public final uw e;
    public final uw f;
    public final uw g;
    public final uw h;
    public final uw i;
    public final boolean j;
    public final boolean k;

    public enum a {
        STAR(1),
        POLYGON(2);

        public final int a;

        a(int i) {
            this.a = i;
        }

        public static a forValue(int i) {
            for (a aVar : values()) {
                if (aVar.a == i) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public omc(String str, a aVar, uw uwVar, jx<PointF, PointF> jxVar, uw uwVar2, uw uwVar3, uw uwVar4, uw uwVar5, uw uwVar6, boolean z, boolean z2) {
        this.a = str;
        this.b = aVar;
        this.c = uwVar;
        this.d = jxVar;
        this.e = uwVar2;
        this.f = uwVar3;
        this.g = uwVar4;
        this.h = uwVar5;
        this.i = uwVar6;
        this.j = z;
        this.k = z2;
    }

    public uw getInnerRadius() {
        return this.f;
    }

    public uw getInnerRoundedness() {
        return this.h;
    }

    public String getName() {
        return this.a;
    }

    public uw getOuterRadius() {
        return this.g;
    }

    public uw getOuterRoundedness() {
        return this.i;
    }

    public uw getPoints() {
        return this.c;
    }

    public jx<PointF, PointF> getPosition() {
        return this.d;
    }

    public uw getRotation() {
        return this.e;
    }

    public a getType() {
        return this.b;
    }

    public boolean isHidden() {
        return this.j;
    }

    public boolean isReversed() {
        return this.k;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new nmc(xa9Var, rp0Var, this);
    }
}
