package com.bytedance.sdk.component.b.a.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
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
/* loaded from: classes2.dex */
public class a implements com.bytedance.sdk.component.b.a.b {

    /* renamed from: a, reason: collision with root package name */
    m f3271a;

    /* renamed from: b, reason: collision with root package name */
    com.bytedance.sdk.component.b.a.d f3272b;

    /* renamed from: c, reason: collision with root package name */
    private AtomicBoolean f3273c = new AtomicBoolean(false);

    a(m mVar, com.bytedance.sdk.component.b.a.d dVar) {
        this.f3271a = mVar;
        this.f3272b = dVar;
    }

    @Override // com.bytedance.sdk.component.b.a.b
    public o a() throws IOException {
        this.f3272b.c().remove(this);
        this.f3272b.d().add(this);
        if (this.f3272b.c().size() + this.f3272b.d().size() > this.f3272b.a() || this.f3273c.get()) {
            this.f3272b.d().remove(this);
            return null;
        }
        try {
            if (this.f3271a.f3364a != null && this.f3271a.f3364a.f3344a != null && this.f3271a.f3364a.f3344a.size() > 0) {
                ArrayList arrayList = new ArrayList(this.f3271a.f3364a.f3344a);
                arrayList.add(new h() { // from class: com.bytedance.sdk.component.b.a.a.a.a.1
                    @Override // com.bytedance.sdk.component.b.a.h
                    public o a(h.a aVar) throws IOException {
                        return a.this.a(aVar.a());
                    }
                });
                return ((h) arrayList.get(0)).a(new b(arrayList, this.f3271a));
            }
            return a(this.f3271a);
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    private boolean a(n nVar) {
        m mVar;
        return nVar != null && (mVar = this.f3271a) != null && "POST".equalsIgnoreCase(mVar.c()) && nVar.f3375f == n.a.BYTE_ARRAY_TYPE && nVar.f3374e != null && nVar.f3374e.length > 0;
    }

    private boolean b(n nVar) {
        m mVar;
        return (nVar == null || (mVar = this.f3271a) == null || !"POST".equalsIgnoreCase(mVar.c()) || nVar.f3375f != n.a.STRING_TYPE || TextUtils.isEmpty(nVar.f3373d)) ? false : true;
    }

    public o a(m mVar) throws IOException {
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(mVar.b().a().toString()).openConnection();
                if (mVar.d() != null && mVar.d().size() > 0) {
                    for (Map.Entry<String, List<String>> entry : mVar.d().entrySet()) {
                        Iterator<String> it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), it.next());
                        }
                    }
                }
                if (mVar.f3364a != null) {
                    if (mVar.f3364a.f3346c != null) {
                        httpURLConnection.setConnectTimeout((int) mVar.f3364a.f3346c.toMillis(mVar.f3364a.f3345b));
                    }
                    if (mVar.f3364a.f3346c != null) {
                        httpURLConnection.setReadTimeout((int) mVar.f3364a.f3348e.toMillis(mVar.f3364a.f3347d));
                    }
                }
                if (mVar.f() == null) {
                    httpURLConnection.setRequestMethod("GET");
                } else {
                    if (!c() && mVar.f().f3372c != null) {
                        httpURLConnection.addRequestProperty("Content-Type", mVar.f().f3372c.a());
                    }
                    httpURLConnection.setRequestMethod(mVar.c());
                    if ("POST".equalsIgnoreCase(mVar.c())) {
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        if (a(mVar.f())) {
                            outputStream.write(mVar.f().f3374e);
                        } else if (b(mVar.f())) {
                            outputStream.write(mVar.f().f3373d.getBytes());
                        }
                        outputStream.flush();
                        outputStream.close();
                    }
                }
                httpURLConnection.connect();
                httpURLConnection.getResponseCode();
                if (this.f3273c.get()) {
                    httpURLConnection.disconnect();
                    this.f3272b.d().remove(this);
                    return null;
                }
                return new f(httpURLConnection, mVar);
            } catch (Exception e2) {
                throw new IOException(e2.getMessage());
            }
        } finally {
            this.f3272b.d().remove(this);
        }
    }

    private boolean c() {
        if (this.f3271a.d() == null) {
            return false;
        }
        return this.f3271a.d().containsKey("Content-Type");
    }

    @Override // com.bytedance.sdk.component.b.a.b
    public void a(final com.bytedance.sdk.component.b.a.c cVar) {
        this.f3272b.b().submit(new Runnable() { // from class: com.bytedance.sdk.component.b.a.a.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    o a2 = a.this.a();
                    if (a2 == null) {
                        cVar.a(a.this, new IOException("response is null"));
                    } else {
                        cVar.a(a.this, a2);
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    cVar.a(a.this, e2);
                }
            }
        });
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.b.a.b clone() {
        return new a(this.f3271a, this.f3272b);
    }
}
