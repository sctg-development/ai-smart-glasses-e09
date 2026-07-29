package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface qff {

    public static final class a {
        @Deprecated
        @k1b
        public static sff mergeRecords(@dza qff qffVar, @dza sff sffVar, @dza sff sffVar2, @dza sff sffVar3) {
            return qff.super.mergeRecords(sffVar, sffVar2, sffVar3);
        }
    }

    @dza
    sff getFirstStateRecord();

    @k1b
    default sff mergeRecords(@dza sff sffVar, @dza sff sffVar2, @dza sff sffVar3) {
        return null;
    }

    void prependStateRecord(@dza sff sffVar);
}
