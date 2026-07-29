package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ve4 extends te4 {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[pt4.values().length];
            a = iArr;
            try {
                iArr[pt4.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[pt4.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[pt4.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[pt4.PRE_ALLOCATE_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[pt4.FILE_BUSY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[pt4.SAME_TASK_BUSY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public abstract void a(@kya rf4 rf4Var);

    public abstract void b(@kya rf4 rf4Var);

    public abstract void c(@kya rf4 rf4Var, @kya Exception exc);

    public abstract void d(@kya rf4 rf4Var);

    public abstract void e(@kya rf4 rf4Var);

    @Override // ox8.a
    public void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc, @kya ox8.b bVar) {
        switch (a.a[pt4Var.ordinal()]) {
            case 1:
                b(rf4Var);
                break;
            case 2:
                a(rf4Var);
                break;
            case 3:
            case 4:
                c(rf4Var, exc);
                break;
            case 5:
            case 6:
                e(rf4Var);
                break;
            default:
                u8h.w("DownloadListener3", "Don't support " + pt4Var);
                break;
        }
    }

    @Override // ox8.a
    public final void taskStart(@kya rf4 rf4Var, @kya ox8.b bVar) {
        d(rf4Var);
    }
}
