package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import com.bytedance.sdk.component.utils.C2528l;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public class TTBaseActivity extends Activity {
    @Override // android.app.Activity
    protected void onResume() {
        if (Build.VERSION.SDK_INT <= 28 && Build.VERSION.SDK_INT >= 24) {
            try {
                super.onResume();
                return;
            } catch (IllegalArgumentException e2) {
                C2528l.m13483c("TTBaseActivity", "super.onResume() run fail", e2);
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    declaredField.set(this, true);
                    return;
                } catch (Exception e3) {
                    C2528l.m13483c("TTBaseActivity", "onResume set mCalled fail", e3);
                    return;
                }
            }
        }
        super.onResume();
    }
}
