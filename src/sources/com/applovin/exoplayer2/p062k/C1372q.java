package com.applovin.exoplayer2.p062k;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.exoplayer2.p062k.InterfaceC1375t;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* renamed from: com.applovin.exoplayer2.k.q */
/* loaded from: classes.dex */
public class C1372q extends AbstractC1360e implements InterfaceC1375t {

    /* renamed from: Zi */
    private InputStream f5044Zi;

    /* renamed from: Zk */
    private boolean f5045Zk;
    private Predicate<String> aaA;
    private HttpURLConnection aaB;
    private int aaC;
    private long aaD;
    private long aaE;
    private final boolean aau;
    private final int aav;
    private final int aaw;
    private final InterfaceC1375t.f aax;
    private final InterfaceC1375t.f aay;
    private final boolean aaz;

    /* renamed from: ta */
    private final String f5046ta;

    /* renamed from: tw */
    private C1367l f5047tw;

    /* renamed from: com.applovin.exoplayer2.k.q$a */
    public static final class a implements InterfaceC1375t.b {

        /* renamed from: MH */
        private InterfaceC1355aa f5048MH;
        private Predicate<String> aaA;
        private boolean aau;
        private boolean aaz;

        /* renamed from: ta */
        private String f5049ta;
        private final InterfaceC1375t.f aax = new InterfaceC1375t.f();
        private int aaF = 8000;
        private int aaG = 8000;

        /* renamed from: aO */
        public a m5742aO(String str) {
            this.f5049ta = str;
            return this;
        }

