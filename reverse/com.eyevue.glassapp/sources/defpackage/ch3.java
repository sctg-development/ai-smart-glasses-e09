package defpackage;

import android.util.Base64;
import com.bumptech.glide.Priority;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ch3<Model, Data> implements jga<Model, Data> {
    public static final String b = "data:image";
    public static final String c = ";base64";
    public final a<Data> a;

    public interface a<Data> {
        void close(Data data) throws IOException;

        Data decode(String str) throws IllegalArgumentException;

        Class<Data> getDataClass();
    }

    public static final class b<Data> implements lf3<Data> {
        public final String a;
        public final a<Data> b;
        public Data c;

        public b(String str, a<Data> aVar) {
            this.a = str;
            this.b = aVar;
        }

        @Override // defpackage.lf3
        public void cancel() {
        }

        @Override // defpackage.lf3
        public void cleanup() {
            try {
                this.b.close(this.c);
            } catch (IOException unused) {
            }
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

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // defpackage.lf3
        public void loadData(@kya Priority priority, @kya lf3.a<? super Data> aVar) {
            try {
                Data dataDecode = this.b.decode(this.a);
                this.c = dataDecode;
                aVar.onDataReady(dataDecode);
            } catch (IllegalArgumentException e) {
                aVar.onLoadFailed(e);
            }
        }
    }

    public static final class c<Model> implements kga<Model, InputStream> {
        public final a<InputStream> a = new a();

        public class a implements a<InputStream> {
            public a() {
            }

            @Override // ch3.a
            public Class<InputStream> getDataClass() {
                return InputStream.class;
            }

            @Override // ch3.a
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // ch3.a
            public InputStream decode(String str) {
                if (!str.startsWith(ch3.b)) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(ch3.c)) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // defpackage.kga
        @kya
        public jga<Model, InputStream> build(@kya dma dmaVar) {
            return new ch3(this.a);
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public ch3(a<Data> aVar) {
        this.a = aVar;
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya Model model, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(model), new b(model.toString(), this.a));
    }

    @Override // defpackage.jga
    public boolean handles(@kya Model model) {
        return model.toString().startsWith(b);
    }
}
