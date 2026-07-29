package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class lq6 implements jca {
    public static final lq6 a = new lq6();

    private lq6() {
    }

    public static lq6 getInstance() {
        return a;
    }

    @Override // defpackage.jca
    public boolean isSupported(Class<?> messageType) {
        return mq6.class.isAssignableFrom(messageType);
    }

    @Override // defpackage.jca
    public hca messageInfoFor(Class<?> messageType) {
        if (!mq6.class.isAssignableFrom(messageType)) {
            throw new IllegalArgumentException("Unsupported message type: " + messageType.getName());
        }
        try {
            return (hca) mq6.x(messageType.asSubclass(mq6.class)).i();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + messageType.getName(), e);
        }
    }
}
