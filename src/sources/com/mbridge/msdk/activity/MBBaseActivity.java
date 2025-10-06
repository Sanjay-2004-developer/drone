package com.mbridge.msdk.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.OrientationEventListener;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.view.InputDeviceCompat;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import org.objectweb.asm.Opcodes;

/* loaded from: classes3.dex */
public abstract class MBBaseActivity extends Activity {

    /* renamed from: a */
    private OrientationEventListener f18662a;

    /* renamed from: b */
    private Display f18663b;

    /* renamed from: c */
    private int f18664c = -1;

    public abstract void setTopControllerPadding(int i2, int i3, int i4, int i5, int i6);

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            getWindow().addFlags(512);
            m23986b();
            m23982a();
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(attributes);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MBBaseActivity", e2.getMessage());
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (C7532b.f20158c) {
            return;
        }
        getNotchParams();
        m23986b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m23986b();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        OrientationEventListener orientationEventListener = this.f18662a;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.f18662a = null;
        }
    }

    public void getNotchParams() {
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.mbridge.msdk.activity.MBBaseActivity.1
            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                int i3;
                int i4;
                DisplayCutout displayCutout;
                try {
                    if (Build.VERSION.SDK_INT >= 23) {
                        WindowInsets rootWindowInsets = MBBaseActivity.this.getWindow().getDecorView().getRootWindowInsets();
                        int i5 = -1;
                        int i6 = 0;
                        if (rootWindowInsets == null || Build.VERSION.SDK_INT < 28 || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                        } else {
                            int safeInsetLeft = displayCutout.getSafeInsetLeft();
                            int safeInsetRight = displayCutout.getSafeInsetRight();
                            int safeInsetTop = displayCutout.getSafeInsetTop();
                            int safeInsetBottom = displayCutout.getSafeInsetBottom();
                            C7712aa.m26198d("MBBaseActivity", "NOTCH Left:" + safeInsetLeft + " Right:" + safeInsetRight + " Top:" + safeInsetTop + " Bottom:" + safeInsetBottom);
                            int rotation = MBBaseActivity.this.f18663b != null ? MBBaseActivity.this.f18663b.getRotation() : MBBaseActivity.this.m23982a();
                            if (MBBaseActivity.this.f18664c == -1) {
                                MBBaseActivity.this.f18664c = rotation == 0 ? 3 : rotation == 1 ? 1 : rotation == 2 ? 4 : rotation == 3 ? 2 : -1;
                                C7712aa.m26198d("MBBaseActivity", MBBaseActivity.this.f18664c + "");
                            }
                            if (rotation != 0) {
                                if (rotation == 1) {
                                    i5 = 90;
                                } else if (rotation == 2) {
                                    i5 = Opcodes.GETFIELD;
                                } else if (rotation == 3) {
                                    i5 = VerticalSeekBar.ROTATION_ANGLE_CW_270;
                                }
                                i6 = safeInsetLeft;
                                i2 = safeInsetRight;
                                i3 = safeInsetTop;
                            } else {
                                i6 = safeInsetLeft;
                                i2 = safeInsetRight;
                                i3 = safeInsetTop;
                                i5 = 0;
                            }
                            i4 = safeInsetBottom;
                        }
                        MBBaseActivity.this.setTopControllerPadding(i5, i6, i2, i3, i4);
                        if (MBBaseActivity.this.f18662a == null) {
                            MBBaseActivity.m23989e(MBBaseActivity.this);
                        }
                    }
                } catch (Exception e2) {
                    C7712aa.m26198d("MBBaseActivity", e2.getMessage());
                }
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m23982a() {
        if (this.f18663b == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f18663b = getDisplay();
            } else {
                this.f18663b = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            }
        }
        Display display = this.f18663b;
        if (display != null) {
            return display.getRotation();
        }
        return -1;
    }

    /* renamed from: b */
    private void m23986b() {
        try {
            getWindow().addFlags(67108864);
            getWindow().getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
        } catch (Throwable th) {
            C7712aa.m26198d("MBBaseActivity", th.getMessage());
        }
    }

    /* renamed from: e */
    static /* synthetic */ void m23989e(MBBaseActivity mBBaseActivity) {
        OrientationEventListener orientationEventListener = new OrientationEventListener(mBBaseActivity, 1) { // from class: com.mbridge.msdk.activity.MBBaseActivity.2
            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i2) {
                int rotation = MBBaseActivity.this.f18663b != null ? MBBaseActivity.this.f18663b.getRotation() : 0;
                if (rotation != 1 || MBBaseActivity.this.f18664c == 1) {
                    if (rotation != 3 || MBBaseActivity.this.f18664c == 2) {
                        if (rotation != 0 || MBBaseActivity.this.f18664c == 3) {
                            if (rotation != 2 || MBBaseActivity.this.f18664c == 4) {
                                return;
                            }
                            MBBaseActivity.this.f18664c = 4;
                            MBBaseActivity.this.getNotchParams();
                            C7712aa.m26198d("MBBaseActivity", "Orientation Bottom");
                            return;
                        }
                        MBBaseActivity.this.f18664c = 3;
                        MBBaseActivity.this.getNotchParams();
                        C7712aa.m26198d("MBBaseActivity", "Orientation Top");
                        return;
                    }
                    MBBaseActivity.this.f18664c = 2;
                    MBBaseActivity.this.getNotchParams();
                    C7712aa.m26198d("MBBaseActivity", "Orientation Right");
                    return;
                }
                MBBaseActivity.this.f18664c = 1;
                MBBaseActivity.this.getNotchParams();
                C7712aa.m26198d("MBBaseActivity", "Orientation Left");
            }
        };
        mBBaseActivity.f18662a = orientationEventListener;
        if (orientationEventListener.canDetectOrientation()) {
            mBBaseActivity.f18662a.enable();
        } else {
            mBBaseActivity.f18662a.disable();
            mBBaseActivity.f18662a = null;
        }
    }
}
