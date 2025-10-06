package com.bytedance.sdk.component.f.b;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.b.a.f;
import com.bytedance.sdk.component.b.a.i;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
import com.bytedance.sdk.component.b.a.p;
import com.bytedance.sdk.component.f.d.e;
import com.bytedance.sdk.component.utils.l;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* compiled from: PostExecutor.java */
/* loaded from: classes2.dex */
public class d extends c {

    /* renamed from: a, reason: collision with root package name */
    n f3872a;

    public d(k kVar) {
        super(kVar);
        this.f3872a = null;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = JsonUtils.EMPTY_JSON;
        }
        this.f3872a = n.a(i.a("application/json; charset=utf-8"), str);
    }

    public void a(JSONObject jSONObject) {
        this.f3872a = n.a(i.a("application/json; charset=utf-8"), jSONObject != null ? jSONObject.toString() : JsonUtils.EMPTY_JSON);
    }

    public void a(String str, byte[] bArr) {
        this.f3872a = n.a(i.a(str), bArr);
    }

    public void a(final com.bytedance.sdk.component.f.a.a aVar) {
        try {
            m.a aVar2 = new m.a();
            if (TextUtils.isEmpty(this.f3870f)) {
                aVar.a(this, new IOException("Url is Empty"));
                return;
            }
            aVar2.a(this.f3870f);
            if (this.f3872a == null) {
                if (aVar != null) {
                    aVar.a(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                a(aVar2);
                aVar2.a((Object) b());
                this.f3867c.a(aVar2.a(this.f3872a).b()).a(new com.bytedance.sdk.component.b.a.c() { // from class: com.bytedance.sdk.component.f.b.d.1
                    @Override // com.bytedance.sdk.component.b.a.c
                    public void a(com.bytedance.sdk.component.b.a.b bVar, IOException iOException) {
                        com.bytedance.sdk.component.f.a.a aVar3 = aVar;
                        if (aVar3 != null) {
                            aVar3.a(d.this, iOException);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
                    @Override // com.bytedance.sdk.component.b.a.c
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void a(com.bytedance.sdk.component.b.a.b r13, com.bytedance.sdk.component.b.a.o r14) throws java.io.IOException {
                        /*
                            Method dump skipped, instructions count: 260
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.f.b.d.AnonymousClass1.a(com.bytedance.sdk.component.b.a.b, com.bytedance.sdk.component.b.a.o):void");
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
            aVar.a(this, new IOException(th.getMessage()));
        }
    }

    public com.bytedance.sdk.component.f.b a() {
        com.bytedance.sdk.component.f.b bVar;
        try {
            m.a aVar = new m.a();
            if (TextUtils.isEmpty(this.f3870f)) {
                e.b("PostExecutor", "execute: Url is Empty");
                return new com.bytedance.sdk.component.f.b(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            aVar.a(this.f3870f);
            if (this.f3872a == null) {
                e.b("PostExecutor", "RequestBody is null, content type is not support!!");
                return new com.bytedance.sdk.component.f.b(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            a(aVar);
            aVar.a((Object) b());
            o a2 = this.f3867c.a(aVar.a(this.f3872a).b()).a();
            if (a2 == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            f g2 = a2.g();
            if (g2 != null) {
                for (int i2 = 0; i2 < g2.a(); i2++) {
                    String a3 = g2.a(i2);
                    String b2 = g2.b(i2);
                    hashMap.put(a3, b2);
                    if (a3 != null && a3.equalsIgnoreCase("content-type")) {
                        hashMap.put("content-type", b2 == null ? "" : b2.toLowerCase());
                    }
                }
            }
            if (com.bytedance.sdk.component.f.d.a.a(hashMap)) {
                byte[] d2 = a2.f().d();
                bVar = new com.bytedance.sdk.component.f.b(a2.d(), a2.c(), a2.e(), hashMap, null, a2.b(), a2.a());
                bVar.a(d2);
            } else if (this.f3871g) {
                byte[] d3 = a2.f().d();
                bVar = new com.bytedance.sdk.component.f.b(a2.d(), a2.c(), a2.e(), hashMap, new String(d3, a(a(a2.f()))), a2.b(), a2.a());
                bVar.a(d3);
            } else {
                bVar = new com.bytedance.sdk.component.f.b(a2.d(), a2.c(), a2.e(), hashMap, a2.f().b(), a2.b(), a2.a());
            }
            a(bVar, a2);
            return bVar;
        } catch (Throwable th) {
            return new com.bytedance.sdk.component.f.b(false, IronSourceConstants.errorCode_biddingDataException, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    public n c() {
        return this.f3872a;
    }

    public void a(String str, boolean z) {
        if (z) {
            a("application/json; charset=utf-8", d(str));
            b(HttpHeaders.CONTENT_ENCODING, "gzip");
        } else {
            c(str);
        }
    }

    private byte[] d(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e3) {
                l.e("PostExecutor", e3.toString());
            }
            try {
                gZIPOutputStream.write(str.getBytes(com.ironsource.sdk.constants.b.L));
                try {
                    gZIPOutputStream.close();
                } catch (IOException e4) {
                    l.e("PostExecutor", e4.toString());
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e5) {
                e = e5;
                gZIPOutputStream2 = gZIPOutputStream;
                l.e("PostExecutor", e.toString());
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e6) {
                        l.e("PostExecutor", e6.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    bArr = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                }
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream2 = gZIPOutputStream;
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e7) {
                        l.e("PostExecutor", e7.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e8) {
                        l.e("PostExecutor", e8.toString());
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e9) {
            e = e9;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset a(i iVar) {
        try {
            return iVar != null ? iVar.a(com.bytedance.sdk.component.b.a.b.i.f3312a) : com.bytedance.sdk.component.b.a.b.i.f3312a;
        } catch (Exception unused) {
            return com.bytedance.sdk.component.b.a.b.i.f3312a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i a(p pVar) {
        try {
            return pVar.e();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.sdk.component.f.b bVar, o oVar) {
        if (bVar == null || oVar == null) {
            return;
        }
        bVar.a(oVar.i());
    }
}
