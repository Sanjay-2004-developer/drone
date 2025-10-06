package com.bytedance.sdk.component.d.c.a.a;

import android.util.Log;
import com.bytedance.sdk.component.d.c.a.a.a;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* compiled from: LruCountDiskCache.java */
/* loaded from: classes2.dex */
public class b implements com.bytedance.sdk.component.d.c {

    /* renamed from: a, reason: collision with root package name */
    private long f3452a;

    /* renamed from: b, reason: collision with root package name */
    private a f3453b;

    public b(File file, long j2, ExecutorService executorService) {
        this.f3452a = j2;
        try {
            this.f3453b = a.a(file, 20210302, 1, j2, executorService);
        } catch (IOException e2) {
            Log.w("LruCountDiskCache", e2.toString());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.d.c
    public InputStream a(String str) {
        a aVar = this.f3453b;
        if (aVar == null) {
            return null;
        }
        try {
            a.c a2 = aVar.a(str);
            if (a2 != null) {
                return a2.a(0);
            }
        } catch (IOException e2) {
            Log.w("LruCountDiskCache", e2.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.d.a
    public boolean a(String str, byte[] bArr) {
        Closeable closeable;
        a.C0119a b2;
        a aVar = this.f3453b;
        if (aVar == null || bArr == null || str == null) {
            return false;
        }
        a.C0119a c0119a = null;
        Closeable closeable2 = null;
        try {
            try {
                b2 = aVar.b(str);
            } catch (Throwable th) {
                th = th;
                com.bytedance.sdk.component.d.c.c.b.a(closeable2);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            closeable = null;
        }
        try {
            if (b2 == null) {
                Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                com.bytedance.sdk.component.d.c.c.b.a(null);
                return false;
            }
            OutputStream a2 = b2.a(0);
            if (a2 != a.f3418c) {
                a2.write(bArr);
                b2.a();
                this.f3453b.a();
                com.bytedance.sdk.component.d.c.c.b.a(a2);
                return true;
            }
            Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
            com.bytedance.sdk.component.d.c.c.b.a(a2);
            return false;
        } catch (IOException e3) {
            e = e3;
            closeable = null;
            c0119a = b2;
            try {
                Log.w("LruCountDiskCache", e.toString());
                if (c0119a != null) {
                    try {
                        c0119a.b();
                    } catch (IOException unused) {
                    }
                }
                com.bytedance.sdk.component.d.c.c.b.a(closeable);
                return false;
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable;
                com.bytedance.sdk.component.d.c.c.b.a(closeable2);
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.component.d.a
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] a(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        a aVar = this.f3453b;
        InputStream inputStream2 = null;
        if (aVar == null || str == null) {
            return null;
        }
        try {
            a.c a2 = aVar.a(str);
            if (a2 == null) {
                com.bytedance.sdk.component.d.c.c.b.a(null);
                com.bytedance.sdk.component.d.c.c.b.a(null);
                return null;
            }
            inputStream = a2.a(0);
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
                            com.bytedance.sdk.component.d.c.c.b.a(inputStream);
                            com.bytedance.sdk.component.d.c.c.b.a(byteArrayOutputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        com.bytedance.sdk.component.d.c.c.b.a(inputStream2);
                        com.bytedance.sdk.component.d.c.c.b.a(byteArrayOutputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    byteArrayOutputStream = null;
                    Log.w("LruCountDiskCache", e.toString());
                    com.bytedance.sdk.component.d.c.c.b.a(inputStream);
                    com.bytedance.sdk.component.d.c.c.b.a(byteArrayOutputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                    inputStream2 = inputStream;
                    com.bytedance.sdk.component.d.c.c.b.a(inputStream2);
                    com.bytedance.sdk.component.d.c.c.b.a(byteArrayOutputStream);
                    throw th;
                }
            } else {
                byteArrayOutputStream = null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            com.bytedance.sdk.component.d.c.c.b.a(inputStream);
            com.bytedance.sdk.component.d.c.c.b.a(byteArrayOutputStream);
            return byteArray;
        } catch (IOException e4) {
            e = e4;
            inputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            com.bytedance.sdk.component.d.c.c.b.a(inputStream2);
            com.bytedance.sdk.component.d.c.c.b.a(byteArrayOutputStream);
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.d.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(String str) {
        try {
            try {
                a.c a2 = this.f3453b.a(str);
                boolean z = a2 != null;
                com.bytedance.sdk.component.d.c.c.b.a(a2);
                return z;
            } catch (IOException e2) {
                Log.w("LruCountDiskCache", e2.getMessage());
                com.bytedance.sdk.component.d.c.c.b.a(null);
                return false;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.d.c.c.b.a(null);
            throw th;
        }
    }
}
