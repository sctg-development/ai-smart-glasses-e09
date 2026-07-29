package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface qpf {
    public static final qpf a = new a();

    public class a implements qpf {
        public final ht3 b = new ht3();

        @Override // defpackage.qpf
        public opf createDecoder(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new er1(str, aVar.L, er1.B);
                    case "application/cea-708":
                        return new gr1(aVar.L, aVar.r);
                }
            }
            if (!this.b.supportsFormat(aVar)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            xpf xpfVarCreate = this.b.create(aVar);
            return new vx3(xpfVarCreate.getClass().getSimpleName() + "Decoder", xpfVarCreate);
        }

        @Override // defpackage.qpf
        public boolean supportsFormat(androidx.media3.common.a aVar) {
            String str = aVar.o;
            return this.b.supportsFormat(aVar) || Objects.equals(str, hfa.z0) || Objects.equals(str, hfa.F0) || Objects.equals(str, hfa.A0);
        }
    }

    opf createDecoder(androidx.media3.common.a aVar);

    boolean supportsFormat(androidx.media3.common.a aVar);
}
