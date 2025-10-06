package com.bytedance.sdk.component.p189e.p190a.p195b.p197b;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2429f;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2430g;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import java.util.Iterator;
import java.util.List;

/* compiled from: EventProviderImpl.java */
/* renamed from: com.bytedance.sdk.component.e.a.b.b.a */
/* loaded from: classes2.dex */
public class C2447a {
    /* renamed from: c */
    private static ContentResolver m12941c() {
        try {
            if (C2480i.m13173g().m13192f() != null) {
                return C2480i.m13173g().m13192f().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m12936a() {
        C2457c.m13041a("start()");
        if (C2480i.m13173g().m13192f() == null) {
            return;
        }
        try {
            ContentResolver m12941c = m12941c();
            if (m12941c != null) {
                m12941c.getType(Uri.parse(m12942d() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m12940b() {
        if (C2480i.m13173g().m13192f() == null) {
            return;
        }
        try {
            ContentResolver m12941c = m12941c();
            if (m12941c != null) {
                m12941c.getType(Uri.parse(m12942d() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m12937a(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null) {
            return;
        }
        try {
            ContentResolver m12941c = m12941c();
            if (m12941c != null) {
                m12941c.getType(Uri.parse(m12942d() + "adLogDispatch?event=" + C2429f.m12841a(interfaceC2459a.mo13085f())));
                C2457c.m13041a("dispatch event getType end ");
            }
        } catch (Throwable th) {
            C2457c.m13047d("dispatch event Throwable:" + th.toString());
        }
    }

    /* renamed from: a */
    public static void m12939a(String str, List<String> list, boolean z) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(C2429f.m12841a(it.next()));
                sb.append(",");
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(C2429f.m12841a(sb.toString())) + "&replace=" + String.valueOf(z);
            ContentResolver m12941c = m12941c();
            if (m12941c != null) {
                m12941c.getType(Uri.parse(m12942d() + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m12938a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver m12941c = m12941c();
            if (m12941c != null) {
                m12941c.getType(Uri.parse(m12942d() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private static String m12942d() {
        return C2430g.f8304b + "/ad_log_event/";
    }
}
