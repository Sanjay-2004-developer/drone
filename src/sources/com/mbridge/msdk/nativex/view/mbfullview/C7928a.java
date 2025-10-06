package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.core.view.InputDeviceCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.nativex.view.mbfullview.BaseView;
import java.lang.ref.WeakReference;

/* compiled from: FullViewManager.java */
/* renamed from: com.mbridge.msdk.nativex.view.mbfullview.a */
/* loaded from: classes3.dex */
public class C7928a {

    /* renamed from: b */
    private static volatile C7928a f22126b;

    /* renamed from: a */
    private WeakReference<Context> f22127a;

    private C7928a(Context context) {
        this.f22127a = new WeakReference<>(context);
    }

    /* renamed from: a */
    public static C7928a m27241a(Context context) {
        if (f22126b == null) {
            synchronized (C7928a.class) {
                if (f22126b == null) {
                    f22126b = new C7928a(context);
                }
            }
        }
        return f22126b;
    }

    /* compiled from: FullViewManager.java */
    /* renamed from: com.mbridge.msdk.nativex.view.mbfullview.a$a */
    private class a implements InterfaceC7618c {

        /* renamed from: b */
        private WeakReference<MBridgeTopFullView> f22133b;

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onFailedLoad(String str, String str2) {
        }

        public a(MBridgeTopFullView mBridgeTopFullView) {
            this.f22133b = new WeakReference<>(mBridgeTopFullView);
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            WeakReference<MBridgeTopFullView> weakReference = this.f22133b;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f22133b.get().getMBridgeFullViewDisplayIcon().setImageBitmap(C7928a.m27240a(C7928a.this, bitmap, 25));
        }
    }

    /* compiled from: FullViewManager.java */
    /* renamed from: com.mbridge.msdk.nativex.view.mbfullview.a$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f22131a;

        static {
            int[] iArr = new int[BaseView.EnumC7927a.values().length];
            f22131a = iArr;
            try {
                iArr[BaseView.EnumC7927a.FULL_TOP_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22131a[BaseView.EnumC7927a.FULL_MIDDLE_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public final void m27244a(BaseView.EnumC7927a enumC7927a, CampaignEx campaignEx, BaseView baseView) {
        int i2 = AnonymousClass2.f22131a[enumC7927a.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            baseView.getMBridgeFullTvInstall().setText(campaignEx.getAdCall());
            return;
        }
        MBridgeTopFullView mBridgeTopFullView = (MBridgeTopFullView) baseView;
        if (mBridgeTopFullView != null) {
            Context context = this.f22127a.get();
            if (context != null) {
                C7617b.m25692a(context).m25705a(campaignEx.getIconUrl(), new a(mBridgeTopFullView));
            }
            mBridgeTopFullView.getMBridgeFullViewDisplayTitle().setText(campaignEx.getAppName());
            mBridgeTopFullView.getMBridgeFullViewDisplayDscription().setText(campaignEx.getAppDesc());
            mBridgeTopFullView.getMBridgeFullTvInstall().setText(campaignEx.getAdCall());
            mBridgeTopFullView.getStarLevelLayoutView().setRating((int) campaignEx.getRating());
        }
    }

    /* renamed from: a */
    public final void m27246a(boolean z, BaseView baseView, int i2) {
        RelativeLayout.LayoutParams layoutParams;
        Context context = this.f22127a.get();
        if (context != null) {
            if (z) {
                layoutParams = new RelativeLayout.LayoutParams((int) (m27239a(z) / 3.0f), C7717af.m26267b(context, 45.0f));
                layoutParams.addRule(11);
                layoutParams.addRule(12);
                layoutParams.bottomMargin = C7717af.m26267b(context, 10.0f);
                layoutParams.rightMargin = C7717af.m26360a(context) && i2 == 0 ? C7717af.m26306l(context) + C7717af.m26267b(context, 8.0f) : C7717af.m26267b(context, 8.0f);
            } else {
                layoutParams = new RelativeLayout.LayoutParams(-1, C7717af.m26267b(context, 45.0f));
                layoutParams.addRule(12);
            }
            baseView.getmAnimationContent().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    private float m27239a(boolean z) {
        try {
            Context context = this.f22127a.get();
            if (context == null) {
                return 0.0f;
            }
            float m26302j = C7717af.m26302j(context);
            return z ? m26302j + C7717af.m26306l(context) : m26302j;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    /* renamed from: a */
    public final void m27247a(final boolean z, boolean z2, final BaseView baseView) {
        int parseColor = Color.parseColor("#ff264870");
        baseView.getmAnimationPlayer().setBackgroundColor(parseColor);
        Context context = this.f22127a.get();
        if (!z) {
            if (baseView.style != BaseView.EnumC7927a.FULL_MIDDLE_VIEW) {
                if (context != null) {
                    baseView.getmAnimationContent().setBackgroundResource(C7745t.m26412a(context, "mbridge_nativex_cta_por_pre", "drawable"));
                    baseView.getmAnimationPlayer().setBackgroundResource(C7745t.m26412a(context, "mbridge_nativex_cta_por_pre", "drawable"));
                    return;
                }
                return;
            }
        } else {
            if (baseView.style == BaseView.EnumC7927a.FULL_TOP_VIEW && context != null) {
                baseView.getmAnimationContent().setBackgroundResource(C7745t.m26412a(context, "mbridge_nativex_fullview_background", "drawable"));
                baseView.getmAnimationPlayer().setBackgroundColor(parseColor);
            }
            if (z2) {
                baseView.getmAnimationPlayer().getBackground().setAlpha(80);
            } else {
                baseView.getmAnimationPlayer().setBackgroundColor(Color.parseColor("#ff4c8fdf"));
                baseView.getmAnimationPlayer().getBackground().setAlpha(200);
            }
        }
        if (z2) {
            new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.nativex.view.mbfullview.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    baseView.getmAnimationPlayer().setBackgroundColor(Color.parseColor("#ff4c8fdf"));
                    baseView.getmAnimationPlayer().getBackground().setAlpha(z ? 200 : 255);
                    C7928a.m27242a(C7928a.this, baseView.getmAnimationPlayer());
                }
            }, 1000L);
        }
    }

    /* renamed from: a */
    public final void m27243a(View view, BaseView baseView) {
        if (view == null || baseView == null) {
            return;
        }
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        baseView.f22118i.addView(view);
    }

    /* renamed from: a */
    public final void m27245a(BaseView baseView, boolean z) {
        if (baseView != null) {
            baseView.setSystemUiVisibility(z ? 0 : InputDeviceCompat.SOURCE_TOUCHSCREEN);
        }
    }

    /* renamed from: a */
    static /* synthetic */ Bitmap m27240a(C7928a c7928a, Bitmap bitmap, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        bitmap.getWidth();
        float f2 = i2;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    /* renamed from: a */
    static /* synthetic */ void m27242a(C7928a c7928a, View view) {
        if (view == null) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.2f, 1.0f);
        alphaAnimation.setDuration(800L);
        alphaAnimation.setInterpolator(new LinearInterpolator());
        alphaAnimation.setRepeatCount(2);
        alphaAnimation.setRepeatMode(1);
        view.startAnimation(alphaAnimation);
    }
}
