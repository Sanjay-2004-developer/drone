package sg.bigo.ads.api;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import sg.bigo.ads.core.adview.AbstractC9237c;

/* renamed from: sg.bigo.ads.api.a */
/* loaded from: classes4.dex */
public abstract class AbstractC8990a<T extends AbstractC9237c> extends FrameLayout {

    /* renamed from: a */
    private T f26022a;

    public AbstractC8990a(Context context) {
        super(context);
    }

    public AbstractC8990a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractC8990a(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    /* renamed from: a */
    protected abstract T mo29963a();

    /* renamed from: a */
    public final boolean m29978a(int i2, int i3) {
        return getViewImpl().mo31059a(i2, i3);
    }

    protected final synchronized T getViewImpl() {
        if (this.f26022a == null) {
            this.f26022a = mo29963a();
        }
        return this.f26022a;
    }

    @Override // android.view.View
    @Deprecated
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }
}
