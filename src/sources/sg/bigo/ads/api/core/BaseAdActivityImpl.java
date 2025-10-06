package sg.bigo.ads.api.core;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import sg.bigo.ads.common.utils.C9116a;

/* loaded from: classes4.dex */
public abstract class BaseAdActivityImpl {

    /* renamed from: C */
    public final Activity f26047C;

    protected BaseAdActivityImpl(Activity activity) {
        this.f26047C = activity;
    }

    /* renamed from: A */
    public abstract void mo29587A();

    /* renamed from: F */
    public abstract void mo29588F();

    /* renamed from: G */
    public abstract void mo29804G();

    /* renamed from: M */
    public void mo30056M() {
        this.f26047C.finish();
    }

    /* renamed from: a */
    public abstract void mo30057a(int i2, int i3, Intent intent);

    /* renamed from: d */
    public abstract void mo29727d();

    /* renamed from: d */
    protected final void m30058d(int i2) {
        this.f26047C.setContentView(C9116a.m30692a(this.f26047C, i2, null, false));
    }

    /* renamed from: d */
    public abstract void mo29807d(boolean z);

    /* renamed from: e */
    public final <T extends View> T m30059e(int i2) {
        return (T) this.f26047C.findViewById(i2);
    }

    /* renamed from: e */
    public abstract void mo29728e();

    /* renamed from: x */
    public abstract void mo29744x();
}
