package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.Keep;
import defpackage.be9;
import defpackage.fpd;
import defpackage.ke6;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lx8;
import defpackage.nrf;
import defpackage.nu7;
import defpackage.pyf;
import defpackage.smd;
import defpackage.yne;
import defpackage.zxh;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ListenableWorker {

    @kya
    public Context a;

    @kya
    public WorkerParameters b;
    public volatile boolean c;
    public boolean d;
    public boolean e;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a, reason: collision with other inner class name */
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final class C0186a extends a {
            public final androidx.work.b a;

            public C0186a() {
                this(androidx.work.b.c);
            }

            public boolean equals(Object o) {
                if (this == o) {
                    return true;
                }
                if (o == null || C0186a.class != o.getClass()) {
                    return false;
                }
                return this.a.equals(((C0186a) o).a);
            }

            @Override // androidx.work.ListenableWorker.a
            @kya
            public androidx.work.b getOutputData() {
                return this.a;
            }

            public int hashCode() {
                return (C0186a.class.getName().hashCode() * 31) + this.a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.a + '}';
            }

            public C0186a(@kya androidx.work.b outputData) {
                this.a = outputData;
            }
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        public static final class b extends a {
            public boolean equals(Object o) {
                if (this == o) {
                    return true;
                }
                return o != null && b.class == o.getClass();
            }

            @Override // androidx.work.ListenableWorker.a
            @kya
            public androidx.work.b getOutputData() {
                return androidx.work.b.c;
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        public static final class c extends a {
            public final androidx.work.b a;

            public c() {
                this(androidx.work.b.c);
            }

            public boolean equals(Object o) {
                if (this == o) {
                    return true;
                }
                if (o == null || c.class != o.getClass()) {
                    return false;
                }
                return this.a.equals(((c) o).a);
            }

            @Override // androidx.work.ListenableWorker.a
            @kya
            public androidx.work.b getOutputData() {
                return this.a;
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.a + '}';
            }

            public c(@kya androidx.work.b outputData) {
                this.a = outputData;
            }
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        public a() {
        }

        @kya
        public static a failure() {
            return new C0186a();
        }

        @kya
        public static a retry() {
            return new b();
        }

        @kya
        public static a success() {
            return new c();
        }

        @kya
        public abstract androidx.work.b getOutputData();

        @kya
        public static a failure(@kya androidx.work.b outputData) {
            return new C0186a(outputData);
        }

        @kya
        public static a success(@kya androidx.work.b outputData) {
            return new c(outputData);
        }
    }

    @Keep
    @nrf({"BanKeepAnnotation"})
    public ListenableWorker(@kya Context appContext, @kya WorkerParameters workerParams) {
        if (appContext == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParams == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.a = appContext;
        this.b = workerParams;
    }

    @kya
    public final Context getApplicationContext() {
        return this.a;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public Executor getBackgroundExecutor() {
        return this.b.getBackgroundExecutor();
    }

    @kya
    public lx8<ke6> getForegroundInfoAsync() {
        yne yneVarCreate = yne.create();
        yneVarCreate.setException(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return yneVarCreate;
    }

    @kya
    public final UUID getId() {
        return this.b.getId();
    }

    @kya
    public final b getInputData() {
        return this.b.getInputData();
    }

    @smd(28)
    @l1b
    public final Network getNetwork() {
        return this.b.getNetwork();
    }

    @nu7(from = 0)
    public final int getRunAttemptCount() {
        return this.b.getRunAttemptCount();
    }

    @kya
    public final Set<String> getTags() {
        return this.b.getTags();
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public pyf getTaskExecutor() {
        return this.b.getTaskExecutor();
    }

    @kya
    @smd(24)
    public final List<String> getTriggeredContentAuthorities() {
        return this.b.getTriggeredContentAuthorities();
    }

    @kya
    @smd(24)
    public final List<Uri> getTriggeredContentUris() {
        return this.b.getTriggeredContentUris();
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public zxh getWorkerFactory() {
        return this.b.getWorkerFactory();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isRunInForeground() {
        return this.e;
    }

    public final boolean isStopped() {
        return this.c;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public final boolean isUsed() {
        return this.d;
    }

    public void onStopped() {
    }

    @kya
    public final lx8<Void> setForegroundAsync(@kya ke6 foregroundInfo) {
        this.e = true;
        return this.b.getForegroundUpdater().setForegroundAsync(getApplicationContext(), getId(), foregroundInfo);
    }

    @kya
    public lx8<Void> setProgressAsync(@kya b data) {
        return this.b.getProgressUpdater().updateProgress(getApplicationContext(), getId(), data);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setRunInForeground(boolean runInForeground) {
        this.e = runInForeground;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public final void setUsed() {
        this.d = true;
    }

    @be9
    @kya
    public abstract lx8<a> startWork();

    @fpd({fpd.a.LIBRARY_GROUP})
    public final void stop() {
        this.c = true;
        onStopped();
    }
}
