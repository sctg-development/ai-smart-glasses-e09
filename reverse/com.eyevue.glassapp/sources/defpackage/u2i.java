package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum u2i implements pt2 {
    TEXT(0),
    AUDIO(1),
    IMAGE(2),
    VIDEO(3),
    PER(4),
    OTHER(-1);

    public final int a;

    u2i(int i) {
        this.a = i;
    }

    public static u2i a(int i) {
        u2i u2iVar = TEXT;
        if (i == u2iVar.a) {
            return u2iVar;
        }
        u2i u2iVar2 = AUDIO;
        if (i == u2iVar2.a) {
            return u2iVar2;
        }
        u2i u2iVar3 = IMAGE;
        if (i == u2iVar3.a) {
            return u2iVar3;
        }
        u2i u2iVar4 = VIDEO;
        if (i == u2iVar4.a) {
            return u2iVar4;
        }
        u2i u2iVar5 = PER;
        if (i == u2iVar5.a) {
            return u2iVar5;
        }
        u2i u2iVar6 = OTHER;
        if (i == u2iVar6.a) {
            return u2iVar6;
        }
        throw new IllegalArgumentException("type not supported");
    }

    @Override // defpackage.pt2
    public int getValue() {
        return this.a;
    }
}
