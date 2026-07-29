package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class kq6 implements ica {
    public static final kq6 a = new kq6();

    private kq6() {
    }

    public static kq6 getInstance() {
        return a;
    }

    @Override // defpackage.ica
    public boolean isSupported(Class<?> messageType) {
        return nq6.class.isAssignableFrom(messageType);
    }

    @Override // defpackage.ica
    public gca messageInfoFor(Class<?> messageType) {
        if (!nq6.class.isAssignableFrom(messageType)) {
            throw new IllegalArgumentException("Unsupported message type: " + messageType.getName());
        }
        try {
            return (gca) nq6.y(messageType.asSubclass(nq6.class)).j();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + messageType.getName(), e);
        }
    }
}
