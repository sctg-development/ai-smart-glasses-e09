package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public interface z8a extends q8a.a {

    @f4h
    public static final z8a b = new a();

    public class a implements z8a {
        @Override // q8a.a
        public q8a createMediaSource(h1a h1aVar) {
            throw new UnsupportedOperationException();
        }

        @Override // q8a.a
        public int[] getSupportedTypes() {
            throw new UnsupportedOperationException();
        }

        @Override // q8a.a
        public z8a setDrmSessionManagerProvider(@l1b yj4 yj4Var) {
            return this;
        }

        @Override // q8a.a
        public z8a setLoadErrorHandlingPolicy(@l1b ez8 ez8Var) {
            return this;
        }
    }
}
