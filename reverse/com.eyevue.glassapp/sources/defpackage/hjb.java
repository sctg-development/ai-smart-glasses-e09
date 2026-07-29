package defpackage;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes6.dex */
public class hjb {
    public static final Logger b = Logger.getLogger(hjb.class.getName());
    public static final ofc c = ofc.get();
    public static hjb d = d(hjb.class.getClassLoader());
    public final ofc a;

    @nkh
    public static final class a extends hjb {
        public static final hqb<Socket> e;
        public static final hqb<Socket> f;
        public static final hqb<Socket> g;
        public static final hqb<Socket> h;
        public static final hqb<Socket> i;
        public static final hqb<Socket> j;
        public static final Method k;
        public static final Method l;
        public static final Method m;
        public static final Method n;
        public static final Method o;
        public static final Method p;
        public static final Constructor<?> q;

        static {
            Method method;
            Method method2;
            Method method3;
            Method method4;
            Method method5;
            Method method6;
            Class cls = Boolean.TYPE;
            Constructor<?> constructor = null;
            e = new hqb<>(null, "setUseSessionTickets", cls);
            f = new hqb<>(null, "setHostname", String.class);
            g = new hqb<>(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            h = new hqb<>(null, "setAlpnProtocols", byte[].class);
            i = new hqb<>(byte[].class, "getNpnSelectedProtocol", new Class[0]);
            j = new hqb<>(null, "setNpnProtocols", byte[].class);
            try {
                method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
                try {
                    method2 = SSLParameters.class.getMethod("getApplicationProtocols", null);
                    try {
                        method3 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                        try {
                            Class<?> cls2 = Class.forName("android.net.ssl.SSLSockets");
                            method4 = cls2.getMethod("isSupportedSocket", SSLSocket.class);
                            try {
                                method5 = cls2.getMethod("setUseSessionTickets", SSLSocket.class, cls);
                            } catch (ClassNotFoundException e2) {
                                e = e2;
                                hjb.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                                method5 = null;
                            } catch (NoSuchMethodException e3) {
                                e = e3;
                                hjb.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                                method5 = null;
                            }
                        } catch (ClassNotFoundException e4) {
                            e = e4;
                            method4 = null;
                        } catch (NoSuchMethodException e5) {
                            e = e5;
                            method4 = null;
                        }
                    } catch (ClassNotFoundException e6) {
                        e = e6;
                        method3 = null;
                        method4 = method3;
                        hjb.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                        method5 = null;
                        m = method;
                        n = method2;
                        o = method3;
                        k = method4;
                        l = method5;
                        method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                        try {
                            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                        } catch (ClassNotFoundException e7) {
                            e = e7;
                            hjb.b.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                        } catch (NoSuchMethodException e8) {
                            e = e8;
                            hjb.b.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                        }
                        p = method6;
                        q = constructor;
                    } catch (NoSuchMethodException e9) {
                        e = e9;
                        method3 = null;
                        method4 = method3;
                        hjb.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                        method5 = null;
                        m = method;
                        n = method2;
                        o = method3;
                        k = method4;
                        l = method5;
                        method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                        p = method6;
                        q = constructor;
                    }
                } catch (ClassNotFoundException e10) {
                    e = e10;
                    method2 = null;
                    method3 = method2;
                    method4 = method3;
                    hjb.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    m = method;
                    n = method2;
                    o = method3;
                    k = method4;
                    l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    p = method6;
                    q = constructor;
                } catch (NoSuchMethodException e11) {
                    e = e11;
                    method2 = null;
                    method3 = method2;
                    method4 = method3;
                    hjb.b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    m = method;
                    n = method2;
                    o = method3;
                    k = method4;
                    l = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    p = method6;
                    q = constructor;
                }
            } catch (ClassNotFoundException e12) {
                e = e12;
                method = null;
                method2 = null;
            } catch (NoSuchMethodException e13) {
                e = e13;
                method = null;
                method2 = null;
            }
            m = method;
            n = method2;
            o = method3;
            k = method4;
            l = method5;
            try {
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
            } catch (ClassNotFoundException e14) {
                e = e14;
                method6 = null;
            } catch (NoSuchMethodException e15) {
                e = e15;
                method6 = null;
            }
            p = method6;
            q = constructor;
        }

        public a(ofc ofcVar) {
            super(ofcVar);
        }

        @Override // defpackage.hjb
        public void c(SSLSocket sSLSocket, String str, List<nzc> list) {
            Constructor<?> constructor;
            boolean z;
            Method method;
            String[] strArrProtocolIds = hjb.protocolIds(list);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            if (str != null) {
                try {
                    try {
                        if (hjb.e(str)) {
                            Method method2 = k;
                            if (method2 == null || !((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                                e.invokeOptionalWithoutCheckedException(sSLSocket, Boolean.TRUE);
                            } else {
                                l.invoke(null, sSLSocket, Boolean.TRUE);
                            }
                            Method method3 = p;
                            if (method3 == null || (constructor = q) == null) {
                                f.invokeOptionalWithoutCheckedException(sSLSocket, str);
                            } else {
                                method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                            }
                        }
                    } catch (InvocationTargetException e2) {
                        throw new RuntimeException(e2);
                    }
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                } catch (InstantiationException e4) {
                    throw new RuntimeException(e4);
                }
            }
            Method method4 = o;
            if (method4 != null) {
                try {
                    method4.invoke(sSLSocket, null);
                    m.invoke(sSLParameters, strArrProtocolIds);
                    z = true;
                } catch (InvocationTargetException e5) {
                    if (!(e5.getTargetException() instanceof UnsupportedOperationException)) {
                        throw e5;
                    }
                    hjb.b.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
                    z = false;
                }
            } else {
                z = false;
            }
            sSLSocket.setSSLParameters(sSLParameters);
            if (z && (method = n) != null && Arrays.equals(strArrProtocolIds, (String[]) method.invoke(sSLSocket.getSSLParameters(), null))) {
                return;
            }
            Object[] objArr = {ofc.concatLengthPrefixed(list)};
            if (this.a.getTlsExtensionType() == ofc.h.ALPN_AND_NPN) {
                h.invokeWithoutCheckedException(sSLSocket, objArr);
            }
            if (this.a.getTlsExtensionType() == ofc.h.NONE) {
                throw new RuntimeException("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
            }
            j.invokeWithoutCheckedException(sSLSocket, objArr);
        }

        @Override // defpackage.hjb
        public String getSelectedProtocol(SSLSocket sSLSocket) {
            Method method = o;
            if (method != null) {
                try {
                    return (String) method.invoke(sSLSocket, null);
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                } catch (InvocationTargetException e3) {
                    if (!(e3.getTargetException() instanceof UnsupportedOperationException)) {
                        throw new RuntimeException(e3);
                    }
                    hjb.b.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
                }
            }
            if (this.a.getTlsExtensionType() == ofc.h.ALPN_AND_NPN) {
                try {
                    byte[] bArr = (byte[]) g.invokeWithoutCheckedException(sSLSocket, new Object[0]);
                    if (bArr != null) {
                        return new String(bArr, b9h.b);
                    }
                } catch (Exception e4) {
                    hjb.b.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e4);
                }
            }
            if (this.a.getTlsExtensionType() != ofc.h.NONE) {
                try {
                    byte[] bArr2 = (byte[]) i.invokeWithoutCheckedException(sSLSocket, new Object[0]);
                    if (bArr2 != null) {
                        return new String(bArr2, b9h.b);
                    }
                } catch (Exception e5) {
                    hjb.b.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e5);
                }
            }
            return null;
        }

        @Override // defpackage.hjb
        public String negotiate(SSLSocket sSLSocket, String str, List<nzc> list) throws IOException {
            String selectedProtocol = getSelectedProtocol(sSLSocket);
            return selectedProtocol == null ? super.negotiate(sSLSocket, str, list) : selectedProtocol;
        }
    }

    @nkh
    public hjb(ofc ofcVar) {
        this.a = (ofc) bqc.checkNotNull(ofcVar, "platform");
    }

    @nkh
    public static hjb d(ClassLoader classLoader) {
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e) {
            b.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e2) {
                b.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e2);
                return new hjb(c);
            }
        }
        return new a(c);
    }

    @nkh
    public static boolean e(String str) {
        if (str.contains(j43.m)) {
            return false;
        }
        try {
            b07.checkAuthority(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public static hjb get() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String[] protocolIds(List<nzc> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<nzc> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public void c(SSLSocket sSLSocket, String str, List<nzc> list) {
        this.a.configureTlsExtensions(sSLSocket, str, list);
    }

    public String getSelectedProtocol(SSLSocket sSLSocket) {
        return this.a.getSelectedProtocol(sSLSocket);
    }

    public String negotiate(SSLSocket sSLSocket, String str, @i1b List<nzc> list) throws IOException {
        if (list != null) {
            c(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String selectedProtocol = getSelectedProtocol(sSLSocket);
            if (selectedProtocol != null) {
                this.a.afterHandshake(sSLSocket);
                return selectedProtocol;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } catch (Throwable th) {
            this.a.afterHandshake(sSLSocket);
            throw th;
        }
    }
}
