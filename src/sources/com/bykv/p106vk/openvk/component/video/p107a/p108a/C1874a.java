package com.bykv.p106vk.openvk.component.video.p107a.p108a;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a.C1876b;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a.InterfaceC1877c;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SdkMediaDataSource.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.a.a */
/* loaded from: classes.dex */
public class C1874a extends MediaDataSource {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, C1874a> f5822a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private final InterfaceC1877c f5823b;

    /* renamed from: c */
    private long f5824c = -2147483648L;

    /* renamed from: d */
    private final Context f5825d;

    /* renamed from: e */
    private final C1927c f5826e;

    public C1874a(Context context, C1927c c1927c) {
        this.f5825d = context;
        this.f5826e = c1927c;
        this.f5823b = new C1876b(context, c1927c);
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j2, byte[] bArr, int i2, int i3) throws IOException {
        int mo10142a = this.f5823b.mo10142a(j2, bArr, i2, i3);
        C1935c.m10695b("SdkMediaDataSource", "readAt: position = " + j2 + "  buffer.length =" + bArr.length + "  offset = " + i2 + " size =" + mo10142a + "  current = " + Thread.currentThread());
        return mo10142a;
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.f5824c == -2147483648L) {
            if (this.f5825d == null || TextUtils.isEmpty(this.f5826e.m10605m())) {
                return -1L;
            }
            this.f5824c = this.f5823b.mo10145c();
            C1935c.m10695b("SdkMediaDataSource", "getSize: " + this.f5824c);
        }
        return this.f5824c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C1935c.m10697b("SdkMediaDataSource", "close: ", this.f5826e.m10605m());
        InterfaceC1877c interfaceC1877c = this.f5823b;
        if (interfaceC1877c != null) {
            interfaceC1877c.mo10144b();
        }
        f5822a.remove(this.f5826e.m10606n());
    }

    /* renamed from: a */
    public C1927c m10115a() {
        return this.f5826e;
    }

    /* renamed from: a */
    public static C1874a m10114a(Context context, C1927c c1927c) {
        C1874a c1874a = new C1874a(context, c1927c);
        f5822a.put(c1927c.m10606n(), c1874a);
        return c1874a;
    }
}
