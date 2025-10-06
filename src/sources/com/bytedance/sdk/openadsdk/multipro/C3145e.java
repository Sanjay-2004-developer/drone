package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.p195b.p197b.C2448b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.multipro.p272a.C3119b;
import com.bytedance.sdk.openadsdk.multipro.p276c.C3139a;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3143c;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2691e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: TTProviderManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.e */
/* loaded from: classes2.dex */
public class C3145e implements InterfaceC3117a {

    /* renamed from: a */
    private static volatile C3145e f12975a;

    /* renamed from: b */
    private static WeakReference<Context> f12976b;

    /* renamed from: c */
    private static final List<InterfaceC3117a> f12977c;

    /* renamed from: c */
    private boolean m18146c(Uri uri) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14178a() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: b */
    public void mo14180b() {
    }

    static {
        List<InterfaceC3117a> synchronizedList = Collections.synchronizedList(new ArrayList());
        f12977c = synchronizedList;
        synchronizedList.add(new C3143c());
        synchronizedList.add(new C3119b());
        synchronizedList.add(new C3139a());
        synchronizedList.add(new C2691e(new C2448b()));
        Iterator<InterfaceC3117a> it = synchronizedList.iterator();
        while (it.hasNext()) {
            it.next().mo14180b();
        }
    }

    /* renamed from: a */
    public static C3145e m18144a(Context context) {
        if (context != null) {
            f12976b = new WeakReference<>(context.getApplicationContext());
        }
        if (f12975a == null) {
            synchronized (C3145e.class) {
                if (f12975a == null) {
                    f12975a = new C3145e();
                }
            }
        }
        return f12975a;
    }

    private C3145e() {
    }

    /* renamed from: b */
    private InterfaceC3117a m18145b(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (!m18146c(uri)) {
            C2528l.m13477b("TTProviderManager", "uri is error1");
            return null;
        }
        String[] split = uri.getPath().split("/");
        if (split.length < 2) {
            C2528l.m13477b("TTProviderManager", "uri is error2");
            return null;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            C2528l.m13477b("TTProviderManager", "uri is error3");
            return null;
        }
        for (InterfaceC3117a interfaceC3117a : f12977c) {
            if (str.equals(interfaceC3117a.mo14178a())) {
                return interfaceC3117a;
            }
        }
        C2528l.m13477b("TTProviderManager", "uri is error4");
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Cursor mo14176a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            InterfaceC3117a m18145b = m18145b(uri);
            if (m18145b != null) {
                return m18145b.mo14176a(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable th) {
            C2528l.m13472a("TTProviderManager", "==provider query error==", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14179a(Uri uri) {
        try {
            InterfaceC3117a m18145b = m18145b(uri);
            if (m18145b != null) {
                return m18145b.mo14179a(uri);
            }
            return null;
        } catch (Throwable th) {
            C2528l.m13472a("TTProviderManager", "==provider getType error==", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Uri mo14177a(Uri uri, ContentValues contentValues) {
        try {
            InterfaceC3117a m18145b = m18145b(uri);
            if (m18145b != null) {
                return m18145b.mo14177a(uri, contentValues);
            }
            return null;
        } catch (Throwable th) {
            C2528l.m13472a("TTProviderManager", "==provider insert error==", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14175a(Uri uri, String str, String[] strArr) {
        try {
            InterfaceC3117a m18145b = m18145b(uri);
            if (m18145b != null) {
                return m18145b.mo14175a(uri, str, strArr);
            }
            return 0;
        } catch (Throwable th) {
            C2528l.m13472a("TTProviderManager", "==provider delete error==", th);
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14174a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            InterfaceC3117a m18145b = m18145b(uri);
            if (m18145b != null) {
                return m18145b.mo14174a(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable th) {
            C2528l.m13472a("TTProviderManager", "==provider update error==", th);
            return 0;
        }
    }
}
