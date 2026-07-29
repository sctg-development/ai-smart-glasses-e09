package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class pp0<K, A> {
    public final d<K> c;

    @l1b
    public sb9<A> e;
    public final List<b> a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;

    @l1b
    public A f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public interface b {
        void onValueChanged();
    }

    public static final class c<T> implements d<T> {
        private c() {
        }

        @Override // pp0.d
        public pf8<T> getCurrentKeyframe() {
            throw new IllegalStateException("not implemented");
        }

        @Override // pp0.d
        public float getEndProgress() {
            return 1.0f;
        }

        @Override // pp0.d
        public float getStartDelayProgress() {
            return 0.0f;
        }

        @Override // pp0.d
        public boolean isCachedValueEnabled(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // pp0.d
        public boolean isEmpty() {
            return true;
        }

        @Override // pp0.d
        public boolean isValueChanged(float f) {
            return false;
        }
    }

    public interface d<T> {
        pf8<T> getCurrentKeyframe();

        @it5(from = 0.0d, to = 1.0d)
        float getEndProgress();

        @it5(from = 0.0d, to = 1.0d)
        float getStartDelayProgress();

        boolean isCachedValueEnabled(float f);

        boolean isEmpty();

        boolean isValueChanged(float f);
    }

    public static final class e<T> implements d<T> {
        public final List<? extends pf8<T>> a;
        public pf8<T> c = null;
        public float d = -1.0f;

        @kya
        public pf8<T> b = findKeyframe(0.0f);

        public e(List<? extends pf8<T>> list) {
            this.a = list;
        }

        private pf8<T> findKeyframe(float f) {
            List<? extends pf8<T>> list = this.a;
            pf8<T> pf8Var = list.get(list.size() - 1);
            if (f >= pf8Var.getStartProgress()) {
                return pf8Var;
            }
            for (int size = this.a.size() - 2; size >= 1; size--) {
                pf8<T> pf8Var2 = this.a.get(size);
                if (this.b != pf8Var2 && pf8Var2.containsProgress(f)) {
                    return pf8Var2;
                }
            }
            return this.a.get(0);
        }

        @Override // pp0.d
        @kya
        public pf8<T> getCurrentKeyframe() {
            return this.b;
        }

        @Override // pp0.d
        public float getEndProgress() {
            List<? extends pf8<T>> list = this.a;
            return list.get(list.size() - 1).getEndProgress();
        }

        @Override // pp0.d
        public float getStartDelayProgress() {
            return this.a.get(0).getStartProgress();
        }

        @Override // pp0.d
        public boolean isCachedValueEnabled(float f) {
            pf8<T> pf8Var = this.c;
            pf8<T> pf8Var2 = this.b;
            if (pf8Var == pf8Var2 && this.d == f) {
                return true;
            }
            this.c = pf8Var2;
            this.d = f;
            return false;
        }

        @Override // pp0.d
        public boolean isEmpty() {
            return false;
        }

        @Override // pp0.d
        public boolean isValueChanged(float f) {
            if (this.b.containsProgress(f)) {
                return !this.b.isStatic();
            }
            this.b = findKeyframe(f);
            return true;
        }
    }

    public static final class f<T> implements d<T> {

        @kya
        public final pf8<T> a;
        public float b = -1.0f;

        public f(List<? extends pf8<T>> list) {
            this.a = list.get(0);
        }

        @Override // pp0.d
        public pf8<T> getCurrentKeyframe() {
            return this.a;
        }

        @Override // pp0.d
        public float getEndProgress() {
            return this.a.getEndProgress();
        }

        @Override // pp0.d
        public float getStartDelayProgress() {
            return this.a.getStartProgress();
        }

        @Override // pp0.d
        public boolean isCachedValueEnabled(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // pp0.d
        public boolean isEmpty() {
            return false;
        }

        @Override // pp0.d
        public boolean isValueChanged(float f) {
            return !this.a.isStatic();
        }
    }

    public pp0(List<? extends pf8<K>> list) {
        this.c = wrap(list);
    }

    @it5(from = 0.0d, to = 1.0d)
    private float getStartDelayProgress() {
        if (this.g == -1.0f) {
            this.g = this.c.getStartDelayProgress();
        }
        return this.g;
    }

    private static <T> d<T> wrap(List<? extends pf8<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    public pf8<K> a() {
        ig8.beginSection("BaseKeyframeAnimation#getCurrentKeyframe");
        pf8<K> currentKeyframe = this.c.getCurrentKeyframe();
        ig8.endSection("BaseKeyframeAnimation#getCurrentKeyframe");
        return currentKeyframe;
    }

    public void addUpdateListener(b bVar) {
        this.a.add(bVar);
    }

    @it5(from = 0.0d, to = 1.0d)
    public float b() {
        if (this.h == -1.0f) {
            this.h = this.c.getEndProgress();
        }
        return this.h;
    }

    public float c() {
        pf8<K> pf8VarA = a();
        if (pf8VarA == null || pf8VarA.isStatic()) {
            return 0.0f;
        }
        return pf8VarA.d.getInterpolation(d());
    }

    public float d() {
        if (this.b) {
            return 0.0f;
        }
        pf8<K> pf8VarA = a();
        if (pf8VarA.isStatic()) {
            return 0.0f;
        }
        return (this.d - pf8VarA.getStartProgress()) / (pf8VarA.getEndProgress() - pf8VarA.getStartProgress());
    }

    public A e(pf8<K> pf8Var, float f2, float f3, float f4) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public float getProgress() {
        return this.d;
    }

    public A getValue() {
        float fD = d();
        if (this.e == null && this.c.isCachedValueEnabled(fD)) {
            return this.f;
        }
        pf8<K> pf8VarA = a();
        Interpolator interpolator = pf8VarA.e;
        A value = (interpolator == null || pf8VarA.f == null) ? getValue(pf8VarA, c()) : e(pf8VarA, fD, interpolator.getInterpolation(fD), pf8VarA.f.getInterpolation(fD));
        this.f = value;
        return value;
    }

    public abstract A getValue(pf8<K> pf8Var, float f2);

    public void notifyListeners() {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).onValueChanged();
        }
    }

    public void setIsDiscrete() {
        this.b = true;
    }

    public void setProgress(@it5(from = 0.0d, to = 1.0d) float f2) {
        if (this.c.isEmpty()) {
            return;
        }
        if (f2 < getStartDelayProgress()) {
            f2 = getStartDelayProgress();
        } else if (f2 > b()) {
            f2 = b();
        }
        if (f2 == this.d) {
            return;
        }
        this.d = f2;
        if (this.c.isValueChanged(f2)) {
            notifyListeners();
        }
    }

    public void setValueCallback(@l1b sb9<A> sb9Var) {
        sb9<A> sb9Var2 = this.e;
        if (sb9Var2 != null) {
            sb9Var2.setAnimation(null);
        }
        this.e = sb9Var;
        if (sb9Var != null) {
            sb9Var.setAnimation(this);
        }
    }
}
