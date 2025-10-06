package com.bytedance.sdk.component.p189e.p190a.p199c;

import android.util.Log;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f;

/* compiled from: LDebug.java */
/* renamed from: com.bytedance.sdk.component.e.a.c.c */
/* loaded from: classes2.dex */
public class C2457c {
    /* renamed from: a */
    public static void m13041a(String str) {
        try {
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || !m13201p.mo13123b()) {
                return;
            }
            String mo13124c = m13201p.mo13124c();
            if (mo13124c == null) {
                mo13124c = "";
            }
            Log.d(mo13124c + "-log", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m13043b(String str) {
        try {
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || !m13201p.mo13123b()) {
                return;
            }
            String mo13124c = m13201p.mo13124c();
            if (mo13124c == null) {
                mo13124c = "";
            }
            Log.i(mo13124c + "-log", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m13045c(String str) {
        try {
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || !m13201p.mo13123b()) {
                return;
            }
            String mo13124c = m13201p.mo13124c();
            if (mo13124c == null) {
                mo13124c = "";
            }
            Log.w(mo13124c + "-log", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m13047d(String str) {
        try {
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || !m13201p.mo13123b()) {
                return;
            }
            String mo13124c = m13201p.mo13124c();
            if (mo13124c == null) {
                mo13124c = "";
            }
            Log.e(mo13124c + "-log", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m13042a(String str, String str2) {
        try {
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || !m13201p.mo13123b()) {
                return;
            }
            String mo13124c = m13201p.mo13124c();
            if (mo13124c == null) {
                mo13124c = "";
            }
            Log.d((mo13124c + "-log") + str, str2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m13044b(String str, String str2) {
        try {
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || !m13201p.mo13123b()) {
                return;
            }
            String mo13124c = m13201p.mo13124c();
            if (mo13124c == null) {
                mo13124c = "";
            }
            Log.i((mo13124c + "-log") + str, str2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m13046c(String str, String str2) {
        try {
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || !m13201p.mo13123b()) {
                return;
            }
            String mo13124c = m13201p.mo13124c();
            if (mo13124c == null) {
                mo13124c = "";
            }
            Log.w((mo13124c + "-log") + str, str2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
