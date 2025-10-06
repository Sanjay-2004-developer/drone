package com.bytedance.sdk.component.p179d.p181b;

import android.util.Log;
import com.bytedance.sdk.component.p179d.InterfaceC2384d;
import com.bytedance.sdk.component.p179d.InterfaceC2398e;
import com.bytedance.sdk.component.p179d.p182c.p187c.C2377b;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: DefaultHttpClient.java */
/* renamed from: com.bytedance.sdk.component.d.b.a */
/* loaded from: classes2.dex */
public class C2354a implements InterfaceC2384d<C2357d> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.bytedance.sdk.component.p179d.InterfaceC2384d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2357d<byte[]> mo12496a(InterfaceC2398e interfaceC2398e) {
        Closeable closeable;
        InputStream inputStream;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream;
        String message;
        Closeable closeable2;
        HttpURLConnection httpURLConnection;
        InputStream inputStream2 = null;
        Map<String, String> map = null;
        int i2 = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(interfaceC2398e.mo12499a()).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
            } catch (Throwable th) {
                th = th;
            }
            try {
                byte[] bArr2 = new byte[1024];
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = inputStream.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    } catch (MalformedURLException e2) {
                        e = e2;
                        bArr = null;
                    } catch (IOException e3) {
                        e = e3;
                        bArr = null;
                    }
                }
                i2 = 200;
                bArr = byteArrayOutputStream.toByteArray();
                try {
                    map = interfaceC2398e.mo12500b() ? m12495a(httpURLConnection) : null;
                    C2377b.m12644a(inputStream);
                    C2377b.m12644a(byteArrayOutputStream);
                    message = "success";
                } catch (MalformedURLException e4) {
                    e = e4;
                    Log.w("InternalHttpClient", "MalformedURLException:" + e.getMessage());
                    message = e.getMessage();
                    closeable2 = byteArrayOutputStream;
                    C2377b.m12644a(inputStream);
                    C2377b.m12644a(closeable2);
                    return new C2357d<>(i2, bArr, message, map);
                } catch (IOException e5) {
                    e = e5;
                    Log.w("InternalHttpClient", "IOException:" + e.getMessage());
                    message = e.getMessage();
                    closeable2 = byteArrayOutputStream;
                    C2377b.m12644a(inputStream);
                    C2377b.m12644a(closeable2);
                    return new C2357d<>(i2, bArr, message, map);
                }
            } catch (MalformedURLException e6) {
                e = e6;
                bArr = null;
                byteArrayOutputStream = bArr;
                Log.w("InternalHttpClient", "MalformedURLException:" + e.getMessage());
                message = e.getMessage();
                closeable2 = byteArrayOutputStream;
                C2377b.m12644a(inputStream);
                C2377b.m12644a(closeable2);
                return new C2357d<>(i2, bArr, message, map);
            } catch (IOException e7) {
                e = e7;
                bArr = null;
                byteArrayOutputStream = bArr;
                Log.w("InternalHttpClient", "IOException:" + e.getMessage());
                message = e.getMessage();
                closeable2 = byteArrayOutputStream;
                C2377b.m12644a(inputStream);
                C2377b.m12644a(closeable2);
                return new C2357d<>(i2, bArr, message, map);
            } catch (Throwable th2) {
                th = th2;
                closeable = null;
                inputStream2 = inputStream;
                C2377b.m12644a(inputStream2);
                C2377b.m12644a(closeable);
                throw th;
            }
        } catch (MalformedURLException e8) {
            e = e8;
            inputStream = null;
            bArr = null;
        } catch (IOException e9) {
            e = e9;
            inputStream = null;
            bArr = null;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            C2377b.m12644a(inputStream2);
            C2377b.m12644a(closeable);
            throw th;
        }
        return new C2357d<>(i2, bArr, message, map);
    }

    /* renamed from: a */
    private Map<String, String> m12495a(HttpURLConnection httpURLConnection) {
        HashMap hashMap = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list != null && list.size() > 0) {
                hashMap.put(str, list.get(0));
            }
        }
        return hashMap;
    }
}
