package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import defpackage.bdd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.smd;
import defpackage.v60;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final int a = 5242880;

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$a, reason: collision with other inner class name */
    public class C0231a implements h {
        public final /* synthetic */ InputStream a;

        public C0231a(InputStream inputStream) {
            this.a = inputStream;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType getType(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.getType(this.a);
            } finally {
                this.a.reset();
            }
        }
    }

    public class b implements h {
        public final /* synthetic */ ByteBuffer a;

        public b(ByteBuffer byteBuffer) {
            this.a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType getType(ImageHeaderParser imageHeaderParser) throws IOException {
            return imageHeaderParser.getType(this.a);
        }
    }

    public class c implements h {
        public final /* synthetic */ ParcelFileDescriptorRewinder a;
        public final /* synthetic */ v60 b;

        public c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, v60 v60Var) {
            this.a = parcelFileDescriptorRewinder;
            this.b = v60Var;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType getType(ImageHeaderParser imageHeaderParser) throws Throwable {
            bdd bddVar = null;
            try {
                bdd bddVar2 = new bdd(new FileInputStream(this.a.rewindAndGet().getFileDescriptor()), this.b);
                try {
                    ImageHeaderParser.ImageType type = imageHeaderParser.getType(bddVar2);
                    try {
                        bddVar2.close();
                    } catch (IOException unused) {
                    }
                    this.a.rewindAndGet();
                    return type;
                } catch (Throwable th) {
                    th = th;
                    bddVar = bddVar2;
                    if (bddVar != null) {
                        try {
                            bddVar.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.a.rewindAndGet();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public class d implements g {
        public final /* synthetic */ ByteBuffer a;
        public final /* synthetic */ v60 b;

        public d(ByteBuffer byteBuffer, v60 v60Var) {
            this.a = byteBuffer;
            this.b = v60Var;
        }

        @Override // com.bumptech.glide.load.a.g
        public int getOrientation(ImageHeaderParser imageHeaderParser) throws IOException {
            return imageHeaderParser.getOrientation(this.a, this.b);
        }
    }

    public class e implements g {
        public final /* synthetic */ InputStream a;
        public final /* synthetic */ v60 b;

        public e(InputStream inputStream, v60 v60Var) {
            this.a = inputStream;
            this.b = v60Var;
        }

        @Override // com.bumptech.glide.load.a.g
        public int getOrientation(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.getOrientation(this.a, this.b);
            } finally {
                this.a.reset();
            }
        }
    }

    public class f implements g {
        public final /* synthetic */ ParcelFileDescriptorRewinder a;
        public final /* synthetic */ v60 b;

        public f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, v60 v60Var) {
            this.a = parcelFileDescriptorRewinder;
            this.b = v60Var;
        }

        @Override // com.bumptech.glide.load.a.g
        public int getOrientation(ImageHeaderParser imageHeaderParser) throws Throwable {
            bdd bddVar = null;
            try {
                bdd bddVar2 = new bdd(new FileInputStream(this.a.rewindAndGet().getFileDescriptor()), this.b);
                try {
                    int orientation = imageHeaderParser.getOrientation(bddVar2, this.b);
                    try {
                        bddVar2.close();
                    } catch (IOException unused) {
                    }
                    this.a.rewindAndGet();
                    return orientation;
                } catch (Throwable th) {
                    th = th;
                    bddVar = bddVar2;
                    if (bddVar != null) {
                        try {
                            bddVar.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.a.rewindAndGet();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public interface g {
        int getOrientation(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    public interface h {
        ImageHeaderParser.ImageType getType(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    private a() {
    }

    public static int getOrientation(@kya List<ImageHeaderParser> list, @l1b ByteBuffer byteBuffer, @kya v60 v60Var) throws IOException {
        if (byteBuffer == null) {
            return -1;
        }
        return getOrientationInternal(list, new d(byteBuffer, v60Var));
    }

    private static int getOrientationInternal(@kya List<ImageHeaderParser> list, g gVar) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int orientation = gVar.getOrientation(list.get(i));
            if (orientation != -1) {
                return orientation;
            }
        }
        return -1;
    }

    @kya
    public static ImageHeaderParser.ImageType getType(@kya List<ImageHeaderParser> list, @l1b InputStream inputStream, @kya v60 v60Var) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new bdd(inputStream, v60Var);
        }
        inputStream.mark(5242880);
        return getTypeInternal(list, new C0231a(inputStream));
    }

    @kya
    private static ImageHeaderParser.ImageType getTypeInternal(@kya List<ImageHeaderParser> list, h hVar) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType type = hVar.getType(list.get(i));
            if (type != ImageHeaderParser.ImageType.UNKNOWN) {
                return type;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static int getOrientation(@kya List<ImageHeaderParser> list, @l1b InputStream inputStream, @kya v60 v60Var) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new bdd(inputStream, v60Var);
        }
        inputStream.mark(5242880);
        return getOrientationInternal(list, new e(inputStream, v60Var));
    }

    @smd(21)
    public static int getOrientation(@kya List<ImageHeaderParser> list, @kya ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @kya v60 v60Var) throws IOException {
        return getOrientationInternal(list, new f(parcelFileDescriptorRewinder, v60Var));
    }

    @kya
    public static ImageHeaderParser.ImageType getType(@kya List<ImageHeaderParser> list, @l1b ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        return getTypeInternal(list, new b(byteBuffer));
    }

    @kya
    @smd(21)
    public static ImageHeaderParser.ImageType getType(@kya List<ImageHeaderParser> list, @kya ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @kya v60 v60Var) throws IOException {
        return getTypeInternal(list, new c(parcelFileDescriptorRewinder, v60Var));
    }
}
