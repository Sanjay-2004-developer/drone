package com.mbridge.msdk.foundation.same.net.p350f;

import android.os.SystemClock;
import com.mbridge.msdk.foundation.same.net.AbstractC7667j;
import com.mbridge.msdk.foundation.same.net.InterfaceC7638c;
import com.mbridge.msdk.foundation.same.net.InterfaceC7659h;
import com.mbridge.msdk.foundation.same.net.InterfaceC7670m;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.stack.InterfaceC7674b;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLProtocolException;
import org.apache.http.conn.ConnectTimeoutException;

/* compiled from: BasicNetwork.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.f.a */
/* loaded from: classes3.dex */
public class C7651a implements InterfaceC7659h {

    /* renamed from: a */
    private static final String f20709a = "a";

    /* renamed from: b */
    private final InterfaceC7674b f20710b;

    /* renamed from: c */
    private final InterfaceC7638c f20711c;

    public C7651a(InterfaceC7674b interfaceC7674b, InterfaceC7638c interfaceC7638c) {
        this.f20710b = interfaceC7674b;
        this.f20711c = interfaceC7638c;
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC7659h
    /* renamed from: a */
    public final C7653c mo25810a(AbstractC7667j<?> abstractC7667j) throws C7637a {
        byte[] bArr;
        C7652b c7652b;
        int m25811a;
        byte[] bArr2;
        C7652b c7652b2;
        int m25811a2;
        if (abstractC7667j == null) {
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC7670m m25881n = abstractC7667j.m25881n();
        int i2 = 399;
        int i3 = 200;
        if ((m25881n != null ? m25881n.mo25779a() : 0) <= 0) {
            if (abstractC7667j.m25873d()) {
                abstractC7667j.m25868a("perform-discard-cancelled");
                this.f20711c.mo25790b(abstractC7667j);
                throw new C7637a(-2, null);
            }
            try {
                try {
                    abstractC7667j.m25875g();
                    c7652b2 = this.f20710b.performRequest(abstractC7667j);
                    try {
                        m25811a2 = c7652b2.m25811a();
                        bArr2 = abstractC7667j.mo25798a(c7652b2, this.f20711c);
                    } catch (IOException e2) {
                        e = e2;
                        bArr2 = null;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bArr2 = null;
                    c7652b2 = null;
                }
                try {
                    SystemClock.elapsedRealtime();
                    if (m25811a2 < 200 || m25811a2 > 399) {
                        throw new IOException();
                    }
                    return new C7653c(m25811a2, bArr2, c7652b2.m25812b());
                } catch (IOException e4) {
                    e = e4;
                    SystemClock.elapsedRealtime();
                    e.getMessage();
                    if (c7652b2 == null) {
                        throw new C7637a(14, null);
                    }
                    int m25811a3 = c7652b2.m25811a();
                    if (bArr2 != null) {
                        C7653c c7653c = new C7653c(m25811a3, bArr2, c7652b2.m25812b());
                        if (m25811a3 >= 400 && m25811a3 <= 499) {
                            throw new C7637a(6, c7653c);
                        }
                        if (m25811a3 >= 500 && m25811a3 <= 599) {
                            throw new C7637a(7, c7653c);
                        }
                        throw new C7637a(2, c7653c);
                    }
                    throw new C7637a(15, null);
                }
            } catch (ConnectException e5) {
                SystemClock.elapsedRealtime();
                e5.getMessage();
                throw new C7637a(12, null);
            } catch (MalformedURLException e6) {
                SystemClock.elapsedRealtime();
                e6.getMessage();
                throw new C7637a(4, null);
            } catch (SocketTimeoutException e7) {
                SystemClock.elapsedRealtime();
                e7.getMessage();
                throw new C7637a(10, null);
            } catch (UnknownHostException e8) {
                SystemClock.elapsedRealtime();
                e8.getMessage();
                throw new C7637a(9, null);
            } catch (SSLProtocolException e9) {
                SystemClock.elapsedRealtime();
                e9.getMessage();
                throw new C7637a(11, null);
            } catch (ConnectTimeoutException e10) {
                SystemClock.elapsedRealtime();
                e10.getMessage();
                throw new C7637a(3, null);
            }
        }
        while (!abstractC7667j.m25873d()) {
            try {
                try {
                    abstractC7667j.m25875g();
                    c7652b = this.f20710b.performRequest(abstractC7667j);
                    try {
                        m25811a = c7652b.m25811a();
                        bArr = abstractC7667j.mo25798a(c7652b, this.f20711c);
                    } catch (IOException e11) {
                        e = e11;
                        bArr = null;
                    }
                } catch (IOException e12) {
                    e = e12;
                    bArr = null;
                    c7652b = null;
                }
                try {
                    SystemClock.elapsedRealtime();
                    if (m25811a < i3 || m25811a > i2) {
                        throw new IOException();
                    }
                    return new C7653c(m25811a, bArr, c7652b.m25812b());
                } catch (IOException e13) {
                    e = e13;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    e.getMessage();
                    if (c7652b == null) {
                        m25809a(abstractC7667j, new C7637a(14, null), elapsedRealtime2);
                        i2 = 399;
                        i3 = 200;
                    } else {
                        int m25811a4 = c7652b.m25811a();
                        if (bArr != null) {
                            C7653c c7653c2 = new C7653c(m25811a4, bArr, c7652b.m25812b());
                            if (m25811a4 >= 400 && m25811a4 <= 499) {
                                m25809a(abstractC7667j, new C7637a(6, null), elapsedRealtime2);
                            } else {
                                if (m25811a4 >= 500 && m25811a4 <= 599) {
                                    throw new C7637a(7, c7653c2);
                                }
                                m25809a(abstractC7667j, new C7637a(2, null), elapsedRealtime2);
                            }
                        } else {
                            m25809a(abstractC7667j, new C7637a(15, null), elapsedRealtime2);
                        }
                        i2 = 399;
                        i3 = 200;
                    }
                }
            } catch (ConnectException e14) {
                long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e14.getMessage();
                m25809a(abstractC7667j, new C7637a(12, null), elapsedRealtime3);
                i2 = 399;
                i3 = 200;
            } catch (MalformedURLException e15) {
                long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e15.getMessage();
                m25809a(abstractC7667j, new C7637a(4, null), elapsedRealtime4);
                i2 = 399;
                i3 = 200;
            } catch (SocketTimeoutException e16) {
                long elapsedRealtime5 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e16.getMessage();
                m25809a(abstractC7667j, new C7637a(10, null), elapsedRealtime5);
                i2 = 399;
                i3 = 200;
            } catch (UnknownHostException e17) {
                long elapsedRealtime6 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e17.getMessage();
                m25809a(abstractC7667j, new C7637a(9, null), elapsedRealtime6);
                i2 = 399;
                i3 = 200;
            } catch (SSLProtocolException e18) {
                long elapsedRealtime7 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e18.getMessage();
                m25809a(abstractC7667j, new C7637a(11, null), elapsedRealtime7);
                i2 = 399;
                i3 = 200;
            } catch (ConnectTimeoutException e19) {
                long elapsedRealtime8 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e19.getMessage();
                m25809a(abstractC7667j, new C7637a(3, null), elapsedRealtime8);
                i2 = 399;
                i3 = 200;
            }
        }
        abstractC7667j.m25868a("perform-discard-cancelled");
        this.f20711c.mo25790b(abstractC7667j);
        throw new C7637a(-2, null);
    }

    /* renamed from: a */
    private void m25809a(AbstractC7667j<?> abstractC7667j, C7637a c7637a, long j2) throws C7637a {
        if (abstractC7667j == null || c7637a == null) {
            throw new C7637a(4, null);
        }
        boolean z = false;
        try {
            InterfaceC7670m m25881n = abstractC7667j.m25881n();
            if (m25881n != null) {
                long mo25785f = m25881n.mo25785f();
                if (m25881n.mo25780a(c7637a) && j2 < mo25785f) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        if (z) {
            this.f20711c.mo25793e(abstractC7667j);
            return;
        }
        throw c7637a;
    }
}
