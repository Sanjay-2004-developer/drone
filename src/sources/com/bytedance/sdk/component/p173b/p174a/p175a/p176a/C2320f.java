package com.bytedance.sdk.component.p173b.p174a.p175a.p176a;

import android.text.TextUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2345p;
import com.bytedance.sdk.component.p173b.p174a.C2335f;
import com.bytedance.sdk.component.p173b.p174a.C2339j;
import com.bytedance.sdk.component.p173b.p174a.EnumC2341l;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: NetResponse.java */
/* renamed from: com.bytedance.sdk.component.b.a.a.a.f */
/* loaded from: classes2.dex */
public class C2320f extends AbstractC2344o {

    /* renamed from: a */
    HttpURLConnection f7930a;

    /* renamed from: b */
    AbstractC2342m f7931b;

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: a */
    public long mo12323a() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: b */
    public long mo12326b() {
        return 0L;
    }

    public String toString() {
        return "";
    }

    public C2320f(HttpURLConnection httpURLConnection, AbstractC2342m abstractC2342m) {
        this.f7930a = httpURLConnection;
        this.f7931b = abstractC2342m;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: c */
    public int mo12327c() {
        try {
            return this.f7930a.getResponseCode();
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: d */
    public boolean mo12328d() {
        return mo12327c() >= 200 && mo12327c() < 300;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: e */
    public String mo12329e() throws IOException {
        return this.f7930a.getResponseMessage();
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: f */
    public AbstractC2345p mo12330f() {
        try {
            return new C2321g(this.f7930a);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: g */
    public C2335f mo12331g() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.f7930a.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!HttpHeaders.CONTENT_RANGE.equalsIgnoreCase(entry.getKey()) || mo12327c() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new C2335f((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* renamed from: a */
    public String m12324a(String str) {
        return this.f7930a.getHeaderField(str);
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: a */
    public String mo12325a(String str, String str2) {
        return !TextUtils.isEmpty(m12324a(str)) ? m12324a(str) : str2;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            mo12330f().close();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: h */
    public EnumC2341l mo12332h() {
        return EnumC2341l.HTTP_1_1;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2344o
    /* renamed from: i */
    public C2339j mo12333i() {
        return new C2339j();
    }
}
