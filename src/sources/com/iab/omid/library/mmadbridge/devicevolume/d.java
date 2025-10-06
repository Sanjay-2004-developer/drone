package com.iab.omid.library.mmadbridge.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8621a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f8622b;

    /* renamed from: c, reason: collision with root package name */
    private final a f8623c;

    /* renamed from: d, reason: collision with root package name */
    private final c f8624d;

    /* renamed from: e, reason: collision with root package name */
    private float f8625e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f8621a = context;
        this.f8622b = (AudioManager) context.getSystemService("audio");
        this.f8623c = aVar;
        this.f8624d = cVar;
    }

    private float a() {
        return this.f8623c.a(this.f8622b.getStreamVolume(3), this.f8622b.getStreamMaxVolume(3));
    }

    private boolean a(float f2) {
        return f2 != this.f8625e;
    }

    private void b() {
        this.f8624d.a(this.f8625e);
    }

    public void c() {
        this.f8625e = a();
        b();
        this.f8621a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f8621a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        float a2 = a();
        if (a(a2)) {
            this.f8625e = a2;
            b();
        }
    }
}
