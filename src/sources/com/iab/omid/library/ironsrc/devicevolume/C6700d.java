package com.iab.omid.library.ironsrc.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.iab.omid.library.ironsrc.devicevolume.d */
/* loaded from: classes3.dex */
public final class C6700d extends ContentObserver {

    /* renamed from: a */
    private final Context f14188a;

    /* renamed from: b */
    private final AudioManager f14189b;

    /* renamed from: c */
    private final C6697a f14190c;

    /* renamed from: d */
    private final InterfaceC6699c f14191d;

    /* renamed from: e */
    private float f14192e;

    public C6700d(Handler handler, Context context, C6697a c6697a, InterfaceC6699c interfaceC6699c) {
        super(handler);
        this.f14188a = context;
        this.f14189b = (AudioManager) context.getSystemService("audio");
        this.f14190c = c6697a;
        this.f14191d = interfaceC6699c;
    }

    /* renamed from: a */
    private float m19829a() {
        return this.f14190c.m19826a(this.f14189b.getStreamVolume(3), this.f14189b.getStreamMaxVolume(3));
    }

    /* renamed from: a */
    private boolean m19830a(float f2) {
        return f2 != this.f14192e;
    }

    /* renamed from: b */
    private void m19831b() {
        this.f14191d.mo19828a(this.f14192e);
    }

    /* renamed from: c */
    public void m19832c() {
        this.f14192e = m19829a();
        m19831b();
        this.f14188a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: d */
    public void m19833d() {
        this.f14188a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float m19829a = m19829a();
        if (m19830a(m19829a)) {
            this.f14192e = m19829a;
            m19831b();
        }
    }
}
