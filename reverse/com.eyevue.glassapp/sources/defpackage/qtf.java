package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
public class qtf implements qz9 {
    public final MediaCodec a;

    public qtf(MediaCodec mediaCodec) {
        this.a = mediaCodec;
    }

    @Override // defpackage.qz9
    public void flush() {
    }

    @Override // defpackage.qz9
    public void maybeThrowException() {
    }

    @Override // defpackage.qz9
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // defpackage.qz9
    public void queueSecureInputBuffer(int i, int i2, x83 x83Var, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, x83Var.getFrameworkCryptoInfo(), j, i3);
    }

    @Override // defpackage.qz9
    public void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // defpackage.qz9
    public void shutdown() {
    }

    @Override // defpackage.qz9
    public void start() {
    }

    @Override // defpackage.qz9
    public void waitUntilQueueingComplete() {
    }
}
