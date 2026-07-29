package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class mka implements hg3 {
    public static final String g = "Mp3PlayerThread";
    public final LinkedBlockingQueue<byte[]> b;
    public boolean c = false;
    public volatile byte[] d = null;
    public volatile int e = 0;
    public boolean f = false;

    public mka(LinkedBlockingQueue<byte[]> linkedBlockingQueue) {
        if (linkedBlockingQueue == null) {
            throw new IllegalArgumentException("audioQueue cannot be null");
        }
        this.b = linkedBlockingQueue;
    }

    @Override // defpackage.hg3
    @nrf({"UnsafeOptInUsageError"})
    public void addTransferListener(zmg zmgVar) {
    }

    public void clearBuffer() {
        this.d = null;
        this.e = 0;
    }

    @Override // defpackage.hg3, defpackage.ka7
    @nrf({"UnsafeOptInUsageError"})
    public void close() throws IOException {
        this.c = false;
        clearBuffer();
        b59.d(g, "MP3 DataSource closed");
    }

    @Override // defpackage.hg3
    @nrf({"UnsafeOptInUsageError"})
    public Uri getUri() {
        return Uri.EMPTY;
    }

    public void markStreamEnded() {
        this.f = true;
    }

    @Override // defpackage.hg3, defpackage.ka7
    @nrf({"UnsafeOptInUsageError"})
    public long open(qg3 qg3Var) throws IOException {
        this.c = true;
        this.f = false;
        this.d = null;
        this.e = 0;
        b59.d(g, "MP3 DataSource opened");
        return -1L;
    }

    @Override // defpackage.eg3, defpackage.ka7
    @nrf({"UnsafeOptInUsageError"})
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f && ((this.d == null || this.e >= this.d.length) && this.b.isEmpty())) {
            b59.d(g, "Stream ended, returning END_OF_INPUT");
            return -1;
        }
        try {
            if (this.d == null || this.e >= this.d.length) {
                this.d = this.b.poll();
                this.e = 0;
                if (this.d == null) {
                    return 0;
                }
                b59.d(g, "New MP3 buffer acquired, size: " + this.d.length + " bytes, queue remaining: " + this.b.size());
            }
            int iMin = Math.min(i2, this.d.length - this.e);
            if (iMin > 0) {
                System.arraycopy(this.d, this.e, bArr, i, iMin);
                this.e += iMin;
            }
            return iMin;
        } catch (Exception e) {
            b59.e(g, "Error reading MP3 data: " + e.getMessage());
            return -1;
        }
    }
}
