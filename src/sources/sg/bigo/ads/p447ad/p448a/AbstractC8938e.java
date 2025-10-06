package sg.bigo.ads.p447ad.p448a;

import android.graphics.Bitmap;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p475m.C9105c;
import sg.bigo.ads.p447ad.AbstractC8950c;

/* renamed from: sg.bigo.ads.ad.a.e */
/* loaded from: classes4.dex */
public abstract class AbstractC8938e<T extends InterfaceC8983Ad> extends AbstractC8950c<T> {

    /* renamed from: n */
    private Integer f25300n;

    /* renamed from: x */
    boolean f25301x;

    /* renamed from: y */
    boolean f25302y;

    public AbstractC8938e(C9011g c9011g) {
        super(c9011g);
        this.f25301x = true;
        this.f25302y = false;
    }

    /* renamed from: a */
    public final void m29535a(final Bitmap bitmap) {
        if (this.f25301x || this.f25302y || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f25302y = true;
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.e.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C9105c.c cVar = C9105c.m30609a(bitmap).m30615a().f26448a;
                    if (cVar != null) {
                        AbstractC8938e.this.f25300n = Integer.valueOf(cVar.f26459a);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: r */
    public void mo29489r() {
        this.f25301x = false;
    }

    /* renamed from: z */
    public final Integer m29536z() {
        if (this.f25301x) {
            return null;
        }
        return this.f25300n;
    }
}
