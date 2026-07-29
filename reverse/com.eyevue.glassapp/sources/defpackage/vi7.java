package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface vi7 {

    public static final class a implements vi7 {
        public final byte[] a;
        public final List<ImageHeaderParser> b;
        public final v60 c;

        public a(byte[] bArr, List<ImageHeaderParser> list, v60 v60Var) {
            this.a = bArr;
            this.b = list;
            this.c = v60Var;
        }

        @Override // defpackage.vi7
        @l1b
        public Bitmap decodeBitmap(BitmapFactory.Options options) {
            byte[] bArr = this.a;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        }

        @Override // defpackage.vi7
        public int getImageOrientation() throws IOException {
            return com.bumptech.glide.load.a.getOrientation(this.b, ByteBuffer.wrap(this.a), this.c);
        }

        @Override // defpackage.vi7
        public ImageHeaderParser.ImageType getImageType() throws IOException {
            return com.bumptech.glide.load.a.getType(this.b, ByteBuffer.wrap(this.a));
        }

        @Override // defpackage.vi7
        public void stopGrowingBuffers() {
        }
    }

    public static final class b implements vi7 {
        public final ByteBuffer a;
        public final List<ImageHeaderParser> b;
        public final v60 c;

        public b(ByteBuffer byteBuffer, List<ImageHeaderParser> list, v60 v60Var) {
            this.a = byteBuffer;
            this.b = list;
            this.c = v60Var;
        }

        private InputStream stream() {
            return di1.toStream(di1.rewind(this.a));
        }

        @Override // defpackage.vi7
        @l1b
        public Bitmap decodeBitmap(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(stream(), null, options);
        }

        @Override // defpackage.vi7
        public int getImageOrientation() throws IOException {
            return com.bumptech.glide.load.a.getOrientation(this.b, di1.rewind(this.a), this.c);
        }

        @Override // defpackage.vi7
        public ImageHeaderParser.ImageType getImageType() throws IOException {
            return com.bumptech.glide.load.a.getType(this.b, di1.rewind(this.a));
        }

        @Override // defpackage.vi7
        public void stopGrowingBuffers() {
        }
    }

    public static final class c implements vi7 {
        public final File a;
        public final List<ImageHeaderParser> b;
        public final v60 c;

        public c(File file, List<ImageHeaderParser> list, v60 v60Var) {
            this.a = file;
            this.b = list;
            this.c = v60Var;
        }

        @Override // defpackage.vi7
        @l1b
        public Bitmap decodeBitmap(BitmapFactory.Options options) throws Throwable {
            bdd bddVar = null;
            try {
                bdd bddVar2 = new bdd(new FileInputStream(this.a), this.c);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bddVar2, null, options);
                    try {
                        bddVar2.close();
                    } catch (IOException unused) {
                    }
                    return bitmapDecodeStream;
                } catch (Throwable th) {
                    th = th;
                    bddVar = bddVar2;
                    if (bddVar != null) {
                        try {
                            bddVar.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // defpackage.vi7
        public int getImageOrientation() throws Throwable {
            bdd bddVar;
            Throwable th;
            try {
                bddVar = new bdd(new FileInputStream(this.a), this.c);
                try {
                    int orientation = com.bumptech.glide.load.a.getOrientation(this.b, bddVar, this.c);
                    try {
                        bddVar.close();
                    } catch (IOException unused) {
                    }
                    return orientation;
                } catch (Throwable th2) {
                    th = th2;
                    if (bddVar != null) {
                        try {
                            bddVar.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                bddVar = null;
                th = th3;
            }
        }

        @Override // defpackage.vi7
        public ImageHeaderParser.ImageType getImageType() throws Throwable {
            bdd bddVar;
            Throwable th;
            try {
                bddVar = new bdd(new FileInputStream(this.a), this.c);
                try {
                    ImageHeaderParser.ImageType type = com.bumptech.glide.load.a.getType(this.b, bddVar, this.c);
                    try {
                        bddVar.close();
                    } catch (IOException unused) {
                    }
                    return type;
                } catch (Throwable th2) {
                    th = th2;
                    if (bddVar != null) {
                        try {
                            bddVar.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                bddVar = null;
                th = th3;
            }
        }

        @Override // defpackage.vi7
        public void stopGrowingBuffers() {
        }
    }

    public static final class d implements vi7 {
        public final com.bumptech.glide.load.data.c a;
        public final v60 b;
        public final List<ImageHeaderParser> c;

        public d(InputStream inputStream, List<ImageHeaderParser> list, v60 v60Var) {
            this.b = (v60) zpc.checkNotNull(v60Var);
            this.c = (List) zpc.checkNotNull(list);
            this.a = new com.bumptech.glide.load.data.c(inputStream, v60Var);
        }

        @Override // defpackage.vi7
        @l1b
        public Bitmap decodeBitmap(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.a.rewindAndGet(), null, options);
        }

        @Override // defpackage.vi7
        public int getImageOrientation() throws IOException {
            return com.bumptech.glide.load.a.getOrientation(this.c, this.a.rewindAndGet(), this.b);
        }

        @Override // defpackage.vi7
        public ImageHeaderParser.ImageType getImageType() throws IOException {
            return com.bumptech.glide.load.a.getType(this.c, this.a.rewindAndGet(), this.b);
        }

        @Override // defpackage.vi7
        public void stopGrowingBuffers() {
            this.a.fixMarkLimits();
        }
    }

    @smd(21)
    public static final class e implements vi7 {
        public final v60 a;
        public final List<ImageHeaderParser> b;
        public final ParcelFileDescriptorRewinder c;

        public e(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, v60 v60Var) {
            this.a = (v60) zpc.checkNotNull(v60Var);
            this.b = (List) zpc.checkNotNull(list);
            this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // defpackage.vi7
        @l1b
        public Bitmap decodeBitmap(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.c.rewindAndGet().getFileDescriptor(), null, options);
        }

        @Override // defpackage.vi7
        public int getImageOrientation() throws IOException {
            return com.bumptech.glide.load.a.getOrientation(this.b, this.c, this.a);
        }

        @Override // defpackage.vi7
        public ImageHeaderParser.ImageType getImageType() throws IOException {
            return com.bumptech.glide.load.a.getType(this.b, this.c, this.a);
        }

        @Override // defpackage.vi7
        public void stopGrowingBuffers() {
        }
    }

    @l1b
    Bitmap decodeBitmap(BitmapFactory.Options options) throws IOException;

    int getImageOrientation() throws IOException;

    ImageHeaderParser.ImageType getImageType() throws IOException;

    void stopGrowingBuffers();
}
