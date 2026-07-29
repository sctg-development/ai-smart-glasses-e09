package androidx.emoji2.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.util.SparseArray;
import defpackage.c00;
import defpackage.dgg;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.fwg;
import defpackage.kya;
import defpackage.mkh;
import defpackage.smd;
import defpackage.vda;
import defpackage.wda;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@c00
@smd(19)
public final class f {
    public static final int e = 1024;
    public static final String f = "EmojiCompat.MetadataRepo.create";

    @kya
    public final vda a;

    @kya
    public final char[] b;

    @kya
    public final a c = new a(1024);

    @kya
    public final Typeface d;

    @fpd({fpd.a.LIBRARY})
    public static class a {
        public final SparseArray<a> a;
        public fwg b;

        private a() {
            this(1);
        }

        public a a(int i) {
            SparseArray<a> sparseArray = this.a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i);
        }

        public final fwg b() {
            return this.b;
        }

        public void c(@kya fwg fwgVar, int i, int i2) {
            a aVarA = a(fwgVar.getCodepointAt(i));
            if (aVarA == null) {
                aVarA = new a();
                this.a.put(fwgVar.getCodepointAt(i), aVarA);
            }
            if (i2 > i) {
                aVarA.c(fwgVar, i + 1, i2);
            } else {
                aVarA.b = fwgVar;
            }
        }

        public a(int i) {
            this.a = new SparseArray<>(i);
        }
    }

    private f(@kya Typeface typeface, @kya vda vdaVar) {
        this.d = typeface;
        this.a = vdaVar;
        this.b = new char[vdaVar.listLength() * 2];
        constructIndex(vdaVar);
    }

    private void constructIndex(vda vdaVar) {
        int iListLength = vdaVar.listLength();
        for (int i = 0; i < iListLength; i++) {
            fwg fwgVar = new fwg(this, i);
            Character.toChars(fwgVar.getId(), this.b, i * 2);
            d(fwgVar);
        }
    }

    @kya
    @fpd({fpd.a.TESTS})
    public static f create(@kya Typeface typeface) {
        try {
            dgg.beginSection(f);
            return new f(typeface, new vda());
        } finally {
            dgg.endSection();
        }
    }

    @fpd({fpd.a.LIBRARY})
    public int a() {
        return this.a.version();
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public a b() {
        return this.c;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public Typeface c() {
        return this.d;
    }

    @fpd({fpd.a.LIBRARY})
    @mkh
    public void d(@kya fwg fwgVar) {
        fqc.checkNotNull(fwgVar, "emoji metadata cannot be null");
        fqc.checkArgument(fwgVar.getCodepointsLength() > 0, "invalid metadata codepoint length");
        this.c.c(fwgVar, 0, fwgVar.getCodepointsLength() - 1);
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public char[] getEmojiCharArray() {
        return this.b;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public vda getMetadataList() {
        return this.a;
    }

    @kya
    public static f create(@kya Typeface typeface, @kya InputStream inputStream) throws IOException {
        try {
            dgg.beginSection(f);
            return new f(typeface, wda.b(inputStream));
        } finally {
            dgg.endSection();
        }
    }

    @kya
    public static f create(@kya Typeface typeface, @kya ByteBuffer byteBuffer) throws IOException {
        try {
            dgg.beginSection(f);
            return new f(typeface, wda.c(byteBuffer));
        } finally {
            dgg.endSection();
        }
    }

    @kya
    public static f create(@kya AssetManager assetManager, @kya String str) throws IOException {
        try {
            dgg.beginSection(f);
            return new f(Typeface.createFromAsset(assetManager, str), wda.a(assetManager, str));
        } finally {
            dgg.endSection();
        }
    }
}
