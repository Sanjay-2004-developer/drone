package com.bytedance.sdk.openadsdk.p259f;

import android.content.Context;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.C2335f;
import com.bytedance.sdk.component.p179d.InterfaceC2384d;
import com.bytedance.sdk.component.p179d.InterfaceC2398e;
import com.bytedance.sdk.component.p179d.InterfaceC2403j;
import com.bytedance.sdk.component.p179d.InterfaceC2407n;
import com.bytedance.sdk.component.p179d.p181b.C2357d;
import com.bytedance.sdk.component.p179d.p181b.C2358e;
import com.bytedance.sdk.component.p179d.p182c.C2373b;
import com.bytedance.sdk.component.p179d.p182c.C2380e;
import com.bytedance.sdk.component.p179d.p182c.p183a.C2361a;
import com.bytedance.sdk.component.p179d.p182c.p187c.C2377b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3191z;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ImageLoaderWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.f.d */
/* loaded from: classes2.dex */
public class C3067d {
    /* renamed from: a */
    public static InterfaceC2403j m17704a(String str) {
        return a.m17716b(str);
    }

    /* renamed from: a */
    public static InterfaceC2403j m17703a(C2941n c2941n) {
        return a.m17715b(c2941n);
    }

    /* renamed from: a */
    public static InputStream m17706a(String str, String str2) {
        return a.m17717b(str, str2);
    }

    /* renamed from: a */
    public static boolean m17707a(String str, String str2, String str3) {
        return a.m17718b(str, str2, str3);
    }

    /* renamed from: a */
    public static InterfaceC2407n m17705a() {
        return a.f12558a;
    }

    /* compiled from: ImageLoaderWrapper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.f.d$a */
    private static final class a {

        /* renamed from: a */
        private static final InterfaceC2407n f12558a = m17712a(C2985o.m16723a());

        /* renamed from: a */
        private static InterfaceC2407n m17712a(Context context) {
            return C2373b.m12588a(context, new C2380e.a().m12712a(new C2361a(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), 10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir()))).m12714a(C3162aa.m18254b()).m12713a(new InterfaceC2384d() { // from class: com.bytedance.sdk.openadsdk.f.d.a.1
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2384d
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public C2357d mo12496a(InterfaceC2398e interfaceC2398e) {
                    AbstractC2340k m13209e = C3105c.m17819a().m17824b().m13209e();
                    AbstractC2342m m12457b = new AbstractC2342m.a().m12454a(interfaceC2398e.mo12499a()).m12449a().m12457b();
                    AbstractC2344o abstractC2344o = null;
                    C2358e c2358e = interfaceC2398e.mo12501c() ? new C2358e() : null;
                    if (c2358e != null) {
                        c2358e.m12508a(System.currentTimeMillis());
                    }
                    try {
                        abstractC2344o = m13209e.mo12316a(m12457b).mo12309a();
                        if (c2358e != null) {
                            c2358e.m12509b(System.currentTimeMillis());
                        }
                        Map<String, String> m17720a = m17720a(interfaceC2398e, abstractC2344o);
                        byte[] mo12337d = abstractC2344o.mo12330f().mo12337d();
                        if (c2358e != null) {
                            c2358e.m12510c(System.currentTimeMillis());
                        }
                        C2357d c2357d = new C2357d(abstractC2344o.mo12327c(), mo12337d, "", m17720a);
                        c2357d.m12503a(c2358e);
                        return c2357d;
                    } catch (Throwable th) {
                        try {
                            return m17719a(c2358e, th);
                        } finally {
                            C2377b.m12644a(abstractC2344o);
                        }
                    }
                }

                /* renamed from: a */
                private Map<String, String> m17720a(InterfaceC2398e interfaceC2398e, AbstractC2344o abstractC2344o) {
                    if (!interfaceC2398e.mo12500b()) {
                        return null;
                    }
                    C2335f mo12331g = abstractC2344o.mo12331g();
                    HashMap hashMap = new HashMap();
                    int m12389a = mo12331g.m12389a();
                    for (int i2 = 0; i2 < m12389a; i2++) {
                        String m12390a = mo12331g.m12390a(i2);
                        String m12391b = mo12331g.m12391b(i2);
                        if (m12390a != null) {
                            hashMap.put(m12390a, m12391b);
                        }
                    }
                    return hashMap;
                }

                /* renamed from: a */
                private C2357d m17719a(C2358e c2358e, Throwable th) {
                    C2528l.m13486d("ImageLoaderWrapper", th.getMessage());
                    if (c2358e != null) {
                        c2358e.m12510c(System.currentTimeMillis());
                    }
                    C2357d c2357d = new C2357d(98765, th, "net failed");
                    c2357d.m12503a(c2358e);
                    return c2357d;
                }
            }).m12715a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static InterfaceC2403j m17716b(String str) {
            return m17708a(f12558a.mo12590a(str).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static InterfaceC2403j m17715b(C2941n c2941n) {
            return m17708a(f12558a.mo12590a(c2941n.m16133a()).mo12670a(c2941n.m16137b()).mo12678b(c2941n.m16140c()).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12676a(c2941n.m16144g()));
        }

        /* renamed from: a */
        private static InterfaceC2403j m17708a(InterfaceC2403j interfaceC2403j) {
            return C3191z.m18499a() ? interfaceC2403j.mo12674a(new C3068e()) : interfaceC2403j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static InputStream m17717b(String str, String str2) {
            return f12558a.mo12591a(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static boolean m17718b(String str, String str2, String str3) {
            return f12558a.mo12592a(str, str2, str3);
        }
    }
}
