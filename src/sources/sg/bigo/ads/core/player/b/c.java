package sg.bigo.ads.core.player.b;

import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes4.dex */
public abstract class c extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private sg.bigo.ads.core.g.a f20011a;

    public c(Context context) {
        super(context);
    }

    public final void a(String str, int[] iArr) {
        sg.bigo.ads.core.g.a aVar = this.f20011a;
        if (aVar != null) {
            aVar.a(str, iArr);
        }
    }

    public void setOnEventListener(sg.bigo.ads.core.g.a aVar) {
        this.f20011a = aVar;
    }
}
