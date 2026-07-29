package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import defpackage.ayh;
import defpackage.bd6;
import defpackage.dgg;
import defpackage.dwg;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.k07;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lp2;
import defpackage.smd;
import defpackage.vd6;
import defpackage.wja;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public class e extends androidx.emoji2.text.c.d {
    public static final b k = new b();

    public static class a extends d {
        public final long a;
        public long b;

        public a(long j) {
            this.a = j;
        }

        @Override // androidx.emoji2.text.e.d
        public long getRetryDelay() {
            if (this.b == 0) {
                this.b = SystemClock.uptimeMillis();
                return 0L;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.b;
            if (jUptimeMillis > this.a) {
                return -1L;
            }
            return Math.min(Math.max(jUptimeMillis, 1000L), this.a - jUptimeMillis);
        }
    }

    @fpd({fpd.a.LIBRARY})
    public static class b {
        @l1b
        public Typeface buildTypeface(@kya Context context, @kya vd6.c cVar) throws PackageManager.NameNotFoundException {
            return vd6.buildTypeface(context, null, new vd6.c[]{cVar});
        }

        @kya
        public vd6.b fetchFonts(@kya Context context, @kya bd6 bd6Var) throws PackageManager.NameNotFoundException {
            return vd6.fetchFonts(context, null, bd6Var);
        }

        public void registerObserver(@kya Context context, @kya Uri uri, @kya ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        public void unregisterObserver(@kya Context context, @kya ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    public static class c implements androidx.emoji2.text.c.j {
        public static final String l = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";

        @kya
        public final Context a;

        @kya
        public final bd6 b;

        @kya
        public final b c;

        @kya
        public final Object d = new Object();

        @k07("mLock")
        @l1b
        public Handler e;

        @k07("mLock")
        @l1b
        public Executor f;

        @k07("mLock")
        @l1b
        public ThreadPoolExecutor g;

        @k07("mLock")
        @l1b
        public d h;

        @k07("mLock")
        @l1b
        public androidx.emoji2.text.c.k i;

        @k07("mLock")
        @l1b
        public ContentObserver j;

        @k07("mLock")
        @l1b
        public Runnable k;

        public class a extends ContentObserver {
            public a(Handler handler) {
                super(handler);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                c.this.b();
            }
        }

        public c(@kya Context context, @kya bd6 bd6Var, @kya b bVar) {
            fqc.checkNotNull(context, "Context cannot be null");
            fqc.checkNotNull(bd6Var, "FontRequest cannot be null");
            this.a = context.getApplicationContext();
            this.b = bd6Var;
            this.c = bVar;
        }

        private void cleanUp() {
            synchronized (this.d) {
                try {
                    this.i = null;
                    ContentObserver contentObserver = this.j;
                    if (contentObserver != null) {
                        this.c.unregisterObserver(this.a, contentObserver);
                        this.j = null;
                    }
                    Handler handler = this.e;
                    if (handler != null) {
                        handler.removeCallbacks(this.k);
                    }
                    this.e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f = null;
                    this.g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @ayh
        private vd6.c retrieveFontInfo() {
            try {
                vd6.b bVarFetchFonts = this.c.fetchFonts(this.a, this.b);
                if (bVarFetchFonts.getStatusCode() == 0) {
                    vd6.c[] fonts = bVarFetchFonts.getFonts();
                    if (fonts == null || fonts.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return fonts[0];
                }
                throw new RuntimeException("fetchFonts failed (" + bVarFetchFonts.getStatusCode() + wja.d);
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException("provider not found", e);
            }
        }

        @smd(19)
        @ayh
        private void scheduleRetry(Uri uri, long j) {
            synchronized (this.d) {
                try {
                    Handler handlerD = this.e;
                    if (handlerD == null) {
                        handlerD = lp2.d();
                        this.e = handlerD;
                    }
                    if (this.j == null) {
                        a aVar = new a(handlerD);
                        this.j = aVar;
                        this.c.registerObserver(this.a, uri, aVar);
                    }
                    if (this.k == null) {
                        this.k = new Runnable() { // from class: dd6
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.b();
                            }
                        };
                    }
                    handlerD.postDelayed(this.k, j);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @smd(19)
        @ayh
        public void a() {
            synchronized (this.d) {
                try {
                    if (this.i == null) {
                        return;
                    }
                    try {
                        vd6.c cVarRetrieveFontInfo = retrieveFontInfo();
                        int resultCode = cVarRetrieveFontInfo.getResultCode();
                        if (resultCode == 2) {
                            synchronized (this.d) {
                                try {
                                    d dVar = this.h;
                                    if (dVar != null) {
                                        long retryDelay = dVar.getRetryDelay();
                                        if (retryDelay >= 0) {
                                            scheduleRetry(cVarRetrieveFontInfo.getUri(), retryDelay);
                                            return;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (resultCode != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + resultCode + wja.d);
                        }
                        try {
                            dgg.beginSection(l);
                            Typeface typefaceBuildTypeface = this.c.buildTypeface(this.a, cVarRetrieveFontInfo);
                            ByteBuffer byteBufferMmap = dwg.mmap(this.a, null, cVarRetrieveFontInfo.getUri());
                            if (byteBufferMmap == null || typefaceBuildTypeface == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            f fVarCreate = f.create(typefaceBuildTypeface, byteBufferMmap);
                            dgg.endSection();
                            synchronized (this.d) {
                                try {
                                    androidx.emoji2.text.c.k kVar = this.i;
                                    if (kVar != null) {
                                        kVar.onLoaded(fVarCreate);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            cleanUp();
                        } catch (Throwable th3) {
                            dgg.endSection();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        synchronized (this.d) {
                            try {
                                androidx.emoji2.text.c.k kVar2 = this.i;
                                if (kVar2 != null) {
                                    kVar2.onFailed(th4);
                                }
                                cleanUp();
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }

        @smd(19)
        public void b() {
            synchronized (this.d) {
                try {
                    if (this.i == null) {
                        return;
                    }
                    if (this.f == null) {
                        ThreadPoolExecutor threadPoolExecutorC = lp2.c("emojiCompat");
                        this.g = threadPoolExecutorC;
                        this.f = threadPoolExecutorC;
                    }
                    this.f.execute(new Runnable() { // from class: cd6
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.emoji2.text.c.j
        @smd(19)
        public void load(@kya androidx.emoji2.text.c.k kVar) {
            fqc.checkNotNull(kVar, "LoaderCallback cannot be null");
            synchronized (this.d) {
                this.i = kVar;
            }
            b();
        }

        public void setExecutor(@kya Executor executor) {
            synchronized (this.d) {
                this.f = executor;
            }
        }

        public void setRetryPolicy(@l1b d dVar) {
            synchronized (this.d) {
                this.h = dVar;
            }
        }
    }

    public static abstract class d {
        public abstract long getRetryDelay();
    }

    public e(@kya Context context, @kya bd6 bd6Var) {
        super(new c(context, bd6Var, k));
    }

    @kya
    @Deprecated
    public e setHandler(@l1b Handler handler) {
        if (handler == null) {
            return this;
        }
        setLoadingExecutor(lp2.b(handler));
        return this;
    }

    @kya
    public e setLoadingExecutor(@kya Executor executor) {
        ((c) a()).setExecutor(executor);
        return this;
    }

    @kya
    public e setRetryPolicy(@l1b d dVar) {
        ((c) a()).setRetryPolicy(dVar);
        return this;
    }

    @fpd({fpd.a.LIBRARY})
    public e(@kya Context context, @kya bd6 bd6Var, @kya b bVar) {
        super(new c(context, bd6Var, bVar));
    }
}
