package com.bytedance.sdk.component.p173b.p174a.p175a.p176a;

import android.text.TextUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2333d;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.C2343n;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2337h;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: NetCall.java */
/* renamed from: com.bytedance.sdk.component.b.a.a.a.a */
/* loaded from: classes2.dex */
public class C2315a implements InterfaceC2322b {

    /* renamed from: a */
    AbstractC2342m f7913a;

    /* renamed from: b */
    AbstractC2333d f7914b;

    /* renamed from: c */
    private AtomicBoolean f7915c = new AtomicBoolean(false);

    C2315a(AbstractC2342m abstractC2342m, AbstractC2333d abstractC2333d) {
        this.f7913a = abstractC2342m;
        this.f7914b = abstractC2333d;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b
    /* renamed from: a */
    public AbstractC2344o mo12309a() throws IOException {
        this.f7914b.mo12321c().remove(this);
        this.f7914b.mo12322d().add(this);
        if (this.f7914b.mo12321c().size() + this.f7914b.mo12322d().size() > this.f7914b.mo12318a() || this.f7915c.get()) {
            this.f7914b.mo12322d().remove(this);
            return null;
        }
        try {
            if (this.f7913a.f8006a != null && this.f7913a.f8006a.f7986a != null && this.f7913a.f8006a.f7986a.size() > 0) {
                ArrayList arrayList = new ArrayList(this.f7913a.f8006a.f7986a);
                arrayList.add(new InterfaceC2337h() { // from class: com.bytedance.sdk.component.b.a.a.a.a.1
                    @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2337h
                    /* renamed from: a */
                    public AbstractC2344o mo12313a(InterfaceC2337h.a aVar) throws IOException {
                        return C2315a.this.m12310a(aVar.mo12314a());
                    }
                });
                return ((InterfaceC2337h) arrayList.get(0)).mo12313a(new C2316b(arrayList, this.f7913a));
            }
            return m12310a(this.f7913a);
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    /* renamed from: a */
    private boolean m12306a(C2343n c2343n) {
        AbstractC2342m abstractC2342m;
        return c2343n != null && (abstractC2342m = this.f7913a) != null && "POST".equalsIgnoreCase(abstractC2342m.mo12443c()) && c2343n.f8017f == C2343n.a.BYTE_ARRAY_TYPE && c2343n.f8016e != null && c2343n.f8016e.length > 0;
    }

    /* renamed from: b */
    private boolean m12307b(C2343n c2343n) {
        AbstractC2342m abstractC2342m;
        return (c2343n == null || (abstractC2342m = this.f7913a) == null || !"POST".equalsIgnoreCase(abstractC2342m.mo12443c()) || c2343n.f8017f != C2343n.a.STRING_TYPE || TextUtils.isEmpty(c2343n.f8015d)) ? false : true;
    }

    /* renamed from: a */
    public AbstractC2344o m12310a(AbstractC2342m abstractC2342m) throws IOException {
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(abstractC2342m.mo12442b().m12405a().toString()).openConnection();
                if (abstractC2342m.mo12444d() != null && abstractC2342m.mo12444d().size() > 0) {
                    for (Map.Entry<String, List<String>> entry : abstractC2342m.mo12444d().entrySet()) {
                        Iterator<String> it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), it.next());
                        }
                    }
                }
                if (abstractC2342m.f8006a != null) {
                    if (abstractC2342m.f8006a.f7988c != null) {
                        httpURLConnection.setConnectTimeout((int) abstractC2342m.f8006a.f7988c.toMillis(abstractC2342m.f8006a.f7987b));
                    }
                    if (abstractC2342m.f8006a.f7988c != null) {
                        httpURLConnection.setReadTimeout((int) abstractC2342m.f8006a.f7990e.toMillis(abstractC2342m.f8006a.f7989d));
                    }
                }
                if (abstractC2342m.mo12446f() == null) {
                    httpURLConnection.setRequestMethod("GET");
                } else {
                    if (!m12308c() && abstractC2342m.mo12446f().f8014c != null) {
                        httpURLConnection.addRequestProperty("Content-Type", abstractC2342m.mo12446f().f8014c.m12430a());
                    }
                    httpURLConnection.setRequestMethod(abstractC2342m.mo12443c());
                    if ("POST".equalsIgnoreCase(abstractC2342m.mo12443c())) {
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        if (m12306a(abstractC2342m.mo12446f())) {
                            outputStream.write(abstractC2342m.mo12446f().f8016e);
                        } else if (m12307b(abstractC2342m.mo12446f())) {
                            outputStream.write(abstractC2342m.mo12446f().f8015d.getBytes());
                        }
                        outputStream.flush();
                        outputStream.close();
                    }
                }
                httpURLConnection.connect();
                httpURLConnection.getResponseCode();
                if (this.f7915c.get()) {
                    httpURLConnection.disconnect();
                    this.f7914b.mo12322d().remove(this);
                    return null;
                }
                return new C2320f(httpURLConnection, abstractC2342m);
            } catch (Exception e2) {
                throw new IOException(e2.getMessage());
            }
        } finally {
            this.f7914b.mo12322d().remove(this);
        }
    }

    /* renamed from: c */
    private boolean m12308c() {
        if (this.f7913a.mo12444d() == null) {
            return false;
        }
        return this.f7913a.mo12444d().containsKey("Content-Type");
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b
    /* renamed from: a */
    public void mo12311a(final InterfaceC2332c interfaceC2332c) {
        this.f7914b.mo12320b().submit(new Runnable() { // from class: com.bytedance.sdk.component.b.a.a.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC2344o mo12309a = C2315a.this.mo12309a();
                    if (mo12309a == null) {
                        interfaceC2332c.mo10147a(C2315a.this, new IOException("response is null"));
                    } else {
                        interfaceC2332c.mo10146a(C2315a.this, mo12309a);
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    interfaceC2332c.mo10147a(C2315a.this, e2);
                }
            }
        });
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2322b clone() {
        return new C2315a(this.f7913a, this.f7914b);
    }
}
