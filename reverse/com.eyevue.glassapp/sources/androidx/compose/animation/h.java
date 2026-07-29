package androidx.compose.animation;

import defpackage.bk7;
import defpackage.dza;
import defpackage.edf;
import defpackage.k15;
import defpackage.k1b;
import defpackage.kog;
import defpackage.nd5;
import defpackage.o4f;
import defpackage.oo3;
import defpackage.pg9;
import defpackage.t08;
import defpackage.wr1;
import defpackage.z3e;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@bk7
public abstract class h {

    @dza
    public static final a a = new a(null);
    public static final int b = 0;

    @dza
    public static final h c;

    @dza
    public static final h d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final h getKeepUntilTransitionsFinished$animation_release() {
            return h.d;
        }

        @dza
        public final h getNone() {
            return h.c;
        }

        private a() {
        }
    }

    static {
        oo3 oo3Var = null;
        nd5 nd5Var = null;
        o4f o4fVar = null;
        wr1 wr1Var = null;
        z3e z3eVar = null;
        Map map = null;
        c = new k15(new kog(nd5Var, o4fVar, wr1Var, z3eVar, false, map, 63, oo3Var));
        d = new k15(new kog(nd5Var, o4fVar, wr1Var, z3eVar, true, map, 47, oo3Var));
    }

    public /* synthetic */ h(oo3 oo3Var) {
        this();
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof h) && t08.areEqual(((h) obj).getData$animation_release(), getData$animation_release());
    }

    @dza
    public abstract kog getData$animation_release();

    public int hashCode() {
        return getData$animation_release().hashCode();
    }

    @dza
    @edf
    public final h plus(@dza h hVar) {
        nd5 fade = hVar.getData$animation_release().getFade();
        if (fade == null) {
            fade = getData$animation_release().getFade();
        }
        nd5 nd5Var = fade;
        o4f slide = hVar.getData$animation_release().getSlide();
        if (slide == null) {
            slide = getData$animation_release().getSlide();
        }
        o4f o4fVar = slide;
        wr1 changeSize = hVar.getData$animation_release().getChangeSize();
        if (changeSize == null) {
            changeSize = getData$animation_release().getChangeSize();
        }
        wr1 wr1Var = changeSize;
        z3e scale = hVar.getData$animation_release().getScale();
        if (scale == null) {
            scale = getData$animation_release().getScale();
        }
        return new k15(new kog(nd5Var, o4fVar, wr1Var, scale, hVar.getData$animation_release().getHold() || getData$animation_release().getHold(), pg9.plus(getData$animation_release().getEffectsMap(), hVar.getData$animation_release().getEffectsMap())));
    }

    @dza
    public String toString() {
        if (t08.areEqual(this, c)) {
            return "ExitTransition.None";
        }
        if (t08.areEqual(this, d)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        kog data$animation_release = getData$animation_release();
        StringBuilder sb = new StringBuilder();
        sb.append("ExitTransition: \nFade - ");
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
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(data$animation_release.getHold());
        return sb.toString();
    }

    private h() {
    }
}
