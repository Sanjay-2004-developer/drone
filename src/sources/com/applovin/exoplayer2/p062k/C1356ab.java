package com.applovin.exoplayer2.p062k;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* renamed from: com.applovin.exoplayer2.k.ab */
/* loaded from: classes.dex */
public final class C1356ab extends AbstractC1360e {

    /* renamed from: Zk */
    private boolean f4959Zk;
    private final int abA;
    private final byte[] abB;
    private final DatagramPacket abC;
    private DatagramSocket abD;
    private MulticastSocket abE;
    private InetAddress abF;
    private InetSocketAddress abG;
    private int abH;

    /* renamed from: ef */
    private Uri f4960ef;

    /* renamed from: com.applovin.exoplayer2.k.ab$a */
    public static final class a extends C1365j {
        public a(Throwable th, int i2) {
            super(th, i2);
        }
    }

    public C1356ab() {
        this(2000);
    }

    public C1356ab(int i2) {
        this(i2, 8000);
    }

    public C1356ab(int i2, int i3) {
        super(true);
        this.abA = i3;
        byte[] bArr = new byte[i2];
        this.abB = bArr;
        this.abC = new DatagramPacket(bArr, 0, i2);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws a {
        Uri uri = c1367l.f4998ef;
        this.f4960ef = uri;
        String host = uri.getHost();
        int port = this.f4960ef.getPort();
        m5690b(c1367l);
        try {
            this.abF = InetAddress.getByName(host);
            this.abG = new InetSocketAddress(this.abF, port);
            if (this.abF.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.abG);
                this.abE = multicastSocket;
                multicastSocket.joinGroup(this.abF);
                this.abD = this.abE;
            } else {
                this.abD = new DatagramSocket(this.abG);
            }
            this.abD.setSoTimeout(this.abA);
            this.f4959Zk = true;
            m5691c(c1367l);
            return -1L;
        } catch (IOException e2) {
            throw new a(e2, 2001);
        } catch (SecurityException e3) {
            throw new a(e3, 2006);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws a {
        if (i3 == 0) {
            return 0;
        }
        if (this.abH == 0) {
            try {
                this.abD.receive(this.abC);
                int length = this.abC.getLength();
                this.abH = length;
                m5692fe(length);
            } catch (SocketTimeoutException e2) {
                throw new a(e2, 2002);
            } catch (IOException e3) {
                throw new a(e3, 2001);
            }
        }
        int length2 = this.abC.getLength();
        int i4 = this.abH;
        int min = Math.min(i4, i3);
        System.arraycopy(this.abB, length2 - i4, bArr, i2, min);
        this.abH -= min;
        return min;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        return this.f4960ef;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() {
        this.f4960ef = null;
        MulticastSocket multicastSocket = this.abE;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.abF);
            } catch (IOException unused) {
            }
            this.abE = null;
        }
        DatagramSocket datagramSocket = this.abD;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.abD = null;
        }
        this.abF = null;
        this.abG = null;
        this.abH = 0;
        if (this.f4959Zk) {
            this.f4959Zk = false;
            m5693oe();
        }
    }
}
