package sg.bigo.ads.api.core;

import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.common.p465f.C9060c;

/* renamed from: sg.bigo.ads.api.core.f */
/* loaded from: classes4.dex */
public final class C9010f<T extends InterfaceC8983Ad> implements AdLoadListener<T> {

    /* renamed from: a */
    private AdLoadListener<T> f26065a;

    public C9010f() {
    }

    public C9010f(AdLoadListener<T> adLoadListener) {
        this.f26065a = adLoadListener;
    }

    @Override // sg.bigo.ads.api.AdLoadListener
    public final void onAdLoaded(final T t) {
        if (this.f26065a != null) {
            C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.api.core.f.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    C9010f.this.f26065a.onAdLoaded(t);
                }
            });
        }
    }

    @Override // sg.bigo.ads.api.AdLoadListener
    public final void onError(final AdError adError) {
        if (this.f26065a != null) {
            C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.api.core.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    C9010f.this.f26065a.onError(adError);
                }
            });
        }
    }
}
