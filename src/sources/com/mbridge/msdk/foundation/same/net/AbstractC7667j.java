package com.mbridge.msdk.foundation.same.net;

import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p350f.C7652b;
import com.mbridge.msdk.foundation.same.net.p350f.C7653c;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;

/* compiled from: Request.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.j */
/* loaded from: classes3.dex */
public abstract class AbstractC7667j<T> implements Comparable<AbstractC7667j<T>> {

    /* renamed from: c */
    private static final String f20805c = "j";

    /* renamed from: a */
    protected ConcurrentHashMap<String, String> f20806a;

    /* renamed from: b */
    protected InterfaceC7643e<T> f20807b;

    /* renamed from: d */
    private final int f20808d;

    /* renamed from: e */
    private final String f20809e;

    /* renamed from: f */
    private final boolean f20810f;

    /* renamed from: g */
    private Integer f20811g;

    /* renamed from: h */
    private C7668k f20812h;

    /* renamed from: i */
    private boolean f20813i;

    /* renamed from: j */
    private InterfaceC7670m f20814j;

    /* renamed from: k */
    private int f20815k;

    /* renamed from: a */
    protected abstract C7669l<T> mo25797a(C7653c c7653c);

    /* renamed from: f */
    public byte[] mo25808f() {
        return null;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        AbstractC7667j abstractC7667j = (AbstractC7667j) obj;
        int mo25799h = mo25799h();
        int mo25799h2 = abstractC7667j.mo25799h();
        return mo25799h == mo25799h2 ? this.f20811g.intValue() - abstractC7667j.f20811g.intValue() : mo25799h2 - mo25799h;
    }

    public AbstractC7667j(int i2, String str, InterfaceC7643e<T> interfaceC7643e) {
        this.f20806a = new ConcurrentHashMap<>();
        this.f20813i = false;
        this.f20815k = 2;
        this.f20809e = str;
        this.f20808d = i2;
        this.f20807b = interfaceC7643e;
        this.f20810f = false;
        this.f20814j = new C7636b();
    }

    public AbstractC7667j(int i2, String str, InterfaceC7643e<T> interfaceC7643e, boolean z) {
        this.f20806a = new ConcurrentHashMap<>();
        this.f20813i = false;
        this.f20815k = 2;
        this.f20809e = str;
        this.f20808d = i2;
        this.f20807b = interfaceC7643e;
        this.f20810f = z;
        this.f20814j = new C7636b();
    }

    public AbstractC7667j(int i2, String str) {
        this.f20806a = new ConcurrentHashMap<>();
        this.f20807b = null;
        this.f20813i = false;
        this.f20815k = 2;
        this.f20809e = str;
        this.f20808d = i2;
        this.f20810f = false;
        this.f20814j = new C7636b();
    }

    /* renamed from: a */
    public final int m25860a() {
        return this.f20808d;
    }

