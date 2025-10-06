package com.bytedance.sdk.component.p189e.p190a.p191a.p192a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import java.util.List;

/* compiled from: DBMultiUtils.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.c */
/* loaded from: classes2.dex */
public class C2426c {
    /* renamed from: a */
    public static void m12829a(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C2417a.m12784a(context).mo12785a().m12821a(str, (String) null, contentValues);
        } catch (Throwable unused) {
            C2457c.m13041a("insert ignore");
        }
    }

    /* renamed from: a */
    public static void m12830a(Context context, String str, List<InterfaceC2459a> list) {
        if (list == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C2417a.m12784a(context).mo12785a().m12824a(str, (String) null, list);
        } catch (Throwable unused) {
            C2457c.m13041a("insert ignore");
        }
    }

    /* renamed from: a */
    public static int m12826a(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            C2457c.m13041a("DBMultiUtils  delete start");
            return C2417a.m12784a(context).mo12785a().m12820a(str, str2, strArr);
        } catch (Throwable unused) {
            C2457c.m13041a("delete ignore");
            return 0;
        }
    }

    /* renamed from: a */
    public static int m12825a(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                return C2417a.m12784a(context).mo12785a().m12819a(str, contentValues, str2, strArr);
            } catch (Throwable unused) {
                C2457c.m13041a("update ignore");
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static Cursor m12827a(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return C2417a.m12784a(context).mo12785a().m12822a(str, strArr, str2, strArr2, null, null, str5);
        } catch (Throwable unused) {
            C2457c.m13041a("query ignore");
            return null;
        }
    }

    /* renamed from: a */
    public static void m12828a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C2417a.m12784a(context).mo12785a().m12823a(Uri.decode(str));
        } catch (Throwable unused) {
            C2457c.m13041a("execSQL ignore");
        }
    }
}
