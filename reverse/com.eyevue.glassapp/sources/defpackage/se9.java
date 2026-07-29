package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class se9 implements e7e {
    public static final ica b = new a();
    public final ica a;

    public class a implements ica {
        @Override // defpackage.ica
        public boolean isSupported(Class<?> clazz) {
            return false;
        }

        @Override // defpackage.ica
        public gca messageInfoFor(Class<?> clazz) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[azc.values().length];
            a = iArr;
            try {
                iArr[azc.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class c implements ica {
        public ica[] a;

        public c(ica... factories) {
            this.a = factories;
        }

        @Override // defpackage.ica
        public boolean isSupported(Class<?> clazz) {
            for (ica icaVar : this.a) {
                if (icaVar.isSupported(clazz)) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.ica
        public gca messageInfoFor(Class<?> clazz) {
            for (ica icaVar : this.a) {
                if (icaVar.isSupported(clazz)) {
                    return icaVar.messageInfoFor(clazz);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + clazz.getName());
        }
    }

    public se9() {
        this(getDefaultMessageInfoFactory());
    }

    private static boolean allowExtensions(gca messageInfo) {
        return b.a[messageInfo.getSyntax().ordinal()] != 1;
    }

    private static ica getDefaultMessageInfoFactory() {
        return new c(kq6.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static ica getDescriptorMessageInfoFactory() {
        try {
            return (ica) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return b;
        }
    }

    private static <T> b7e<T> newSchema(Class<T> messageType, gca messageInfo) {
        if (nq6.class.isAssignableFrom(messageType)) {
            return allowExtensions(messageInfo) ? sca.c(messageType, messageInfo, xva.b(), aw8.b(), p7e.unknownFieldSetLiteSchema(), x75.b(), rf9.b()) : sca.c(messageType, messageInfo, xva.b(), aw8.b(), p7e.unknownFieldSetLiteSchema(), null, rf9.b());
        }
        return allowExtensions(messageInfo) ? sca.c(messageType, messageInfo, xva.a(), aw8.a(), p7e.unknownFieldSetFullSchema(), x75.a(), rf9.a()) : sca.c(messageType, messageInfo, xva.a(), aw8.a(), p7e.unknownFieldSetFullSchema(), null, rf9.a());
    }

    @Override // defpackage.e7e
    public <T> b7e<T> createSchema(Class<T> messageType) {
        p7e.requireGeneratedMessage(messageType);
        gca gcaVarMessageInfoFor = this.a.messageInfoFor(messageType);
        if (gcaVarMessageInfoFor.isMessageSetWireFormat()) {
            return nq6.class.isAssignableFrom(messageType) ? tca.a(p7e.unknownFieldSetLiteSchema(), x75.b(), gcaVarMessageInfoFor.getDefaultInstance()) : tca.a(p7e.unknownFieldSetFullSchema(), x75.a(), gcaVarMessageInfoFor.getDefaultInstance());
        }
        return newSchema(messageType, gcaVarMessageInfoFor);
    }

    private se9(ica messageInfoFactory) {
        this.a = (ica) cx7.b(messageInfoFactory, "messageInfoFactory");
    }
}
