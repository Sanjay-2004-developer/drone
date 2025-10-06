package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.graphics.Rect;

/* loaded from: classes4.dex */
final class j {

    /* renamed from: a, reason: collision with root package name */
    final Rect f19862a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    final Rect f19863b = new Rect();

    /* renamed from: c, reason: collision with root package name */
    final Rect f19864c = new Rect();

    /* renamed from: d, reason: collision with root package name */
    final Rect f19865d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    final Rect f19866e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    final Rect f19867f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    final Rect f19868g = new Rect();

    /* renamed from: h, reason: collision with root package name */
    final Rect f19869h = new Rect();

    /* renamed from: i, reason: collision with root package name */
    private final Context f19870i;

    /* renamed from: j, reason: collision with root package name */
    private final float f19871j;

    j(Context context, float f2) {
        this.f19870i = context.getApplicationContext();
        this.f19871j = f2;
    }

    final void a(Rect rect, Rect rect2) {
        rect2.set(sg.bigo.ads.common.utils.e.a(this.f19870i, rect.left), sg.bigo.ads.common.utils.e.a(this.f19870i, rect.top), sg.bigo.ads.common.utils.e.a(this.f19870i, rect.right), sg.bigo.ads.common.utils.e.a(this.f19870i, rect.bottom));
    }
}
