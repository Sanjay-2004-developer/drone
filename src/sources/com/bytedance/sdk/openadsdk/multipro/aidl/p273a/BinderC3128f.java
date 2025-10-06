package com.bytedance.sdk.openadsdk.multipro.aidl.p273a;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.settings.C3000k;
import com.bytedance.sdk.openadsdk.multipro.C3145e;
import com.bytedance.sdk.openadsdk.multipro.p272a.C3118a;
import java.util.Map;

/* compiled from: ProviderListenerManagerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.a.f */
/* loaded from: classes2.dex */
public class BinderC3128f extends InterfaceC2477g.a {

    /* renamed from: a */
    private static volatile BinderC3128f f12932a;

    /* renamed from: b */
    public static BinderC3128f m18056b() {
        if (f12932a == null) {
            synchronized (BinderC3128f.class) {
                if (f12932a == null) {
                    f12932a = new BinderC3128f();
                }
            }
        }
        return f12932a;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g
    /* renamed from: a */
    public Map mo13163a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!C3000k.m16932a()) {
            return null;
        }
        try {
            return C3118a.m18033a(C3145e.m18144a(C2985o.m16723a()).mo14176a(uri, strArr, str, strArr2, str2));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g
    /* renamed from: a */
    public String mo13161a(Uri uri) {
        if (C3000k.m16932a()) {
            return C3145e.m18144a(C2985o.m16723a()).mo14179a(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g
    /* renamed from: a */
    public String mo13162a(Uri uri, ContentValues contentValues) {
        Uri mo14177a;
        if (C3000k.m16932a() && (mo14177a = C3145e.m18144a(C2985o.m16723a()).mo14177a(uri, contentValues)) != null) {
            return mo14177a.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g
    /* renamed from: a */
    public int mo13160a(Uri uri, String str, String[] strArr) {
        if (C3000k.m16932a()) {
            return C3145e.m18144a(C2985o.m16723a()).mo14175a(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g
    /* renamed from: a */
    public int mo13159a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (C3000k.m16932a()) {
            return C3145e.m18144a(C2985o.m16723a()).mo14174a(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
