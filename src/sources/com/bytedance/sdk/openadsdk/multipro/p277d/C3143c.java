package com.bytedance.sdk.openadsdk.multipro.p277d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a;
import java.util.Map;

/* compiled from: SPMultiProviderImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.d.c */
/* loaded from: classes2.dex */
public class C3143c implements InterfaceC3117a {

    /* renamed from: a */
    private Context f12974a;

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14178a() {
        return "t_sp";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: b */
    public void mo14180b() {
    }

    /* renamed from: c */
    private Context m18130c() {
        Context context = this.f12974a;
        return context == null ? C2985o.m16723a() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Cursor mo14176a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Map<String, ?> m18129c;
        if (!uri.getPath().split("/")[2].equals("get_all") || (m18129c = C3142b.m18129c(m18130c(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String str3 : m18129c.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            Object obj = m18129c.get(str3);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = "boolean";
            } else if (obj instanceof String) {
                objArr[1] = "string";
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = "long";
            } else if (obj instanceof Float) {
                objArr[1] = "float";
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14179a(Uri uri) {
        String[] split = uri.getPath().split("/");
        String str = split[2];
        String str2 = split[3];
        if (str.equals("contain")) {
            return String.valueOf(C3142b.m18124a(C2985o.m16723a(), uri.getQueryParameter("sp_file_name"), str2));
        }
        return C3142b.m18118a(m18130c(), uri.getQueryParameter("sp_file_name"), str2, str);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Uri mo14177a(Uri uri, ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String[] split = uri.getPath().split("/");
        String str = split[2];
        String str2 = split[3];
        Object obj = contentValues.get("value");
        if (obj != null) {
            C3142b.m18120a(m18130c(), uri.getQueryParameter("sp_file_name"), str2, obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14175a(Uri uri, String str, String[] strArr) {
        String[] split = uri.getPath().split("/");
        if (split[2].equals("clean")) {
            C3142b.m18126b(m18130c(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = split[3];
        if (C3142b.m18124a(m18130c(), uri.getQueryParameter("sp_file_name"), str2)) {
            C3142b.m18127b(m18130c(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14174a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        mo14177a(uri, contentValues);
        return 0;
    }
}
