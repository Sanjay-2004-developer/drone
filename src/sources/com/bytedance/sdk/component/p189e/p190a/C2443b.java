package com.bytedance.sdk.component.p189e.p190a;

import android.content.Context;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: AdLogManager.java */
/* renamed from: com.bytedance.sdk.component.e.a.b */
/* loaded from: classes2.dex */
public class C2443b {

    /* renamed from: a */
    private static volatile List<InterfaceC2464e> f8338a = new ArrayList();

    /* renamed from: a */
    public static void m12855a(C2415a c2415a, Context context) {
        C2458d.f8464a.m13064a(c2415a, context);
        C2457c.m13041a("init  end");
    }

    /* renamed from: a */
    public static void m12860a(boolean z) {
        C2458d.f8464a.m13068a(z);
    }

    /* renamed from: a */
    public static List<InterfaceC2464e> m12854a() {
        return f8338a;
    }

    /* renamed from: b */
    public static boolean m12861b() {
        return C2480i.m13173g().m13201p() == null || C2480i.m13173g().m13192f() == null;
    }

    /* renamed from: c */
    public static void m12862c() {
        C2457c.m13041a("AppLogManager#start");
        m12860a(false);
        C2458d.f8464a.m13063a();
    }

    /* renamed from: d */
    public static void m12863d() {
        C2458d.f8464a.m13069b();
    }

    /* renamed from: a */
    public static void m12857a(String str) {
        C2458d.f8464a.m13066a(str);
    }

    /* renamed from: a */
    public static void m12858a(String str, List<String> list, boolean z) {
        m12859a(str, list, z, null);
    }

    /* renamed from: a */
    public static void m12859a(String str, List<String> list, boolean z, Map<String, String> map) {
        C2458d.f8464a.m13067a(str, list, z, map);
    }

    /* renamed from: e */
    public static void m12864e() {
        C2458d.f8464a.m13070c();
    }

    /* renamed from: a */
    public static void m12856a(InterfaceC2459a interfaceC2459a) {
        C2458d.f8464a.m13065a(interfaceC2459a);
    }
}
