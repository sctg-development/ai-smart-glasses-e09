package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class ngf implements ogf {

    @dza
    public static final a a = new a(null);
    public static boolean b;

    @k1b
    public static Constructor<StaticLayout> c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Constructor<StaticLayout> getStaticLayoutConstructor() {
            if (ngf.b) {
                return ngf.c;
            }
            ngf.b = true;
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                ngf.c = StaticLayout.class.getConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            } catch (NoSuchMethodException unused) {
                ngf.c = null;
                Log.e(pgf.a, "unable to collect necessary constructor.");
            }
            return ngf.c;
        }

        private a() {
        }
    }

    @Override // defpackage.ogf
    @la4
    @dza
    public StaticLayout create(@dza qgf qgfVar) {
        Constructor staticLayoutConstructor = a.getStaticLayoutConstructor();
        StaticLayout staticLayout = null;
        if (staticLayoutConstructor != null) {
            try {
                staticLayout = (StaticLayout) staticLayoutConstructor.newInstance(qgfVar.getText(), Integer.valueOf(qgfVar.getStart()), Integer.valueOf(qgfVar.getEnd()), qgfVar.getPaint(), Integer.valueOf(qgfVar.getWidth()), qgfVar.getAlignment(), qgfVar.getTextDir(), Float.valueOf(qgfVar.getLineSpacingMultiplier()), Float.valueOf(qgfVar.getLineSpacingExtra()), Boolean.valueOf(qgfVar.getIncludePadding()), qgfVar.getEllipsize(), Integer.valueOf(qgfVar.getEllipsizedWidth()), Integer.valueOf(qgfVar.getMaxLines()));
            } catch (IllegalAccessException unused) {
                c = null;
                Log.e(pgf.a, "unable to call constructor");
            } catch (InstantiationException unused2) {
                c = null;
                Log.e(pgf.a, "unable to call constructor");
            } catch (InvocationTargetException unused3) {
                c = null;
                Log.e(pgf.a, "unable to call constructor");
            }
        }
        return staticLayout != null ? staticLayout : new StaticLayout(qgfVar.getText(), qgfVar.getStart(), qgfVar.getEnd(), qgfVar.getPaint(), qgfVar.getWidth(), qgfVar.getAlignment(), qgfVar.getLineSpacingMultiplier(), qgfVar.getLineSpacingExtra(), qgfVar.getIncludePadding(), qgfVar.getEllipsize(), qgfVar.getEllipsizedWidth());
    }

    @Override // defpackage.ogf
    public boolean isFallbackLineSpacingEnabled(@dza StaticLayout staticLayout, boolean z) {
        return false;
    }
}
