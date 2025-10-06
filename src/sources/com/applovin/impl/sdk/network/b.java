package com.applovin.impl.sdk.network;

import androidx.core.util.Consumer;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.p;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.utils.y;
import com.applovin.impl.sdk.utils.z;
import com.applovin.impl.sdk.x;
import com.applovin.sdk.AppLovinErrorCodes;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.ui.AdActivity;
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

/* loaded from: classes.dex */
public class b {
    private static final List<String> aHn = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");
    private final e aHo;
    private c aHp;
    private final x logger;
    private final n sdk;

    public interface d<T> {
        void a(int i2, String str, T t);

        void d(T t, int i2);
    }

    public b(n nVar) {
        this.sdk = nVar;
        this.logger = nVar.BN();
        e eVar = new e(nVar);
        this.aHo = eVar;
        eVar.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0246 A[Catch: all -> 0x0294, TryCatch #1 {all -> 0x0294, blocks: (B:41:0x012b, B:43:0x013b, B:46:0x0162, B:47:0x015e, B:48:0x0171, B:51:0x0196, B:53:0x01b2, B:56:0x01d1, B:59:0x022a, B:62:0x0239, B:64:0x0246, B:65:0x01d5, B:68:0x01dd, B:75:0x01f5, B:77:0x01fb, B:78:0x0210, B:79:0x01c0, B:80:0x0249, B:82:0x024f, B:83:0x0263, B:71:0x01ee), top: B:40:0x012b, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> void a(com.applovin.impl.sdk.network.c<T> r24, com.applovin.impl.sdk.network.b.a r25, com.applovin.impl.sdk.network.b.d<T> r26) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.network.b.a(com.applovin.impl.sdk.network.c, com.applovin.impl.sdk.network.b$a, com.applovin.impl.sdk.network.b$d):void");
    }

    public c HK() {
        return this.aHp;
    }

    /* renamed from: com.applovin.impl.sdk.network.b$b, reason: collision with other inner class name */
    private class C0083b<T> implements Consumer<e.c> {
        private final com.applovin.impl.sdk.network.c<T> aHl;
        private final String aHr;
        private final String aHs;
        private final T aHt;
        private final boolean aHu;
        private final a aHv;
        private final d<T> aHw;

        private C0083b(String str, com.applovin.impl.sdk.network.c<T> cVar, String str2, T t, boolean z, a aVar, d<T> dVar) {
            this.aHr = str;
            this.aHl = cVar;
            this.aHs = str2;
            this.aHt = t;
            this.aHu = z;
            this.aHv = aVar;
            this.aHw = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.core.util.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e.c cVar) {
            int i2;
            Object obj;
            byte[] Im;
            String str;
            long In = cVar.In();
            int i3 = 0;
            try {
                int Ij = cVar.Ij();
                try {
                    if (Ij <= 0) {
                        b.this.a(this.aHs, this.aHr, Ij, In, (Throwable) null);
                        this.aHw.a(Ij, null, null);
                        return;
                    }
                    if (Ij >= 200 && Ij < 400) {
                        a aVar = this.aHv;
                        if (aVar != null) {
                            aVar.bP(In);
                        }
                        b.this.a(this.aHs, this.aHr, Ij, In);
                        byte[] Il = cVar.Il();
                        if (u.ak(n.getApplicationContext()) && (!this.aHu || p.N(Il) != p.a.V2)) {
                            b.this.sdk.Ch().b(Il != null ? new String(cVar.Il(), Charset.forName(C.UTF8_NAME)) : "", this.aHr, this.aHl.vS() != null ? this.aHl.vS().toString() : "");
                        }
                        if (Il != null) {
                            String str2 = new String(cVar.Il(), Charset.forName(C.UTF8_NAME));
                            a aVar2 = this.aHv;
                            if (aVar2 != null) {
                                aVar2.bQ(Il.length);
                                if (this.aHl.Ie()) {
                                    b.this.aHp = new c(this.aHl.zL(), Il.length, In);
                                }
                            }
                            if (this.aHu) {
                                String a2 = p.a(Il, b.this.sdk.getSdkKey(), b.this.sdk);
                                if (a2 == null) {
                                    HashMap hashMap = new HashMap(2);
                                    hashMap.put(AdActivity.REQUEST_KEY_EXTRA, StringUtils.getHostAndPath(this.aHr));
                                    hashMap.put(com.ironsource.mediationsdk.utils.n.Y1, str2);
                                    b.this.sdk.BF().trackEvent("rdf", hashMap);
                                }
                                str2 = a2;
                            }
                            try {
                                this.aHw.d(b.this.c(str2, this.aHt), Ij);
                                return;
                            } catch (Throwable th) {
                                String str3 = "Unable to parse response from " + StringUtils.getHostAndPath(this.aHr) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                                x unused = b.this.logger;
                                if (x.Fn()) {
                                    b.this.logger.c("ConnectionManager", str3, th);
                                }
                                b.this.sdk.BR().a(com.applovin.impl.sdk.d.f.aTc);
                                b.this.sdk.Cs().d("ConnectionManager", "failedToParseResponse:" + StringUtils.getHost(this.aHr), th);
                                this.aHw.a(AppLovinErrorCodes.INVALID_RESPONSE, str3, null);
                                return;
                            }
                        }
                        this.aHw.d(this.aHt, Ij);
                        return;
                    }
                    this.aHw.a(Ij, null, null);
                } catch (MalformedURLException e2) {
                    e = e2;
                    i2 = Ij;
                    if (this.aHt != null) {
                        b.this.a(this.aHs, this.aHr, i2, In, e);
                        this.aHw.a(-901, e.getMessage(), null);
                    } else {
                        b.this.a(this.aHs, this.aHr, i2, In);
                        this.aHw.d(this.aHt, -901);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i3 = Ij;
                    if (((Boolean) b.this.sdk.a(com.applovin.impl.sdk.c.b.aKv)).booleanValue()) {
                        i3 = cVar.Ik();
                    }
                    if (i3 == 0) {
                        i3 = b.this.n(th);
                    }
                    int i4 = i3;
                    try {
                        Im = cVar.Im();
                        str = new String(Im);
                    } catch (Throwable unused2) {
                    }
                    if (Im != null) {
                        if (this.aHu) {
                            str = p.a(Im, b.this.sdk.getSdkKey(), b.this.sdk);
                        }
                        obj = b.this.c(str, this.aHt);
                        b.this.a(this.aHs, this.aHr, i4, In, th);
                        this.aHw.a(i4, th.getMessage(), obj);
                    }
                    obj = null;
                    b.this.a(this.aHs, this.aHr, i4, In, th);
                    this.aHw.a(i4, th.getMessage(), obj);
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
    public <T> T c(String str, T t) throws JSONException, SAXException, ClassCastException {
        if (t == null) {
            return str;
        }
        if (str != 0 && str.length() >= 3) {
            if (t instanceof JSONObject) {
                return (T) new JSONObject(str);
            }
            if (t instanceof y) {
                return (T) z.e(str, this.sdk);
            }
            if (t instanceof String) {
                return str;
            }
            if (x.Fn()) {
                this.logger.i("ConnectionManager", "Failed to process response of type '" + t.getClass().getName() + "'");
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n(Throwable th) {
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
    public void a(String str, String str2, int i2, long j2) {
        if (x.Fn()) {
            this.logger.g("ConnectionManager", "Successful " + str + " returned " + i2 + " in " + (j2 / 1000.0f) + " s over " + com.applovin.impl.sdk.utils.i.G(this.sdk) + " to " + cT(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i2, long j2, Throwable th) {
        if (x.Fn()) {
            this.logger.c("ConnectionManager", "Failed " + str + " returned " + i2 + " in " + (j2 / 1000.0f) + " s over " + com.applovin.impl.sdk.utils.i.G(this.sdk) + " to " + cT(str2), th);
        }
    }

    private String cT(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }

    public static class a {
        private long aHq;
        private long akZ;

        public long getLatencyMillis() {
            return this.akZ;
        }

        public long HL() {
            return this.aHq;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bP(long j2) {
            this.akZ = j2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bQ(long j2) {
            this.aHq = j2;
        }
    }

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
            if (!cVar.canEqual(this) || HM() != cVar.HM() || HO() != cVar.HO() || HP() != cVar.HP()) {
                return false;
            }
            String HN = HN();
            String HN2 = cVar.HN();
            return HN != null ? HN.equals(HN2) : HN2 == null;
        }

        public int hashCode() {
            long HM = HM();
            long HO = HO();
            int i2 = ((((int) (HM ^ (HM >>> 32))) + 59) * 59) + ((int) (HO ^ (HO >>> 32)));
            long HP = HP();
            String HN = HN();
            return (((i2 * 59) + ((int) ((HP >>> 32) ^ HP))) * 59) + (HN == null ? 43 : HN.hashCode());
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + HM() + ", urlHostAndPathString=" + HN() + ", responseSizeBytes=" + HO() + ", connectionTimeMillis=" + HP() + ")";
        }

        public long HM() {
            return this.aHy;
        }

        public String HN() {
            return this.aHz;
        }

        public long HO() {
            return this.aHA;
        }

        public long HP() {
            return this.aHB;
        }
    }
}
