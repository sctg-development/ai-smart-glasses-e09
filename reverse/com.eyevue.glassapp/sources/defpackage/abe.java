package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public interface abe extends ama {
    public static final a a = a.c;
    public static final int b = -100;
    public static final int c = -99;

    public static final class a {
        public static final int a = -100;
        public static final int b = -99;
        public static final /* synthetic */ a c = new a();

        private a() {
        }
    }

    public static final class b {
        public static int getItemType(abe abeVar) {
            return abeVar.isHeader() ? -99 : -100;
        }
    }

    @Override // defpackage.ama
    int getItemType();

    boolean isHeader();
}
