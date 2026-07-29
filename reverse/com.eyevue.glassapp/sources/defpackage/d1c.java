package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d1c {
    private d1c() {
    }

    public static void moveChildren(@kya jxa jxaVar, @kya jxa jxaVar2) {
        jxa next = jxaVar2.getNext();
        while (next != null) {
            jxa next2 = next.getNext();
            jxaVar.appendChild(next);
            next = next2;
        }
    }
}
