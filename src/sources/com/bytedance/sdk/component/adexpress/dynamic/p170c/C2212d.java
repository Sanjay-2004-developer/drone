package com.bytedance.sdk.component.adexpress.dynamic.p170c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2200b;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2204f;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2207i;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2209a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.utils.C2528l;
import com.ironsource.environment.C6905n;
import java.util.Iterator;
import java.util.List;

/* compiled from: DynamicCanvas.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.d */
/* loaded from: classes2.dex */
public class C2212d {

    /* renamed from: a */
    public C2200b f7351a;

    /* renamed from: b */
    protected C2209a f7352b;

    /* renamed from: c */
    private C2206h f7353c;

    /* renamed from: d */
    private a f7354d;

    /* compiled from: DynamicCanvas.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.d$a */
    static class a {

        /* renamed from: a */
        float f7355a;

        /* renamed from: b */
        float f7356b;

        /* renamed from: c */
        float f7357c;

        a() {
        }
    }

    public C2212d(double d2, int i2, double d3, String str, C2161m c2161m) {
        this.f7352b = new C2209a(d2, i2, d3, str, c2161m);
    }

    /* renamed from: a */
    public void m12012a(a aVar) {
        this.f7354d = aVar;
    }

    /* renamed from: a */
    public void m12009a() {
        this.f7352b.m11997a();
    }

    /* renamed from: a */
    public void m12011a(C2206h c2206h, float f2, float f3) {
        if (c2206h != null) {
            this.f7353c = c2206h;
        }
        C2206h c2206h2 = this.f7353c;
        float m11961h = c2206h2.m11961h();
        float m11962i = c2206h2.m11962i();
        float f4 = TextUtils.equals(c2206h2.m11963j().m11700e().m11877z(), "fixed") ? m11962i : 65536.0f;
        this.f7352b.m11997a();
        this.f7352b.m11999c(c2206h2, m11961h, f4);
        C2209a.c m11994a = this.f7352b.m11994a(c2206h2);
        C2200b c2200b = new C2200b();
        c2200b.f7197a = f2;
        c2200b.f7198b = f3;
        if (m11994a != null) {
            m11961h = m11994a.f7349a;
        }
        c2200b.f7199c = m11961h;
        if (m11994a != null) {
            m11962i = m11994a.f7350b;
        }
        c2200b.f7200d = m11962i;
        c2200b.f7201e = C6905n.f14884y;
        c2200b.f7205i = 1280.0f;
        c2200b.f7202f = c2206h2;
        c2200b.f7202f.m11951c(c2200b.f7197a);
        c2200b.f7202f.m11954d(c2200b.f7198b);
        c2200b.f7202f.m11956e(c2200b.f7199c);
        c2200b.f7202f.m11958f(c2200b.f7200d);
        C2200b m12008a = m12008a(c2200b, 0.0f);
        this.f7351a = m12008a;
        m12010a(m12008a);
    }

    /* renamed from: a */
    public void m12010a(C2200b c2200b) {
        if (c2200b == null) {
            return;
        }
        C2528l.m13477b("DynamicCanvas", "native parser: type = " + c2200b.f7202f.m11963j().m11694b() + "; width = " + c2200b.f7199c + "; height = " + c2200b.f7200d + "; x = " + c2200b.f7197a + "; y = " + c2200b.f7198b);
        List<List<C2200b>> list = c2200b.f7203g;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<C2200b> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<C2200b> it = list2.iterator();
                while (it.hasNext()) {
                    m12010a(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0205  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.p169b.C2200b m12008a(com.bytedance.sdk.component.adexpress.dynamic.p169b.C2200b r37, float r38) {
        /*
            Method dump skipped, instructions count: 1013
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.p170c.C2212d.m12008a(com.bytedance.sdk.component.adexpress.dynamic.b.b, float):com.bytedance.sdk.component.adexpress.dynamic.b.b");
    }

    /* renamed from: a */
    private C2207i m12007a(C2204f c2204f, C2209a.c cVar, C2209a.c cVar2) {
        float m11760aj = c2204f.m11760aj();
        float m11762al = c2204f.m11762al();
        float m11761ak = c2204f.m11761ak();
        float m11763am = c2204f.m11763am();
        boolean m11751aa = c2204f.m11751aa();
        boolean m11752ab = c2204f.m11752ab();
        boolean m11753ac = c2204f.m11753ac();
        boolean m11754ad = c2204f.m11754ad();
        if (!m11751aa) {
            if (m11752ab) {
                m11760aj = ((this.f7354d.f7355a != 0.0f ? this.f7354d.f7355a : cVar.f7349a) - m11761ak) - cVar2.f7349a;
            } else {
                m11760aj = 0.0f;
            }
        }
        if (!m11753ac) {
            if (m11754ad) {
                m11762al = ((this.f7354d.f7356b != 0.0f ? this.f7354d.f7356b : cVar.f7350b) - m11763am) - cVar2.f7350b;
            } else {
                m11762al = 0.0f;
            }
        }
        return new C2207i(m11760aj, m11762al);
    }

    /* renamed from: a */
    private C2207i m12006a(C2200b c2200b, C2204f c2204f, float f2, float f3) {
        float f4;
        float f5;
        float f6 = c2200b.f7197a;
        float f7 = c2200b.f7198b;
        float m11760aj = c2204f.m11760aj();
        float m11762al = c2204f.m11762al();
        float m11761ak = c2204f.m11761ak();
        float m11763am = c2204f.m11763am();
        boolean m11751aa = c2204f.m11751aa();
        boolean m11752ab = c2204f.m11752ab();
        boolean m11753ac = c2204f.m11753ac();
        boolean m11754ad = c2204f.m11754ad();
        String m11735Z = c2204f.m11735Z();
        float f8 = c2200b.f7199c;
        float f9 = c2200b.f7200d;
        if (TextUtils.equals(m11735Z, "0")) {
            if (m11751aa) {
                f6 = c2200b.f7197a + m11760aj;
            } else if (m11752ab) {
                f6 = ((c2200b.f7197a + f8) - m11761ak) - f2;
            }
            if (m11753ac) {
                f5 = c2200b.f7198b;
                f7 = f5 + m11762al;
            } else if (m11754ad) {
                f4 = c2200b.f7198b;
                f7 = ((f4 + f9) - m11763am) - f3;
            }
        } else if (TextUtils.equals(m11735Z, "1")) {
            f6 = c2200b.f7197a + ((f8 - f2) / 2.0f);
            if (m11753ac) {
                f5 = c2200b.f7198b;
                f7 = f5 + m11762al;
            } else if (m11754ad) {
                f4 = c2200b.f7198b;
                f7 = ((f4 + f9) - m11763am) - f3;
            }
        } else if (TextUtils.equals(m11735Z, "2")) {
            f7 = c2200b.f7198b + ((f9 - f3) / 2.0f);
            if (m11751aa) {
                f6 = c2200b.f7197a + m11760aj;
            } else if (m11752ab) {
                f6 = ((c2200b.f7197a + f8) - m11761ak) - f2;
            }
        } else if (TextUtils.equals(m11735Z, "3")) {
            f6 = c2200b.f7197a + ((f8 - f2) / 2.0f);
            f7 = c2200b.f7198b + ((f9 - f3) / 2.0f);
        }
        return new C2207i(f6, f7);
    }
}
