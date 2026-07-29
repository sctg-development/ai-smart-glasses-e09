package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ws8 extends b18 {
    private static final long serialVersionUID = 6908339749836826785L;
    public final int b;

    public ws8() {
        this(Integer.MAX_VALUE);
    }

    public int getLimit() {
        return this.b;
    }

    public ws8(int i) {
        super(1009);
        this.b = i;
    }

    public ws8(String str, int i) {
        super(1009, str);
        this.b = i;
    }

    public ws8(String str) {
        this(str, Integer.MAX_VALUE);
    }
}
