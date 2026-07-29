package defpackage;

import android.graphics.Paint;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class dqe implements nw2 {
    public final String a;

    @l1b
    public final uw b;
    public final List<uw> c;
    public final tw d;
    public final ww e;
    public final uw f;
    public final b g;
    public final c h;
    public final float i;
    public final boolean j;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.values().length];
            b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i = a.a[ordinal()];
            if (i != 1) {
                return i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i = a.b[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public dqe(String str, @l1b uw uwVar, List<uw> list, tw twVar, ww wwVar, uw uwVar2, b bVar, c cVar, float f, boolean z) {
        this.a = str;
        this.b = uwVar;
        this.c = list;
        this.d = twVar;
        this.e = wwVar;
        this.f = uwVar2;
        this.g = bVar;
        this.h = cVar;
        this.i = f;
        this.j = z;
    }

    public b getCapType() {
        return this.g;
    }

    public tw getColor() {
        return this.d;
    }

    public uw getDashOffset() {
        return this.b;
    }

    public c getJoinType() {
        return this.h;
    }

    public List<uw> getLineDashPattern() {
        return this.c;
    }

    public float getMiterLimit() {
        return this.i;
    }

    public String getName() {
        return this.a;
    }

    public ww getOpacity() {
        return this.e;
    }

    public uw getWidth() {
        return this.f;
    }

    public boolean isHidden() {
        return this.j;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new tmf(xa9Var, rp0Var, this);
    }
}
