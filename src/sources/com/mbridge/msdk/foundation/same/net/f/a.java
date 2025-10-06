package com.mbridge.msdk.foundation.same.net.f;

import android.os.SystemClock;
import com.mbridge.msdk.foundation.same.net.h;
import com.mbridge.msdk.foundation.same.net.j;
import com.mbridge.msdk.foundation.same.net.m;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLProtocolException;
import org.apache.http.conn.ConnectTimeoutException;

/* compiled from: BasicNetwork.java */
/* loaded from: classes3.dex */
public class a implements h {

    /* renamed from: a, reason: collision with root package name */
    private static final String f13846a = "a";

    /* renamed from: b, reason: collision with root package name */
    private final com.mbridge.msdk.foundation.same.net.stack.b f13847b;

    /* renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.foundation.same.net.c f13848c;

    public a(com.mbridge.msdk.foundation.same.net.stack.b bVar, com.mbridge.msdk.foundation.same.net.c cVar) {
        this.f13847b = bVar;
        this.f13848c = cVar;
    }

    @Override // com.mbridge.msdk.foundation.same.net.h
    public final c a(j<?> jVar) throws com.mbridge.msdk.foundation.same.net.b.a {
        byte[] bArr;
        b bVar;
        int a2;
        byte[] bArr2;
        b bVar2;
        int a3;
        if (jVar == null) {
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        m n2 = jVar.n();
        int i2 = 399;
        int i3 = 200;
        if ((n2 != null ? n2.a() : 0) <= 0) {
            if (jVar.d()) {
                jVar.a("perform-discard-cancelled");
                this.f13848c.b(jVar);
                throw new com.mbridge.msdk.foundation.same.net.b.a(-2, null);
            }
            try {
                try {
                    jVar.g();
                    bVar2 = this.f13847b.performRequest(jVar);
                    try {
                        a3 = bVar2.a();
                        bArr2 = jVar.a(bVar2, this.f13848c);
                    } catch (IOException e2) {
                        e = e2;
                        bArr2 = null;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bArr2 = null;
                    bVar2 = null;
                }
                try {
                    SystemClock.elapsedRealtime();
                    if (a3 < 200 || a3 > 399) {
                        throw new IOException();
                    }
                    return new c(a3, bArr2, bVar2.b());
                } catch (IOException e4) {
                    e = e4;
                    SystemClock.elapsedRealtime();
                    e.getMessage();
                    if (bVar2 == null) {
                        throw new com.mbridge.msdk.foundation.same.net.b.a(14, null);
                    }
                    int a4 = bVar2.a();
                    if (bArr2 != null) {
                        c cVar = new c(a4, bArr2, bVar2.b());
                        if (a4 >= 400 && a4 <= 499) {
                            throw new com.mbridge.msdk.foundation.same.net.b.a(6, cVar);
                        }
                        if (a4 >= 500 && a4 <= 599) {
                            throw new com.mbridge.msdk.foundation.same.net.b.a(7, cVar);
                        }
                        throw new com.mbridge.msdk.foundation.same.net.b.a(2, cVar);
                    }
                    throw new com.mbridge.msdk.foundation.same.net.b.a(15, null);
                }
            } catch (ConnectException e5) {
                SystemClock.elapsedRealtime();
                e5.getMessage();
                throw new com.mbridge.msdk.foundation.same.net.b.a(12, null);
            } catch (MalformedURLException e6) {
                SystemClock.elapsedRealtime();
                e6.getMessage();
                throw new com.mbridge.msdk.foundation.same.net.b.a(4, null);
            } catch (SocketTimeoutException e7) {
                SystemClock.elapsedRealtime();
                e7.getMessage();
                throw new com.mbridge.msdk.foundation.same.net.b.a(10, null);
            } catch (UnknownHostException e8) {
                SystemClock.elapsedRealtime();
                e8.getMessage();
                throw new com.mbridge.msdk.foundation.same.net.b.a(9, null);
            } catch (SSLProtocolException e9) {
                SystemClock.elapsedRealtime();
                e9.getMessage();
                throw new com.mbridge.msdk.foundation.same.net.b.a(11, null);
            } catch (ConnectTimeoutException e10) {
                SystemClock.elapsedRealtime();
                e10.getMessage();
                throw new com.mbridge.msdk.foundation.same.net.b.a(3, null);
            }
        }
        while (!jVar.d()) {
            try {
                try {
                    jVar.g();
                    bVar = this.f13847b.performRequest(jVar);
                    try {
                        a2 = bVar.a();
                        bArr = jVar.a(bVar, this.f13848c);
                    } catch (IOException e11) {
                        e = e11;
                        bArr = null;
                    }
                } catch (IOException e12) {
                    e = e12;
                    bArr = null;
                    bVar = null;
                }
                try {
                    SystemClock.elapsedRealtime();
                    if (a2 < i3 || a2 > i2) {
                        throw new IOException();
                    }
                    return new c(a2, bArr, bVar.b());
                } catch (IOException e13) {
                    e = e13;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    e.getMessage();
                    if (bVar == null) {
                        a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(14, null), elapsedRealtime2);
                        i2 = 399;
                        i3 = 200;
                    } else {
                        int a5 = bVar.a();
                        if (bArr != null) {
                            c cVar2 = new c(a5, bArr, bVar.b());
                            if (a5 >= 400 && a5 <= 499) {
                                a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(6, null), elapsedRealtime2);
                            } else {
                                if (a5 >= 500 && a5 <= 599) {
                                    throw new com.mbridge.msdk.foundation.same.net.b.a(7, cVar2);
                                }
                                a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(2, null), elapsedRealtime2);
                            }
                        } else {
                            a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(15, null), elapsedRealtime2);
                        }
                        i2 = 399;
                        i3 = 200;
                    }
                }
            } catch (ConnectException e14) {
                long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e14.getMessage();
                a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(12, null), elapsedRealtime3);
                i2 = 399;
                i3 = 200;
            } catch (MalformedURLException e15) {
                long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e15.getMessage();
                a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(4, null), elapsedRealtime4);
                i2 = 399;
                i3 = 200;
            } catch (SocketTimeoutException e16) {
                long elapsedRealtime5 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e16.getMessage();
                a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(10, null), elapsedRealtime5);
                i2 = 399;
                i3 = 200;
            } catch (UnknownHostException e17) {
                long elapsedRealtime6 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e17.getMessage();
                a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(9, null), elapsedRealtime6);
                i2 = 399;
                i3 = 200;
            } catch (SSLProtocolException e18) {
                long elapsedRealtime7 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e18.getMessage();
                a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(11, null), elapsedRealtime7);
                i2 = 399;
                i3 = 200;
            } catch (ConnectTimeoutException e19) {
                long elapsedRealtime8 = SystemClock.elapsedRealtime() - elapsedRealtime;
                e19.getMessage();
                a(jVar, new com.mbridge.msdk.foundation.same.net.b.a(3, null), elapsedRealtime8);
                i2 = 399;
                i3 = 200;
            }
        }
        jVar.a("perform-discard-cancelled");
        this.f13848c.b(jVar);
        throw new com.mbridge.msdk.foundation.same.net.b.a(-2, null);
    }

    private void a(j<?> jVar, com.mbridge.msdk.foundation.same.net.b.a aVar, long j2) throws com.mbridge.msdk.foundation.same.net.b.a {
        if (jVar == null || aVar == null) {
            throw new com.mbridge.msdk.foundation.same.net.b.a(4, null);
        }
        boolean z = false;
        try {
            m n2 = jVar.n();
            if (n2 != null) {
                long f2 = n2.f();
                if (n2.a(aVar) && j2 < f2) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        if (z) {
            this.f13848c.e(jVar);
            return;
        }
        throw aVar;
    }
}
