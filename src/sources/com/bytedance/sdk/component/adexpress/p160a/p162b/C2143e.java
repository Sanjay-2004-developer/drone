package com.bytedance.sdk.component.adexpress.p160a.p162b;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2146b;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2147c;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p208b.C2485b;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: TmplDiffManager.java */
/* renamed from: com.bytedance.sdk.component.adexpress.a.b.e */
/* loaded from: classes2.dex */
public class C2143e {

    /* renamed from: a */
    private static volatile C2143e f6937a;

    /* renamed from: b */
    private AtomicBoolean f6938b = new AtomicBoolean(false);

    /* renamed from: a */
    public static C2143e m11281a() {
        if (f6937a == null) {
            synchronized (C2143e.class) {
                if (f6937a == null) {
                    f6937a = new C2143e();
                }
            }
        }
        return f6937a;
    }

    private C2143e() {
    }

    /* renamed from: a */
    public C2146b m11288a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C2142d.m11271a().m11275a(str);
    }

    /* renamed from: b */
    public Set<String> m11291b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C2142d.m11271a().m11279b(str);
    }

    /* renamed from: b */
    private void m11285b() {
        if (C2135a.m11206a().m11212c() == null) {
            return;
        }
        int mo11219a = C2135a.m11206a().m11212c().mo11219a();
        if (mo11219a <= 0) {
            mo11219a = 100;
        }
        List<C2146b> m11278b = C2142d.m11271a().m11278b();
        if (m11278b == null || m11278b.isEmpty() || mo11219a >= m11278b.size()) {
            C2528l.m13477b("TmplDiffManager", "end doCheckAndDeleteTask maxTplCnt,local size" + mo11219a + ", Number of templates currently stored" + (m11278b != null ? m11278b.size() : 0));
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (C2146b c2146b : m11278b) {
            treeMap.put(c2146b.m11339g(), c2146b);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (m11278b.size() - (mo11219a * 0.75f));
        int i2 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i2 < size) {
                i2++;
                ((Long) entry.getKey()).longValue();
                C2146b c2146b2 = (C2146b) entry.getValue();
                if (c2146b2 != null) {
                    hashSet.add(c2146b2.m11330b());
                }
            }
        }
        m11290a(hashSet);
        this.f6938b.set(false);
    }

    /* renamed from: c */
    private JSONObject m11287c(String str) {
        if (C2135a.m11206a().m11212c() == null) {
            return null;
        }
        C2485b mo11225g = C2135a.m11206a().m11212c().mo11225g();
        mo11225g.m13248a(str);
        C2483b m13243a = mo11225g.m13243a();
        if (m13243a != null) {
            try {
                if (m13243a.m13229f() && m13243a.m13227d() != null) {
                    return new JSONObject(m13243a.m13227d());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m11289a(C2147c c2147c, String str) {
        if (c2147c == null) {
            C2528l.m13490e("TmplDiffManager", "saveTemplate error: tplInfo == null");
            return;
        }
        final String str2 = c2147c.f6965a;
        final String str3 = c2147c.f6967c;
        final String str4 = c2147c.f6966b;
        final String str5 = c2147c.f6968d;
        final String str6 = c2147c.f6969e;
        final String mo11226h = TextUtils.isEmpty(str) ? C2135a.m11206a().m11212c() != null ? C2135a.m11206a().m11212c().mo11226h() : "" : str;
        if (TextUtils.isEmpty(str2)) {
            C2528l.m13490e("TmplDiffManager", "saveTemplate error:tmpId is empty");
        } else {
            C2511f.m13396a(new AbstractRunnableC2513h("saveTemplate") { // from class: com.bytedance.sdk.component.adexpress.a.b.e.1
                @Override // java.lang.Runnable
                public void run() {
                    C2143e.this.m11284a(str2, str3, str4, str5, str6, mo11226h);
                }
            }, 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m11284a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (m11288a(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                m11286b(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4)) {
            m11283a(str2, str6, str);
        } else if (TextUtils.isEmpty(str3)) {
            m11283a(str2, str6, str);
        } else {
            m11286b(str6, str, str3, str2, str4, str5);
        }
        boolean m11296b = C2144f.m11296b(str5);
        if (!C2139a.m11246f() || m11296b) {
            C2141c.m11249a().m11264a(true);
        }
    }

    /* renamed from: b */
    private void m11286b(String str, String str2, String str3, String str4, String str5, String str6) {
        C2142d.m11271a().m11276a(new C2146b().m11327a(str).m11329b(str2).m11331c(str3).m11333d(str4).m11335e(str5).m11337f(str6).m11326a(Long.valueOf(System.currentTimeMillis())));
        m11285b();
    }

    /* renamed from: a */
    private void m11283a(String str, String str2, String str3) {
        JSONObject m11287c;
        if (TextUtils.isEmpty(str) || (m11287c = m11287c(str)) == null) {
            return;
        }
        String optString = m11287c.optString("md5");
        String optString2 = m11287c.optString("version");
        String optString3 = m11287c.optString("data");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3)) {
            return;
        }
        C2146b m11326a = new C2146b().m11327a(str2).m11329b(str3).m11331c(optString).m11333d(str).m11335e(optString3).m11337f(optString2).m11326a(Long.valueOf(System.currentTimeMillis()));
        C2142d.m11271a().m11276a(m11326a);
        m11285b();
        if (C2144f.m11296b(optString2)) {
            m11326a.m11337f(optString2);
            C2141c.m11249a().m11264a(true);
        }
    }

    /* renamed from: a */
    public void m11290a(Set<String> set) {
        try {
            C2142d.m11271a().m11277a(set);
        } catch (Throwable th) {
            C2528l.m13477b("TmplDiffManager", th.getMessage());
        }
    }
}
