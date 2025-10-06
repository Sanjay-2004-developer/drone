package com.bykv.vk.openvk.component.video.a.a;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.a.a.b;
import com.bykv.vk.openvk.component.video.a.a.a.c;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SdkMediaDataSource.java */
/* loaded from: classes.dex */
public class a extends MediaDataSource {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap<String, a> f1379a = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final c f1380b;

    /* renamed from: c, reason: collision with root package name */
    private long f1381c = -2147483648L;

    /* renamed from: d, reason: collision with root package name */
    private final Context f1382d;

    /* renamed from: e, reason: collision with root package name */
    private final com.bykv.vk.openvk.component.video.api.c.c f1383e;

    public a(Context context, com.bykv.vk.openvk.component.video.api.c.c cVar) {
        this.f1382d = context;
        this.f1383e = cVar;
        this.f1380b = new b(context, cVar);
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j2, byte[] bArr, int i2, int i3) throws IOException {
        int a2 = this.f1380b.a(j2, bArr, i2, i3);
        com.bykv.vk.openvk.component.video.api.f.c.b("SdkMediaDataSource", "readAt: position = " + j2 + "  buffer.length =" + bArr.length + "  offset = " + i2 + " size =" + a2 + "  current = " + Thread.currentThread());
        return a2;
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.f1381c == -2147483648L) {
            if (this.f1382d == null || TextUtils.isEmpty(this.f1383e.m())) {
                return -1L;
            }
            this.f1381c = this.f1380b.c();
            com.bykv.vk.openvk.component.video.api.f.c.b("SdkMediaDataSource", "getSize: " + this.f1381c);
        }
        return this.f1381c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        com.bykv.vk.openvk.component.video.api.f.c.b("SdkMediaDataSource", "close: ", this.f1383e.m());
        c cVar = this.f1380b;
        if (cVar != null) {
            cVar.b();
        }
        f1379a.remove(this.f1383e.n());
    }

    public com.bykv.vk.openvk.component.video.api.c.c a() {
        return this.f1383e;
    }

    public static a a(Context context, com.bykv.vk.openvk.component.video.api.c.c cVar) {
        a aVar = new a(context, cVar);
        f1379a.put(cVar.n(), aVar);
        return aVar;
    }
}
