package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class uk6 {
    public boolean a;
    public tk6 b;

    public uk6(boolean isSelect, tk6 freedomTalkMessage) {
        this.a = isSelect;
        this.b = freedomTalkMessage;
    }

    public tk6 getFreedomTalkMessage() {
        return this.b;
    }

    public boolean isSelect() {
        return this.a;
    }

    public void setFreedomTalkMessage(tk6 freedomTalkMessage) {
        this.b = freedomTalkMessage;
    }

    public void setSelect(boolean select) {
        this.a = select;
    }
}
