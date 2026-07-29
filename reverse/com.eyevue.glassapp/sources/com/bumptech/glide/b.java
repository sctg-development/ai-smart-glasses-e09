package com.bumptech.glide;

import android.content.Context;
import android.os.Build;
import com.bumptech.glide.request.RequestOptions;
import defpackage.bmd;
import defpackage.cc9;
import defpackage.dc9;
import defpackage.eaa;
import defpackage.ix7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.no3;
import defpackage.o74;
import defpackage.pu6;
import defpackage.rc9;
import defpackage.t60;
import defpackage.tog;
import defpackage.v60;
import defpackage.vaa;
import defpackage.xld;
import defpackage.xs2;
import defpackage.y11;
import defpackage.z11;
import defpackage.zpc;
import defpackage.zt4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public zt4 c;
    public y11 d;
    public v60 e;
    public eaa f;
    public pu6 g;
    public pu6 h;
    public o74.a i;
    public vaa j;
    public xs2 k;

    @l1b
    public bmd.b n;
    public pu6 o;
    public boolean p;

    @l1b
    public List<xld<Object>> q;
    public final Map<Class<?>, tog<?, ?>> a = new t60();
    public final com.bumptech.glide.d.a b = new com.bumptech.glide.d.a();
    public int l = 4;
    public com.bumptech.glide.a.InterfaceC0229a m = new a();

    public class a implements com.bumptech.glide.a.InterfaceC0229a {
        public a() {
        }

        @Override // com.bumptech.glide.a.InterfaceC0229a
        @kya
        public RequestOptions build() {
            return new RequestOptions();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.b$b, reason: collision with other inner class name */
    public class C0230b implements com.bumptech.glide.a.InterfaceC0229a {
        public final /* synthetic */ RequestOptions a;

        public C0230b(RequestOptions requestOptions) {
            this.a = requestOptions;
        }

        @Override // com.bumptech.glide.a.InterfaceC0229a
        @kya
        public RequestOptions build() {
            RequestOptions requestOptions = this.a;
            return requestOptions != null ? requestOptions : new RequestOptions();
        }
    }

    public static final class c implements com.bumptech.glide.d.b {
    }

    public static final class d implements com.bumptech.glide.d.b {
    }

    public static final class e implements com.bumptech.glide.d.b {
    }

    public static final class f implements com.bumptech.glide.d.b {
        public final int a;

        public f(int i) {
            this.a = i;
        }
    }

    public static final class g implements com.bumptech.glide.d.b {
        private g() {
        }
    }

    @kya
    public com.bumptech.glide.a a(@kya Context context) {
        if (this.g == null) {
            this.g = pu6.newSourceExecutor();
        }
        if (this.h == null) {
            this.h = pu6.newDiskCacheExecutor();
        }
        if (this.o == null) {
            this.o = pu6.newAnimationExecutor();
        }
        if (this.j == null) {
            this.j = new vaa.a(context).build();
        }
        if (this.k == null) {
            this.k = new no3();
        }
        if (this.d == null) {
            int bitmapPoolSize = this.j.getBitmapPoolSize();
            if (bitmapPoolSize > 0) {
                this.d = new dc9(bitmapPoolSize);
            } else {
                this.d = new z11();
            }
        }
        if (this.e == null) {
            this.e = new cc9(this.j.getArrayPoolSizeInBytes());
        }
        if (this.f == null) {
            this.f = new rc9(this.j.getMemoryCacheSize());
        }
        if (this.i == null) {
            this.i = new ix7(context);
        }
        if (this.c == null) {
            this.c = new zt4(this.f, this.i, this.h, this.g, pu6.newUnlimitedSourceExecutor(), this.o, this.p);
        }
        List<xld<Object>> list = this.q;
        if (list == null) {
            this.q = Collections.emptyList();
        } else {
            this.q = Collections.unmodifiableList(list);
        }
        com.bumptech.glide.d dVarC = this.b.c();
        return new com.bumptech.glide.a(context, this.c, this.f, this.d, this.e, new bmd(this.n, dVarC), this.k, this.l, this.m, this.a, this.q, dVarC);
    }

    @kya
    public b addGlobalRequestListener(@kya xld<Object> xldVar) {
        if (this.q == null) {
            this.q = new ArrayList();
        }
        this.q.add(xldVar);
        return this;
    }

    public b b(zt4 zt4Var) {
        this.c = zt4Var;
        return this;
    }

    public void c(@l1b bmd.b bVar) {
        this.n = bVar;
    }

    @kya
    public b setAnimationExecutor(@l1b pu6 pu6Var) {
        this.o = pu6Var;
        return this;
    }

    @kya
    public b setArrayPool(@l1b v60 v60Var) {
        this.e = v60Var;
        return this;
    }

    @kya
    public b setBitmapPool(@l1b y11 y11Var) {
        this.d = y11Var;
        return this;
    }

    @kya
    public b setConnectivityMonitorFactory(@l1b xs2 xs2Var) {
        this.k = xs2Var;
        return this;
    }

    @kya
    public b setDefaultRequestOptions(@l1b RequestOptions requestOptions) {
        return setDefaultRequestOptions(new C0230b(requestOptions));
    }

    @kya
    public <T> b setDefaultTransitionOptions(@kya Class<T> cls, @l1b tog<?, T> togVar) {
        this.a.put(cls, togVar);
        return this;
    }

    @kya
    public b setDiskCache(@l1b o74.a aVar) {
        this.i = aVar;
        return this;
    }

    @kya
    public b setDiskCacheExecutor(@l1b pu6 pu6Var) {
        this.h = pu6Var;
        return this;
    }

    public b setEnableImageDecoderForAnimatedWebp(boolean z) {
        this.b.d(new c(), z);
        return this;
    }

    public b setImageDecoderEnabledForBitmaps(boolean z) {
        this.b.d(new d(), z && Build.VERSION.SDK_INT >= 29);
        return this;
    }

    @kya
    public b setIsActiveResourceRetentionAllowed(boolean z) {
        this.p = z;
        return this;
    }

    @kya
    public b setLogLevel(int i) {
        if (i < 2 || i > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.l = i;
        return this;
    }

    public b setLogRequestOrigins(boolean z) {
        this.b.d(new e(), z);
        return this;
    }

    @kya
    public b setMemoryCache(@l1b eaa eaaVar) {
        this.f = eaaVar;
        return this;
    }

    @kya
    public b setMemorySizeCalculator(@kya vaa.a aVar) {
        return setMemorySizeCalculator(aVar.build());
    }

    @Deprecated
    public b setResizeExecutor(@l1b pu6 pu6Var) {
        return setSourceExecutor(pu6Var);
    }

    @kya
    public b setSourceExecutor(@l1b pu6 pu6Var) {
        this.g = pu6Var;
        return this;
    }

    @kya
    public b setDefaultRequestOptions(@kya com.bumptech.glide.a.InterfaceC0229a interfaceC0229a) {
        this.m = (com.bumptech.glide.a.InterfaceC0229a) zpc.checkNotNull(interfaceC0229a);
        return this;
    }

    @kya
    public b setMemorySizeCalculator(@l1b vaa vaaVar) {
        this.j = vaaVar;
        return this;
    }
}
