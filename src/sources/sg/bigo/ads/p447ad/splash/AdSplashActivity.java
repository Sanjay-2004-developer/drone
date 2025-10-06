package sg.bigo.ads.p447ad.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.InputDeviceCompat;
import com.ironsource.mediationsdk.testSuite.adBridge.C7123b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.SplashAdInteractionListener;
import sg.bigo.ads.common.p470k.C9080a;

/* loaded from: classes4.dex */
public class AdSplashActivity extends Activity {

    /* renamed from: a */
    private static final Map<Integer, C8982b> f25956a = new HashMap();

    /* renamed from: b */
    private C8982b f25957b;

    /* renamed from: c */
    private final AtomicBoolean f25958c = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m29939a(Context context, C8982b c8982b) {
        Intent intent = new Intent(context, (Class<?>) (c8982b.getStyle() == SplashAd.Style.HORIZONTAL ? LandscapeAdSplashActivity.class : AdSplashActivity.class));
        intent.setFlags(268435456);
        int hashCode = c8982b.hashCode();
        intent.putExtra("splash_hash", hashCode);
        f25956a.put(Integer.valueOf(hashCode), c8982b);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (this.f25957b == null || !this.f25958c.compareAndSet(false, true)) {
            return;
        }
        this.f25957b.m29961q();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setFlags(1024, 1024);
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                attributes.flags |= 67108864;
                window.setAttributes(attributes);
            }
        }
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        int intExtra = intent.getIntExtra("splash_hash", -1);
        Map<Integer, C8982b> map = f25956a;
        C8982b c8982b = map.get(Integer.valueOf(intExtra));
        if (c8982b == null) {
            finish();
            return;
        }
        map.remove(Integer.valueOf(intExtra));
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-1);
        setContentView(frameLayout);
        this.f25957b = c8982b;
        c8982b.f25972l.f26012c = new SplashAdInteractionListener() { // from class: sg.bigo.ads.ad.splash.AdSplashActivity.1
            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdClicked() {
                C9080a.m30531a(0, 3, "AdSplashActivity", C7123b.f16626f);
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdClosed() {
                C9080a.m30531a(0, 3, "AdSplashActivity", C7123b.f16627g);
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdError(AdError adError) {
                if (adError == null) {
                    return;
                }
                C9080a.m30531a(0, 3, "AdSplashActivity", "onAdError: " + adError.getCode() + " " + adError.getMessage());
            }

            @Override // sg.bigo.ads.api.SplashAdInteractionListener
            public final void onAdFinished() {
                C9080a.m30531a(0, 3, "AdSplashActivity", "onAdFinished");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdImpression() {
                C9080a.m30531a(0, 3, "AdSplashActivity", "onAdImpression");
            }

            @Override // sg.bigo.ads.api.AdInteractionListener
            public final void onAdOpened() {
                C9080a.m30531a(0, 3, "AdSplashActivity", C7123b.f16623c);
            }

            @Override // sg.bigo.ads.api.SplashAdInteractionListener
            public final void onAdSkipped() {
                C9080a.m30531a(0, 3, "AdSplashActivity", "onAdSkipped");
                AdSplashActivity.this.finish();
            }
        };
        c8982b.m29959a(frameLayout);
        C8982b c8982b2 = this.f25957b;
        if (c8982b2 == null || c8982b2.f25972l == null) {
            return;
        }
        c8982b2.f25972l.onAdOpened();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f25957b != null && this.f25958c.compareAndSet(false, true)) {
            this.f25957b.m29961q();
        }
        C8982b c8982b = this.f25957b;
        if (c8982b != null) {
            c8982b.destroy();
            this.f25957b = null;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            return super.onKeyDown(i2, keyEvent);
        }
        C8982b c8982b = this.f25957b;
        if (c8982b == null || !c8982b.isSkippable()) {
            return true;
        }
        this.f25957b.m29960a(false);
        return true;
    }

    @Override // android.app.Activity
    protected void onResume() {
        View decorView;
        super.onResume();
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
    }
}
