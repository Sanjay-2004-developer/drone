package com.bytedance.sdk.openadsdk.p221b.p222a;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.component.p189e.p190a.p195b.p197b.C2448b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a;

/* compiled from: EventProviderWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.e */
/* loaded from: classes2.dex */
public class C2691e implements InterfaceC3117a {

    /* renamed from: a */
    private final C2448b f9466a;

    public C2691e(C2448b c2448b) {
        this.f9466a = c2448b;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14178a() {
        C2448b c2448b = this.f9466a;
        if (c2448b != null) {
            return c2448b.m12955c();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: b */
    public void mo14180b() {
        C2448b c2448b = this.f9466a;
        if (c2448b != null) {
            c2448b.m12956d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public String mo14179a(Uri uri) {
        C2528l.m13476b("wrapper getType1");
        C2448b c2448b = this.f9466a;
        if (c2448b != null) {
            return c2448b.m12954a(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Cursor mo14176a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C2448b c2448b = this.f9466a;
        if (c2448b != null) {
            return c2448b.m12952a(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public Uri mo14177a(Uri uri, ContentValues contentValues) {
        C2448b c2448b = this.f9466a;
        if (c2448b != null) {
            return c2448b.m12953a(uri, contentValues);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14175a(Uri uri, String str, String[] strArr) {
        C2448b c2448b = this.f9466a;
        if (c2448b != null) {
            return c2448b.m12951a(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.InterfaceC3117a
    /* renamed from: a */
    public int mo14174a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        C2448b c2448b = this.f9466a;
        if (c2448b != null) {
            return c2448b.m12950a(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
