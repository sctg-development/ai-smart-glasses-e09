package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mzg extends yo0 {
    public static final int o = 2000;
    public static final int p = 8000;
    public static final int q = -1;
    public final int f;
    public final byte[] g;
    public final DatagramPacket h;

    @l1b
    public Uri i;

    @l1b
    public DatagramSocket j;

    @l1b
    public MulticastSocket k;

    @l1b
    public InetAddress l;
    public boolean m;
    public int n;

    public static final class a extends ng3 {
        public a(Throwable th, int i) {
            super(th, i);
        }
    }

    public mzg() {
        this(2000);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() {
        this.i = null;
        MulticastSocket multicastSocket = this.k;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) r80.checkNotNull(this.l));
            } catch (IOException unused) {
            }
            this.k = null;
        }
        DatagramSocket datagramSocket = this.j;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.j = null;
        }
        this.l = null;
        this.n = 0;
        if (this.m) {
            this.m = false;
            c();
        }
    }

    public int getLocalPort() {
        DatagramSocket datagramSocket = this.j;
        if (datagramSocket == null) {
            return -1;
        }
        return datagramSocket.getLocalPort();
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        return this.i;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws a {
        Uri uri = qg3Var.a;
        this.i = uri;
        String str = (String) r80.checkNotNull(uri.getHost());
        int port = this.i.getPort();
        d(qg3Var);
        try {
            this.l = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.l, port);
            if (this.l.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.k = multicastSocket;
                multicastSocket.joinGroup(this.l);
                this.j = this.k;
            } else {
                this.j = new DatagramSocket(inetSocketAddress);
            }
            this.j.setSoTimeout(this.f);
            this.m = true;
            e(qg3Var);
            return -1L;
        } catch (IOException e) {
            throw new a(e, 2001);
        } catch (SecurityException e2) {
            throw new a(e2, hhc.r1);
        }
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        if (this.n == 0) {
            try {
                ((DatagramSocket) r80.checkNotNull(this.j)).receive(this.h);
                int length = this.h.getLength();
                this.n = length;
                b(length);
            } catch (SocketTimeoutException e) {
                throw new a(e, hhc.n1);
            } catch (IOException e2) {
                throw new a(e2, 2001);
            }
        }
        int length2 = this.h.getLength();
        int i3 = this.n;
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.g, length2 - i3, bArr, i, iMin);
        this.n -= iMin;
        return iMin;
    }

    public mzg(int i) {
        this(i, 8000);
    }

    public mzg(int i, int i2) {
        super(true);
        this.f = i2;
        byte[] bArr = new byte[i];
        this.g = bArr;
        this.h = new DatagramPacket(bArr, 0, i);
    }
}
