package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface feh {
    public static final feh a = new a();

    public class a implements feh {

        /* JADX INFO: renamed from: feh$a$a, reason: collision with other inner class name */
        public class C0361a implements wsb {
            public C0361a() {
            }
        }

        @Override // defpackage.feh
        public w3f getOutputSize(List<w3f> list) {
            return list.get(0);
        }

        @Override // defpackage.feh
        public wsb getOverlaySettings(int i, long j) {
            return new C0361a();
        }
    }

    w3f getOutputSize(List<w3f> list);

    wsb getOverlaySettings(int i, long j);
}
