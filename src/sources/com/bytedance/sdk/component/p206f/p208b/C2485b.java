package com.bytedance.sdk.component.p206f.p208b;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2345p;
import com.bytedance.sdk.component.p173b.p174a.C2313a;
import com.bytedance.sdk.component.p173b.p174a.C2335f;
import com.bytedance.sdk.component.p173b.p174a.C2336g;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p210d.C2499e;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: GetExecutor.java */
/* renamed from: com.bytedance.sdk.component.f.b.b */
/* loaded from: classes2.dex */
public class C2485b extends AbstractC2486c {

    /* renamed from: a */
    public static final C2313a f8558a = new C2313a.a().m12304a().m12305b();

    /* renamed from: b */
    public static final C2313a f8559b = new C2313a.a().m12305b();

    /* renamed from: h */
    private C2313a f8560h;

    /* renamed from: i */
    private boolean f8561i;

    /* renamed from: j */
    private Map<String, String> f8562j;

    public C2485b(AbstractC2340k abstractC2340k) {
        super(abstractC2340k);
        this.f8560h = f8558a;
        this.f8561i = false;
        this.f8562j = new HashMap();
    }

    /* renamed from: a */
    public void m13245a(String str, String str2) {
        if (str == null) {
            C2499e.m13350b("GetExecutor", "name cannot be null !!!");
        } else {
            this.f8562j.put(str, str2);
        }
    }

    /* renamed from: a */
    public void m13246a(boolean z) {
        this.f8561i = z;
    }

    /* renamed from: a */
    public void m13244a(final AbstractC2482a abstractC2482a) {
        try {
            AbstractC2342m.a aVar = new AbstractC2342m.a();
            if (this.f8561i) {
                aVar.m12454a(this.f8568f);
            } else {
                C2336g.a aVar2 = new C2336g.a();
                Uri parse = Uri.parse(this.f8568f);
                aVar2.m12423a(parse.getScheme());
                aVar2.m12425b(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    aVar2.m12427c(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.f8562j.put(str, parse.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.f8562j.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, C7963C.UTF8_NAME);
                        if (value == null) {
                            value = "";
                        }
                        aVar2.m12424a(encode, URLEncoder.encode(value, C7963C.UTF8_NAME));
                    }
                }
                aVar.m12451a(aVar2.m12426b());
            }
            m13247a(aVar);
            aVar.m12450a(this.f8560h);
            aVar.m12453a((Object) m13249b());
            this.f8565c.mo12316a(aVar.m12449a().m12457b()).mo12311a(new InterfaceC2332c() { // from class: com.bytedance.sdk.component.f.b.b.1
                @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
                /* renamed from: a */
                public void mo10147a(InterfaceC2322b interfaceC2322b, IOException iOException) {
                    AbstractC2482a abstractC2482a2 = abstractC2482a;
                    if (abstractC2482a2 != null) {
                        abstractC2482a2.mo13212a(C2485b.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
                /* renamed from: a */
                public void mo10146a(InterfaceC2322b interfaceC2322b, AbstractC2344o abstractC2344o) throws IOException {
                    if (abstractC2482a != null) {
                        HashMap hashMap = new HashMap();
                        if (abstractC2344o != null) {
                            C2335f mo12331g = abstractC2344o.mo12331g();
                            if (mo12331g != null) {
                                for (int i2 = 0; i2 < mo12331g.m12389a(); i2++) {
                                    hashMap.put(mo12331g.m12390a(i2), mo12331g.m12391b(i2));
                                }
                            }
                            AbstractC2345p mo12330f = abstractC2344o.mo12330f();
                            abstractC2482a.mo13211a(C2485b.this, new C2483b(abstractC2344o.mo12328d(), abstractC2344o.mo12327c(), abstractC2344o.mo12329e(), hashMap, mo12330f == null ? "" : mo12330f.mo12335b(), abstractC2344o.mo12326b(), abstractC2344o.mo12323a()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (C2499e.m13349a()) {
                th.printStackTrace();
            }
            if (abstractC2482a != null) {
                abstractC2482a.mo13212a(this, new IOException(th.getMessage()));
            }
        }
    }

    /* renamed from: a */
    public C2483b m13243a() {
        try {
            AbstractC2342m.a aVar = new AbstractC2342m.a();
            String str = "";
            if (this.f8561i) {
                aVar.m12454a(this.f8568f);
            } else {
                C2336g.a aVar2 = new C2336g.a();
                Uri parse = Uri.parse(this.f8568f);
                aVar2.m12423a(parse.getScheme());
                aVar2.m12425b(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    aVar2.m12427c(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str2 : queryParameterNames) {
                        this.f8562j.put(str2, parse.getQueryParameter(str2));
                    }
                }
                for (Map.Entry<String, String> entry : this.f8562j.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, C7963C.UTF8_NAME);
                        if (value == null) {
                            value = "";
                        }
                        aVar2.m12424a(encode, URLEncoder.encode(value, C7963C.UTF8_NAME));
                    }
                }
                aVar.m12451a(aVar2.m12426b());
            }
            m13247a(aVar);
            aVar.m12450a(this.f8560h);
            aVar.m12453a((Object) m13249b());
            AbstractC2344o mo12309a = this.f8565c.mo12316a(aVar.m12449a().m12457b()).mo12309a();
            if (mo12309a == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            C2335f mo12331g = mo12309a.mo12331g();
            if (mo12331g != null) {
                for (int i2 = 0; i2 < mo12331g.m12389a(); i2++) {
                    hashMap.put(mo12331g.m12390a(i2), mo12331g.m12391b(i2));
                }
            }
            AbstractC2345p mo12330f = mo12309a.mo12330f();
            if (mo12330f != null) {
                str = mo12330f.mo12335b();
            }
            return new C2483b(mo12309a.mo12328d(), mo12309a.mo12327c(), mo12309a.mo12329e(), hashMap, str, mo12309a.mo12326b(), mo12309a.mo12323a());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
