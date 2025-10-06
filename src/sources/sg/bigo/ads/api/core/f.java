package sg.bigo.ads.api.core;

import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;

/* loaded from: classes4.dex */
public final class f<T extends Ad> implements AdLoadListener<T> {

    /* renamed from: a, reason: collision with root package name */
    private AdLoadListener<T> f18293a;

    public f() {
    }

    public f(AdLoadListener<T> adLoadListener) {
        this.f18293a = adLoadListener;
    }

    @Override // sg.bigo.ads.api.AdLoadListener
    public final void onAdLoaded(final T t) {
        if (this.f18293a != null) {
            sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.api.core.f.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.f18293a.onAdLoaded(t);
                }
            });
        }
    }

    @Override // sg.bigo.ads.api.AdLoadListener
    public final void onError(final AdError adError) {
        if (this.f18293a != null) {
            sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.api.core.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.f18293a.onError(adError);
                }
            });
        }
    }
}
