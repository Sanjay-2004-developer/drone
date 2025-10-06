package com.bytedance.sdk.component.f.b;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.a;
import com.bytedance.sdk.component.b.a.f;
import com.bytedance.sdk.component.b.a.g;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.o;
import com.bytedance.sdk.component.b.a.p;
import com.bytedance.sdk.component.f.d.e;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: GetExecutor.java */
/* loaded from: classes2.dex */
public class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final com.bytedance.sdk.component.b.a.a f3860a = new a.C0116a().a().b();

    /* renamed from: b, reason: collision with root package name */
    public static final com.bytedance.sdk.component.b.a.a f3861b = new a.C0116a().b();

    /* renamed from: h, reason: collision with root package name */
    private com.bytedance.sdk.component.b.a.a f3862h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3863i;

    /* renamed from: j, reason: collision with root package name */
    private Map<String, String> f3864j;

    public b(k kVar) {
        super(kVar);
        this.f3862h = f3860a;
        this.f3863i = false;
        this.f3864j = new HashMap();
    }

    public void a(String str, String str2) {
        if (str == null) {
            e.b("GetExecutor", "name cannot be null !!!");
        } else {
            this.f3864j.put(str, str2);
        }
    }

    public void a(boolean z) {
        this.f3863i = z;
    }

    public void a(final com.bytedance.sdk.component.f.a.a aVar) {
        try {
            m.a aVar2 = new m.a();
            if (this.f3863i) {
                aVar2.a(this.f3870f);
            } else {
                g.a aVar3 = new g.a();
                Uri parse = Uri.parse(this.f3870f);
                aVar3.a(parse.getScheme());
                aVar3.b(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    aVar3.c(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.f3864j.put(str, parse.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.f3864j.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, C.UTF8_NAME);
                        if (value == null) {
                            value = "";
                        }
                        aVar3.a(encode, URLEncoder.encode(value, C.UTF8_NAME));
                    }
                }
                aVar2.a(aVar3.b());
            }
            a(aVar2);
            aVar2.a(this.f3862h);
            aVar2.a((Object) b());
            this.f3867c.a(aVar2.a().b()).a(new com.bytedance.sdk.component.b.a.c() { // from class: com.bytedance.sdk.component.f.b.b.1
                @Override // com.bytedance.sdk.component.b.a.c
                public void a(com.bytedance.sdk.component.b.a.b bVar, IOException iOException) {
                    com.bytedance.sdk.component.f.a.a aVar4 = aVar;
                    if (aVar4 != null) {
                        aVar4.a(b.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.b.a.c
                public void a(com.bytedance.sdk.component.b.a.b bVar, o oVar) throws IOException {
                    if (aVar != null) {
                        HashMap hashMap = new HashMap();
                        if (oVar != null) {
                            f g2 = oVar.g();
                            if (g2 != null) {
                                for (int i2 = 0; i2 < g2.a(); i2++) {
                                    hashMap.put(g2.a(i2), g2.b(i2));
                                }
                            }
                            p f2 = oVar.f();
                            aVar.a(b.this, new com.bytedance.sdk.component.f.b(oVar.d(), oVar.c(), oVar.e(), hashMap, f2 == null ? "" : f2.b(), oVar.b(), oVar.a()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (e.a()) {
                th.printStackTrace();
            }
            if (aVar != null) {
                aVar.a(this, new IOException(th.getMessage()));
            }
        }
    }

    public com.bytedance.sdk.component.f.b a() {
        try {
            m.a aVar = new m.a();
            String str = "";
            if (this.f3863i) {
                aVar.a(this.f3870f);
            } else {
                g.a aVar2 = new g.a();
                Uri parse = Uri.parse(this.f3870f);
                aVar2.a(parse.getScheme());
                aVar2.b(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    aVar2.c(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str2 : queryParameterNames) {
                        this.f3864j.put(str2, parse.getQueryParameter(str2));
                    }
                }
                for (Map.Entry<String, String> entry : this.f3864j.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, C.UTF8_NAME);
                        if (value == null) {
                            value = "";
                        }
                        aVar2.a(encode, URLEncoder.encode(value, C.UTF8_NAME));
                    }
                }
                aVar.a(aVar2.b());
            }
            a(aVar);
            aVar.a(this.f3862h);
            aVar.a((Object) b());
            o a2 = this.f3867c.a(aVar.a().b()).a();
            if (a2 == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            f g2 = a2.g();
            if (g2 != null) {
                for (int i2 = 0; i2 < g2.a(); i2++) {
                    hashMap.put(g2.a(i2), g2.b(i2));
                }
            }
            p f2 = a2.f();
            if (f2 != null) {
                str = f2.b();
            }
            return new com.bytedance.sdk.component.f.b(a2.d(), a2.c(), a2.e(), hashMap, str, a2.b(), a2.a());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
