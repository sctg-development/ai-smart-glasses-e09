package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class g30 implements gd7 {
    @Override // defpackage.gd7
    public boolean getBoolean(String key, boolean defaultValue) {
        return kxd.getInstance().getBoolean(key, defaultValue);
    }

    @Override // defpackage.gd7
    public String getString(String key, String defaultValue) {
        return kxd.getInstance().getString(key, defaultValue);
    }

    @Override // defpackage.gd7
    public void putBoolean(String key, boolean value) {
        kxd.getInstance().putBoolean(key, value);
    }

    @Override // defpackage.gd7
    public void putString(String key, String value) {
        kxd.getInstance().putString(key, value);
    }
}
