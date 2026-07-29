package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestOptions;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class zld implements ComponentCallbacks2, hs8, nga<RequestBuilder<Drawable>> {
    public static final RequestOptions M = RequestOptions.decodeTypeOf(Bitmap.class).lock();
    public static final RequestOptions N = RequestOptions.decodeTypeOf(GifDrawable.class).lock();
    public static final RequestOptions Q = RequestOptions.diskCacheStrategyOf(q74.c).priority(Priority.LOW).skipMemoryCache(true);
    public final vs2 C;
    public final CopyOnWriteArrayList<xld<Object>> F;

    @k07("this")
    public RequestOptions H;
    public boolean L;
    public final com.bumptech.glide.a a;
    public final Context b;
    public final xr8 c;

    @k07("this")
    public final hmd d;

    @k07("this")
    public final cmd e;

    @k07("this")
    public final kyf f;
    public final Runnable m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zld zldVar = zld.this;
            zldVar.c.addListener(zldVar);
        }
    }

    public static class b extends rd3<View, Object> {
        public b(@kya View view) {
            super(view);
        }

        @Override // defpackage.rd3
        public void a(@l1b Drawable drawable) {
        }

        @Override // defpackage.kxf
        public void onLoadFailed(@l1b Drawable drawable) {
        }

        @Override // defpackage.kxf
        public void onResourceReady(@kya Object obj, @l1b jog<? super Object> jogVar) {
        }
    }

    public class c implements vs2.a {

        @k07("RequestManager.this")
        public final hmd a;

        public c(hmd hmdVar) {
            this.a = hmdVar;
        }

        @Override // vs2.a
        public void onConnectivityChanged(boolean z) {
            if (z) {
                synchronized (zld.this) {
                    this.a.restartRequests();
                }
            }
        }
    }

    public zld(@kya com.bumptech.glide.a aVar, @kya xr8 xr8Var, @kya cmd cmdVar, @kya Context context) {
        this(aVar, xr8Var, cmdVar, new hmd(), aVar.a(), context);
    }

    private void untrackOrDelegate(@kya kxf<?> kxfVar) {
        boolean zF = f(kxfVar);
        jld request = kxfVar.getRequest();
        if (zF || this.a.d(kxfVar) || request == null) {
            return;
        }
        kxfVar.setRequest(null);
        request.clear();
    }

    private synchronized void updateRequestOptions(@kya RequestOptions requestOptions) {
        this.H = this.H.apply(requestOptions);
    }

    public List<xld<Object>> a() {
        return this.F;
    }

    public zld addDefaultRequestListener(xld<Object> xldVar) {
        this.F.add(xldVar);
        return this;
    }

    @kya
    public synchronized zld applyDefaultRequestOptions(@kya RequestOptions requestOptions) {
        updateRequestOptions(requestOptions);
        return this;
    }

    @vv1
    @kya
    public <ResourceType> RequestBuilder<ResourceType> as(@kya Class<ResourceType> cls) {
        return new RequestBuilder<>(this.a, this, cls, this.b);
    }

    @vv1
    @kya
    public RequestBuilder<Bitmap> asBitmap() {
        return as(Bitmap.class).apply((cs0<?>) M);
    }

    @vv1
    @kya
    public RequestBuilder<Drawable> asDrawable() {
        return as(Drawable.class);
    }

    @vv1
    @kya
    public RequestBuilder<File> asFile() {
        return as(File.class).apply((cs0<?>) RequestOptions.skipMemoryCacheOf(true));
    }

    @vv1
    @kya
    public RequestBuilder<GifDrawable> asGif() {
        return as(GifDrawable.class).apply((cs0<?>) N);
    }

    public synchronized RequestOptions b() {
        return this.H;
    }

    @kya
    public <T> tog<?, T> c(Class<T> cls) {
        return this.a.b().getDefaultTransitionOptions(cls);
    }

    public void clear(@kya View view) {
        clear(new b(view));
    }

    public synchronized void d(@kya RequestOptions requestOptions) {
        this.H = requestOptions.mo1047clone().autoClone();
    }

    @vv1
    @kya
    public RequestBuilder<File> download(@l1b Object obj) {
        return downloadOnly().load(obj);
    }

    @vv1
    @kya
    public RequestBuilder<File> downloadOnly() {
        return as(File.class).apply((cs0<?>) Q);
    }

    public synchronized void e(@kya kxf<?> kxfVar, @kya jld jldVar) {
        this.f.track(kxfVar);
        this.d.runRequest(jldVar);
    }

    public synchronized boolean f(@kya kxf<?> kxfVar) {
        jld request = kxfVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.d.clearAndRemove(request)) {
            return false;
        }
        this.f.untrack(kxfVar);
        kxfVar.setRequest(null);
        return true;
    }

    public synchronized boolean isPaused() {
        return this.d.isPaused();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // defpackage.hs8
    public synchronized void onDestroy() {
        try {
            this.f.onDestroy();
            Iterator<kxf<?>> it = this.f.getAll().iterator();
            while (it.hasNext()) {
                clear(it.next());
            }
            this.f.clear();
            this.d.clearRequests();
            this.c.removeListener(this);
            this.c.removeListener(this.C);
            z8h.removeCallbacksOnUiThread(this.m);
            this.a.e(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // defpackage.hs8
    public synchronized void onStart() {
        resumeRequests();
        this.f.onStart();
    }

    @Override // defpackage.hs8
    public synchronized void onStop() {
        pauseRequests();
        this.f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.L) {
            pauseAllRequestsRecursive();
        }
    }

    public synchronized void pauseAllRequests() {
        this.d.pauseAllRequests();
    }

    public synchronized void pauseAllRequestsRecursive() {
        pauseAllRequests();
        Iterator<zld> it = this.e.getDescendants().iterator();
        while (it.hasNext()) {
            it.next().pauseAllRequests();
        }
    }

    public synchronized void pauseRequests() {
        this.d.pauseRequests();
    }

    public synchronized void pauseRequestsRecursive() {
        pauseRequests();
        Iterator<zld> it = this.e.getDescendants().iterator();
        while (it.hasNext()) {
            it.next().pauseRequests();
        }
    }

    public synchronized void resumeRequests() {
        this.d.resumeRequests();
    }

    public synchronized void resumeRequestsRecursive() {
        z8h.assertMainThread();
        resumeRequests();
        Iterator<zld> it = this.e.getDescendants().iterator();
        while (it.hasNext()) {
            it.next().resumeRequests();
        }
    }

    @kya
    public synchronized zld setDefaultRequestOptions(@kya RequestOptions requestOptions) {
        d(requestOptions);
        return this;
    }

    public void setPauseAllRequestsOnTrimMemoryModerate(boolean z) {
        this.L = z;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + qqh.e;
    }

    public void clear(@l1b kxf<?> kxfVar) {
        if (kxfVar == null) {
            return;
        }
        untrackOrDelegate(kxfVar);
    }

    public zld(com.bumptech.glide.a aVar, xr8 xr8Var, cmd cmdVar, hmd hmdVar, xs2 xs2Var, Context context) {
        this.f = new kyf();
        a aVar2 = new a();
        this.m = aVar2;
        this.a = aVar;
        this.c = xr8Var;
        this.e = cmdVar;
        this.d = hmdVar;
        this.b = context;
        vs2 vs2VarBuild = xs2Var.build(context.getApplicationContext(), new c(hmdVar));
        this.C = vs2VarBuild;
        if (z8h.isOnBackgroundThread()) {
            z8h.postOnUiThread(aVar2);
        } else {
            xr8Var.addListener(this);
        }
        xr8Var.addListener(vs2VarBuild);
        this.F = new CopyOnWriteArrayList<>(aVar.b().getDefaultRequestListeners());
        d(aVar.b().getDefaultRequestOptions());
        aVar.c(this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<Drawable> load(@l1b Bitmap bitmap) {
        return asDrawable().load(bitmap);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<Drawable> load(@l1b Drawable drawable) {
        return asDrawable().load(drawable);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<Drawable> load(@l1b String str) {
        return asDrawable().load(str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<Drawable> load(@l1b Uri uri) {
        return asDrawable().load(uri);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<Drawable> load(@l1b File file) {
        return asDrawable().load(file);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<Drawable> load(@i7d @l1b @ui4 Integer num) {
        return asDrawable().load(num);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @Deprecated
    public RequestBuilder<Drawable> load(@l1b URL url) {
        return asDrawable().load(url);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<Drawable> load(@l1b byte[] bArr) {
        return asDrawable().load(bArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<Drawable> load(@l1b Object obj) {
        return asDrawable().load(obj);
    }
}
