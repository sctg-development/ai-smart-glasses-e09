package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.b;
import com.bumptech.glide.c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class z1f<R> implements jld, e4f, nnd {
    public static final String F = "Glide";

    @k07("requestLock")
    public int A;

    @k07("requestLock")
    public int B;

    @k07("requestLock")
    public boolean C;

    @l1b
    public RuntimeException D;
    public int a;

    @l1b
    public final String b;
    public final uff c;
    public final Object d;

    @l1b
    public final xld<R> e;
    public final qld f;
    public final Context g;
    public final c h;

    @l1b
    public final Object i;
    public final Class<R> j;
    public final cs0<?> k;
    public final int l;
    public final int m;
    public final Priority n;
    public final kxf<R> o;

    @l1b
    public final List<xld<R>> p;
    public final nog<? super R> q;
    public final Executor r;

    @k07("requestLock")
    public jnd<R> s;

    @k07("requestLock")
    public zt4.d t;

    @k07("requestLock")
    public long u;
    public volatile zt4 v;

    @k07("requestLock")
    public a w;

    @k07("requestLock")
    @l1b
    public Drawable x;

    @k07("requestLock")
    @l1b
    public Drawable y;

    @k07("requestLock")
    @l1b
    public Drawable z;
    public static final String E = "GlideRequest";
    public static final boolean G = Log.isLoggable(E, 2);

    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private z1f(Context context, c cVar, @kya Object obj, @l1b Object obj2, Class<R> cls, cs0<?> cs0Var, int i, int i2, Priority priority, kxf<R> kxfVar, @l1b xld<R> xldVar, @l1b List<xld<R>> list, qld qldVar, zt4 zt4Var, nog<? super R> nogVar, Executor executor) {
        this.b = G ? String.valueOf(super.hashCode()) : null;
        this.c = uff.newInstance();
        this.d = obj;
        this.g = context;
        this.h = cVar;
        this.i = obj2;
        this.j = cls;
        this.k = cs0Var;
        this.l = i;
        this.m = i2;
        this.n = priority;
        this.o = kxfVar;
        this.e = xldVar;
        this.p = list;
        this.f = qldVar;
        this.v = zt4Var;
        this.q = nogVar;
        this.r = executor;
        this.w = a.PENDING;
        if (this.D == null && cVar.getExperiments().isEnabled(b.e.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    @k07("requestLock")
    private void assertNotCallingCallbacks() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @k07("requestLock")
    private boolean canNotifyCleared() {
        qld qldVar = this.f;
        return qldVar == null || qldVar.canNotifyCleared(this);
    }

    @k07("requestLock")
    private boolean canNotifyStatusChanged() {
        qld qldVar = this.f;
        return qldVar == null || qldVar.canNotifyStatusChanged(this);
    }

    @k07("requestLock")
    private boolean canSetResource() {
        qld qldVar = this.f;
        return qldVar == null || qldVar.canSetImage(this);
    }

    @k07("requestLock")
    private void cancel() {
        assertNotCallingCallbacks();
        this.c.throwIfRecycled();
        this.o.removeCallback(this);
        zt4.d dVar = this.t;
        if (dVar != null) {
            dVar.cancel();
            this.t = null;
        }
    }

    private void experimentalNotifyRequestStarted(Object obj) {
        List<xld<R>> list = this.p;
        if (list == null) {
            return;
        }
        for (xld<R> xldVar : list) {
            if (xldVar instanceof h65) {
                ((h65) xldVar).onRequestStarted(obj);
            }
        }
    }

    @k07("requestLock")
    private Drawable getErrorDrawable() {
        if (this.x == null) {
            Drawable errorPlaceholder = this.k.getErrorPlaceholder();
            this.x = errorPlaceholder;
            if (errorPlaceholder == null && this.k.getErrorId() > 0) {
                this.x = loadDrawable(this.k.getErrorId());
            }
        }
        return this.x;
    }

    @k07("requestLock")
    private Drawable getFallbackDrawable() {
        if (this.z == null) {
            Drawable fallbackDrawable = this.k.getFallbackDrawable();
            this.z = fallbackDrawable;
            if (fallbackDrawable == null && this.k.getFallbackId() > 0) {
                this.z = loadDrawable(this.k.getFallbackId());
            }
        }
        return this.z;
    }

    @k07("requestLock")
    private Drawable getPlaceholderDrawable() {
        if (this.y == null) {
            Drawable placeholderDrawable = this.k.getPlaceholderDrawable();
            this.y = placeholderDrawable;
            if (placeholderDrawable == null && this.k.getPlaceholderId() > 0) {
                this.y = loadDrawable(this.k.getPlaceholderId());
            }
        }
        return this.y;
    }

    @k07("requestLock")
    private boolean isFirstReadyResource() {
        qld qldVar = this.f;
        return qldVar == null || !qldVar.getRoot().isAnyResourceSet();
    }

    @k07("requestLock")
    private Drawable loadDrawable(@ui4 int i) {
        return qi4.getDrawable(this.h, i, this.k.getTheme() != null ? this.k.getTheme() : this.g.getTheme());
    }

    private void logV(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" this: ");
        sb.append(this.b);
    }

    private static int maybeApplySizeMultiplier(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    @k07("requestLock")
    private void notifyLoadFailed() {
        qld qldVar = this.f;
        if (qldVar != null) {
            qldVar.onRequestFailed(this);
        }
    }

    @k07("requestLock")
    private void notifyLoadSuccess() {
        qld qldVar = this.f;
        if (qldVar != null) {
            qldVar.onRequestSuccess(this);
        }
    }

    public static <R> z1f<R> obtain(Context context, c cVar, Object obj, Object obj2, Class<R> cls, cs0<?> cs0Var, int i, int i2, Priority priority, kxf<R> kxfVar, xld<R> xldVar, @l1b List<xld<R>> list, qld qldVar, zt4 zt4Var, nog<? super R> nogVar, Executor executor) {
        return new z1f<>(context, cVar, obj, obj2, cls, cs0Var, i, i2, priority, kxfVar, xldVar, list, qldVar, zt4Var, nogVar, executor);
    }

    @k07("requestLock")
    private void setErrorPlaceholder() {
        if (canNotifyStatusChanged()) {
            Drawable fallbackDrawable = this.i == null ? getFallbackDrawable() : null;
            if (fallbackDrawable == null) {
                fallbackDrawable = getErrorDrawable();
            }
            if (fallbackDrawable == null) {
                fallbackDrawable = getPlaceholderDrawable();
            }
            this.o.onLoadFailed(fallbackDrawable);
        }
    }

    @Override // defpackage.jld
    public void begin() {
        synchronized (this.d) {
            try {
                assertNotCallingCallbacks();
                this.c.throwIfRecycled();
                this.u = k59.getLogTime();
                Object obj = this.i;
                if (obj == null) {
                    if (z8h.isValidDimensions(this.l, this.m)) {
                        this.A = this.l;
                        this.B = this.m;
                    }
                    onLoadFailed(new ou6("Received null model"), getFallbackDrawable() == null ? 5 : 3);
                    return;
                }
                a aVar = this.w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    onResourceReady(this.s, ig3.MEMORY_CACHE, false);
                    return;
                }
                experimentalNotifyRequestStarted(obj);
                this.a = wu6.beginSectionAsync(E);
                a aVar3 = a.WAITING_FOR_SIZE;
                this.w = aVar3;
                if (z8h.isValidDimensions(this.l, this.m)) {
                    onSizeReady(this.l, this.m);
                } else {
                    this.o.getSize(this);
                }
                a aVar4 = this.w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && canNotifyStatusChanged()) {
                    this.o.onLoadStarted(getPlaceholderDrawable());
                }
                if (G) {
                    logV("finished run method in " + k59.getElapsedMillis(this.u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jld
    public void clear() {
        synchronized (this.d) {
            try {
                assertNotCallingCallbacks();
                this.c.throwIfRecycled();
                a aVar = this.w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                cancel();
                jnd<R> jndVar = this.s;
                if (jndVar != null) {
                    this.s = null;
                } else {
                    jndVar = null;
                }
                if (canNotifyCleared()) {
                    this.o.onLoadCleared(getPlaceholderDrawable());
                }
                wu6.endSectionAsync(E, this.a);
                this.w = aVar2;
                if (jndVar != null) {
                    this.v.release(jndVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nnd
    public Object getLock() {
        this.c.throwIfRecycled();
        return this.d;
    }

    @Override // defpackage.jld
    public boolean isAnyResourceSet() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isCleared() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.CLEARED;
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isComplete() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    @Override // defpackage.jld
    public boolean isEquivalentTo(jld jldVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        cs0<?> cs0Var;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        cs0<?> cs0Var2;
        Priority priority2;
        int size2;
        if (!(jldVar instanceof z1f)) {
            return false;
        }
        synchronized (this.d) {
            try {
                i = this.l;
                i2 = this.m;
                obj = this.i;
                cls = this.j;
                cs0Var = this.k;
                priority = this.n;
                List<xld<R>> list = this.p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        z1f z1fVar = (z1f) jldVar;
        synchronized (z1fVar.d) {
            try {
                i3 = z1fVar.l;
                i4 = z1fVar.m;
                obj2 = z1fVar.i;
                cls2 = z1fVar.j;
                cs0Var2 = z1fVar.k;
                priority2 = z1fVar.n;
                List<xld<R>> list2 = z1fVar.p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i == i3 && i2 == i4 && z8h.bothModelsNullEquivalentOrEquals(obj, obj2) && cls.equals(cls2) && cs0Var.equals(cs0Var2) && priority == priority2 && size == size2;
    }

    @Override // defpackage.jld
    public boolean isRunning() {
        boolean z;
        synchronized (this.d) {
            try {
                a aVar = this.w;
                z = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.nnd
    public void onLoadFailed(ou6 ou6Var) {
        onLoadFailed(ou6Var, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nnd
    public void onResourceReady(jnd<?> jndVar, ig3 ig3Var, boolean z) {
        this.c.throwIfRecycled();
        jnd<?> jndVar2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.t = null;
                    if (jndVar == null) {
                        onLoadFailed(new ou6("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = jndVar.get();
                    try {
                        if (obj != null && this.j.isAssignableFrom(obj.getClass())) {
                            if (canSetResource()) {
                                onResourceReady(jndVar, obj, ig3Var, z);
                                return;
                            }
                            this.s = null;
                            this.w = a.COMPLETE;
                            wu6.endSectionAsync(E, this.a);
                            this.v.release(jndVar);
                            return;
                        }
                        this.s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.j);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(jndVar);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        onLoadFailed(new ou6(sb.toString()));
                        this.v.release(jndVar);
                    } catch (Throwable th) {
                        jndVar2 = jndVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (jndVar2 != null) {
                this.v.release(jndVar2);
            }
            throw th3;
        }
    }

    @Override // defpackage.e4f
    public void onSizeReady(int i, int i2) throws Throwable {
        Object obj;
        this.c.throwIfRecycled();
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = G;
                    if (z) {
                        logV("Got onSizeReady in " + k59.getElapsedMillis(this.u));
                    }
                    if (this.w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        this.w = aVar;
                        float sizeMultiplier = this.k.getSizeMultiplier();
                        this.A = maybeApplySizeMultiplier(i, sizeMultiplier);
                        this.B = maybeApplySizeMultiplier(i2, sizeMultiplier);
                        if (z) {
                            logV("finished setup for calling load in " + k59.getElapsedMillis(this.u));
                        }
                        obj = obj2;
                        try {
                            this.t = this.v.load(this.h, this.i, this.k.getSignature(), this.A, this.B, this.k.getResourceClass(), this.j, this.n, this.k.getDiskCacheStrategy(), this.k.getTransformations(), this.k.isTransformationRequired(), this.k.b(), this.k.getOptions(), this.k.isMemoryCacheable(), this.k.getUseUnlimitedSourceGeneratorsPool(), this.k.getUseAnimationPool(), this.k.getOnlyRetrieveFromCache(), this, this.r);
                            if (this.w != aVar) {
                                this.t = null;
                            }
                            if (z) {
                                logV("finished onSizeReady in " + k59.getElapsedMillis(this.u));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    @Override // defpackage.jld
    public void pause() {
        synchronized (this.d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    private void onLoadFailed(ou6 ou6Var, int i) {
        boolean zOnLoadFailed;
        this.c.throwIfRecycled();
        synchronized (this.d) {
            try {
                ou6Var.setOrigin(this.D);
                int logLevel = this.h.getLogLevel();
                if (logLevel <= i) {
                    Log.w("Glide", "Load failed for " + this.i + " with size [" + this.A + "x" + this.B + "]", ou6Var);
                    if (logLevel <= 4) {
                        ou6Var.logRootCauses("Glide");
                    }
                }
                this.t = null;
                this.w = a.FAILED;
                boolean z = true;
                this.C = true;
                try {
                    List<xld<R>> list = this.p;
                    if (list != null) {
                        Iterator<xld<R>> it = list.iterator();
                        zOnLoadFailed = false;
                        while (it.hasNext()) {
                            zOnLoadFailed |= it.next().onLoadFailed(ou6Var, this.i, this.o, isFirstReadyResource());
                        }
                    } else {
                        zOnLoadFailed = false;
                    }
                    xld<R> xldVar = this.e;
                    if (xldVar == null || !xldVar.onLoadFailed(ou6Var, this.i, this.o, isFirstReadyResource())) {
                        z = false;
                    }
                    if (!(zOnLoadFailed | z)) {
                        setErrorPlaceholder();
                    }
                    this.C = false;
                    notifyLoadFailed();
                    wu6.endSectionAsync(E, this.a);
                } catch (Throwable th) {
                    this.C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @k07("requestLock")
    private void onResourceReady(jnd<R> jndVar, R r, ig3 ig3Var, boolean z) {
        boolean zOnResourceReady;
        boolean zIsFirstReadyResource = isFirstReadyResource();
        this.w = a.COMPLETE;
        this.s = jndVar;
        if (this.h.getLogLevel() <= 3) {
            StringBuilder sb = new StringBuilder();
            sb.append("Finished loading ");
            sb.append(r.getClass().getSimpleName());
            sb.append(" from ");
            sb.append(ig3Var);
            sb.append(" for ");
            sb.append(this.i);
            sb.append(" with size [");
            sb.append(this.A);
            sb.append("x");
            sb.append(this.B);
            sb.append("] in ");
            sb.append(k59.getElapsedMillis(this.u));
            sb.append(" ms");
        }
        boolean z2 = true;
        this.C = true;
        try {
            List<xld<R>> list = this.p;
            if (list != null) {
                Iterator<xld<R>> it = list.iterator();
                zOnResourceReady = false;
                while (it.hasNext()) {
                    zOnResourceReady |= it.next().onResourceReady(r, this.i, this.o, ig3Var, zIsFirstReadyResource);
                }
            } else {
                zOnResourceReady = false;
            }
            xld<R> xldVar = this.e;
            if (xldVar == null || !xldVar.onResourceReady(r, this.i, this.o, ig3Var, zIsFirstReadyResource)) {
                z2 = false;
            }
            if (!(z2 | zOnResourceReady)) {
                this.o.onResourceReady(r, this.q.build(ig3Var, zIsFirstReadyResource));
            }
            this.C = false;
            notifyLoadSuccess();
            wu6.endSectionAsync(E, this.a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }
}
