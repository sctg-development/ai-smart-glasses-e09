package defpackage;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gfc implements hg3 {
    public static final gfc b = new gfc();
    public static final hg3.a c = new hg3.a() { // from class: ffc
        @Override // hg3.a
        public final hg3 createDataSource() {
            return gfc.b();
        }
    };

    private gfc() {
    }

    public static /* synthetic */ gfc b() {
        return new gfc();
    }

    @Override // defpackage.hg3
    public void addTransferListener(zmg zmgVar) {
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() {
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        return null;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