        @Override // com.applovin.exoplayer2.p062k.InterfaceC1375t.b
        /* renamed from: ow, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public C1372q mo5744ox() {
            C1372q c1372q = new C1372q(this.f5049ta, this.aaF, this.aaG, this.aau, this.aax, this.aaA, this.aaz);
            InterfaceC1355aa interfaceC1355aa = this.f5048MH;
            if (interfaceC1355aa != null) {
                c1372q.mo4975c(interfaceC1355aa);
            }
            return c1372q;
        }
    }

    @Deprecated
    public C1372q() {
        this(null, 8000, 8000);
    }

    @Deprecated
    public C1372q(String str, int i2, int i3) {
        this(str, i2, i3, false, null);
    }

    @Deprecated
    public C1372q(String str, int i2, int i3, boolean z, InterfaceC1375t.f fVar) {
        this(str, i2, i3, z, fVar, null, false);
    }

    private C1372q(String str, int i2, int i3, boolean z, InterfaceC1375t.f fVar, Predicate<String> predicate, boolean z2) {
        super(true);
        this.f5046ta = str;
        this.aav = i2;
        this.aaw = i3;
        this.aau = z;
        this.aax = fVar;
        this.aaA = predicate;
        this.aay = new InterfaceC1375t.f();
        this.aaz = z2;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.aaB;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.applovin.exoplayer2.p062k.AbstractC1360e, com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: kT */
    public Map<String, List<String>> mo4976kT() {
        HttpURLConnection httpURLConnection = this.aaB;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws InterfaceC1375t.c {
        byte[] bArr;
        this.f5047tw = c1367l;
        long j2 = 0;
        this.aaE = 0L;
        this.aaD = 0L;
        m5690b(c1367l);
        try {
            HttpURLConnection m5738d = m5738d(c1367l);
            this.aaB = m5738d;
            this.aaC = m5738d.getResponseCode();
            String responseMessage = m5738d.getResponseMessage();
            int i2 = this.aaC;
            if (i2 < 200 || i2 > 299) {
                Map<String, List<String>> headerFields = m5738d.getHeaderFields();
                if (this.aaC == 416) {
                    if (c1367l.f5000uc == C1376u.m5756aQ(m5738d.getHeaderField(HttpHeaders.CONTENT_RANGE))) {
                        this.f5045Zk = true;
                        m5691c(c1367l);
                        if (c1367l.f5001wC != -1) {
                            return c1367l.f5001wC;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = m5738d.getErrorStream();
                try {
                    bArr = errorStream != null ? C1392ai.m5870a(errorStream) : C1392ai.ada;
                } catch (IOException unused) {
                    bArr = C1392ai.ada;
                }
                byte[] bArr2 = bArr;
                m5740ov();
                throw new InterfaceC1375t.e(this.aaC, responseMessage, this.aaC == 416 ? new C1365j(2008) : null, headerFields, c1367l, bArr2);
            }
            String contentType = m5738d.getContentType();
            Predicate<String> predicate = this.aaA;
            if (predicate != null && !predicate.apply(contentType)) {
                m5740ov();
                throw new InterfaceC1375t.d(contentType, c1367l);
            }
            if (this.aaC == 200 && c1367l.f5000uc != 0) {
                j2 = c1367l.f5000uc;
            }
            boolean m5737a = m5737a(m5738d);
            if (m5737a) {
                this.aaD = c1367l.f5001wC;
            } else if (c1367l.f5001wC != -1) {
                this.aaD = c1367l.f5001wC;
            } else {
                long m5757d = C1376u.m5757d(m5738d.getHeaderField(HttpHeaders.CONTENT_LENGTH), m5738d.getHeaderField(HttpHeaders.CONTENT_RANGE));
                this.aaD = m5757d != -1 ? m5757d - j2 : -1L;
            }
            try {
                this.f5044Zi = m5738d.getInputStream();
                if (m5737a) {
                    this.f5044Zi = new GZIPInputStream(this.f5044Zi);
                }
                this.f5045Zk = true;
                m5691c(c1367l);
                try {
                    m5735a(j2, c1367l);
                    return this.aaD;
                } catch (IOException e2) {
                    m5740ov();
                    if (e2 instanceof InterfaceC1375t.c) {
                        throw ((InterfaceC1375t.c) e2);
                    }
                    throw new InterfaceC1375t.c(e2, c1367l, 2000, 1);
                }
            } catch (IOException e3) {
                m5740ov();
                throw new InterfaceC1375t.c(e3, c1367l, 2000, 1);
            }
        } catch (IOException e4) {
            m5740ov();
            throw InterfaceC1375t.c.m5753a(e4, c1367l, 1);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws InterfaceC1375t.c {
        try {
            return m5739l(bArr, i2, i3);
        } catch (IOException e2) {
            throw InterfaceC1375t.c.m5753a(e2, (C1367l) C1392ai.m5848R(this.f5047tw), 2);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() throws InterfaceC1375t.c {
        try {
            InputStream inputStream = this.f5044Zi;
            if (inputStream != null) {
                long j2 = this.aaD;
                long j3 = -1;
                if (j2 != -1) {
                    j3 = j2 - this.aaE;
                }
                m5736a(this.aaB, j3);
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    throw new InterfaceC1375t.c(e2, (C1367l) C1392ai.m5848R(this.f5047tw), 2000, 3);
                }
            }
        } finally {
            this.f5044Zi = null;
            m5740ov();
            if (this.f5045Zk) {
                this.f5045Zk = false;
                m5693oe();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b1, code lost:
    
        return r0;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.net.HttpURLConnection m5738d(com.applovin.exoplayer2.p062k.C1367l r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p062k.C1372q.m5738d(com.applovin.exoplayer2.k.l):java.net.HttpURLConnection");
    }

    /* renamed from: a */
    private HttpURLConnection m5733a(URL url, int i2, byte[] bArr, long j2, long j3, boolean z, boolean z2, Map<String, String> map) throws IOException {
        HttpURLConnection m5741a = m5741a(url);
        m5741a.setConnectTimeout(this.aav);
        m5741a.setReadTimeout(this.aaw);
        HashMap hashMap = new HashMap();
        InterfaceC1375t.f fVar = this.aax;
        if (fVar != null) {
            hashMap.putAll(fVar.m5754oy());
        }
        hashMap.putAll(this.aay.m5754oy());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            m5741a.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String m5755A = C1376u.m5755A(j2, j3);
        if (m5755A != null) {
            m5741a.setRequestProperty("Range", m5755A);
        }
        String str = this.f5046ta;
        if (str != null) {
            m5741a.setRequestProperty("User-Agent", str);
        }
        m5741a.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, z ? "gzip" : "identity");
        m5741a.setInstanceFollowRedirects(z2);
        m5741a.setDoOutput(bArr != null);
        m5741a.setRequestMethod(C1367l.m5698ff(i2));
        if (bArr != null) {
            m5741a.setFixedLengthStreamingMode(bArr.length);
            m5741a.connect();
            OutputStream outputStream = m5741a.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            m5741a.connect();
        }
        return m5741a;
    }

    /* renamed from: a */
    HttpURLConnection m5741a(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    /* renamed from: a */
    private URL m5734a(URL url, String str, C1367l c1367l) throws InterfaceC1375t.c {
        if (str == null) {
            throw new InterfaceC1375t.c("Null location redirect", c1367l, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new InterfaceC1375t.c("Unsupported protocol redirect: " + protocol, c1367l, 2001, 1);
            }
            if (this.aau || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new InterfaceC1375t.c("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", c1367l, 2001, 1);
        } catch (MalformedURLException e2) {
            throw new InterfaceC1375t.c(e2, c1367l, 2001, 1);
        }
    }

    /* renamed from: a */
    private void m5735a(long j2, C1367l c1367l) throws IOException {
        if (j2 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j2 > 0) {
            int read = ((InputStream) C1392ai.m5848R(this.f5044Zi)).read(bArr, 0, (int) Math.min(j2, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterfaceC1375t.c(new InterruptedIOException(), c1367l, 2000, 1);
            }
            if (read == -1) {
                throw new InterfaceC1375t.c(c1367l, 2008, 1);
            }
            j2 -= read;
            m5692fe(read);
        }
    }

    /* renamed from: l */
    private int m5739l(byte[] bArr, int i2, int i3) throws IOException {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.aaD;
        if (j2 != -1) {
            long j3 = j2 - this.aaE;
            if (j3 == 0) {
                return -1;
            }
            i3 = (int) Math.min(i3, j3);
        }
        int read = ((InputStream) C1392ai.m5848R(this.f5044Zi)).read(bArr, i2, i3);
        if (read == -1) {
            return -1;
        }
        this.aaE += read;
        m5692fe(read);
        return read;
    }

    /* renamed from: a */
    private static void m5736a(HttpURLConnection httpURLConnection, long j2) {
        if (httpURLConnection == null || C1392ai.acV < 19 || C1392ai.acV > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j2 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j2 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) C1383a.checkNotNull(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ov */
    private void m5740ov() {
        HttpURLConnection httpURLConnection = this.aaB;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                C1409q.m5997c("DefaultHttpDataSource", "Unexpected error while disconnecting", e2);
            }
            this.aaB = null;
        }
    }

    /* renamed from: a */
    private static boolean m5737a(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField(HttpHeaders.CONTENT_ENCODING));
    }
}
