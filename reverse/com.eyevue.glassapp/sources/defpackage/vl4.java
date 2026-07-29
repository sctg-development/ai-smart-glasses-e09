package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import defpackage.vl4;
import java.util.ArrayList;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vl4<T extends vl4<T>> implements gy.b {
    public static final float A = 1.0f;
    public static final float B = 0.1f;
    public static final float C = 0.00390625f;
    public static final float D = 0.002f;
    public static final float E = Float.MAX_VALUE;
    public static final float F = 0.75f;
    public static final s m = new g("translationX");
    public static final s n = new h("translationY");
    public static final s o = new i("translationZ");
    public static final s p = new j("scaleX");
    public static final s q = new k("scaleY");
    public static final s r = new l(ld8.i);
    public static final s s = new m("rotationX");
    public static final s t = new n("rotationY");
    public static final s u = new o("x");
    public static final s v = new a("y");
    public static final s w = new b(CompressorStreamFactory.Z);
    public static final s x = new c("alpha");
    public static final s y = new d("scrollX");
    public static final s z = new e("scrollY");
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final ht5 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList<q> k;
    public final ArrayList<r> l;

    public static class a extends s {
        public a(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getY();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setY(f);
        }
    }

    public static class b extends s {
        public b(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return vfh.getZ(view);
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            vfh.setZ(view, f);
        }
    }

    public static class c extends s {
        public c(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getAlpha();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setAlpha(f);
        }
    }

    public static class d extends s {
        public d(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getScrollX();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setScrollX((int) f);
        }
    }

    public static class e extends s {
        public e(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getScrollY();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setScrollY((int) f);
        }
    }

    public class f extends ht5 {
        public final /* synthetic */ ut5 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, ut5 ut5Var) {
            super(str);
            this.b = ut5Var;
        }

        @Override // defpackage.ht5
        public float getValue(Object obj) {
            return this.b.getValue();
        }

        @Override // defpackage.ht5
        public void setValue(Object obj, float f) {
            this.b.setValue(f);
        }
    }

    public static class g extends s {
        public g(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getTranslationX();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setTranslationX(f);
        }
    }

    public static class h extends s {
        public h(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getTranslationY();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setTranslationY(f);
        }
    }

    public static class i extends s {
        public i(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return vfh.getTranslationZ(view);
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            vfh.setTranslationZ(view, f);
        }
    }

    public static class j extends s {
        public j(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getScaleX();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setScaleX(f);
        }
    }

    public static class k extends s {
        public k(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getScaleY();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setScaleY(f);
        }
    }

    public static class l extends s {
        public l(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getRotation();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setRotation(f);
        }
    }

    public static class m extends s {
        public m(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getRotationX();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setRotationX(f);
        }
    }

    public static class n extends s {
        public n(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getRotationY();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setRotationY(f);
        }
    }

    public static class o extends s {
        public o(String str) {
            super(str, null);
        }

        @Override // defpackage.ht5
        public float getValue(View view) {
            return view.getX();
        }

        @Override // defpackage.ht5
        public void setValue(View view, float f) {
            view.setX(f);
        }
    }

    public static class p {
        public float a;
        public float b;
    }

    public interface q {
        void onAnimationEnd(vl4 vl4Var, boolean z, float f, float f2);
    }

    public interface r {
        void onAnimationUpdate(vl4 vl4Var, float f, float f2);
    }

    public static abstract class s extends ht5<View> {
        public /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        private s(String str) {
            super(str);
        }
    }

    public vl4(ut5 ut5Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -Float.MAX_VALUE;
        this.i = 0L;
        this.k = new ArrayList<>();
        this.l = new ArrayList<>();
        this.d = null;
        this.e = new f("FloatValueHolder", ut5Var);
        this.j = 1.0f;
    }

    private void endAnimationInternal(boolean z2) {
        this.f = false;
        gy.getInstance().removeCallback(this);
        this.i = 0L;
        this.c = false;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            if (this.k.get(i2) != null) {
                this.k.get(i2).onAnimationEnd(this, z2, this.b, this.a);
            }
        }
        removeNullEntries(this.k);
    }

    private float getPropertyValue() {
        return this.e.getValue(this.d);
    }

    private static <T> void removeEntry(ArrayList<T> arrayList, T t2) {
        int iIndexOf = arrayList.indexOf(t2);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    private static <T> void removeNullEntries(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void startAnimationInternal() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = getPropertyValue();
        }
        float f2 = this.b;
        if (f2 > this.g || f2 < this.h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        gy.getInstance().addAnimationFrameCallback(this, 0L);
    }

    public abstract float a(float f2, float f3);

    public T addEndListener(q qVar) {
        if (!this.k.contains(qVar)) {
            this.k.add(qVar);
        }
        return this;
    }

    public T addUpdateListener(r rVar) {
        if (isRunning()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.l.contains(rVar)) {
            this.l.add(rVar);
        }
        return this;
    }

    public float b() {
        return this.j * 0.75f;
    }

    public abstract boolean c(float f2, float f3);

    public void cancel() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f) {
            endAnimationInternal(true);
        }
    }

    public void d(float f2) {
        this.e.setValue(this.d, f2);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            if (this.l.get(i2) != null) {
                this.l.get(i2).onAnimationUpdate(this, this.b, this.a);
            }
        }
        removeNullEntries(this.l);
    }

    @Override // gy.b
    @fpd({fpd.a.LIBRARY})
    public boolean doAnimationFrame(long j2) {
        long j3 = this.i;
        if (j3 == 0) {
            this.i = j2;
            d(this.b);
            return false;
        }
        this.i = j2;
        boolean zF = f(j2 - j3);
        float fMin = Math.min(this.b, this.g);
        this.b = fMin;
        float fMax = Math.max(fMin, this.h);
        this.b = fMax;
        d(fMax);
        if (zF) {
            endAnimationInternal(false);
        }
        return zF;
    }

    public abstract void e(float f2);

    public abstract boolean f(long j2);

    public float getMinimumVisibleChange() {
        return this.j;
    }

    public boolean isRunning() {
        return this.f;
    }

    public void removeEndListener(q qVar) {
        removeEntry(this.k, qVar);
    }

    public void removeUpdateListener(r rVar) {
        removeEntry(this.l, rVar);
    }

    public T setMaxValue(float f2) {
        this.g = f2;
        return this;
    }

    public T setMinValue(float f2) {
        this.h = f2;
        return this;
    }

    public T setMinimumVisibleChange(@it5(from = 0.0d, fromInclusive = false) float f2) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.j = f2;
        e(f2 * 0.75f);
        return this;
    }

    public T setStartValue(float f2) {
        this.b = f2;
        this.c = true;
        return this;
    }

    public T setStartVelocity(float f2) {
        this.a = f2;
        return this;
    }

    public void start() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f) {
            return;
        }
        startAnimationInternal();
    }

    public <K> vl4(K k2, ht5<K> ht5Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -Float.MAX_VALUE;
        this.i = 0L;
        this.k = new ArrayList<>();
        this.l = new ArrayList<>();
        this.d = k2;
        this.e = ht5Var;
        if (ht5Var != r && ht5Var != s && ht5Var != t) {
            if (ht5Var == x) {
                this.j = 0.00390625f;
                return;
            } else if (ht5Var != p && ht5Var != q) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }
}
