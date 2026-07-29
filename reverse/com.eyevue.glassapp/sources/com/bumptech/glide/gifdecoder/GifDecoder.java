package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import defpackage.kya;
import defpackage.l1b;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface GifDecoder {
    public static final int STATUS_FORMAT_ERROR = 1;
    public static final int STATUS_OK = 0;
    public static final int STATUS_OPEN_ERROR = 2;
    public static final int STATUS_PARTIAL_DECODE = 3;
    public static final int TOTAL_ITERATION_COUNT_FOREVER = 0;

    public interface BitmapProvider {
        @kya
        Bitmap obtain(int i, int i2, @kya Bitmap.Config config);

        @kya
        byte[] obtainByteArray(int i);

        @kya
        int[] obtainIntArray(int i);

        void release(@kya Bitmap bitmap);

        void release(@kya byte[] bArr);

        void release(@kya int[] iArr);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GifDecodeStatus {
    }

    void advance();

    void clear();

    int getByteSize();

    int getCurrentFrameIndex();

    @kya
    ByteBuffer getData();

    int getDelay(int i);

    int getFrameCount();

    int getHeight();

    @Deprecated
    int getLoopCount();

    int getNetscapeLoopCount();

    int getNextDelay();

    @l1b
    Bitmap getNextFrame();

    int getStatus();

    int getTotalIterationCount();

    int getWidth();

    int read(@l1b InputStream inputStream, int i);

    int read(@l1b byte[] bArr);

    void resetFrameIndex();

    void setData(@kya GifHeader gifHeader, @kya ByteBuffer byteBuffer);

    void setData(@kya GifHeader gifHeader, @kya ByteBuffer byteBuffer, int i);

    void setData(@kya GifHeader gifHeader, @kya byte[] bArr);

    void setDefaultBitmapConfig(@kya Bitmap.Config config);
}
