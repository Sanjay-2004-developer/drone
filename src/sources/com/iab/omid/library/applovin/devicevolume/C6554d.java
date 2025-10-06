package com.iab.omid.library.applovin.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* renamed from: com.iab.omid.library.applovin.devicevolume.d */
/* loaded from: classes3.dex */
public final class C6554d extends ContentObserver {

    /* renamed from: a */
    private final Context f13755a;

    /* renamed from: b */
    private final AudioManager f13756b;

    /* renamed from: c */
    private final C6551a f13757c;

    /* renamed from: d */
    private final InterfaceC6553c f13758d;

    /* renamed from: e */
    private float f13759e;

    public C6554d(Handler handler, Context context, C6551a c6551a, InterfaceC6553c interfaceC6553c) {
        super(handler);
        this.f13755a = context;
        this.f13756b = (AudioManager) context.getSystemService("audio");
        this.f13757c = c6551a;
        this.f13758d = interfaceC6553c;
    }

    /* renamed from: a */
    private float m19246a() {
        return this.f13757c.m19243a(this.f13756b.getStreamVolume(3), this.f13756b.getStreamMaxVolume(3));
    }

    /* renamed from: a */
    private boolean m19247a(float f2) {
        return f2 != this.f13759e;
    }

    /* renamed from: b */
    private void m19248b() {
        this.f13758d.mo19245a(this.f13759e);
    }

    /* renamed from: c */
    public void m19249c() {
        this.f13759e = m19246a();
        m19248b();
        this.f13755a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: d */
    public void m19250d() {
        this.f13755a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float m19246a = m19246a();
        if (m19247a(m19246a)) {
            this.f13759e = m19246a;
            m19248b();
        }
    }
}
