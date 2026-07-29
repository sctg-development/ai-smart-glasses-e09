package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
@nrf({"ClassVerificationFailure"})
public final class dg7 {

    @p9f({"SMAP\nImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt$decodeBitmap$1\n*L\n1#1,56:1\n*E\n"})
    public static final class a implements ImageDecoder$OnHeaderDecodedListener {
        public final /* synthetic */ an6<ImageDecoder, ImageDecoder.ImageInfo, ImageDecoder.Source, u1h> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(an6<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, u1h> an6Var) {
            this.a = an6Var;
        }

        public final void onHeaderDecoded(@dza ImageDecoder imageDecoder, @dza ImageDecoder.ImageInfo imageInfo, @dza ImageDecoder.Source source) {
            this.a.invoke(imageDecoder, imageInfo, source);
        }
    }

    @p9f({"SMAP\nImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt$decodeDrawable$1\n*L\n1#1,56:1\n*E\n"})
    public static final class b implements ImageDecoder$OnHeaderDecodedListener {
        public final /* synthetic */ an6<ImageDecoder, ImageDecoder.ImageInfo, ImageDecoder.Source, u1h> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(an6<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, u1h> an6Var) {
            this.a = an6Var;
        }

        public final void onHeaderDecoded(@dza ImageDecoder imageDecoder, @dza ImageDecoder.ImageInfo imageInfo, @dza ImageDecoder.Source source) {
            this.a.invoke(imageDecoder, imageInfo, source);
        }
    }

    @smd(28)
    @dza
    public static final Bitmap decodeBitmap(@dza ImageDecoder.Source source, @dza an6<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, u1h> an6Var) {
        return ImageDecoder.decodeBitmap(source, ag7.a(new a(an6Var)));
    }

    @smd(28)
    @dza
    public static final Drawable decodeDrawable(@dza ImageDecoder.Source source, @dza an6<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, u1h> an6Var) {
        return ImageDecoder.decodeDrawable(source, ag7.a(new b(an6Var)));
    }
}
