package defpackage;

import com.bumptech.glide.Priority;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class hh1<Data> implements jga<byte[], Data> {
    public final b<Data> a;

    public static class a implements kga<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: hh1$a$a, reason: collision with other inner class name */
        public class C0398a implements b<ByteBuffer> {
            public C0398a() {
            }

            @Override // hh1.b
            public Class<ByteBuffer> getDataClass() {
                return ByteBuffer.class;
            }

            @Override // hh1.b
            public ByteBuffer convert(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // defpackage.kga
        @kya
        public jga<byte[], ByteBuffer> build(@kya dma dmaVar) {
            return new hh1(new C0398a());
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public interface b<Data> {
        Data convert(byte[] bArr);

        Class<Data> getDataClass();
    }

    public static class c<Data> implements lf3<Data> {
        public final byte[] a;
        public final b<Data> b;

        public c(byte[] bArr, b<Data> bVar) {
            this.a = bArr;
            this.b = bVar;
        }

        @Override // defpackage.lf3
        public void cancel() {
        }

        @Override // defpackage.lf3
        public void cleanup() {
        }

        @Override // defpackage.lf3
        @kya
        public Class<Data> getDataClass() {
            return this.b.getDataClass();
        }

        @Override // defpackage.lf3
        @kya
        public ig3 getDataSource() {
            return ig3.LOCAL;
        }

        @Override // defpackage.lf3
        public void loadData(@kya Priority priority, @kya lf3.a<? super Data> aVar) {
            aVar.onDataReady(this.b.convert(this.a));
        }
    }

    public static class d implements kga<byte[], InputStream> {

        public class a implements b<InputStream> {
            public a() {
            }

            @Override // hh1.b
            public Class<InputStream> getDataClass() {
                return InputStream.class;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // hh1.b
            public InputStream convert(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // defpackage.kga
        @kya
        public jga<byte[], InputStream> build(@kya dma dmaVar) {
            return new hh1(new a());
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public hh1(b<Data> bVar) {
        this.a = bVar;
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya byte[] bArr, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(bArr), new c(bArr, this.a));
    }

    @Override // defpackage.jga
    public boolean handles(@kya byte[] bArr) {
        return true;
    }
}
