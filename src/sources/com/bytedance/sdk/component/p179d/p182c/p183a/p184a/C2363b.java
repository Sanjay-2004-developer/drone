package com.bytedance.sdk.component.p179d.p182c.p183a.p184a;

import android.util.Log;
import com.bytedance.sdk.component.p179d.InterfaceC2359c;
import com.bytedance.sdk.component.p179d.p182c.p183a.p184a.C2362a;
import com.bytedance.sdk.component.p179d.p182c.p187c.C2377b;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* compiled from: LruCountDiskCache.java */
/* renamed from: com.bytedance.sdk.component.d.c.a.a.b */
/* loaded from: classes2.dex */
public class C2363b implements InterfaceC2359c {

    /* renamed from: a */
    private long f8094a;

    /* renamed from: b */
    private C2362a f8095b;

    public C2363b(File file, long j2, ExecutorService executorService) {
        this.f8094a = j2;
        try {
            this.f8095b = C2362a.m12521a(file, 20210302, 1, j2, executorService);
        } catch (IOException e2) {
            Log.w("LruCountDiskCache", e2.toString());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.p179d.InterfaceC2359c
    /* renamed from: a */
    public InputStream mo12511a(String str) {
        C2362a c2362a = this.f8095b;
        if (c2362a == null) {
            return null;
        }
        try {
            C2362a.c m12540a = c2362a.m12540a(str);
            if (m12540a != null) {
                return m12540a.m12566a(0);
            }
        } catch (IOException e2) {
            Log.w("LruCountDiskCache", e2.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo12482a(String str, byte[] bArr) {
        Closeable closeable;
        C2362a.a m12542b;
        C2362a c2362a = this.f8095b;
        if (c2362a == null || bArr == null || str == null) {
            return false;
        }
        C2362a.a aVar = null;
        Closeable closeable2 = null;
        try {
            try {
                m12542b = c2362a.m12542b(str);
            } catch (Throwable th) {
                th = th;
                C2377b.m12644a(closeable2);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            closeable = null;
        }
        try {
            if (m12542b == null) {
                Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                C2377b.m12644a(null);
                return false;
            }
            OutputStream m12549a = m12542b.m12549a(0);
            if (m12549a != C2362a.f8060c) {
                m12549a.write(bArr);
                m12542b.m12550a();
                this.f8095b.m12541a();
                C2377b.m12644a(m12549a);
                return true;
            }
            Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
            C2377b.m12644a(m12549a);
            return false;
        } catch (IOException e3) {
            e = e3;
            closeable = null;
            aVar = m12542b;
            try {
                Log.w("LruCountDiskCache", e.toString());
                if (aVar != null) {
                    try {
                        aVar.m12551b();
                    } catch (IOException unused) {
                    }
                }
                C2377b.m12644a(closeable);
                return false;
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable;
                C2377b.m12644a(closeable2);
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] mo12481a(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        C2362a c2362a = this.f8095b;
        InputStream inputStream2 = null;
        if (c2362a == null || str == null) {
            return null;
        }
        try {
            C2362a.c m12540a = c2362a.m12540a(str);
            if (m12540a == null) {
                C2377b.m12644a(null);
                C2377b.m12644a(null);
                return null;
            }
            inputStream = m12540a.m12566a(0);
            if (inputStream != null) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, read);
                            }
                        } catch (IOException e2) {
                            e = e2;
                            Log.w("LruCountDiskCache", e.toString());
                            C2377b.m12644a(inputStream);
                            C2377b.m12644a(byteArrayOutputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        C2377b.m12644a(inputStream2);
                        C2377b.m12644a(byteArrayOutputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    byteArrayOutputStream = null;
                    Log.w("LruCountDiskCache", e.toString());
                    C2377b.m12644a(inputStream);
                    C2377b.m12644a(byteArrayOutputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                    inputStream2 = inputStream;
                    C2377b.m12644a(inputStream2);
                    C2377b.m12644a(byteArrayOutputStream);
                    throw th;
                }
            } else {
                byteArrayOutputStream = null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            C2377b.m12644a(inputStream);
            C2377b.m12644a(byteArrayOutputStream);
            return byteArray;
        } catch (IOException e4) {
            e = e4;
            inputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            C2377b.m12644a(inputStream2);
            C2377b.m12644a(byteArrayOutputStream);
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2349a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo12483b(String str) {
        try {
            try {
                C2362a.c m12540a = this.f8095b.m12540a(str);
                boolean z = m12540a != null;
                C2377b.m12644a(m12540a);
                return z;
            } catch (IOException e2) {
                Log.w("LruCountDiskCache", e2.getMessage());
                C2377b.m12644a(null);
                return false;
            }
        } catch (Throwable th) {
            C2377b.m12644a(null);
            throw th;
        }
    }
}
