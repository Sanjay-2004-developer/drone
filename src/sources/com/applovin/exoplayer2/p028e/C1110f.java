package com.applovin.exoplayer2.p028e;

import android.net.Uri;
import com.applovin.exoplayer2.p028e.p029a.C1087a;
import com.applovin.exoplayer2.p028e.p030b.C1090b;
import com.applovin.exoplayer2.p028e.p031c.C1093b;
import com.applovin.exoplayer2.p028e.p032d.C1098a;
import com.applovin.exoplayer2.p028e.p033e.C1107d;
import com.applovin.exoplayer2.p028e.p034f.C1114d;
import com.applovin.exoplayer2.p028e.p035g.C1123e;
import com.applovin.exoplayer2.p028e.p035g.C1125g;
import com.applovin.exoplayer2.p028e.p036h.C1136c;
import com.applovin.exoplayer2.p028e.p037i.C1144a;
import com.applovin.exoplayer2.p028e.p037i.C1147ac;
import com.applovin.exoplayer2.p028e.p037i.C1152c;
import com.applovin.exoplayer2.p028e.p037i.C1154e;
import com.applovin.exoplayer2.p028e.p037i.C1172w;
import com.applovin.exoplayer2.p028e.p038j.C1177a;
import com.applovin.exoplayer2.p063l.C1404l;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.f */
/* loaded from: classes.dex */
public final class C1110f implements InterfaceC1182l {

    /* renamed from: ug */
    private static final int[] f3003ug = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* renamed from: uh */
    private static final Constructor<? extends InterfaceC1133h> f3004uh;

    /* renamed from: ui */
    private boolean f3005ui;

    /* renamed from: uj */
    private boolean f3006uj;

    /* renamed from: uk */
    private int f3007uk;

    /* renamed from: ul */
    private int f3008ul;

    /* renamed from: um */
    private int f3009um;

    /* renamed from: un */
    private int f3010un;

    /* renamed from: uo */
    private int f3011uo;

    /* renamed from: uq */
    private int f3012uq;

    /* renamed from: ur */
    private int f3013ur;

    /* renamed from: ut */
    private int f3015ut;

    /* renamed from: us */
    private int f3014us = 1;

    /* renamed from: uu */
    private int f3016uu = 112800;

    static {
        Constructor<? extends InterfaceC1133h> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.applovin.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.applovin.exoplayer2.ext.flac.FlacExtractor").asSubclass(InterfaceC1133h.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating FLAC extension", e2);
        }
        f3004uh = constructor;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
    public synchronized InterfaceC1133h[] createExtractors() {
        return mo3848a(Uri.EMPTY, new HashMap());
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
    /* renamed from: a */
    public synchronized InterfaceC1133h[] mo3848a(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        arrayList = new ArrayList(14);
        int m5968e = C1404l.m5968e(map);
        if (m5968e != -1) {
            m4029b(m5968e, arrayList);
        }
        int m5969g = C1404l.m5969g(uri);
        if (m5969g != -1 && m5969g != m5968e) {
            m4029b(m5969g, arrayList);
        }
        for (int i2 : f3003ug) {
            if (i2 != m5968e && i2 != m5969g) {
                m4029b(i2, arrayList);
            }
        }
        return (InterfaceC1133h[]) arrayList.toArray(new InterfaceC1133h[arrayList.size()]);
    }

    /* renamed from: b */
    private void m4029b(int i2, List<InterfaceC1133h> list) {
        switch (i2) {
            case 0:
                list.add(new C1144a());
                return;
            case 1:
                list.add(new C1152c());
                return;
            case 2:
                list.add(new C1154e((this.f3006uj ? 2 : 0) | this.f3007uk | (this.f3005ui ? 1 : 0)));
                return;
            case 3:
                list.add(new C1087a((this.f3006uj ? 2 : 0) | this.f3008ul | (this.f3005ui ? 1 : 0)));
                return;
            case 4:
                Constructor<? extends InterfaceC1133h> constructor = f3004uh;
                if (constructor != null) {
                    try {
                        list.add(constructor.newInstance(Integer.valueOf(this.f3009um)));
                        return;
                    } catch (Exception e2) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e2);
                    }
                }
                list.add(new C1090b(this.f3009um));
                return;
            case 5:
                list.add(new C1093b());
                return;
            case 6:
                list.add(new C1107d(this.f3010un));
                return;
            case 7:
                list.add(new C1114d((this.f3006uj ? 2 : 0) | this.f3013ur | (this.f3005ui ? 1 : 0)));
                return;
            case 8:
                list.add(new C1123e(this.f3012uq));
                list.add(new C1125g(this.f3011uo));
                return;
            case 9:
                list.add(new C1136c());
                return;
            case 10:
                list.add(new C1172w());
                return;
            case 11:
                list.add(new C1147ac(this.f3014us, this.f3015ut, this.f3016uu));
                return;
            case 12:
                list.add(new C1177a());
                return;
            case 13:
            default:
                return;
            case 14:
                list.add(new C1098a());
                return;
        }
    }
}
