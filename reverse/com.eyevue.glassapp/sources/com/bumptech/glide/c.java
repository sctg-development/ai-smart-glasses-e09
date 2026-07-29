package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestOptions;
import defpackage.ajh;
import defpackage.cfd;
import defpackage.k07;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.pj7;
import defpackage.tog;
import defpackage.uq6;
import defpackage.v60;
import defpackage.xld;
import defpackage.zt4;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class c extends ContextWrapper {

    @mkh
    public static final tog<?, ?> k = new uq6();
    public final v60 a;
    public final cfd b;
    public final pj7 c;
    public final a.InterfaceC0229a d;
    public final List<xld<Object>> e;
    public final Map<Class<?>, tog<?, ?>> f;
    public final zt4 g;
    public final d h;
    public final int i;

    @k07("this")
    @l1b
    public RequestOptions j;

    public c(@kya Context context, @kya v60 v60Var, @kya cfd cfdVar, @kya pj7 pj7Var, @kya a.InterfaceC0229a interfaceC0229a, @kya Map<Class<?>, tog<?, ?>> map, @kya List<xld<Object>> list, @kya zt4 zt4Var, @kya d dVar, int i) {
        super(context.getApplicationContext());
        this.a = v60Var;
        this.b = cfdVar;
        this.c = pj7Var;
        this.d = interfaceC0229a;
        this.e = list;
        this.f = map;
        this.g = zt4Var;
        this.h = dVar;
        this.i = i;
    }

    @kya
    public <X> ajh<ImageView, X> buildImageViewTarget(@kya ImageView imageView, @kya Class<X> cls) {
        return this.c.buildTarget(imageView, cls);
    }

    @kya
    public v60 getArrayPool() {
        return this.a;
    }

    public List<xld<Object>> getDefaultRequestListeners() {
        return this.e;
    }

    public synchronized RequestOptions getDefaultRequestOptions() {
        try {
            if (this.j == null) {
                this.j = this.d.build().lock();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.j;
    }

    @kya
    public <T> tog<?, T> getDefaultTransitionOptions(@kya Class<T> cls) {
        tog<?, T> togVar = (tog) this.f.get(cls);
        if (togVar == null) {
            for (Map.Entry<Class<?>, tog<?, ?>> entry : this.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    togVar = (tog) entry.getValue();
                }
            }
        }
        return togVar == null ? (tog<?, T>) k : togVar;
    }

    @kya
    public zt4 getEngine() {
        return this.g;
    }

    public d getExperiments() {
        return this.h;
    }

    public int getLogLevel() {
        return this.i;
    }

    @kya
    public cfd getRegistry() {
        return this.b;
    }
}
