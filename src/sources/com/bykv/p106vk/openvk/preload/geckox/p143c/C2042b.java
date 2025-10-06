package com.bykv.p106vk.openvk.preload.geckox.p143c;

import com.bykv.p106vk.openvk.preload.p127a.C1940a;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.C1986g;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1962n;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

/* compiled from: GsonUtil.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.c.b */
/* loaded from: classes.dex */
public final class C2042b {

    /* renamed from: b */
    private static C2042b f6652b = new C2042b();

    /* renamed from: a */
    public C1985f f6653a;

    private C2042b() {
        C1940a c1940a;
        C1940a c1940a2;
        C1940a c1940a3;
        C1986g c1986g = new C1986g();
        c1986g.m10897a(Boolean.class, new C2041a());
        c1986g.m10897a(Boolean.TYPE, new C2041a());
        ArrayList arrayList = new ArrayList(c1986g.f6505e.size() + c1986g.f6506f.size() + 3);
        arrayList.addAll(c1986g.f6505e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(c1986g.f6506f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        String str = c1986g.f6508h;
        int i2 = c1986g.f6509i;
        int i3 = c1986g.f6510j;
        if (str == null || "".equals(str.trim())) {
            if (i2 != 2 && i3 != 2) {
                C1940a c1940a4 = new C1940a(Date.class, i2, i3);
                C1940a c1940a5 = new C1940a(Timestamp.class, i2, i3);
                C1940a c1940a6 = new C1940a(java.sql.Date.class, i2, i3);
                c1940a = c1940a4;
                c1940a2 = c1940a5;
                c1940a3 = c1940a6;
            }
            this.f6653a = new C1985f(c1986g.f6501a, c1986g.f6503c, c1986g.f6504d, c1986g.f6507g, c1986g.f6511k, c1986g.f6515o, c1986g.f6513m, c1986g.f6514n, c1986g.f6516p, c1986g.f6512l, c1986g.f6502b, c1986g.f6508h, c1986g.f6509i, c1986g.f6510j, c1986g.f6505e, c1986g.f6506f, arrayList);
        }
        c1940a = new C1940a(Date.class, str);
        c1940a2 = new C1940a(Timestamp.class, str);
        c1940a3 = new C1940a(java.sql.Date.class, str);
        arrayList.add(C1962n.m10780a(Date.class, c1940a));
        arrayList.add(C1962n.m10780a(Timestamp.class, c1940a2));
        arrayList.add(C1962n.m10780a(java.sql.Date.class, c1940a3));
        this.f6653a = new C1985f(c1986g.f6501a, c1986g.f6503c, c1986g.f6504d, c1986g.f6507g, c1986g.f6511k, c1986g.f6515o, c1986g.f6513m, c1986g.f6514n, c1986g.f6516p, c1986g.f6512l, c1986g.f6502b, c1986g.f6508h, c1986g.f6509i, c1986g.f6510j, c1986g.f6505e, c1986g.f6506f, arrayList);
    }

    /* renamed from: a */
    public static C2042b m10991a() {
        return f6652b;
    }
}
