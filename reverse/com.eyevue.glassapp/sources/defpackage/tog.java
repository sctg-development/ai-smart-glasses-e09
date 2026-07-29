package defpackage;

import defpackage.tog;

/* JADX INFO: loaded from: classes3.dex */
public abstract class tog<CHILD extends tog<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    public nog<? super TranscodeType> a = hxa.getFactory();

    private CHILD self() {
        return this;
    }

    public final nog<? super TranscodeType> a() {
        return this.a;
    }

    @kya
    public final CHILD dontTransition() {
        return (CHILD) transition(hxa.getFactory());
    }

    @kya
    public final CHILD transition(int i) {
        return (CHILD) transition(new pfh(i));
    }

    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @kya
    public final CHILD transition(@kya qih.a aVar) {
        return (CHILD) transition(new jih(aVar));
    }

    @kya
    public final CHILD transition(@kya nog<? super TranscodeType> nogVar) {
        this.a = (nog) zpc.checkNotNull(nogVar);
        return (CHILD) self();
    }
}
