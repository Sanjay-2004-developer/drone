package sg.bigo.ads.core.player.p513b;

import android.content.Context;
import android.view.TextureView;
import android.widget.FrameLayout;

/* renamed from: sg.bigo.ads.core.player.b.d */
/* loaded from: classes4.dex */
public final class C9346d extends TextureView {

    /* renamed from: a */
    int f27918a;

    /* renamed from: b */
    int f27919b;

    /* renamed from: c */
    private int f27920c;

    public C9346d(Context context, int i2, int i3, int i4) {
        super(context);
        this.f27918a = i2;
        this.f27919b = i3;
        this.f27920c = i4;
        setLayoutParams((i4 == 1 || i4 == 4) ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-1, -2, 17));
    }

    @Override // android.view.View
    protected final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (RuntimeException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        if (r12 != 4) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        if (r0 < (r12 * r3)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
    
        r5 = (r12 * r3) / r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        if (r0 >= (r12 * r3)) goto L38;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void onMeasure(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.player.p513b.C9346d.onMeasure(int, int):void");
    }
}
