package com.bytedance.sdk.component.p206f.p208b;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2345p;
import com.bytedance.sdk.component.p173b.p174a.C2335f;
import com.bytedance.sdk.component.p173b.p174a.C2338i;
import com.bytedance.sdk.component.p173b.p174a.C2343n;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c;
import com.bytedance.sdk.component.p173b.p174a.p177b.C2331i;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p210d.C2495a;
import com.bytedance.sdk.component.p206f.p210d.C2499e;
import com.bytedance.sdk.component.utils.C2528l;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7199b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* compiled from: PostExecutor.java */
/* renamed from: com.bytedance.sdk.component.f.b.d */
/* loaded from: classes2.dex */
public class C2487d extends AbstractC2486c {

    /* renamed from: a */
    C2343n f8570a;

    public C2487d(AbstractC2340k abstractC2340k) {
        super(abstractC2340k);
        this.f8570a = null;
    }

    /* renamed from: c */
    public void m13266c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = JsonUtils.EMPTY_JSON;
        }
        this.f8570a = C2343n.m12458a(C2338i.m12429a("application/json; charset=utf-8"), str);
    }

    /* renamed from: a */
    public void m13264a(JSONObject jSONObject) {
        this.f8570a = C2343n.m12458a(C2338i.m12429a("application/json; charset=utf-8"), jSONObject != null ? jSONObject.toString() : JsonUtils.EMPTY_JSON);
    }

    /* renamed from: a */
    public void m13263a(String str, byte[] bArr) {
        this.f8570a = C2343n.m12459a(C2338i.m12429a(str), bArr);
    }

    /* renamed from: a */
    public void m13261a(final AbstractC2482a abstractC2482a) {
        try {
            AbstractC2342m.a aVar = new AbstractC2342m.a();
            if (TextUtils.isEmpty(this.f8568f)) {
                abstractC2482a.mo13212a(this, new IOException("Url is Empty"));
                return;
            }
            aVar.m12454a(this.f8568f);
            if (this.f8570a == null) {
                if (abstractC2482a != null) {
                    abstractC2482a.mo13212a(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                m13247a(aVar);
                aVar.m12453a((Object) m13249b());
                this.f8565c.mo12316a(aVar.m12452a(this.f8570a).m12457b()).mo12311a(new InterfaceC2332c() { // from class: com.bytedance.sdk.component.f.b.d.1
                    @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
                    /* renamed from: a */
                    public void mo10147a(InterfaceC2322b interfaceC2322b, IOException iOException) {
                        AbstractC2482a abstractC2482a2 = abstractC2482a;
                        if (abstractC2482a2 != null) {
                            abstractC2482a2.mo13212a(C2487d.this, iOException);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
                    @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
                    /* renamed from: a */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void mo10146a(com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b r13, com.bytedance.sdk.component.p173b.p174a.AbstractC2344o r14) throws java.io.IOException {
                        /*
                            Method dump skipped, instructions count: 260
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p206f.p208b.C2487d.AnonymousClass1.mo10146a(com.bytedance.sdk.component.b.a.b, com.bytedance.sdk.component.b.a.o):void");
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
            abstractC2482a.mo13212a(this, new IOException(th.getMessage()));
        }
    }

    /* renamed from: a */
    public C2483b m13260a() {
        C2483b c2483b;
        try {
            AbstractC2342m.a aVar = new AbstractC2342m.a();
            if (TextUtils.isEmpty(this.f8568f)) {
                C2499e.m13350b("PostExecutor", "execute: Url is Empty");
                return new C2483b(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            aVar.m12454a(this.f8568f);
            if (this.f8570a == null) {
                C2499e.m13350b("PostExecutor", "RequestBody is null, content type is not support!!");
                return new C2483b(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            m13247a(aVar);
            aVar.m12453a((Object) m13249b());
            AbstractC2344o mo12309a = this.f8565c.mo12316a(aVar.m12452a(this.f8570a).m12457b()).mo12309a();
            if (mo12309a == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            C2335f mo12331g = mo12309a.mo12331g();
            if (mo12331g != null) {
                for (int i2 = 0; i2 < mo12331g.m12389a(); i2++) {
                    String m12390a = mo12331g.m12390a(i2);
                    String m12391b = mo12331g.m12391b(i2);
                    hashMap.put(m12390a, m12391b);
                    if (m12390a != null && m12390a.equalsIgnoreCase("content-type")) {
                        hashMap.put("content-type", m12391b == null ? "" : m12391b.toLowerCase());
                    }
                }
            }
            if (C2495a.m13337a(hashMap)) {
                byte[] mo12337d = mo12309a.mo12330f().mo12337d();
                c2483b = new C2483b(mo12309a.mo12328d(), mo12309a.mo12327c(), mo12309a.mo12329e(), hashMap, null, mo12309a.mo12326b(), mo12309a.mo12323a());
                c2483b.m13224a(mo12337d);
            } else if (this.f8569g) {
                byte[] mo12337d2 = mo12309a.mo12330f().mo12337d();
                c2483b = new C2483b(mo12309a.mo12328d(), mo12309a.mo12327c(), mo12309a.mo12329e(), hashMap, new String(mo12337d2, m13255a(m13253a(mo12309a.mo12330f()))), mo12309a.mo12326b(), mo12309a.mo12323a());
                c2483b.m13224a(mo12337d2);
            } else {
                c2483b = new C2483b(mo12309a.mo12328d(), mo12309a.mo12327c(), mo12309a.mo12329e(), hashMap, mo12309a.mo12330f().mo12335b(), mo12309a.mo12326b(), mo12309a.mo12323a());
            }
            m13258a(c2483b, mo12309a);
            return c2483b;
        } catch (Throwable th) {
            return new C2483b(false, IronSourceConstants.errorCode_biddingDataException, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    /* renamed from: c */
    public C2343n m13265c() {
        return this.f8570a;
    }

    /* renamed from: a */
    public void m13262a(String str, boolean z) {
        if (z) {
            m13263a("application/json; charset=utf-8", m13259d(str));
            m13251b(HttpHeaders.CONTENT_ENCODING, "gzip");
        } else {
            m13266c(str);
        }
    }

    /* renamed from: d */
    private byte[] m13259d(String str) {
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
                C2528l.m13490e("PostExecutor", e3.toString());
            }
            try {
                gZIPOutputStream.write(str.getBytes(C7199b.f17716L));
                try {
                    gZIPOutputStream.close();
                } catch (IOException e4) {
                    C2528l.m13490e("PostExecutor", e4.toString());
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e5) {
                e = e5;
                gZIPOutputStream2 = gZIPOutputStream;
                C2528l.m13490e("PostExecutor", e.toString());
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e6) {
                        C2528l.m13490e("PostExecutor", e6.toString());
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
                        C2528l.m13490e("PostExecutor", e7.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e8) {
                        C2528l.m13490e("PostExecutor", e8.toString());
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
    /* renamed from: a */
    public Charset m13255a(C2338i c2338i) {
        try {
            return c2338i != null ? c2338i.m12431a(C2331i.f7954a) : C2331i.f7954a;
        } catch (Exception unused) {
            return C2331i.f7954a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2338i m13253a(AbstractC2345p abstractC2345p) {
        try {
            return abstractC2345p.mo12338e();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13258a(C2483b c2483b, AbstractC2344o abstractC2344o) {
        if (c2483b == null || abstractC2344o == null) {
            return;
        }
        c2483b.m13222a(abstractC2344o.mo12333i());
    }
}
