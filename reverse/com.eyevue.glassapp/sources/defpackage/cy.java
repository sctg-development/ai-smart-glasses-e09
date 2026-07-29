package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@smd(28)
public final class cy {
    public final List<ImageHeaderParser> a;
    public final v60 b;

    public static final class a implements jnd<Drawable> {
        public static final int b = 2;
        public final AnimatedImageDrawable a;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.a = animatedImageDrawable;
        }

        @Override // defpackage.jnd
        @kya
        public Class<Drawable> getResourceClass() {
            return Drawable.class;
        }

        @Override // defpackage.jnd
        public int getSize() {
            return this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * z8h.getBytesPerPixel(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // defpackage.jnd
        public void recycle() {
            this.a.stop();
            this.a.clearAnimationCallbacks();
        }

        @Override // defpackage.jnd
        @kya
        public Drawable get() {
            return this.a;
        }
    }

    public static final class b implements rnd<ByteBuffer, Drawable> {
        public final cy a;

        public b(cy cyVar) {
            this.a = cyVar;
        }

        @Override // defpackage.rnd
        public jnd<Drawable> decode(@kya ByteBuffer byteBuffer, int i, int i2, @kya oqb oqbVar) throws IOException {
            return this.a.a(ImageDecoder.createSource(byteBuffer), i, i2, oqbVar);
        }

        @Override // defpackage.rnd
        public boolean handles(@kya ByteBuffer byteBuffer, @kya oqb oqbVar) throws IOException {
            return this.a.c(byteBuffer);
        }
    }

    public static final class c implements rnd<InputStream, Drawable> {
        public final cy a;

        public c(cy cyVar) {
            this.a = cyVar;
        }

        @Override // defpackage.rnd
        public jnd<Drawable> decode(@kya InputStream inputStream, int i, int i2, @kya oqb oqbVar) throws IOException {
            return this.a.a(ImageDecoder.createSource(di1.fromStream(inputStream)), i, i2, oqbVar);
        }

        @Override // defpackage.rnd
        public boolean handles(@kya InputStream inputStream, @kya oqb oqbVar) throws IOException {
            return this.a.b(inputStream);
        }
    }

    private cy(List<ImageHeaderParser> list, v60 v60Var) {
        this.a = list;
        this.b = v60Var;
    }

    public static rnd<ByteBuffer, Drawable> byteBufferDecoder(List<ImageHeaderParser> list, v60 v60Var) {
        return new b(new cy(list, v60Var));
    }

    private boolean isHandled(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP;
    }

    public static rnd<InputStream, Drawable> streamDecoder(List<ImageHeaderParser> list, v60 v60Var) {
        return new c(new cy(list, v60Var));
    }

    public jnd<Drawable> a(@kya ImageDecoder.Source source, int i, int i2, @kya oqb oqbVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new rr3(i, i2, oqbVar));
        if (vx.a(drawableDecodeDrawable)) {
            return new a(wx.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated webp, failing: " + drawableDecodeDrawable);
    }

    public boolean b(InputStream inputStream) throws IOException {
        return isHandled(com.bumptech.glide.load.a.getType(this.a, inputStream, this.b));
    }

    public boolean c(ByteBuffer byteBuffer) throws IOException {
        return isHandled(com.bumptech.glide.load.a.getType(this.a, byteBuffer));
    }
}
