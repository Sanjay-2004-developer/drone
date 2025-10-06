package com.bytedance.sdk.component.adexpress.p160a.p162b;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2145a;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2146b;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2147c;
import com.bytedance.sdk.component.adexpress.p165c.C2171f;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.component.utils.C2528l;
import com.ironsource.sdk.constants.C7199b;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: TTDynamic.java */
/* renamed from: com.bytedance.sdk.component.adexpress.a.b.a */
/* loaded from: classes2.dex */
public class C2139a {

    /* renamed from: a */
    static Object f6918a = new Object();

    /* renamed from: a */
    public static void m11234a() {
        C2141c.m11249a();
    }

    /* renamed from: b */
    public static void m11239b() {
        try {
            C2144f.m11298d();
            File m11260f = C2141c.m11260f();
            if (m11260f != null && m11260f.exists()) {
                if (m11260f.getParentFile() != null) {
                    C2522f.m13452c(m11260f.getParentFile());
                } else {
                    C2522f.m13452c(m11260f);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m11236a(C2147c c2147c) {
        C2143e.m11281a().m11289a(c2147c, c2147c.f6970f);
    }

    /* renamed from: c */
    public static String m11241c() {
        return C2142d.m11273c();
    }

    /* renamed from: a */
    public static C2146b m11233a(String str) {
        return C2143e.m11281a().m11288a(str);
    }

    /* renamed from: b */
    public static Set<String> m11238b(String str) {
        return C2143e.m11281a().m11291b(str);
    }

    /* renamed from: c */
    public static C2146b m11240c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C2146b m11288a = C2143e.m11281a().m11288a(str);
        if (m11288a != null) {
            m11288a.m11326a(Long.valueOf(System.currentTimeMillis()));
            m11235a(m11288a);
        }
        return m11288a;
    }

    /* renamed from: a */
    private static void m11235a(final C2146b c2146b) {
        C2511f.m13396a(new AbstractRunnableC2513h("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.a.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C2139a.f6918a) {
                    C2142d.m11271a().m11276a(c2146b);
                }
            }
        }, 10);
    }

    /* renamed from: d */
    public static C2145a m11242d() {
        return C2141c.m11249a().m11268d();
    }

    /* renamed from: e */
    public static String m11245e() {
        if (m11242d() == null) {
            return null;
        }
        return m11242d().m11307c();
    }

    /* renamed from: f */
    public static boolean m11246f() {
        return C2141c.m11249a().m11267c();
    }

    /* renamed from: a */
    public static WebResourceResponse m11232a(String str, C2171f.a aVar, String str2) {
        File m11244e = m11244e(str);
        if (m11244e == null) {
            m11244e = m11243d(str);
        }
        if (m11244e != null) {
            try {
                return new WebResourceResponse(aVar.m11567a(), C7199b.f17716L, new FileInputStream(m11244e));
            } catch (Throwable th) {
                C2528l.m13483c("TTDynamic", "get html WebResourceResponse error", th);
            }
        }
        return null;
    }

    /* renamed from: d */
    private static File m11243d(String str) {
        if (!m11246f()) {
            return null;
        }
        for (C2145a.a aVar : m11242d().m11310e()) {
            if (aVar.m11313a() != null && aVar.m11313a().equals(str)) {
                File file = new File(C2141c.m11260f(), C2521e.m13443a(aVar.m11313a()));
                String m13442a = C2521e.m13442a(file);
                if (aVar.m11316b() == null || !aVar.m11316b().equals(m13442a)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    /* renamed from: e */
    private static File m11244e(String str) {
        List<Pair<String, String>> m11324b;
        C2145a.b m11309d = m11242d().m11309d();
        if (m11309d == null || (m11324b = m11309d.m11324b()) == null || m11324b.size() <= 0) {
            return null;
        }
        for (Pair<String, String> pair : m11324b) {
            if (pair.second != null && ((String) pair.second).equals(str)) {
                return new File(C2141c.m11260f(), (String) pair.first);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m11237a(JSONObject jSONObject) {
        Object opt;
        return (jSONObject == null || (opt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) ? false : true;
    }
}
