package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import defpackage.f4h;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface ImageOutput {
    public static final ImageOutput a = new a();

    public class a implements ImageOutput {
        @Override // androidx.media3.exoplayer.image.ImageOutput
        public void onDisabled() {
        }

        @Override // androidx.media3.exoplayer.image.ImageOutput
        public void onImageAvailable(long j, Bitmap bitmap) {
        }
    }

    void onDisabled();

    void onImageAvailable(long j, Bitmap bitmap);
}
