package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.j;
import defpackage.ayh;
import defpackage.dgg;
import defpackage.dp7;
import defpackage.js8;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lp2;
import defpackage.smd;
import defpackage.uq3;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public class EmojiCompatInitializer implements dp7<Boolean> {
    public static final long a = 500;
    public static final String b = "EmojiCompatInitializer";

    public class a implements uq3 {
        public final /* synthetic */ j a;

        public a(j jVar) {
            this.a = jVar;
        }

        @Override // defpackage.uq3
        public void onResume(@kya js8 js8Var) {
            EmojiCompatInitializer.this.b();
            this.a.removeObserver(this);
        }
    }

    @smd(19)
    public static class b extends androidx.emoji2.text.c.d {
        public b(Context context) {
            super(new c(context));
            setMetadataLoadStrategy(1);
        }
    }

    @smd(19)
    public static class c implements androidx.emoji2.text.c.j {
        public final Context a;

        public class a extends androidx.emoji2.text.c.k {
            public final /* synthetic */ androidx.emoji2.text.c.k a;
            public final /* synthetic */ ThreadPoolExecutor b;

            public a(androidx.emoji2.text.c.k kVar, ThreadPoolExecutor threadPoolExecutor) {
                this.a = kVar;
                this.b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.c.k
            public void onFailed(@l1b Throwable th) {
                try {
                    this.a.onFailed(th);
                } finally {
                    this.b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.c.k
            public void onLoaded(@kya f fVar) {
                try {
                    this.a.onLoaded(fVar);
                } finally {
                    this.b.shutdown();
                }
            }
        }

        public c(Context context) {
            this.a = context.getApplicationContext();
        }

        @ayh
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void lambda$load$0(@kya androidx.emoji2.text.c.k kVar, @kya ThreadPoolExecutor threadPoolExecutor) {
            try {
                e eVarCreate = androidx.emoji2.text.a.create(this.a);
                if (eVarCreate == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                eVarCreate.setLoadingExecutor(threadPoolExecutor);
                eVarCreate.a().load(new a(kVar, threadPoolExecutor));
            } catch (Throwable th) {
                kVar.onFailed(th);
                threadPoolExecutor.shutdown();
            }
        }

        @Override // androidx.emoji2.text.c.j
        public void load(@kya final androidx.emoji2.text.c.k kVar) {
            final ThreadPoolExecutor threadPoolExecutorC = lp2.c(EmojiCompatInitializer.b);
            threadPoolExecutorC.execute(new Runnable() { // from class: mq4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$load$0(kVar, threadPoolExecutorC);
                }
            });
        }
    }

    public static class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                dgg.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                if (androidx.emoji2.text.c.isConfigured()) {
                    androidx.emoji2.text.c.get().load();
                }
            } finally {
                dgg.endSection();
            }
        }
    }

    @smd(19)
    public void a(@kya Context context) {
        j lifecycle = ((js8) androidx.startup.a.getInstance(context).initializeComponent(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.addObserver(new a(lifecycle));
    }

    @smd(19)
    public void b() {
        lp2.d().postDelayed(new d(), 500L);
    }

    @Override // defpackage.dp7
    @kya
    public List<Class<? extends dp7<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.dp7
    @kya
    public Boolean create(@kya Context context) {
        androidx.emoji2.text.c.init(new b(context));
        a(context);
        return Boolean.TRUE;
    }
}
