package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface a4b {

    public static abstract class a {
        public abstract void onPropertyChanged(a4b sender, int propertyId);
    }

    void addOnPropertyChangedCallback(a callback);

    void removeOnPropertyChangedCallback(a callback);
}
