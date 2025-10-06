package com.bytedance.sdk.openadsdk.multipro.p276c;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.p243d.C2888a;
import com.bytedance.sdk.openadsdk.multipro.C3140d;
import com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a;
import com.bytedance.sdk.openadsdk.multipro.p272a.C3118a;
import com.ironsource.mediationsdk.metadata.C7069a;

/* compiled from: FrequentCallProviderImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.c.a */
/* loaded from: classes2.dex */
public class C3139a implements InterfaceC3117a {
    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14174a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14175a(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Cursor mo14176a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Uri mo14177a(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14178a() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: b */
    public void mo14180b() {
    }

    /* renamed from: e */
    private static InterfaceC2477g m18091e() {
        try {
            if (C2985o.m16723a() != null) {
                return C3118a.m18029a(C2985o.m16723a());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m18088a(String str) {
        if (C2985o.m16723a() == null) {
            return false;
        }
        try {
            InterfaceC2477g m18091e = m18091e();
            if (m18091e != null) {
                return C7069a.f16126e.equals(m18091e.mo13161a(Uri.parse(m18092f() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m18089c() {
        if (C2985o.m16723a() == null) {
            return false;
        }
        try {
            InterfaceC2477g m18091e = m18091e();
            if (m18091e != null) {
                return C7069a.f16126e.equals(m18091e.mo13161a(Uri.parse(m18092f() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: d */
    public static String m18090d() {
        if (C2985o.m16723a() == null) {
            return null;
        }
        try {
            InterfaceC2477g m18091e = m18091e();
            if (m18091e != null) {
                return m18091e.mo13161a(Uri.parse(m18092f() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: f */
    private static String m18092f() {
        return C3140d.f12971b + "/t_frequent/";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14179a(Uri uri) {
        C2528l.m13477b("FrequentCallProviderImpl", "get type uri: " + uri);
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return C2888a.m15612a().m15618a(uri.getQueryParameter("rit")) ? C7069a.f16126e : "false";
        }
        if ("isSilent".equals(str)) {
            return C2888a.m15612a().m15619b() ? C7069a.f16126e : "false";
        }
        if ("maxRit".equals(str)) {
            return C2888a.m15612a().m15620c();
        }
        return null;
    }
}
