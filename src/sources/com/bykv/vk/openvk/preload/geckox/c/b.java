package com.bykv.vk.openvk.preload.geckox.c;

import com.bykv.vk.openvk.preload.a.b.a.n;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.g;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

/* compiled from: GsonUtil.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    private static b f2147b = new b();

    /* renamed from: a, reason: collision with root package name */
    public f f2148a;

    private b() {
        com.bykv.vk.openvk.preload.a.a aVar;
        com.bykv.vk.openvk.preload.a.a aVar2;
        com.bykv.vk.openvk.preload.a.a aVar3;
        g gVar = new g();
        gVar.a(Boolean.class, new a());
        gVar.a(Boolean.TYPE, new a());
        ArrayList arrayList = new ArrayList(gVar.f2002e.size() + gVar.f2003f.size() + 3);
        arrayList.addAll(gVar.f2002e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(gVar.f2003f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        String str = gVar.f2005h;
        int i2 = gVar.f2006i;
        int i3 = gVar.f2007j;
        if (str == null || "".equals(str.trim())) {
            if (i2 != 2 && i3 != 2) {
                com.bykv.vk.openvk.preload.a.a aVar4 = new com.bykv.vk.openvk.preload.a.a(Date.class, i2, i3);
                com.bykv.vk.openvk.preload.a.a aVar5 = new com.bykv.vk.openvk.preload.a.a(Timestamp.class, i2, i3);
                com.bykv.vk.openvk.preload.a.a aVar6 = new com.bykv.vk.openvk.preload.a.a(java.sql.Date.class, i2, i3);
                aVar = aVar4;
                aVar2 = aVar5;
                aVar3 = aVar6;
            }
            this.f2148a = new f(gVar.f1998a, gVar.f2000c, gVar.f2001d, gVar.f2004g, gVar.f2008k, gVar.f2012o, gVar.f2010m, gVar.f2011n, gVar.f2013p, gVar.f2009l, gVar.f1999b, gVar.f2005h, gVar.f2006i, gVar.f2007j, gVar.f2002e, gVar.f2003f, arrayList);
        }
        aVar = new com.bykv.vk.openvk.preload.a.a(Date.class, str);
        aVar2 = new com.bykv.vk.openvk.preload.a.a(Timestamp.class, str);
        aVar3 = new com.bykv.vk.openvk.preload.a.a(java.sql.Date.class, str);
        arrayList.add(n.a(Date.class, aVar));
        arrayList.add(n.a(Timestamp.class, aVar2));
        arrayList.add(n.a(java.sql.Date.class, aVar3));
        this.f2148a = new f(gVar.f1998a, gVar.f2000c, gVar.f2001d, gVar.f2004g, gVar.f2008k, gVar.f2012o, gVar.f2010m, gVar.f2011n, gVar.f2013p, gVar.f2009l, gVar.f1999b, gVar.f2005h, gVar.f2006i, gVar.f2007j, gVar.f2002e, gVar.f2003f, arrayList);
    }

    public static b a() {
        return f2147b;
    }
}
