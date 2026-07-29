package androidx.media3.exoplayer;

import defpackage.f4h;
import defpackage.gcg;
import defpackage.gn;
import defpackage.l45;
import defpackage.pgg;
import defpackage.q49;
import defpackage.q8a;
import defpackage.uic;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface j {

    @Deprecated
    public static final q8a.b a = new q8a.b(new Object());

    public static final class a {
        public final uic a;
        public final gcg b;
        public final q8a.b c;
        public final long d;
        public final long e;
        public final float f;
        public final boolean g;
        public final boolean h;
        public final long i;
        public final long j;

        public a(uic uicVar, gcg gcgVar, q8a.b bVar, long j, long j2, float f, boolean z, boolean z2, long j3, long j4) {
            this.a = uicVar;
            this.b = gcgVar;
            this.c = bVar;
            this.d = j;
            this.e = j2;
            this.f = f;
            this.g = z;
            this.h = z2;
            this.i = j3;
            this.j = j4;
        }
    }

    gn getAllocator();

    default long getBackBufferDurationUs(uic uicVar) {
        return getBackBufferDurationUs();
    }

    default void onPrepared(uic uicVar) {
        onPrepared();
    }

    default void onReleased(uic uicVar) {
        onReleased();
    }

    default void onStopped(uic uicVar) {
        onStopped();
    }

    default void onTracksSelected(a aVar, pgg pggVar, l45[] l45VarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    default boolean retainBackBufferFromKeyframe(uic uicVar) {
        return retainBackBufferFromKeyframe();
    }

    default boolean shouldContinueLoading(a aVar) {
        return shouldContinueLoading(aVar.d, aVar.e, aVar.f);
    }

    default boolean shouldContinuePreloading(gcg gcgVar, q8a.b bVar, long j) {
        q49.w("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    default boolean shouldStartPlayback(a aVar) {
        return shouldStartPlayback(aVar.b, aVar.c, aVar.e, aVar.f, aVar.h, aVar.i);
    }

    @Deprecated
    default long getBackBufferDurationUs() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    @Deprecated
    default void onPrepared() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    @Deprecated
    default void onReleased() {
        throw new IllegalStateException("onReleased not implemented");
    }

    @Deprecated
    default void onStopped() {
        throw new IllegalStateException("onStopped not implemented");
    }

    @Deprecated
    default void onTracksSelected(uic uicVar, gcg gcgVar, q8a.b bVar, q[] qVarArr, pgg pggVar, l45[] l45VarArr) {
        onTracksSelected(gcgVar, bVar, qVarArr, pggVar, l45VarArr);
    }

    @Deprecated
    default boolean retainBackBufferFromKeyframe() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    @Deprecated
    default boolean shouldContinueLoading(long j, long j2, float f) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    @Deprecated
    default boolean shouldStartPlayback(gcg gcgVar, q8a.b bVar, long j, float f, boolean z, long j2) {
        return shouldStartPlayback(j, f, z, j2);
    }

    @Deprecated
    default void onTracksSelected(gcg gcgVar, q8a.b bVar, q[] qVarArr, pgg pggVar, l45[] l45VarArr) {
        onTracksSelected(qVarArr, pggVar, l45VarArr);
    }

    @Deprecated
    default boolean shouldStartPlayback(long j, float f, boolean z, long j2) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    @Deprecated
    default void onTracksSelected(q[] qVarArr, pgg pggVar, l45[] l45VarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }
}
