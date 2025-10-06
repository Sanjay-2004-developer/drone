package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;

/* loaded from: classes4.dex */
final class a extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private float f19732a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f19733b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC0368a f19734c;

    /* renamed from: sg.bigo.ads.core.mraid.a$a, reason: collision with other inner class name */
    public interface InterfaceC0368a {
        void a(float f2);
    }

    a(Handler handler, Context context, InterfaceC0368a interfaceC0368a) {
        super(handler);
        this.f19732a = -1.0f;
        this.f19733b = context.getApplicationContext();
        this.f19734c = interfaceC0368a;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float streamVolume = ((AudioManager) this.f19733b.getSystemService("audio")) != null ? 100.0f * (r4.getStreamVolume(3) / r4.getStreamMaxVolume(3)) : 100.0f;
        if (streamVolume != this.f19732a) {
            this.f19732a = streamVolume;
            sg.bigo.ads.common.k.a.a(0, 3, "AudioVolumeContentObserver", String.format("Volume change, current value: %s", Float.valueOf(streamVolume)));
            InterfaceC0368a interfaceC0368a = this.f19734c;
            if (interfaceC0368a != null) {
                interfaceC0368a.a(this.f19732a);
            }
        }
    }
}
