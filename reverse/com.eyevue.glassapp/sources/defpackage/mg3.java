package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mg3 implements u11 {
    public static final qqf<ay8> e = uqf.memoize(new qqf() { // from class: jg3
        @Override // defpackage.qqf
        public final Object get() {
            return mg3.lambda$static$0();
        }
    });
    public final ay8 a;
    public final hg3.a b;

    @l1b
    public final BitmapFactory.Options c;
    public final int d;

    public mg3(Context context) {
        this((ay8) r80.checkStateNotNull(e.get()), new ro3.a(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$decodeBitmap$1(byte[] bArr) throws Exception {
        return i21.decode(bArr, bArr.length, this.c, this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$loadBitmap$2(Uri uri) throws Exception {
        return load(this.b.createDataSource(), uri, this.c, this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ay8 lambda$static$0() {
        return sia.listeningDecorator(Executors.newSingleThreadExecutor());
    }

    private static Bitmap load(hg3 hg3Var, Uri uri, @l1b BitmapFactory.Options options, int i) throws IOException {
        try {
            hg3Var.open(new qg3(uri));
            byte[] toEnd = pg3.readToEnd(hg3Var);
            return i21.decode(toEnd, toEnd.length, options, i);
        } finally {
            hg3Var.close();
        }
    }

    @Override // defpackage.u11
    public lx8<Bitmap> decodeBitmap(final byte[] bArr) {
        return this.a.submit(new Callable() { // from class: kg3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$decodeBitmap$1(bArr);
            }
        });
    }

    @Override // defpackage.u11
    public lx8<Bitmap> loadBitmap(final Uri uri) {
        return this.a.submit(new Callable() { // from class: lg3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$loadBitmap$2(uri);
            }
        });
    }

    @Override // defpackage.u11
    public boolean supportsMimeType(String str) {
        return x8h.isBitmapFactorySupportedMimeType(str);
    }

    public mg3(ay8 ay8Var, hg3.a aVar) {
        this(ay8Var, aVar, null);
    }

    public mg3(ay8 ay8Var, hg3.a aVar, @l1b BitmapFactory.Options options) {
        this(ay8Var, aVar, options, -1);
    }

    public mg3(ay8 ay8Var, hg3.a aVar, @l1b BitmapFactory.Options options, int i) {
        this.a = ay8Var;
        this.b = aVar;
        this.c = options;
        this.d = i;
    }
}
