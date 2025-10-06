package com.applovin.impl.sdk.network;

import androidx.core.util.Consumer;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1779e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.C1817z;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.ironsource.mediationsdk.utils.C7152n;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.vungle.ads.internal.p424ui.AdActivity;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.SAXException;

/* renamed from: com.applovin.impl.sdk.network.b */
/* loaded from: classes.dex */
public class C1776b {
    private static final List<String> aHn = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");
    private final C1779e aHo;
    private c aHp;
    private final C1820x logger;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.network.b$d */
    public interface d<T> {
        /* renamed from: a */
        void mo7542a(int i2, String str, T t);

        /* renamed from: d */
        void mo7545d(T t, int i2);
    }

    public C1776b(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        C1779e c1779e = new C1779e(c1760n);
        this.aHo = c1779e;
        c1779e.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0246 A[Catch: all -> 0x0294, TryCatch #1 {all -> 0x0294, blocks: (B:41:0x012b, B:43:0x013b, B:46:0x0162, B:47:0x015e, B:48:0x0171, B:51:0x0196, B:53:0x01b2, B:56:0x01d1, B:59:0x022a, B:62:0x0239, B:64:0x0246, B:65:0x01d5, B:68:0x01dd, B:75:0x01f5, B:77:0x01fb, B:78:0x0210, B:79:0x01c0, B:80:0x0249, B:82:0x024f, B:83:0x0263, B:71:0x01ee), top: B:40:0x012b, inners: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> void m9216a(com.applovin.impl.sdk.network.C1777c<T> r24, com.applovin.impl.sdk.network.C1776b.a r25, com.applovin.impl.sdk.network.C1776b.d<T> r26) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.network.C1776b.m9216a(com.applovin.impl.sdk.network.c, com.applovin.impl.sdk.network.b$a, com.applovin.impl.sdk.network.b$d):void");
    }

    /* renamed from: HK */
    public c m9215HK() {
        return this.aHp;
    }

    /* renamed from: com.applovin.impl.sdk.network.b$b */
    private class b<T> implements Consumer<C1779e.c> {
        private final C1777c<T> aHl;
        private final String aHr;
        private final String aHs;
        private final T aHt;
        private final boolean aHu;
        private final a aHv;
        private final d<T> aHw;

        private b(String str, C1777c<T> c1777c, String str2, T t, boolean z, a aVar, d<T> dVar) {
            this.aHr = str;
            this.aHl = c1777c;
            this.aHs = str2;
            this.aHt = t;
            this.aHu = z;
            this.aHv = aVar;
            this.aHw = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.core.util.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C1779e.c cVar) {
            int i2;
            Object obj;
            byte[] m9303Im;
            String str;
            long m9304In = cVar.m9304In();
            int i3 = 0;
            try {
                int m9300Ij = cVar.m9300Ij();
                try {
                    if (m9300Ij <= 0) {
                        C1776b.this.m9210a(this.aHs, this.aHr, m9300Ij, m9304In, (Throwable) null);
                        this.aHw.mo7542a(m9300Ij, null, null);
                        return;
                    }
                    if (m9300Ij >= 200 && m9300Ij < 400) {
                        a aVar = this.aHv;
                        if (aVar != null) {
                            aVar.m9219bP(m9304In);
                        }
                        C1776b.this.m9209a(this.aHs, this.aHr, m9300Ij, m9304In);
                        byte[] m9302Il = cVar.m9302Il();
                        if (AbstractC1812u.m9936ak(C1760n.getApplicationContext()) && (!this.aHu || C1807p.m9826N(m9302Il) != C1807p.a.V2)) {
                            C1776b.this.sdk.m9145Ch().m9026b(m9302Il != null ? new String(cVar.m9302Il(), Charset.forName(C7963C.UTF8_NAME)) : "", this.aHr, this.aHl.m9247vS() != null ? this.aHl.m9247vS().toString() : "");
                        }
                        if (m9302Il != null) {
                            String str2 = new String(cVar.m9302Il(), Charset.forName(C7963C.UTF8_NAME));
                            a aVar2 = this.aHv;
                            if (aVar2 != null) {
                                aVar2.m9220bQ(m9302Il.length);
                                if (this.aHl.m9242Ie()) {
                                    C1776b.this.aHp = new c(this.aHl.m9248zL(), m9302Il.length, m9304In);
                                }
                            }
                            if (this.aHu) {
                                String m9832a = C1807p.m9832a(m9302Il, C1776b.this.sdk.getSdkKey(), C1776b.this.sdk);
                                if (m9832a == null) {
                                    HashMap hashMap = new HashMap(2);
                                    hashMap.put(AdActivity.REQUEST_KEY_EXTRA, StringUtils.getHostAndPath(this.aHr));
                                    hashMap.put(C7152n.f16851Y1, str2);
                                    C1776b.this.sdk.m9098BF().trackEvent("rdf", hashMap);
                                }
                                str2 = m9832a;
                            }
                            try {
                                this.aHw.mo7545d(C1776b.this.m9212c(str2, this.aHt), m9300Ij);
                                return;
                            } catch (Throwable th) {
                                String str3 = "Unable to parse response from " + StringUtils.getHostAndPath(this.aHr) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                                C1820x unused = C1776b.this.logger;
                                if (C1820x.m10022Fn()) {
                                    C1776b.this.logger.m10032c("ConnectionManager", str3, th);
                                }
                                C1776b.this.sdk.m9109BR().m8783a(C1719f.aTc);
                                C1776b.this.sdk.m9156Cs().m9562d("ConnectionManager", "failedToParseResponse:" + StringUtils.getHost(this.aHr), th);
                                this.aHw.mo7542a(AppLovinErrorCodes.INVALID_RESPONSE, str3, null);
                                return;
                            }
                        }
                        this.aHw.mo7545d(this.aHt, m9300Ij);
                        return;
                    }
                    this.aHw.mo7542a(m9300Ij, null, null);
                } catch (MalformedURLException e2) {
                    e = e2;
                    i2 = m9300Ij;
                    if (this.aHt != null) {
                        C1776b.this.m9210a(this.aHs, this.aHr, i2, m9304In, e);
                        this.aHw.mo7542a(-901, e.getMessage(), null);
                    } else {
                        C1776b.this.m9209a(this.aHs, this.aHr, i2, m9304In);
                        this.aHw.mo7545d(this.aHt, -901);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i3 = m9300Ij;
                    if (((Boolean) C1776b.this.sdk.m9165a(C1709b.aKv)).booleanValue()) {
                        i3 = cVar.m9301Ik();
                    }
                    if (i3 == 0) {
                        i3 = C1776b.this.m9214n(th);
                    }
                    int i4 = i3;
                    try {
                        m9303Im = cVar.m9303Im();
                        str = new String(m9303Im);
                    } catch (Throwable unused2) {
                    }
                    if (m9303Im != null) {
                        if (this.aHu) {
                            str = C1807p.m9832a(m9303Im, C1776b.this.sdk.getSdkKey(), C1776b.this.sdk);
                        }
                        obj = C1776b.this.m9212c(str, this.aHt);
                        C1776b.this.m9210a(this.aHs, this.aHr, i4, m9304In, th);
                        this.aHw.mo7542a(i4, th.getMessage(), obj);
                    }
                    obj = null;
                    C1776b.this.m9210a(this.aHs, this.aHr, i4, m9304In, th);
                    this.aHw.mo7542a(i4, th.getMessage(), obj);
                }
            } catch (MalformedURLException e3) {
                e = e3;
                i2 = 0;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public <T> T m9212c(String str, T t) throws JSONException, SAXException, ClassCastException {
        if (t == null) {
            return str;
        }
        if (str != 0 && str.length() >= 3) {
            if (t instanceof JSONObject) {
                return (T) new JSONObject(str);
            }
            if (t instanceof C1816y) {
                return (T) C1817z.m10004e(str, this.sdk);
            }
            if (t instanceof String) {
                return str;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("ConnectionManager", "Failed to process response of type '" + t.getClass().getName() + "'");
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public int m9214n(Throwable th) {
        if (th instanceof UnknownHostException) {
            return -1009;
        }
        if (th instanceof SocketTimeoutException) {
            return -1001;
        }
        if (th instanceof IOException) {
            return -100;
        }
        return th instanceof JSONException ? -104 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9209a(String str, String str2, int i2, long j2) {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("ConnectionManager", "Successful " + str + " returned " + i2 + " in " + (j2 / 1000.0f) + " s over " + C1800i.m9676G(this.sdk) + " to " + m9213cT(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9210a(String str, String str2, int i2, long j2, Throwable th) {
        if (C1820x.m10022Fn()) {
            this.logger.m10032c("ConnectionManager", "Failed " + str + " returned " + i2 + " in " + (j2 / 1000.0f) + " s over " + C1800i.m9676G(this.sdk) + " to " + m9213cT(str2), th);
        }
    }

    /* renamed from: cT */
    private String m9213cT(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }

    /* renamed from: com.applovin.impl.sdk.network.b$a */
    public static class a {
        private long aHq;
        private long akZ;

        public long getLatencyMillis() {
            return this.akZ;
        }

        /* renamed from: HL */
        public long m9221HL() {
            return this.aHq;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: bP */
        public void m9219bP(long j2) {
            this.akZ = j2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: bQ */
        public void m9220bQ(long j2) {
            this.aHq = j2;
        }
    }

    /* renamed from: com.applovin.impl.sdk.network.b$c */
    public static class c {
        private final long aHA;
        private final long aHB;
        private final long aHy = System.currentTimeMillis();
        private final String aHz;

        public c(String str, long j2, long j3) {
            this.aHz = str;
            this.aHA = j2;
            this.aHB = j3;
        }

        protected boolean canEqual(Object obj) {
            return obj instanceof c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!cVar.canEqual(this) || m9223HM() != cVar.m9223HM() || m9225HO() != cVar.m9225HO() || m9226HP() != cVar.m9226HP()) {
                return false;
            }
            String m9224HN = m9224HN();
            String m9224HN2 = cVar.m9224HN();
            return m9224HN != null ? m9224HN.equals(m9224HN2) : m9224HN2 == null;
        }

        public int hashCode() {
            long m9223HM = m9223HM();
            long m9225HO = m9225HO();
            int i2 = ((((int) (m9223HM ^ (m9223HM >>> 32))) + 59) * 59) + ((int) (m9225HO ^ (m9225HO >>> 32)));
            long m9226HP = m9226HP();
            String m9224HN = m9224HN();
            return (((i2 * 59) + ((int) ((m9226HP >>> 32) ^ m9226HP))) * 59) + (m9224HN == null ? 43 : m9224HN.hashCode());
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + m9223HM() + ", urlHostAndPathString=" + m9224HN() + ", responseSizeBytes=" + m9225HO() + ", connectionTimeMillis=" + m9226HP() + ")";
        }

        /* renamed from: HM */
        public long m9223HM() {
            return this.aHy;
        }

        /* renamed from: HN */
        public String m9224HN() {
            return this.aHz;
        }

        /* renamed from: HO */
        public long m9225HO() {
            return this.aHA;
        }

        /* renamed from: HP */
        public long m9226HP() {
            return this.aHB;
        }
    }
}
