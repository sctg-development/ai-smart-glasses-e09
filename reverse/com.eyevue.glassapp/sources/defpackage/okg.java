package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class okg {
    public boolean a;
    public nkg b;
    public boolean c;

    public okg(boolean isSelect, nkg xfTransFreelyMessage) {
        this.a = isSelect;
        this.b = xfTransFreelyMessage;
    }

    public nkg getXfTransFreelyMessage() {
        return this.b;
    }

    public boolean isAlreadyPlayed() {
        return this.c;
    }

    public boolean isSelect() {
        return this.a;
    }

    public void setAlreadyPlayed(boolean alreadyPlayed) {
        this.c = alreadyPlayed;
    }

    public void setSelect(boolean select) {
        this.a = select;
    }

    public void setXfTransFreelyMessage(nkg xfTransFreelyMessage) {
        this.b = xfTransFreelyMessage;
    }
}
