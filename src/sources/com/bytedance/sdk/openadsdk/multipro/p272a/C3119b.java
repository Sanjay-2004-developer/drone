package com.bytedance.sdk.openadsdk.multipro.p272a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2891e;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a;

/* compiled from: DBMultiProviderImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.a.b */
/* loaded from: classes2.dex */
public class C3119b implements InterfaceC3117a {

    /* renamed from: b */
    private static final Object f12906b = new Object();

    /* renamed from: a */
    private Context f12907a;

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14178a() {
        return "t_db";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: b */
    public void mo14180b() {
    }

    /* renamed from: b */
    private boolean m18035b(Uri uri) {
        boolean z = uri == null || TextUtils.isEmpty(uri.getPath());
        if (z) {
            C2528l.m13477b("DBMultiProviderImpl", "==check uri is null==");
        }
        return z;
    }

    /* renamed from: c */
    private Context m18036c() {
        Context context = this.f12907a;
        return context == null ? C2985o.m16723a() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Cursor mo14176a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        synchronized (f12906b) {
            if (m18035b(uri)) {
                return null;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 4) {
                String str3 = split[2];
                String str4 = split[3];
                if (!"ttopensdk.db".equals(str3)) {
                    return null;
                }
                return C2891e.m15628a(m18036c()).mo15629a().m15671a(str4, strArr, str, strArr2, null, null, str2);
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14179a(Uri uri) {
        synchronized (f12906b) {
            if (m18035b(uri)) {
                return null;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 5) {
                String str = split[2];
                String str2 = split[3];
                String str3 = split[4];
                if ("ttopensdk.db".equals(str)) {
                    if ("execSQL".equals(str3)) {
                        String queryParameter = uri.getQueryParameter("sql");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            C2891e.m15628a(m18036c()).mo15629a().m15673a(Uri.decode(queryParameter));
                        }
                    } else if ("transactionBegin".equals(str3)) {
                        C2891e.m15628a(m18036c()).mo15629a().m15674b();
                    } else if ("transactionSetSuccess".equals(str3)) {
                        C2891e.m15628a(m18036c()).mo15629a().m15675c();
                    } else if ("transactionEnd".equals(str3)) {
                        C2891e.m15628a(m18036c()).mo15629a().m15676d();
                    }
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Uri mo14177a(Uri uri, ContentValues contentValues) {
        synchronized (f12906b) {
            if (m18035b(uri)) {
                return null;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 4) {
                String str = split[2];
                String str2 = split[3];
                if ("ttopensdk.db".equals(str)) {
                    C2891e.m15628a(m18036c()).mo15629a().m15670a(str2, (String) null, contentValues);
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14175a(Uri uri, String str, String[] strArr) {
        synchronized (f12906b) {
            if (m18035b(uri)) {
                return 0;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 4) {
                String str2 = split[2];
                String str3 = split[3];
                if (!"ttopensdk.db".equals(str2)) {
                    return 0;
                }
                return C2891e.m15628a(m18036c()).mo15629a().m15669a(str3, str, strArr);
            }
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14174a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        synchronized (f12906b) {
            if (m18035b(uri)) {
                return 0;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 4) {
                String str2 = split[2];
                String str3 = split[3];
                if (!"ttopensdk.db".equals(str2)) {
                    return 0;
                }
                return C2891e.m15628a(m18036c()).mo15629a().m15668a(str3, contentValues, str, strArr);
            }
            return 0;
        }
    }
}
