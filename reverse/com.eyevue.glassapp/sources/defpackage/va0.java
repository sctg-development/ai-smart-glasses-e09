package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes5.dex */
public final class va0 {
    public int a;
    public czc.a b = czc.a.DEFAULT;

    public static final class a implements czc {
        public final int w0;
        public final czc.a x0;

        public a(int i, czc.a aVar) {
            this.w0 = i;
            this.x0 = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return czc.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof czc)) {
                return false;
            }
            czc czcVar = (czc) obj;
            return this.w0 == czcVar.tag() && this.x0.equals(czcVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.w0) + (this.x0.hashCode() ^ 2041407134);
        }

        @Override // defpackage.czc
        public czc.a intEncoding() {
            return this.x0;
        }

        @Override // defpackage.czc
        public int tag() {
            return this.w0;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.w0 + "intEncoding=" + this.x0 + ')';
        }
    }

    public static va0 builder() {
        return new va0();
    }

    public czc build() {
        return new a(this.a, this.b);
    }

    public va0 intEncoding(czc.a aVar) {
        this.b = aVar;
        return this;
    }

    public va0 tag(int i) {
        this.a = i;
        return this;
    }
}
