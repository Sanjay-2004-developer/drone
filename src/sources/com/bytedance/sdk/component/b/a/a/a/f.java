package com.bytedance.sdk.component.b.a.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.o;
import com.bytedance.sdk.component.b.a.p;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: NetResponse.java */
/* loaded from: classes2.dex */
public class f extends o {

    /* renamed from: a, reason: collision with root package name */
    HttpURLConnection f3288a;

    /* renamed from: b, reason: collision with root package name */
    m f3289b;

    @Override // com.bytedance.sdk.component.b.a.o
    public long a() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public long b() {
        return 0L;
    }

    public String toString() {
        return "";
    }

    public f(HttpURLConnection httpURLConnection, m mVar) {
        this.f3288a = httpURLConnection;
        this.f3289b = mVar;
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public int c() {
        try {
            return this.f3288a.getResponseCode();
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public boolean d() {
        return c() >= 200 && c() < 300;
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public String e() throws IOException {
        return this.f3288a.getResponseMessage();
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public p f() {
        try {
            return new g(this.f3288a);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public com.bytedance.sdk.component.b.a.f g() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.f3288a.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!HttpHeaders.CONTENT_RANGE.equalsIgnoreCase(entry.getKey()) || c() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.bytedance.sdk.component.b.a.f((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public String a(String str) {
        return this.f3288a.getHeaderField(str);
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public String a(String str, String str2) {
        return !TextUtils.isEmpty(a(str)) ? a(str) : str2;
    }

    @Override // com.bytedance.sdk.component.b.a.o, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            f().close();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public l h() {
        return l.HTTP_1_1;
    }

    @Override // com.bytedance.sdk.component.b.a.o
    public j i() {
        return new j();
    }
}
