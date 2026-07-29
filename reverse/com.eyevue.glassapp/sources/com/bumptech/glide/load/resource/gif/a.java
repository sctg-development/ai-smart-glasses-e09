package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.request.RequestOptions;
import defpackage.cs0;
import defpackage.h3b;
import defpackage.hd3;
import defpackage.jog;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lng;
import defpackage.md8;
import defpackage.mkh;
import defpackage.q74;
import defpackage.y11;
import defpackage.z8h;
import defpackage.zld;
import defpackage.zpc;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public final GifDecoder a;
    public final Handler b;
    public final List<b> c;
    public final zld d;
    public final y11 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public RequestBuilder<Bitmap> i;
    public C0234a j;
    public boolean k;
    public C0234a l;
    public Bitmap m;
    public lng<Bitmap> n;
    public C0234a o;

    @l1b
    public d p;
    public int q;
    public int r;
    public int s;

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.gif.a$a, reason: collision with other inner class name */
    @mkh
    public static class C0234a extends hd3<Bitmap> {
        public final Handler d;
        public final int e;
        public final long f;
        public Bitmap m;

        public C0234a(Handler handler, int i, long j) {
            this.d = handler;
            this.e = i;
            this.f = j;
        }

        public Bitmap a() {
            return this.m;
        }

        @Override // defpackage.kxf
        public void onLoadCleared(@l1b Drawable drawable) {
            this.m = null;
        }

        @Override // defpackage.kxf
        public /* bridge */ /* synthetic */ void onResourceReady(@kya Object obj, @l1b jog jogVar) {
            onResourceReady((Bitmap) obj, (jog<? super Bitmap>) jogVar);
        }

        public void onResourceReady(@kya Bitmap bitmap, @l1b jog<? super Bitmap> jogVar) {
            this.m = bitmap;
            this.d.sendMessageAtTime(this.d.obtainMessage(1, this), this.f);
        }
    }

    public interface b {
        void onFrameReady();
    }

    public class c implements Handler.Callback {
        public static final int b = 1;
        public static final int c = 2;

        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                a.this.l((C0234a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            a.this.d.clear((C0234a) message.obj);
            return false;
        }
    }

    @mkh
    public interface d {
        void onFrameReady();
    }

    public a(com.bumptech.glide.a aVar, GifDecoder gifDecoder, int i, int i2, lng<Bitmap> lngVar, Bitmap bitmap) {
        this(aVar.getBitmapPool(), com.bumptech.glide.a.with(aVar.getContext()), gifDecoder, null, getRequestBuilder(com.bumptech.glide.a.with(aVar.getContext()), i, i2), lngVar, bitmap);
    }

    private static md8 getFrameSignature() {
        return new h3b(Double.valueOf(Math.random()));
    }

    private static RequestBuilder<Bitmap> getRequestBuilder(zld zldVar, int i, int i2) {
        return zldVar.asBitmap().apply((cs0<?>) RequestOptions.diskCacheStrategyOf(q74.b).useAnimationPool(true).skipMemoryCache(true).override(i, i2));
    }

    private void loadNextFrame() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            zpc.checkArgument(this.o == null, "Pending target must be null when starting from the first frame");
            this.a.resetFrameIndex();
            this.h = false;
        }
        C0234a c0234a = this.o;
        if (c0234a != null) {
            this.o = null;
            l(c0234a);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.a.getNextDelay());
        this.a.advance();
        this.l = new C0234a(this.b, this.a.getCurrentFrameIndex(), jUptimeMillis);
        this.i.apply((cs0<?>) RequestOptions.signatureOf(getFrameSignature())).load((Object) this.a).into(this.l);
    }

    private void recycleFirstFrame() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.put(bitmap);
            this.m = null;
        }
    }

    private void start() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        loadNextFrame();
    }

    private void stop() {
        this.f = false;
    }

    public void a() {
        this.c.clear();
        recycleFirstFrame();
        stop();
        C0234a c0234a = this.j;
        if (c0234a != null) {
            this.d.clear(c0234a);
            this.j = null;
        }
        C0234a c0234a2 = this.l;
        if (c0234a2 != null) {
            this.d.clear(c0234a2);
            this.l = null;
        }
        C0234a c0234a3 = this.o;
        if (c0234a3 != null) {
            this.d.clear(c0234a3);
            this.o = null;
        }
        this.a.clear();
        this.k = true;
    }

    public ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    public Bitmap c() {
        C0234a c0234a = this.j;
        return c0234a != null ? c0234a.a() : this.m;
    }

    public int d() {
        C0234a c0234a = this.j;
        if (c0234a != null) {
            return c0234a.e;
        }
        return -1;
    }

    public Bitmap e() {
        return this.m;
    }

    public int f() {
        return this.a.getFrameCount();
    }

    public lng<Bitmap> g() {
        return this.n;
    }

    public int h() {
        return this.s;
    }

    public int i() {
        return this.a.getTotalIterationCount();
    }

    public int j() {
        return this.a.getByteSize() + this.q;
    }

    public int k() {
        return this.r;
    }

    @mkh
    public void l(C0234a c0234a) {
        d dVar = this.p;
        if (dVar != null) {
            dVar.onFrameReady();
        }
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, c0234a).sendToTarget();
            return;
        }
        if (!this.f) {
            if (this.h) {
                this.b.obtainMessage(2, c0234a).sendToTarget();
                return;
            } else {
                this.o = c0234a;
                return;
            }
        }
        if (c0234a.a() != null) {
            recycleFirstFrame();
            C0234a c0234a2 = this.j;
            this.j = c0234a;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                this.c.get(size).onFrameReady();
            }
            if (c0234a2 != null) {
                this.b.obtainMessage(2, c0234a2).sendToTarget();
            }
        }
        loadNextFrame();
    }

    public void m(lng<Bitmap> lngVar, Bitmap bitmap) {
        this.n = (lng) zpc.checkNotNull(lngVar);
        this.m = (Bitmap) zpc.checkNotNull(bitmap);
        this.i = this.i.apply((cs0<?>) new RequestOptions().transform(lngVar));
        this.q = z8h.getBitmapByteSize(bitmap);
        this.r = bitmap.getWidth();
        this.s = bitmap.getHeight();
    }

    public void n() {
        zpc.checkArgument(!this.f, "Can't restart a running animation");
        this.h = true;
        C0234a c0234a = this.o;
        if (c0234a != null) {
            this.d.clear(c0234a);
            this.o = null;
        }
    }

    public void o(b bVar) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.c.isEmpty();
        this.c.add(bVar);
        if (zIsEmpty) {
            start();
        }
    }

    public void p(b bVar) {
        this.c.remove(bVar);
        if (this.c.isEmpty()) {
            stop();
        }
    }

    @mkh
    public void setOnEveryFrameReadyListener(@l1b d dVar) {
        this.p = dVar;
    }

    public a(y11 y11Var, zld zldVar, GifDecoder gifDecoder, Handler handler, RequestBuilder<Bitmap> requestBuilder, lng<Bitmap> lngVar, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = zldVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = y11Var;
        this.b = handler;
        this.i = requestBuilder;
        this.a = gifDecoder;
        m(lngVar, bitmap);
    }
}
