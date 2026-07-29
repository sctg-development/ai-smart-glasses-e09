package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@d17
@mp4
public abstract class xgd {
    public static final xgd a = new a("EXPLICIT", 0);
    public static final xgd b = new xgd("REPLACED", 1) { // from class: xgd.b
        {
            a aVar = null;
        }

        @Override // defpackage.xgd
        public boolean a() {
            return false;
        }
    };
    public static final xgd c = new xgd("COLLECTED", 2) { // from class: xgd.c
        {
            a aVar = null;
        }

        @Override // defpackage.xgd
        public boolean a() {
            return true;
        }
    };
    public static final xgd d = new xgd("EXPIRED", 3) { // from class: xgd.d
        {
            a aVar = null;
        }

        @Override // defpackage.xgd
        public boolean a() {
            return true;
        }
    };
    public static final xgd e = new xgd("SIZE", 4) { // from class: xgd.e
        {
            a aVar = null;
        }

        @Override // defpackage.xgd
        public boolean a() {
            return true;
        }
    };
    public static final /* synthetic */ xgd[] f = $values();

    public final enum a extends xgd {
        public a(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }

        @Override // defpackage.xgd
        public boolean a() {
            return false;
        }
    }

    private static /* synthetic */ xgd[] $values() {
        return new xgd[]{a, b, c, d, e};
    }

    private xgd(String $enum$name, int $enum$ordinal) {
        super($enum$name, $enum$ordinal);
    }

    public static xgd valueOf(String name) {
        return (xgd) Enum.valueOf(xgd.class, name);
    }

    public static xgd[] values() {
        return (xgd[]) f.clone();
    }

    public abstract boolean a();

    public /* synthetic */ xgd(String str, int i, a aVar) {
        this(str, i);
    }
}
