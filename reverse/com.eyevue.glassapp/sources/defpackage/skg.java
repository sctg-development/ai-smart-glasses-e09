package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class skg {
    public boolean a;
    public rkg b;
    public boolean c;

    public skg(boolean isSelect, rkg xfTransFreelyMessage) {
        this.a = isSelect;
        this.b = xfTransFreelyMessage;
    }

    public rkg getXfTransFreelyMessage() {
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

    public void setXfTransFreelyMessage(rkg xfTransFreelyMessage) {
        this.b = xfTransFreelyMessage;
    }
}
