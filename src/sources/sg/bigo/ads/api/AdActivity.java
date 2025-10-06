package sg.bigo.ads.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.lang.reflect.Constructor;
import sg.bigo.ads.api.core.BaseAdActivityImpl;

/* loaded from: classes4.dex */
public final class AdActivity extends Activity {

    /* renamed from: a */
    private BaseAdActivityImpl f26014a;

    /* renamed from: a */
    public static Intent m29962a(Context context, Class<? extends BaseAdActivityImpl> cls) {
        Intent intent = new Intent(context, (Class<?>) AdActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("impl_clazz", cls);
        return intent;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        BaseAdActivityImpl baseAdActivityImpl = this.f26014a;
        if (baseAdActivityImpl != null) {
            baseAdActivityImpl.mo29804G();
        }
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        BaseAdActivityImpl baseAdActivityImpl = this.f26014a;
        if (baseAdActivityImpl != null) {
            baseAdActivityImpl.mo30057a(i2, i3, intent);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        BaseAdActivityImpl baseAdActivityImpl = this.f26014a;
        if (baseAdActivityImpl != null) {
            baseAdActivityImpl.mo29588F();
        }
    }

    @Override // android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Constructor declaredConstructor = ((Class) getIntent().getSerializableExtra("impl_clazz")).getDeclaredConstructor(Activity.class);
            declaredConstructor.setAccessible(true);
            BaseAdActivityImpl baseAdActivityImpl = (BaseAdActivityImpl) declaredConstructor.newInstance(this);
            this.f26014a = baseAdActivityImpl;
            baseAdActivityImpl.mo29587A();
        } catch (Exception e2) {
            getIntent().putExtra("create_error_flag", true);
            getIntent().putExtra("create_error_msg", Log.getStackTraceString(e2));
            finish();
        }
    }

    @Override // android.app.Activity
    protected final void onDestroy() {
        super.onDestroy();
        BaseAdActivityImpl baseAdActivityImpl = this.f26014a;
        if (baseAdActivityImpl != null) {
            baseAdActivityImpl.mo29744x();
        }
    }

    @Override // android.app.Activity
    protected final void onPause() {
        super.onPause();
        BaseAdActivityImpl baseAdActivityImpl = this.f26014a;
        if (baseAdActivityImpl != null) {
            baseAdActivityImpl.mo29728e();
        }
    }

    @Override // android.app.Activity
    protected final void onResume() {
        super.onResume();
        BaseAdActivityImpl baseAdActivityImpl = this.f26014a;
        if (baseAdActivityImpl != null) {
            baseAdActivityImpl.mo29727d();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        BaseAdActivityImpl baseAdActivityImpl = this.f26014a;
        if (baseAdActivityImpl != null) {
            baseAdActivityImpl.mo29807d(z);
        }
    }
}
