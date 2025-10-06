package com.applovin.exoplayer2.d;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.d.m;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.k.t;
import com.applovin.exoplayer2.k.z;
import com.applovin.exoplayer2.l.ai;
import com.google.common.net.HttpHeaders;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class p implements r {
    private final t.b ts;
    private final String tt;
    private final boolean tu;

    /* renamed from: tv, reason: collision with root package name */
    private final Map<String, String> f1373tv;

    public p(String str, boolean z, t.b bVar) {
        com.applovin.exoplayer2.l.a.checkArgument((z && TextUtils.isEmpty(str)) ? false : true);
        this.ts = bVar;
        this.tt = str;
        this.tu = z;
        this.f1373tv = new HashMap();
    }

    public void c(String str, String str2) {
        com.applovin.exoplayer2.l.a.checkNotNull(str);
        com.applovin.exoplayer2.l.a.checkNotNull(str2);
        synchronized (this.f1373tv) {
            this.f1373tv.put(str, str2);
        }
    }

    @Override // com.applovin.exoplayer2.d.r
    public byte[] a(UUID uuid, m.d dVar) throws s {
        return a(this.ts, dVar.hQ() + "&signedRequest=" + ai.J(dVar.hO()), null, Collections.emptyMap());
    }

    @Override // com.applovin.exoplayer2.d.r
    public byte[] a(UUID uuid, m.a aVar) throws s {
        String str;
        String hP = aVar.hP();
        if (this.tu || TextUtils.isEmpty(hP)) {
            hP = this.tt;
        }
        if (TextUtils.isEmpty(hP)) {
            throw new s(new l.a().e(Uri.EMPTY).oj(), Uri.EMPTY, com.applovin.exoplayer2.common.a.u.gi(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        if (com.applovin.exoplayer2.h.an.equals(uuid)) {
            str = "text/xml";
        } else {
            str = com.applovin.exoplayer2.h.al.equals(uuid) ? com.ironsource.sdk.constants.b.J : "application/octet-stream";
        }
        hashMap.put("Content-Type", str);
        if (com.applovin.exoplayer2.h.an.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f1373tv) {
            hashMap.putAll(this.f1373tv);
        }
        return a(this.ts, hP, aVar.hO(), hashMap);
    }

    private static byte[] a(t.b bVar, String str, byte[] bArr, Map<String, String> map) throws s {
        z zVar = new z(bVar.ox());
        com.applovin.exoplayer2.k.l oj = new l.a().aK(str).d(map).fh(2).G(bArr).fi(1).oj();
        int i2 = 0;
        com.applovin.exoplayer2.k.l lVar = oj;
        while (true) {
            try {
                com.applovin.exoplayer2.k.k kVar = new com.applovin.exoplayer2.k.k(zVar, lVar);
                try {
                    return ai.a((InputStream) kVar);
                } catch (t.e e2) {
                    String a2 = a(e2, i2);
                    if (a2 == null) {
                        throw e2;
                    }
                    i2++;
                    lVar = lVar.oi().aK(a2).oj();
                } finally {
                    ai.a((Closeable) kVar);
                }
            } catch (Exception e3) {
                throw new s(oj, (Uri) com.applovin.exoplayer2.l.a.checkNotNull(zVar.oI()), zVar.kT(), zVar.oH(), e3);
            }
        }
    }

    private static String a(t.e eVar, int i2) {
        Map<String, List<String>> map;
        List<String> list;
        if (!((eVar.aaC == 307 || eVar.aaC == 308) && i2 < 5) || (map = eVar.aaM) == null || (list = map.get(HttpHeaders.LOCATION)) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
