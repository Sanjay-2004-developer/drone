package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.graphics.Rect;
import sg.bigo.ads.common.utils.C9120e;

/* renamed from: sg.bigo.ads.core.mraid.j */
/* loaded from: classes4.dex */
final class C9322j {

    /* renamed from: a */
    final Rect f27748a = new Rect();

    /* renamed from: b */
    final Rect f27749b = new Rect();

    /* renamed from: c */
    final Rect f27750c = new Rect();

    /* renamed from: d */
    final Rect f27751d = new Rect();

    /* renamed from: e */
    final Rect f27752e = new Rect();

    /* renamed from: f */
    final Rect f27753f = new Rect();

    /* renamed from: g */
    final Rect f27754g = new Rect();

    /* renamed from: h */
    final Rect f27755h = new Rect();

    /* renamed from: i */
    private final Context f27756i;

    /* renamed from: j */
    private final float f27757j;

    C9322j(Context context, float f2) {
        this.f27756i = context.getApplicationContext();
        this.f27757j = f2;
    }

    /* renamed from: a */
    final void m31499a(Rect rect, Rect rect2) {
        rect2.set(C9120e.m30723a(this.f27756i, rect.left), C9120e.m30723a(this.f27756i, rect.top), C9120e.m30723a(this.f27756i, rect.right), C9120e.m30723a(this.f27756i, rect.bottom));
    }
}
