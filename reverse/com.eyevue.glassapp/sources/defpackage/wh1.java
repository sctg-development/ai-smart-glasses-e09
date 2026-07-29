package defpackage;

import android.util.Log;
import com.bumptech.glide.Priority;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class wh1 implements jga<File, ByteBuffer> {
    public static final String a = "ByteBufferFileLoader";

    public static final class a implements lf3<ByteBuffer> {
        public final File a;

        public a(File file) {
            this.a = file;
        }

        @Override // defpackage.lf3
        public void cancel() {
        }

        @Override // defpackage.lf3
        public void cleanup() {
        }

        @Override // defpackage.lf3
        @kya
        public Class<ByteBuffer> getDataClass() {
            return ByteBuffer.class;
        }

        @Override // defpackage.lf3
        @kya
        public ig3 getDataSource() {
            return ig3.LOCAL;
        }

        @Override // defpackage.lf3
        public void loadData(@kya Priority priority, @kya lf3.a<? super ByteBuffer> aVar) {
            try {
                aVar.onDataReady(di1.fromFile(this.a));
            } catch (IOException e) {
                Log.isLoggable(wh1.a, 3);
                aVar.onLoadFailed(e);
            }
        }
    }

    public static class b implements kga<File, ByteBuffer> {
        @Override // defpackage.kga
        @kya
        public jga<File, ByteBuffer> build(@kya dma dmaVar) {
            return new wh1();
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    @Override // defpackage.jga
    public jga.a<ByteBuffer> buildLoadData(@kya File file, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(file), new a(file));
    }

    @Override // defpackage.jga
    public boolean handles(@kya File file) {
        return true;
    }
}
