package androidx.work;

import android.net.Network;
import android.net.Uri;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me6;
import defpackage.nu7;
import defpackage.pyf;
import defpackage.smd;
import defpackage.uwc;
import defpackage.zxh;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkerParameters {

    @kya
    public UUID a;

    @kya
    public b b;

    @kya
    public Set<String> c;

    @kya
    public a d;
    public int e;

    @kya
    public Executor f;

    @kya
    public pyf g;

    @kya
    public zxh h;

    @kya
    public uwc i;

    @kya
    public me6 j;

    @fpd({fpd.a.LIBRARY_GROUP})
    public static class a {

        @kya
        public List<String> a = Collections.emptyList();

        @kya
        public List<Uri> b = Collections.emptyList();

        @smd(28)
        public Network c;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public WorkerParameters(@kya UUID id, @kya b inputData, @kya Collection<String> tags, @kya a runtimeExtras, @nu7(from = 0) int runAttemptCount, @kya Executor backgroundExecutor, @kya pyf workTaskExecutor, @kya zxh workerFactory, @kya uwc progressUpdater, @kya me6 foregroundUpdater) {
        this.a = id;
        this.b = inputData;
        this.c = new HashSet(tags);
        this.d = runtimeExtras;
        this.e = runAttemptCount;
        this.f = backgroundExecutor;
        this.g = workTaskExecutor;
        this.h = workerFactory;
        this.i = progressUpdater;
        this.j = foregroundUpdater;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public Executor getBackgroundExecutor() {
        return this.f;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public me6 getForegroundUpdater() {
        return this.j;
    }

    @kya
    public UUID getId() {
        return this.a;
    }

    @kya
    public b getInputData() {
        return this.b;
    }

    @smd(28)
    @l1b
    public Network getNetwork() {
        return this.d.c;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public uwc getProgressUpdater() {
        return this.i;
    }

    @nu7(from = 0)
    public int getRunAttemptCount() {
        return this.e;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public a getRuntimeExtras() {
        return this.d;
    }

    @kya
    public Set<String> getTags() {
        return this.c;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public pyf getTaskExecutor() {
        return this.g;
    }

    @kya
    @smd(24)
    public List<String> getTriggeredContentAuthorities() {
        return this.d.a;
    }

    @kya
    @smd(24)
    public List<Uri> getTriggeredContentUris() {
        return this.d.b;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public zxh getWorkerFactory() {
        return this.h;
    }
}
