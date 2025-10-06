package sg.bigo.ads.ad.a;

import android.graphics.Bitmap;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.common.m.c;

/* loaded from: classes4.dex */
public abstract class e<T extends Ad> extends sg.bigo.ads.ad.c<T> {

    /* renamed from: n, reason: collision with root package name */
    private Integer f17596n;
    boolean x;
    boolean y;

    public e(g gVar) {
        super(gVar);
        this.x = true;
        this.y = false;
    }

    public final void a(final Bitmap bitmap) {
        if (this.x || this.y || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.y = true;
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.e.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c.C0350c c0350c = sg.bigo.ads.common.m.c.a(bitmap).a().f18676a;
                    if (c0350c != null) {
                        e.this.f17596n = Integer.valueOf(c0350c.f18687a);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void r() {
        this.x = false;
    }

    public final Integer z() {
        if (this.x) {
            return null;
        }
        return this.f17596n;
    }
}
