package com.iab.omid.library.applovin.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8063a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f8064b;

    /* renamed from: c, reason: collision with root package name */
    private final a f8065c;

    /* renamed from: d, reason: collision with root package name */
    private final c f8066d;

    /* renamed from: e, reason: collision with root package name */
    private float f8067e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f8063a = context;
        this.f8064b = (AudioManager) context.getSystemService("audio");
        this.f8065c = aVar;
        this.f8066d = cVar;
    }

    private float a() {
        return this.f8065c.a(this.f8064b.getStreamVolume(3), this.f8064b.getStreamMaxVolume(3));
    }

    private boolean a(float f2) {
        return f2 != this.f8067e;
    }

    private void b() {
        this.f8066d.a(this.f8067e);
    }

    public void c() {
        this.f8067e = a();
        b();
        this.f8063a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f8063a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float a2 = a();
        if (a(a2)) {
            this.f8067e = a2;
            b();
        }
    }
}
