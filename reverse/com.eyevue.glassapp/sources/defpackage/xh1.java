package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.gifdecoder.StandardGifDecoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class xh1 implements rnd<ByteBuffer, GifDrawable> {
    public static final String f = "BufferGifDecoder";
    public static final a g = new a();
    public static final b h = new b();
    public final Context a;
    public final List<ImageHeaderParser> b;
    public final b c;
    public final a d;
    public final wt6 e;

    @mkh
    public static class a {
        public GifDecoder a(GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer, int i) {
            return new StandardGifDecoder(bitmapProvider, gifHeader, byteBuffer, i);
        }
    }

    @mkh
    public static class b {
        public final Queue<GifHeaderParser> a = z8h.createQueue(0);

        public synchronized GifHeaderParser a(ByteBuffer byteBuffer) {
            GifHeaderParser gifHeaderParserPoll;
            try {
                gifHeaderParserPoll = this.a.poll();
                if (gifHeaderParserPoll == null) {
                    gifHeaderParserPoll = new GifHeaderParser();
                }
            } catch (Throwable th) {
                throw th;
            }
            return gifHeaderParserPoll.setData(byteBuffer);
        }

        public synchronized void b(GifHeaderParser gifHeaderParser) {
            gifHeaderParser.clear();
            this.a.offer(gifHeaderParser);
        }
    }

    public xh1(Context context) {
        this(context, com.bumptech.glide.a.get(context).getRegistry().getImageHeaderParsers(), com.bumptech.glide.a.get(context).getBitmapPool(), com.bumptech.glide.a.get(context).getArrayPool());
    }

    private static int getSampleSize(GifHeader gifHeader, int i, int i2) {
        int iMin = Math.min(gifHeader.getHeight() / i2, gifHeader.getWidth() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable(f, 2) && iMax > 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("Downsampling GIF, sampleSize: ");
            sb.append(iMax);
            sb.append(", target dimens: [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("], actual dimens: [");
            sb.append(gifHeader.getWidth());
            sb.append("x");
            sb.append(gifHeader.getHeight());
            sb.append("]");
        }
        return iMax;
    }

    @Override // defpackage.rnd
    public au6 decode(@kya ByteBuffer byteBuffer, int i, int i2, @kya oqb oqbVar) {
        GifHeaderParser gifHeaderParserA = this.c.a(byteBuffer);
        try {
            return decode(byteBuffer, i, i2, gifHeaderParserA, oqbVar);
        } finally {
            this.c.b(gifHeaderParserA);
        }
    }

    @Override // defpackage.rnd
    public boolean handles(@kya ByteBuffer byteBuffer, @kya oqb oqbVar) throws IOException {
        return !((Boolean) oqbVar.get(fu6.b)).booleanValue() && com.bumptech.glide.load.a.getType(this.b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public xh1(Context context, List<ImageHeaderParser> list, y11 y11Var, v60 v60Var) {
        this(context, list, y11Var, v60Var, h, g);
    }

    @l1b
    private au6 decode(ByteBuffer byteBuffer, int i, int i2, GifHeaderParser gifHeaderParser, oqb oqbVar) {
        Bitmap.Config config;
        long logTime = k59.getLogTime();
        try {
            GifHeader header = gifHeaderParser.parseHeader();
            if (header.getNumFrames() > 0 && header.getStatus() == 0) {
                if (oqbVar.get(fu6.a) == oj3.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                GifDecoder gifDecoderA = this.d.a(this.e, header, byteBuffer, getSampleSize(header, i, i2));
                gifDecoderA.setDefaultBitmapConfig(config);
                gifDecoderA.advance();
                Bitmap nextFrame = gifDecoderA.getNextFrame();
                if (nextFrame == null) {
                    return null;
                }
                return new au6(new GifDrawable(this.a, gifDecoderA, a2h.get(), i, i2, nextFrame));
            }
            return null;
        } finally {
            if (Log.isLoggable(f, 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Decoded GIF from stream in ");
                sb.append(k59.getElapsedMillis(logTime));
            }
        }
    }

    @mkh
    public xh1(Context context, List<ImageHeaderParser> list, y11 y11Var, v60 v60Var, b bVar, a aVar) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = aVar;
        this.e = new wt6(y11Var, v60Var);
        this.c = bVar;
    }
}
