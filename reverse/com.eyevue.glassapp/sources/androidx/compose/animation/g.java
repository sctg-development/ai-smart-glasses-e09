package androidx.compose.animation;

import defpackage.bk7;
import defpackage.bv4;
import defpackage.dza;
import defpackage.edf;
import defpackage.k1b;
import defpackage.kog;
import defpackage.nd5;
import defpackage.o4f;
import defpackage.oo3;
import defpackage.pg9;
import defpackage.t08;
import defpackage.wr1;
import defpackage.z3e;

/* JADX INFO: loaded from: classes.dex */
@bk7
public abstract class g {
    public static final int b = 0;

    @dza
    public static final a a = new a(null);

    @dza
    public static final g c = new bv4(new kog(null, null, null, null, false, null, 63, null));

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final g getNone() {
            return g.c;
        }

        private a() {
        }
    }

    public /* synthetic */ g(oo3 oo3Var) {
        this();
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof g) && t08.areEqual(((g) obj).getData$animation_release(), getData$animation_release());
    }

    @dza
    public abstract kog getData$animation_release();

    public int hashCode() {
        return getData$animation_release().hashCode();
    }

    @dza
    @edf
    public final g plus(@dza g gVar) {
        nd5 fade = gVar.getData$animation_release().getFade();
        if (fade == null) {
            fade = getData$animation_release().getFade();
        }
        nd5 nd5Var = fade;
        o4f slide = gVar.getData$animation_release().getSlide();
        if (slide == null) {
            slide = getData$animation_release().getSlide();
        }
        o4f o4fVar = slide;
        wr1 changeSize = gVar.getData$animation_release().getChangeSize();
        if (changeSize == null) {
            changeSize = getData$animation_release().getChangeSize();
        }
        wr1 wr1Var = changeSize;
        z3e scale = gVar.getData$animation_release().getScale();
        if (scale == null) {
            scale = getData$animation_release().getScale();
        }
        return new bv4(new kog(nd5Var, o4fVar, wr1Var, scale, false, pg9.plus(getData$animation_release().getEffectsMap(), gVar.getData$animation_release().getEffectsMap()), 16, null));
    }

    @dza
    public String toString() {
        if (t08.areEqual(this, c)) {
            return "EnterTransition.None";
        }
        kog data$animation_release = getData$animation_release();
        StringBuilder sb = new StringBuilder();
        sb.append("EnterTransition: \nFade - ");
        nd5 fade = data$animation_release.getFade();
        sb.append(fade != null ? fade.toString() : null);
        sb.append(",\nSlide - ");
        o4f slide = data$animation_release.getSlide();
        sb.append(slide != null ? slide.toString() : null);
        sb.append(",\nShrink - ");
        wr1 changeSize = data$animation_release.getChangeSize();
        sb.append(changeSize != null ? changeSize.toString() : null);
        sb.append(",\nScale - ");
        z3e scale = data$animation_release.getScale();
        sb.append(scale != null ? scale.toString() : null);
        return sb.toString();
    }

    private g() {
    }
}
