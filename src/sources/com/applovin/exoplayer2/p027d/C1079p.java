package com.applovin.exoplayer2.p027d;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.common.p025a.AbstractC0994u;
import com.applovin.exoplayer2.p027d.InterfaceC1076m;
import com.applovin.exoplayer2.p062k.C1366k;
import com.applovin.exoplayer2.p062k.C1367l;
import com.applovin.exoplayer2.p062k.C1381z;
import com.applovin.exoplayer2.p062k.InterfaceC1375t;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.C7199b;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.p */
/* loaded from: classes.dex */
public final class C1079p implements InterfaceC1081r {

    /* renamed from: ts */
    private final InterfaceC1375t.b f2714ts;

    /* renamed from: tt */
    private final String f2715tt;

    /* renamed from: tu */
    private final boolean f2716tu;

    /* renamed from: tv */
    private final Map<String, String> f2717tv;

    public C1079p(String str, boolean z, InterfaceC1375t.b bVar) {
        C1383a.checkArgument((z && TextUtils.isEmpty(str)) ? false : true);
        this.f2714ts = bVar;
        this.f2715tt = str;
        this.f2716tu = z;
        this.f2717tv = new HashMap();
    }

    /* renamed from: c */
    public void m3800c(String str, String str2) {
        C1383a.checkNotNull(str);
        C1383a.checkNotNull(str2);
        synchronized (this.f2717tv) {
            this.f2717tv.put(str, str2);
        }
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1081r
    /* renamed from: a */
    public byte[] mo3799a(UUID uuid, InterfaceC1076m.d dVar) throws C1082s {
        return m3797a(this.f2714ts, dVar.m3781hQ() + "&signedRequest=" + C1392ai.m5843J(dVar.m3780hO()), null, Collections.emptyMap());
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1081r
    /* renamed from: a */
    public byte[] mo3798a(UUID uuid, InterfaceC1076m.a aVar) throws C1082s {
        String str;
        String m3779hP = aVar.m3779hP();
        if (this.f2716tu || TextUtils.isEmpty(m3779hP)) {
            m3779hP = this.f2715tt;
        }
        if (TextUtils.isEmpty(m3779hP)) {
            throw new C1082s(new C1367l.a().m5707e(Uri.EMPTY).m5710oj(), Uri.EMPTY, AbstractC0994u.m3537gi(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        if (C1253h.f4079an.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C1253h.f4077al.equals(uuid) ? C7199b.f17714J : "application/octet-stream";
        }
        hashMap.put("Content-Type", str);
        if (C1253h.f4079an.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f2717tv) {
            hashMap.putAll(this.f2717tv);
        }
        return m3797a(this.f2714ts, m3779hP, aVar.m3778hO(), hashMap);
    }

    /* renamed from: a */
    private static byte[] m3797a(InterfaceC1375t.b bVar, String str, byte[] bArr, Map<String, String> map) throws C1082s {
        C1381z c1381z = new C1381z(bVar.mo5744ox());
        C1367l m5710oj = new C1367l.a().m5703aK(str).m5706d(map).m5708fh(2).m5702G(bArr).m5709fi(1).m5710oj();
        int i2 = 0;
        C1367l c1367l = m5710oj;
        while (true) {
            try {
                C1366k c1366k = new C1366k(c1381z, c1367l);
                try {
                    return C1392ai.m5870a((InputStream) c1366k);
                } catch (InterfaceC1375t.e e2) {
                    String m3796a = m3796a(e2, i2);
                    if (m3796a == null) {
                        throw e2;
                    }
                    i2++;
                    c1367l = c1367l.m5701oi().m5703aK(m3796a).m5710oj();
                } finally {
                    C1392ai.m5865a((Closeable) c1366k);
                }
            } catch (Exception e3) {
                throw new C1082s(m5710oj, (Uri) C1383a.checkNotNull(c1381z.m5786oI()), c1381z.mo4976kT(), c1381z.m5785oH(), e3);
            }
        }
    }

    /* renamed from: a */
    private static String m3796a(InterfaceC1375t.e eVar, int i2) {
        Map<String, List<String>> map;
        List<String> list;
        if (!((eVar.aaC == 307 || eVar.aaC == 308) && i2 < 5) || (map = eVar.aaM) == null || (list = map.get(HttpHeaders.LOCATION)) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
