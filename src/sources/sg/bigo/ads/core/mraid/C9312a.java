package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.core.mraid.a */
/* loaded from: classes4.dex */
final class C9312a extends ContentObserver {

    /* renamed from: a */
    private float f27608a;

    /* renamed from: b */
    private final Context f27609b;

    /* renamed from: c */
    private final a f27610c;

    /* renamed from: sg.bigo.ads.core.mraid.a$a */
    public interface a {
        /* renamed from: a */
        void mo31383a(float f2);
    }

    C9312a(Handler handler, Context context, a aVar) {
        super(handler);
        this.f27608a = -1.0f;
        this.f27609b = context.getApplicationContext();
        this.f27610c = aVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float streamVolume = ((AudioManager) this.f27609b.getSystemService("audio")) != null ? 100.0f * (r4.getStreamVolume(3) / r4.getStreamMaxVolume(3)) : 100.0f;
        if (streamVolume != this.f27608a) {
            this.f27608a = streamVolume;
            C9080a.m30531a(0, 3, "AudioVolumeContentObserver", String.format("Volume change, current value: %s", Float.valueOf(streamVolume)));
            a aVar = this.f27610c;
            if (aVar != null) {
                aVar.mo31383a(this.f27608a);
            }
        }
    }
}
