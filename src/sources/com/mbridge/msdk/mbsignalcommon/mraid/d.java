package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.lang.ref.WeakReference;

/* compiled from: MraidVolumeChangeReceiver.java */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static double f14902a = -1.0d;

    /* renamed from: b, reason: collision with root package name */
    private Context f14903b;

    /* renamed from: c, reason: collision with root package name */
    private AudioManager f14904c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f14905d = false;

    /* renamed from: e, reason: collision with root package name */
    private b f14906e;

    /* renamed from: f, reason: collision with root package name */
    private a f14907f;

    /* compiled from: MraidVolumeChangeReceiver.java */
    public interface b {
        void a(double d2);
    }

    public d(Context context) {
        this.f14903b = context;
        this.f14904c = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public final double a() {
        AudioManager audioManager = this.f14904c;
        double streamVolume = ((this.f14904c != null ? r3.getStreamVolume(3) : -1) * 100.0d) / (audioManager != null ? audioManager.getStreamMaxVolume(3) : -1);
        f14902a = streamVolume;
        return streamVolume;
    }

    public final b b() {
        return this.f14906e;
    }

    public final void a(b bVar) {
        this.f14906e = bVar;
    }

    public final void c() {
        if (this.f14903b != null) {
            this.f14907f = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            this.f14903b.registerReceiver(this.f14907f, intentFilter);
            this.f14905d = true;
        }
    }

    public final void d() {
        Context context;
        if (!this.f14905d || (context = this.f14903b) == null) {
            return;
        }
        try {
            context.unregisterReceiver(this.f14907f);
            this.f14906e = null;
            this.f14905d = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* compiled from: MraidVolumeChangeReceiver.java */
    private static class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference<d> f14908a;

        public a(d dVar) {
            this.f14908a = new WeakReference<>(dVar);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            d dVar;
            b b2;
            if (!"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) || intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3 || (dVar = this.f14908a.get()) == null || (b2 = dVar.b()) == null) {
                return;
            }
            double a2 = dVar.a();
            if (a2 >= 0.0d) {
                b2.a(a2);
            }
        }
    }
}
