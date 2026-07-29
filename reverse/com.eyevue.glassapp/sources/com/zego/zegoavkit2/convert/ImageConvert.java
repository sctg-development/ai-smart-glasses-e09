package com.zego.zegoavkit2.convert;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class ImageConvert {
    public static ByteBuffer convertBitmapToJpegData(int quality, Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                if (!bitmap.compress(Bitmap.CompressFormat.JPEG, quality, byteArrayOutputStream)) {
                    return null;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteArray.length);
                byteBufferAllocateDirect.put(byteArray);
                byteBufferAllocateDirect.flip();
                return byteBufferAllocateDirect;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            } finally {
                byteArrayOutputStream.close();
            }
            byteArrayOutputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
