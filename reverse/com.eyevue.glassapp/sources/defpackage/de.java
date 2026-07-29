package defpackage;

import android.os.Looper;
import android.util.Log;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* JADX INFO: loaded from: classes.dex */
public final class de {
    public static final boolean a = false;

    @dza
    public static final kk8 b = mm8.lazy(a.a);

    @dza
    public static final String c = "ComposeInternal";
    public static final long d;

    public static final class a extends ah8 implements dm6<fia> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final fia invoke() {
            return Looper.getMainLooper() != null ? ko3.a : q9e.a;
        }
    }

    static {
        long id;
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        d = id;
    }

    @dza
    public static final eoa createSnapshotMutableDoubleState(double d2) {
        return new ParcelableSnapshotMutableDoubleState(d2);
    }

    @dza
    public static final loa createSnapshotMutableFloatState(float f) {
        return new ParcelableSnapshotMutableFloatState(f);
    }

    @dza
    public static final uoa createSnapshotMutableIntState(int i) {
        return new ParcelableSnapshotMutableIntState(i);
    }

    @dza
    public static final gpa createSnapshotMutableLongState(long j) {
        return new ParcelableSnapshotMutableLongState(j);
    }

    @dza
    public static final <T> g7f<T> createSnapshotMutableState(T t, @dza h7f<T> h7fVar) {
        return new ParcelableSnapshotMutableState(t, h7fVar);
    }

    @dza
    public static final fia getDefaultMonotonicFrameClock() {
        return (fia) b.getValue();
    }

    @qz3(message = "MonotonicFrameClocks are not globally applicable across platforms. Use an appropriate local clock.")
    public static /* synthetic */ void getDefaultMonotonicFrameClock$annotations() {
    }

    public static final long getMainThreadId() {
        return d;
    }

    public static final void logError(@dza String str, @dza Throwable th) {
        Log.e(c, str, th);
    }
}
