package com.bytedance.sdk.component.p173b.p174a.p175a.p176a;

import com.bytedance.sdk.component.p173b.p174a.AbstractC2345p;
import com.bytedance.sdk.component.p173b.p174a.C2338i;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* compiled from: NetResponseBody.java */
/* renamed from: com.bytedance.sdk.component.b.a.a.a.g */
/* loaded from: classes2.dex */
public class C2321g extends AbstractC2345p {

    /* renamed from: a */
    HttpURLConnection f7932a;

    /* renamed from: b */
    InputStream f7933b;

    C2321g(HttpURLConnection httpURLConnection) throws IOException {
        this.f7932a = httpURLConnection;
        this.f7933b = new C2319e(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2345p
    /* renamed from: a */
    public long mo12334a() {
        try {
            return this.f7932a.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2345p
    /* renamed from: b */
    public String mo12335b() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f7933b));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    stringBuffer.append(readLine + "\n");
                } else {
                    String stringBuffer2 = stringBuffer.toString();
                    close();
                    return stringBuffer2;
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2345p, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f7933b.close();
            this.f7932a.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2345p
    /* renamed from: c */
    public InputStream mo12336c() {
        return this.f7933b;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2345p
    /* renamed from: d */
    public byte[] mo12337d() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int read = this.f7933b.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2345p
    /* renamed from: e */
    public C2338i mo12338e() {
        if (this.f7932a.getContentType() != null) {
            return C2338i.m12429a(this.f7932a.getContentType());
        }
        return null;
    }
}