    /* renamed from: a */
    public final void m25866a(InterfaceC7643e<T> interfaceC7643e) {
        this.f20807b = interfaceC7643e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final AbstractC7667j<?> m25863a(InterfaceC7670m interfaceC7670m) {
        this.f20814j = interfaceC7670m;
        return this;
    }

    /* renamed from: a */
    public final void m25868a(String str) {
        C7668k c7668k = this.f20812h;
        if (c7668k != null) {
            c7668k.m25891b(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final AbstractC7667j<?> m25862a(C7668k c7668k) {
        this.f20812h = c7668k;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final AbstractC7667j<?> m25861a(int i2) {
        this.f20811g = Integer.valueOf(i2);
        return this;
    }

    /* renamed from: b */
    public final String m25870b() {
        return this.f20809e;
    }

    /* renamed from: c */
    public final void m25872c() {
        this.f20813i = true;
    }

    /* renamed from: d */
    public final boolean m25873d() {
        return this.f20813i;
    }

    /* renamed from: e */
    public final Map<String, String> m25874e() {
        return this.f20806a;
    }

    /* renamed from: g */
    public final void m25875g() {
        m25869a("Charset", C7963C.UTF8_NAME);
        if (this.f20810f) {
            m25869a(HttpHeaders.CONNECTION, "keep-alive");
        } else {
            m25869a(HttpHeaders.CONNECTION, "close");
        }
    }

    /* renamed from: a */
    public byte[] mo25798a(C7652b c7652b, InterfaceC7638c interfaceC7638c) throws IOException, C7637a {
        return c7652b.m25813c() != null ? m25859a(c7652b) : new byte[0];
    }

    /* renamed from: a */
    private byte[] m25859a(C7652b c7652b) throws IOException, C7637a {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            InputStream m25813c = c7652b.m25813c();
            try {
                if (!(m25813c instanceof ByteArrayInputStream) && C7656b.m25822b(c7652b.m25812b()) && !(m25813c instanceof GZIPInputStream)) {
                    m25813c = new GZIPInputStream(m25813c);
                }
                if (m25813c == null) {
                    throw new C7637a(7, null);
                }
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = m25813c.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    }
                    byteArrayOutputStream2.flush();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    if (m25813c != null) {
                        try {
                            m25813c.close();
                        } catch (IOException e2) {
                            C7712aa.m26198d(f20805c, e2.getMessage());
                        }
                    }
                    byteArrayOutputStream2.close();
                    return byteArray;
                } catch (Throwable th) {
                    inputStream = m25813c;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e3) {
                            C7712aa.m26198d(f20805c, e3.getMessage());
                            throw th;
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = m25813c;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    /* renamed from: h */
    public int mo25799h() {
        return this.f20815k;
    }

    /* renamed from: b */
    public final void m25871b(int i2) {
        if (i2 < 1 || i2 > 4) {
            return;
        }
        this.f20815k = i2;
    }

    /* renamed from: i */
    public final int m25876i() {
        try {
            return this.f20814j.mo25781b();
        } catch (Exception unused) {
            return 10;
        }
    }

    /* renamed from: j */
    public final int m25877j() {
        try {
            return this.f20814j.mo25782c();
        } catch (Exception unused) {
            return 10;
        }
    }

    /* renamed from: k */
    public final int m25878k() {
        try {
            return this.f20814j.mo25783d();
        } catch (Exception unused) {
            return 10;
        }
    }

    /* renamed from: l */
    public final int m25879l() {
        try {
            return this.f20814j.mo25784e();
        } catch (Exception unused) {
            return 10;
        }
    }

    /* renamed from: m */
    public final int m25880m() {
        try {
            return this.f20814j.mo25785f();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: n */
    public final InterfaceC7670m m25881n() {
        return this.f20814j;
    }

    /* renamed from: a */
    public final void m25867a(C7669l<T> c7669l) {
        InterfaceC7643e<T> interfaceC7643e = this.f20807b;
        if (interfaceC7643e != null) {
            interfaceC7643e.onSuccess(c7669l);
        }
    }

    /* renamed from: a */
    public final void m25865a(C7637a c7637a) {
        InterfaceC7643e<T> interfaceC7643e = this.f20807b;
        if (interfaceC7643e != null) {
            interfaceC7643e.onError(c7637a);
        }
    }

    /* renamed from: o */
    public final void m25882o() {
        InterfaceC7643e<T> interfaceC7643e = this.f20807b;
        if (interfaceC7643e != null) {
            interfaceC7643e.onCancel();
        }
    }

    /* renamed from: p */
    public final void m25883p() {
        InterfaceC7643e<T> interfaceC7643e = this.f20807b;
        if (interfaceC7643e != null) {
            interfaceC7643e.onPreExecute();
        }
    }

    /* renamed from: q */
    public final void m25884q() {
        InterfaceC7643e<T> interfaceC7643e = this.f20807b;
        if (interfaceC7643e != null) {
            interfaceC7643e.onFinish();
        }
    }

    /* renamed from: r */
    public final void m25885r() {
        InterfaceC7643e<T> interfaceC7643e = this.f20807b;
        if (interfaceC7643e != null) {
            interfaceC7643e.onRetry();
        }
    }

    /* renamed from: s */
    public final void m25886s() {
        InterfaceC7643e<T> interfaceC7643e = this.f20807b;
        if (interfaceC7643e != null) {
            interfaceC7643e.onNetworking();
        }
    }

    /* renamed from: a */
    public final void m25864a(long j2, long j3) {
        InterfaceC7643e<T> interfaceC7643e = this.f20807b;
        if (interfaceC7643e != null) {
            interfaceC7643e.onProgressChange(j2, j3);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f20813i ? "[X] " : "[ ] ");
        sb.append(this.f20809e);
        sb.append(" ");
        sb.append(mo25799h());
        sb.append(" ");
        sb.append(this.f20811g);
        return sb.toString();
    }

    /* renamed from: a */
    public final void m25869a(String str, String str2) {
        this.f20806a.remove(str);
        this.f20806a.put(str, str2);
    }
}
