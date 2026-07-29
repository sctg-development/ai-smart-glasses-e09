package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import androidx.profileinstaller.c;
import defpackage.dp7;
import defpackage.kya;
import defpackage.la4;
import defpackage.smd;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class ProfileInstallerInitializer implements dp7<c> {
    public static final int a = 5000;

    @smd(16)
    public static class a {
        private a() {
        }

        @la4
        public static void postFrameCallback(final Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: gwc
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    runnable.run();
                }
            });
        }
    }

    @smd(28)
    public static class b {
        private b() {
        }

        @la4
        public static Handler createAsync(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    public static class c {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeInBackground(@kya final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: fwc
            @Override // java.lang.Runnable
            public final void run() {
                c.writeProfile(context);
            }
        });
    }

    @smd(16)
    public void d(@kya final Context context) {
        a.postFrameCallback(new Runnable() { // from class: ewc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$delayAfterFirstFrame$0(context);
            }
        });
    }

    @Override // defpackage.dp7
    @kya
    public List<Class<? extends dp7<?>>> dependencies() {
        return Collections.emptyList();
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void lambda$delayAfterFirstFrame$0(@kya final Context context) {
        (Build.VERSION.SDK_INT >= 28 ? b.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new Runnable() { // from class: dwc
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.writeInBackground(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + 5000);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.dp7
    @kya
    public c create(@kya Context context) {
        d(context.getApplicationContext());
        return new c();
    }
}
