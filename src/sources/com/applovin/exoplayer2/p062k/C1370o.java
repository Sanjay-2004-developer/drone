package com.applovin.exoplayer2.p062k;

import android.content.Context;
import android.net.Uri;
import com.applovin.exoplayer2.p062k.C1372q;
import com.applovin.exoplayer2.p062k.InterfaceC1364i;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.k.o */
/* loaded from: classes.dex */
public final class C1370o implements InterfaceC1364i {

    /* renamed from: E */
    private final Context f5039E;

    /* renamed from: LR */
    private InterfaceC1364i f5040LR;
    private final List<InterfaceC1355aa> aaj = new ArrayList();
    private final InterfaceC1364i aak;
    private InterfaceC1364i aal;
    private InterfaceC1364i aam;
    private InterfaceC1364i aan;
    private InterfaceC1364i aao;
    private InterfaceC1364i aap;
    private InterfaceC1364i aaq;
    private InterfaceC1364i aar;

    /* renamed from: com.applovin.exoplayer2.k.o$a */
    public static final class a implements InterfaceC1364i.a {

        /* renamed from: E */
        private final Context f5041E;

        /* renamed from: MH */
        private InterfaceC1355aa f5042MH;
        private final InterfaceC1364i.a aas;

        public a(Context context) {
            this(context, new C1372q.a());
        }

        public a(Context context, InterfaceC1364i.a aVar) {
            this.f5041E = context.getApplicationContext();
            this.aas = aVar;
        }

        @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i.a
        /* renamed from: ou, reason: merged with bridge method [inline-methods] */
        public C1370o mo5744ox() {
            C1370o c1370o = new C1370o(this.f5041E, this.aas.mo5744ox());
            InterfaceC1355aa interfaceC1355aa = this.f5042MH;
            if (interfaceC1355aa != null) {
                c1370o.mo4975c(interfaceC1355aa);
            }
            return c1370o;
        }
    }

    public C1370o(Context context, InterfaceC1364i interfaceC1364i) {
        this.f5039E = context.getApplicationContext();
        this.aak = (InterfaceC1364i) C1383a.checkNotNull(interfaceC1364i);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: c */
    public void mo4975c(InterfaceC1355aa interfaceC1355aa) {
        C1383a.checkNotNull(interfaceC1355aa);
        this.aak.mo4975c(interfaceC1355aa);
        this.aaj.add(interfaceC1355aa);
        m5723a(this.aal, interfaceC1355aa);
        m5723a(this.aam, interfaceC1355aa);
        m5723a(this.aan, interfaceC1355aa);
        m5723a(this.aao, interfaceC1355aa);
        m5723a(this.aap, interfaceC1355aa);
        m5723a(this.aaq, interfaceC1355aa);
        m5723a(this.aar, interfaceC1355aa);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws IOException {
        C1383a.checkState(this.f5040LR == null);
        String scheme = c1367l.f4998ef.getScheme();
        if (C1392ai.m5911h(c1367l.f4998ef)) {
            String path = c1367l.f4998ef.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                this.f5040LR = m5726op();
            } else {
                this.f5040LR = m5725oo();
            }
        } else if ("asset".equals(scheme)) {
            this.f5040LR = m5726op();
        } else if (AppLovinEventTypes.USER_VIEWED_CONTENT.equals(scheme)) {
            this.f5040LR = m5727oq();
        } else if ("rtmp".equals(scheme)) {
            this.f5040LR = m5728or();
        } else if ("udp".equals(scheme)) {
            this.f5040LR = m5724on();
        } else if ("data".equals(scheme)) {
            this.f5040LR = m5729os();
        } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
            this.f5040LR = m5730ot();
        } else {
            this.f5040LR = this.aak;
        }
        return this.f5040LR.mo4974a(c1367l);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        return ((InterfaceC1364i) C1383a.checkNotNull(this.f5040LR)).read(bArr, i2, i3);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        InterfaceC1364i interfaceC1364i = this.f5040LR;
        if (interfaceC1364i == null) {
            return null;
        }
        return interfaceC1364i.getUri();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: kT */
    public Map<String, List<String>> mo4976kT() {
        InterfaceC1364i interfaceC1364i = this.f5040LR;
        return interfaceC1364i == null ? Collections.emptyMap() : interfaceC1364i.mo4976kT();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() throws IOException {
        InterfaceC1364i interfaceC1364i = this.f5040LR;
        if (interfaceC1364i != null) {
            try {
                interfaceC1364i.close();
            } finally {
                this.f5040LR = null;
            }
        }
    }

    /* renamed from: on */
    private InterfaceC1364i m5724on() {
        if (this.aap == null) {
            C1356ab c1356ab = new C1356ab();
            this.aap = c1356ab;
            m5722a(c1356ab);
        }
        return this.aap;
    }

    /* renamed from: oo */
    private InterfaceC1364i m5725oo() {
        if (this.aal == null) {
            C1374s c1374s = new C1374s();
            this.aal = c1374s;
            m5722a(c1374s);
        }
        return this.aal;
    }

    /* renamed from: op */
    private InterfaceC1364i m5726op() {
        if (this.aam == null) {
            C1358c c1358c = new C1358c(this.f5039E);
            this.aam = c1358c;
            m5722a(c1358c);
        }
        return this.aam;
    }

    /* renamed from: oq */
    private InterfaceC1364i m5727oq() {
        if (this.aan == null) {
            C1361f c1361f = new C1361f(this.f5039E);
            this.aan = c1361f;
            m5722a(c1361f);
        }
        return this.aan;
    }

    /* renamed from: or */
    private InterfaceC1364i m5728or() {
        if (this.aao == null) {
            try {
                InterfaceC1364i interfaceC1364i = (InterfaceC1364i) Class.forName("com.applovin.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.aao = interfaceC1364i;
                m5722a(interfaceC1364i);
            } catch (ClassNotFoundException unused) {
                C1409q.m6001h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating RTMP extension", e2);
            }
            if (this.aao == null) {
                this.aao = this.aak;
            }
        }
        return this.aao;
    }

    /* renamed from: os */
    private InterfaceC1364i m5729os() {
        if (this.aaq == null) {
            C1363h c1363h = new C1363h();
            this.aaq = c1363h;
            m5722a(c1363h);
        }
        return this.aaq;
    }

    /* renamed from: ot */
    private InterfaceC1364i m5730ot() {
        if (this.aar == null) {
            C1379x c1379x = new C1379x(this.f5039E);
            this.aar = c1379x;
            m5722a(c1379x);
        }
        return this.aar;
    }

    /* renamed from: a */
    private void m5722a(InterfaceC1364i interfaceC1364i) {
        for (int i2 = 0; i2 < this.aaj.size(); i2++) {
            interfaceC1364i.mo4975c(this.aaj.get(i2));
        }
    }

    /* renamed from: a */
    private void m5723a(InterfaceC1364i interfaceC1364i, InterfaceC1355aa interfaceC1355aa) {
        if (interfaceC1364i != null) {
            interfaceC1364i.mo4975c(interfaceC1355aa);
        }
    }
}
