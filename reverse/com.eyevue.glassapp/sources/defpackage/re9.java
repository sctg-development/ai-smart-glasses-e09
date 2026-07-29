package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class re9 implements f7e {
    public static final jca b = new a();
    public final jca a;

    public class a implements jca {
        @Override // defpackage.jca
        public boolean isSupported(Class<?> clazz) {
            return false;
        }

        @Override // defpackage.jca
        public hca messageInfoFor(Class<?> clazz) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bzc.values().length];
            a = iArr;
            try {
                iArr[bzc.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class c implements jca {
        public jca[] a;

        public c(jca... factories) {
            this.a = factories;
        }

        @Override // defpackage.jca
        public boolean isSupported(Class<?> clazz) {
            for (jca jcaVar : this.a) {
                if (jcaVar.isSupported(clazz)) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.jca
        public hca messageInfoFor(Class<?> clazz) {
            for (jca jcaVar : this.a) {
                if (jcaVar.isSupported(clazz)) {
                    return jcaVar.messageInfoFor(clazz);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + clazz.getName());
        }
    }

    public re9() {
        this(getDefaultMessageInfoFactory());
    }

    private static boolean allowExtensions(hca messageInfo) {
        return b.a[messageInfo.getSyntax().ordinal()] != 1;
    }

    private static jca getDefaultMessageInfoFactory() {
        return new c(lq6.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static jca getDescriptorMessageInfoFactory() {
        if (ezc.d) {
            return b;
        }
        try {
            return (jca) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return b;
        }
    }

    private static <T> c7e<T> newSchema(Class<T> messageType, hca messageInfo) {
        if (useLiteRuntime(messageType)) {
            return rca.c(messageType, messageInfo, yva.b(), dw8.b(), q7e.unknownFieldSetLiteSchema(), allowExtensions(messageInfo) ? y75.b() : null, sf9.b());
        }
        return rca.c(messageType, messageInfo, yva.a(), dw8.a(), q7e.unknownFieldSetFullSchema(), allowExtensions(messageInfo) ? y75.a() : null, sf9.a());
    }

    private static boolean useLiteRuntime(Class<?> messageType) {
        return ezc.d || mq6.class.isAssignableFrom(messageType);
    }

    @Override // defpackage.f7e
    public <T> c7e<T> createSchema(Class<T> messageType) {
        q7e.requireGeneratedMessage(messageType);
        hca hcaVarMessageInfoFor = this.a.messageInfoFor(messageType);
        if (hcaVarMessageInfoFor.isMessageSetWireFormat()) {
            return useLiteRuntime(messageType) ? uca.a(q7e.unknownFieldSetLiteSchema(), y75.b(), hcaVarMessageInfoFor.getDefaultInstance()) : uca.a(q7e.unknownFieldSetFullSchema(), y75.a(), hcaVarMessageInfoFor.getDefaultInstance());
        }
        return newSchema(messageType, hcaVarMessageInfoFor);
    }

    private re9(jca messageInfoFactory) {
        this.a = (jca) bx7.b(messageInfoFactory, "messageInfoFactory");
    }
}
