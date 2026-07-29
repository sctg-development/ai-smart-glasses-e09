package com.eyevue.glassapp.helper.stream;

import android.net.Uri;
import defpackage.b59;
import defpackage.hg3;
import defpackage.nrf;
import defpackage.qg3;
import defpackage.zmg;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
class Mp3NewStreamDataSource implements hg3 {
    private static final String TAG = "Mp3PlayerThread";
    private final LinkedBlockingQueue<byte[]> audioQueue;
    private boolean isOpened = false;
    private volatile byte[] currentBuffer = null;
    private volatile int currentBufferPosition = 0;
    private volatile boolean isStreamEnded = false;

    public Mp3NewStreamDataSource(LinkedBlockingQueue<byte[]> audioQueue) {
        if (audioQueue == null) {
            throw new IllegalArgumentException("audioQueue cannot be null");
        }
        this.audioQueue = audioQueue;
    }

    @Override // defpackage.hg3
    @nrf({"UnsafeOptInUsageError"})
    public void addTransferListener(zmg transferListener) {
    }

    public void clearBuffer() {
        this.currentBuffer = null;
        this.currentBufferPosition = 0;
    }

    @Override // defpackage.hg3, defpackage.ka7
    @nrf({"UnsafeOptInUsageError"})
    public void close() throws IOException {
        this.isOpened = false;
        clearBuffer();
        b59.d("Mp3PlayerThread", "MP3 DataSource closed");
    }

    @Override // defpackage.hg3
    @nrf({"UnsafeOptInUsageError"})
    public Uri getUri() {
        return Uri.EMPTY;
    }

    public boolean hasPendingData() {
        return (this.currentBuffer != null && this.currentBufferPosition < this.currentBuffer.length) || !this.audioQueue.isEmpty();
    }

    public boolean isStreamEnded() {
        return this.isStreamEnded;
    }

    public void markStreamEnded() {
        this.isStreamEnded = true;
    }

    @Override // defpackage.hg3, defpackage.ka7
    @nrf({"UnsafeOptInUsageError"})
    public long open(qg3 dataSpec) throws IOException {
        this.isOpened = true;
        this.currentBuffer = null;
        this.currentBufferPosition = 0;
        b59.d("Mp3PlayerThread", "MP3 DataSource opened");
        return -1L;
    }

    @Override // defpackage.eg3, defpackage.ka7
    @nrf({"UnsafeOptInUsageError"})
    public int read(byte[] buffer, int offset, int length) throws IOException {
        if (this.isStreamEnded && ((this.currentBuffer == null || this.currentBufferPosition >= this.currentBuffer.length) && this.audioQueue.isEmpty())) {
            b59.d("Mp3PlayerThread", "Stream ended, returning END_OF_INPUT");
            return -1;
        }
        try {
            if (this.currentBuffer == null || this.currentBufferPosition >= this.currentBuffer.length) {
                this.currentBuffer = this.audioQueue.poll();
                this.currentBufferPosition = 0;
                if (this.currentBuffer == null) {
                    if (!this.isStreamEnded) {
                        return 0;
                    }
                    b59.d("Mp3PlayerThread", "Stream ended after queue drained, returning END_OF_INPUT");
                    return -1;
                }
                b59.d("Mp3PlayerThread", "New MP3 buffer acquired, size: " + this.currentBuffer.length + " bytes, queue remaining: " + this.audioQueue.size());
            }
            int iMin = Math.min(length, this.currentBuffer.length - this.currentBufferPosition);
            if (iMin > 0) {
                System.arraycopy(this.currentBuffer, this.currentBufferPosition, buffer, offset, iMin);
                this.currentBufferPosition += iMin;
            }
            return iMin;
        } catch (Exception e) {
            b59.e("Mp3PlayerThread", "Error reading MP3 data: " + e.getMessage());
            return -1;
        }
    }

    public void resetStreamEnded() {
        this.isStreamEnded = false;
    }
}
