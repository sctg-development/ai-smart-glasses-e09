package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import defpackage.cs0;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cs0<T extends cs0<T>> implements Cloneable {
    public static final int A1 = 2048;
    public static final int B1 = 4096;
    public static final int C1 = 8192;
    public static final int D1 = 16384;
    public static final int E1 = 32768;
    public static final int F1 = 65536;
    public static final int G1 = 131072;
    public static final int H1 = 262144;
    public static final int I1 = 524288;
    public static final int J1 = 1048576;
    public static final int p1 = -1;
    public static final int q1 = 2;
    public static final int r1 = 4;
    public static final int s1 = 8;
    public static final int t1 = 16;
    public static final int u1 = 32;
    public static final int v1 = 64;
    public static final int w1 = 128;
    public static final int x1 = 256;
    public static final int y1 = 512;
    public static final int z1 = 1024;
    public int C;
    public boolean N;

    @l1b
    public Drawable X;
    public int Y;
    public int a;

    @l1b
    public Drawable e;
    public int f;
    public boolean i1;

    @l1b
    public Resources.Theme j1;
    public boolean k1;
    public boolean l1;

    @l1b
    public Drawable m;
    public boolean m1;
    public boolean o1;
    public float b = 1.0f;

    @kya
    public q74 c = q74.e;

    @kya
    public Priority d = Priority.NORMAL;
    public boolean F = true;
    public int H = -1;
    public int L = -1;

    @kya
    public md8 M = ns4.obtain();
    public boolean Q = true;

    @kya
    public oqb Z = new oqb();

    @kya
    public Map<Class<?>, lng<?>> g1 = new hl1();

    @kya
    public Class<?> h1 = Object.class;
    public boolean n1 = true;

    private static boolean isSet(int i, int i2) {
        return (i & i2) != 0;
    }

    @kya
    private T optionalScaleOnlyTransform(@kya vf4 vf4Var, @kya lng<Bitmap> lngVar) {
        return (T) scaleOnlyTransform(vf4Var, lngVar, false);
    }

    @kya
    private T scaleOnlyTransform(@kya vf4 vf4Var, @kya lng<Bitmap> lngVar) {
        return (T) scaleOnlyTransform(vf4Var, lngVar, true);
    }

    private T self() {
        return this;
    }

    public final boolean a() {
        return this.k1;
    }

    @vv1
    @kya
    public T apply(@kya cs0<?> cs0Var) {
        if (this.k1) {
            return (T) mo1047clone().apply(cs0Var);
        }
        if (isSet(cs0Var.a, 2)) {
            this.b = cs0Var.b;
        }
        if (isSet(cs0Var.a, 262144)) {
            this.l1 = cs0Var.l1;
        }
        if (isSet(cs0Var.a, 1048576)) {
            this.o1 = cs0Var.o1;
        }
        if (isSet(cs0Var.a, 4)) {
            this.c = cs0Var.c;
        }
        if (isSet(cs0Var.a, 8)) {
            this.d = cs0Var.d;
        }
        if (isSet(cs0Var.a, 16)) {
            this.e = cs0Var.e;
            this.f = 0;
            this.a &= -33;
        }
        if (isSet(cs0Var.a, 32)) {
            this.f = cs0Var.f;
            this.e = null;
            this.a &= -17;
        }
        if (isSet(cs0Var.a, 64)) {
            this.m = cs0Var.m;
            this.C = 0;
            this.a &= -129;
        }
        if (isSet(cs0Var.a, 128)) {
            this.C = cs0Var.C;
            this.m = null;
            this.a &= -65;
        }
        if (isSet(cs0Var.a, 256)) {
            this.F = cs0Var.F;
        }
        if (isSet(cs0Var.a, 512)) {
            this.L = cs0Var.L;
            this.H = cs0Var.H;
        }
        if (isSet(cs0Var.a, 1024)) {
            this.M = cs0Var.M;
        }
        if (isSet(cs0Var.a, 4096)) {
            this.h1 = cs0Var.h1;
        }
        if (isSet(cs0Var.a, 8192)) {
            this.X = cs0Var.X;
            this.Y = 0;
            this.a &= -16385;
        }
        if (isSet(cs0Var.a, 16384)) {
            this.Y = cs0Var.Y;
            this.X = null;
            this.a &= -8193;
        }
        if (isSet(cs0Var.a, 32768)) {
            this.j1 = cs0Var.j1;
        }
        if (isSet(cs0Var.a, 65536)) {
            this.Q = cs0Var.Q;
        }
        if (isSet(cs0Var.a, 131072)) {
            this.N = cs0Var.N;
        }
        if (isSet(cs0Var.a, 2048)) {
            this.g1.putAll(cs0Var.g1);
            this.n1 = cs0Var.n1;
        }
        if (isSet(cs0Var.a, 524288)) {
            this.m1 = cs0Var.m1;
        }
        if (!this.Q) {
            this.g1.clear();
            int i = this.a;
            this.N = false;
            this.a = i & (-133121);
            this.n1 = true;
        }
        this.a |= cs0Var.a;
        this.Z.putAll(cs0Var.Z);
        return (T) d();
    }

    @kya
    public T autoClone() {
        if (this.i1 && !this.k1) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.k1 = true;
        return (T) lock();
    }

    public boolean b() {
        return this.n1;
    }

    @kya
    public final T c(@kya vf4 vf4Var, @kya lng<Bitmap> lngVar) {
        if (this.k1) {
            return (T) mo1047clone().c(vf4Var, lngVar);
        }
        downsample(vf4Var);
        return (T) f(lngVar, false);
    }

    @vv1
    @kya
    public T centerCrop() {
        return (T) e(vf4.e, new lr1());
    }

    @vv1
    @kya
    public T centerInside() {
        return (T) scaleOnlyTransform(vf4.d, new mr1());
    }

    @vv1
    @kya
    public T circleCrop() {
        return (T) e(vf4.d, new mx1());
    }

    @kya
    public final T d() {
        if (this.i1) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) self();
    }

    @vv1
    @kya
    public T decode(@kya Class<?> cls) {
        if (this.k1) {
            return (T) mo1047clone().decode(cls);
        }
        this.h1 = (Class) zpc.checkNotNull(cls);
        this.a |= 4096;
        return (T) d();
    }

    @vv1
    @kya
    public T disallowHardwareConfig() {
        return (T) set(wf4.k, Boolean.FALSE);
    }

    @vv1
    @kya
    public T diskCacheStrategy(@kya q74 q74Var) {
        if (this.k1) {
            return (T) mo1047clone().diskCacheStrategy(q74Var);
        }
        this.c = (q74) zpc.checkNotNull(q74Var);
        this.a |= 4;
        return (T) d();
    }

    @vv1
    @kya
    public T dontAnimate() {
        return (T) set(fu6.b, Boolean.TRUE);
    }

    @vv1
    @kya
    public T dontTransform() {
        if (this.k1) {
            return (T) mo1047clone().dontTransform();
        }
        this.g1.clear();
        int i = this.a;
        this.N = false;
        this.Q = false;
        this.a = (i & (-133121)) | 65536;
        this.n1 = true;
        return (T) d();
    }

    @vv1
    @kya
    public T downsample(@kya vf4 vf4Var) {
        return (T) set(vf4.h, zpc.checkNotNull(vf4Var));
    }

    @vv1
    @kya
    public final T e(@kya vf4 vf4Var, @kya lng<Bitmap> lngVar) {
        if (this.k1) {
            return (T) mo1047clone().e(vf4Var, lngVar);
        }
        downsample(vf4Var);
        return (T) transform(lngVar);
    }

    @vv1
    @kya
    public T encodeFormat(@kya Bitmap.CompressFormat compressFormat) {
        return (T) set(n11.c, zpc.checkNotNull(compressFormat));
    }

    @vv1
    @kya
    public T encodeQuality(@nu7(from = 0, to = 100) int i) {
        return (T) set(n11.b, Integer.valueOf(i));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof cs0)) {
            return false;
        }
        cs0 cs0Var = (cs0) obj;
        return Float.compare(cs0Var.b, this.b) == 0 && this.f == cs0Var.f && z8h.bothNullOrEqual(this.e, cs0Var.e) && this.C == cs0Var.C && z8h.bothNullOrEqual(this.m, cs0Var.m) && this.Y == cs0Var.Y && z8h.bothNullOrEqual(this.X, cs0Var.X) && this.F == cs0Var.F && this.H == cs0Var.H && this.L == cs0Var.L && this.N == cs0Var.N && this.Q == cs0Var.Q && this.l1 == cs0Var.l1 && this.m1 == cs0Var.m1 && this.c.equals(cs0Var.c) && this.d == cs0Var.d && this.Z.equals(cs0Var.Z) && this.g1.equals(cs0Var.g1) && this.h1.equals(cs0Var.h1) && z8h.bothNullOrEqual(this.M, cs0Var.M) && z8h.bothNullOrEqual(this.j1, cs0Var.j1);
    }

    @vv1
    @kya
    public T error(@l1b Drawable drawable) {
        if (this.k1) {
            return (T) mo1047clone().error(drawable);
        }
        this.e = drawable;
        int i = this.a | 16;
        this.f = 0;
        this.a = i & (-33);
        return (T) d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @kya
    public T f(@kya lng<Bitmap> lngVar, boolean z) {
        if (this.k1) {
            return (T) mo1047clone().f(lngVar, z);
        }
        yi4 yi4Var = new yi4(lngVar, z);
        g(Bitmap.class, lngVar, z);
        g(Drawable.class, yi4Var, z);
        g(BitmapDrawable.class, yi4Var.asBitmapDrawable(), z);
        g(GifDrawable.class, new bu6(lngVar), z);
        return (T) d();
    }

    @vv1
    @kya
    public T fallback(@l1b Drawable drawable) {
        if (this.k1) {
            return (T) mo1047clone().fallback(drawable);
        }
        this.X = drawable;
        int i = this.a | 8192;
        this.Y = 0;
        this.a = i & (-16385);
        return (T) d();
    }

    @vv1
    @kya
    public T fitCenter() {
        return (T) scaleOnlyTransform(vf4.c, new lq5());
    }

    @vv1
    @kya
    public T format(@kya oj3 oj3Var) {
        zpc.checkNotNull(oj3Var);
        return (T) set(wf4.g, oj3Var).set(fu6.a, oj3Var);
    }

    @vv1
    @kya
    public T frame(@nu7(from = 0) long j) {
        return (T) set(heh.g, Long.valueOf(j));
    }

    @kya
    public <Y> T g(@kya Class<Y> cls, @kya lng<Y> lngVar, boolean z) {
        if (this.k1) {
            return (T) mo1047clone().g(cls, lngVar, z);
        }
        zpc.checkNotNull(cls);
        zpc.checkNotNull(lngVar);
        this.g1.put(cls, lngVar);
        int i = this.a;
        this.Q = true;
        this.a = 67584 | i;
        this.n1 = false;
        if (z) {
            this.a = i | 198656;
            this.N = true;
        }
        return (T) d();
    }

    @kya
    public final q74 getDiskCacheStrategy() {
        return this.c;
    }

    public final int getErrorId() {
        return this.f;
    }

    @l1b
    public final Drawable getErrorPlaceholder() {
        return this.e;
    }

    @l1b
    public final Drawable getFallbackDrawable() {
        return this.X;
    }

    public final int getFallbackId() {
        return this.Y;
    }

    public final boolean getOnlyRetrieveFromCache() {
        return this.m1;
    }

    @kya
    public final oqb getOptions() {
        return this.Z;
    }

    public final int getOverrideHeight() {
        return this.H;
    }

    public final int getOverrideWidth() {
        return this.L;
    }

    @l1b
    public final Drawable getPlaceholderDrawable() {
        return this.m;
    }

    public final int getPlaceholderId() {
        return this.C;
    }

    @kya
    public final Priority getPriority() {
        return this.d;
    }

    @kya
    public final Class<?> getResourceClass() {
        return this.h1;
    }

    @kya
    public final md8 getSignature() {
        return this.M;
    }

    public final float getSizeMultiplier() {
        return this.b;
    }

    @l1b
    public final Resources.Theme getTheme() {
        return this.j1;
    }

    @kya
    public final Map<Class<?>, lng<?>> getTransformations() {
        return this.g1;
    }

    public final boolean getUseAnimationPool() {
        return this.o1;
    }

    public final boolean getUseUnlimitedSourceGeneratorsPool() {
        return this.l1;
    }

    public int hashCode() {
        return z8h.hashCode(this.j1, z8h.hashCode(this.M, z8h.hashCode(this.h1, z8h.hashCode(this.g1, z8h.hashCode(this.Z, z8h.hashCode(this.d, z8h.hashCode(this.c, z8h.hashCode(this.m1, z8h.hashCode(this.l1, z8h.hashCode(this.Q, z8h.hashCode(this.N, z8h.hashCode(this.L, z8h.hashCode(this.H, z8h.hashCode(this.F, z8h.hashCode(this.X, z8h.hashCode(this.Y, z8h.hashCode(this.m, z8h.hashCode(this.C, z8h.hashCode(this.e, z8h.hashCode(this.f, z8h.hashCode(this.b)))))))))))))))))))));
    }

    public final boolean isDiskCacheStrategySet() {
        return isSet(4);
    }

    public final boolean isLocked() {
        return this.i1;
    }

    public final boolean isMemoryCacheable() {
        return this.F;
    }

    public final boolean isPrioritySet() {
        return isSet(8);
    }

    public final boolean isSkipMemoryCacheSet() {
        return isSet(256);
    }

    public final boolean isTransformationAllowed() {
        return this.Q;
    }

    public final boolean isTransformationRequired() {
        return this.N;
    }

    public final boolean isTransformationSet() {
        return isSet(2048);
    }

    public final boolean isValidOverride() {
        return z8h.isValidDimensions(this.L, this.H);
    }

    @kya
    public T lock() {
        this.i1 = true;
        return (T) self();
    }

    @vv1
    @kya
    public T onlyRetrieveFromCache(boolean z) {
        if (this.k1) {
            return (T) mo1047clone().onlyRetrieveFromCache(z);
        }
        this.m1 = z;
        this.a |= 524288;
        return (T) d();
    }

    @vv1
    @kya
    public T optionalCenterCrop() {
        return (T) c(vf4.e, new lr1());
    }

    @vv1
    @kya
    public T optionalCenterInside() {
        return (T) optionalScaleOnlyTransform(vf4.d, new mr1());
    }

    @vv1
    @kya
    public T optionalCircleCrop() {
        return (T) c(vf4.e, new mx1());
    }

    @vv1
    @kya
    public T optionalFitCenter() {
        return (T) optionalScaleOnlyTransform(vf4.c, new lq5());
    }

    @vv1
    @kya
    public T optionalTransform(@kya lng<Bitmap> lngVar) {
        return (T) f(lngVar, false);
    }

    @vv1
    @kya
    public T override(int i, int i2) {
        if (this.k1) {
            return (T) mo1047clone().override(i, i2);
        }
        this.L = i;
        this.H = i2;
        this.a |= 512;
        return (T) d();
    }

    @vv1
    @kya
    public T placeholder(@l1b Drawable drawable) {
        if (this.k1) {
            return (T) mo1047clone().placeholder(drawable);
        }
        this.m = drawable;
        int i = this.a | 64;
        this.C = 0;
        this.a = i & (-129);
        return (T) d();
    }

    @vv1
    @kya
    public T priority(@kya Priority priority) {
        if (this.k1) {
            return (T) mo1047clone().priority(priority);
        }
        this.d = (Priority) zpc.checkNotNull(priority);
        this.a |= 8;
        return (T) d();
    }

    @vv1
    @kya
    public <Y> T set(@kya ypb<Y> ypbVar, @kya Y y) {
        if (this.k1) {
            return (T) mo1047clone().set(ypbVar, y);
        }
        zpc.checkNotNull(ypbVar);
        zpc.checkNotNull(y);
        this.Z.set(ypbVar, y);
        return (T) d();
    }

    @vv1
    @kya
    public T signature(@kya md8 md8Var) {
        if (this.k1) {
            return (T) mo1047clone().signature(md8Var);
        }
        this.M = (md8) zpc.checkNotNull(md8Var);
        this.a |= 1024;
        return (T) d();
    }

    @vv1
    @kya
    public T sizeMultiplier(@it5(from = 0.0d, to = 1.0d) float f) {
        if (this.k1) {
            return (T) mo1047clone().sizeMultiplier(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.b = f;
        this.a |= 2;
        return (T) d();
    }

    @vv1
    @kya
    public T skipMemoryCache(boolean z) {
        if (this.k1) {
            return (T) mo1047clone().skipMemoryCache(true);
        }
        this.F = !z;
        this.a |= 256;
        return (T) d();
    }

    @vv1
    @kya
    public T theme(@l1b Resources.Theme theme) {
        if (this.k1) {
            return (T) mo1047clone().theme(theme);
        }
        this.j1 = theme;
        this.a |= 32768;
        return (T) d();
    }

    @vv1
    @kya
    public T timeout(@nu7(from = 0) int i) {
        return (T) set(lb7.b, Integer.valueOf(i));
    }

    @vv1
    @kya
    public T transform(@kya lng<Bitmap> lngVar) {
        return (T) f(lngVar, true);
    }

    @vv1
    @kya
    @Deprecated
    public T transforms(@kya lng<Bitmap>... lngVarArr) {
        return (T) f(new qma(lngVarArr), true);
    }

    @vv1
    @kya
    public T useAnimationPool(boolean z) {
        if (this.k1) {
            return (T) mo1047clone().useAnimationPool(z);
        }
        this.o1 = z;
        this.a |= 1048576;
        return (T) d();
    }

    @vv1
    @kya
    public T useUnlimitedSourceGeneratorsPool(boolean z) {
        if (this.k1) {
            return (T) mo1047clone().useUnlimitedSourceGeneratorsPool(z);
        }
        this.l1 = z;
        this.a |= 262144;
        return (T) d();
    }

    private boolean isSet(int i) {
        return isSet(this.a, i);
    }

    @kya
    private T scaleOnlyTransform(@kya vf4 vf4Var, @kya lng<Bitmap> lngVar, boolean z) {
        T t = z ? (T) e(vf4Var, lngVar) : (T) c(vf4Var, lngVar);
        t.n1 = true;
        return t;
    }

    @Override // 
    @vv1
    /* JADX INFO: renamed from: clone */
    public T mo1047clone() {
        try {
            T t = (T) super.clone();
            oqb oqbVar = new oqb();
            t.Z = oqbVar;
            oqbVar.putAll(this.Z);
            hl1 hl1Var = new hl1();
            t.g1 = hl1Var;
            hl1Var.putAll(this.g1);
            t.i1 = false;
            t.k1 = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @vv1
    @kya
    public <Y> T optionalTransform(@kya Class<Y> cls, @kya lng<Y> lngVar) {
        return (T) g(cls, lngVar, false);
    }

    @vv1
    @kya
    public T transform(@kya lng<Bitmap>... lngVarArr) {
        if (lngVarArr.length > 1) {
            return (T) f(new qma(lngVarArr), true);
        }
        return lngVarArr.length == 1 ? (T) transform(lngVarArr[0]) : (T) d();
    }

    @vv1
    @kya
    public T override(int i) {
        return (T) override(i, i);
    }

    @vv1
    @kya
    public <Y> T transform(@kya Class<Y> cls, @kya lng<Y> lngVar) {
        return (T) g(cls, lngVar, true);
    }

    @vv1
    @kya
    public T error(@ui4 int i) {
        if (this.k1) {
            return (T) mo1047clone().error(i);
        }
        this.f = i;
        int i2 = this.a | 32;
        this.e = null;
        this.a = i2 & (-17);
        return (T) d();
    }

    @vv1
    @kya
    public T fallback(@ui4 int i) {
        if (this.k1) {
            return (T) mo1047clone().fallback(i);
        }
        this.Y = i;
        int i2 = this.a | 16384;
        this.X = null;
        this.a = i2 & (-8193);
        return (T) d();
    }

    @vv1
    @kya
    public T placeholder(@ui4 int i) {
        if (this.k1) {
            return (T) mo1047clone().placeholder(i);
        }
        this.C = i;
        int i2 = this.a | 128;
        this.m = null;
        this.a = i2 & (-65);
        return (T) d();
    }
}
