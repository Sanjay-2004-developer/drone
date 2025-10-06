package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;

/* compiled from: AdmobOverlayHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.c */
/* loaded from: classes2.dex */
public class C3168c {
    /* renamed from: a */
    public static void m18411a(ViewGroup viewGroup, AbstractC2944q abstractC2944q) {
        if (viewGroup == null || abstractC2944q == null || TextUtils.isEmpty(abstractC2944q.mo16350bq())) {
            return;
        }
        try {
            if (viewGroup.getTag(C3174i.f13185bu) != null) {
                return;
            }
            viewGroup.setTag(C3174i.f13185bu, Integer.valueOf(C3174i.f13185bu));
            Drawable m18409a = m18409a(viewGroup.getResources(), abstractC2944q);
            if (m18409a == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                viewGroup.setForeground(m18409a);
            } else {
                viewGroup.getOverlay().add(m18409a);
                viewGroup.addOnLayoutChangeListener(new a(m18409a));
            }
        } catch (Throwable th) {
            C2528l.m13490e("add overlay fail", th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m18410a(Activity activity, AbstractC2944q abstractC2944q) {
        if (activity == null || abstractC2944q == null || TextUtils.isEmpty(abstractC2944q.mo16350bq())) {
            return;
        }
        try {
            if (activity.getWindow().getDecorView().getTag(C3174i.f13185bu) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(C3174i.f13185bu, Integer.valueOf(C3174i.f13185bu));
            Drawable m18409a = m18409a(activity.getResources(), abstractC2944q);
            if (m18409a == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                activity.getWindow().getDecorView().setForeground(m18409a);
            } else {
                activity.getWindow().getDecorView().getOverlay().add(m18409a);
                activity.getWindow().getDecorView().addOnLayoutChangeListener(new a(m18409a));
            }
        } catch (Throwable th) {
            C2528l.m13490e("add overlay fail", th.getMessage());
        }
    }

    /* renamed from: a */
    private static Drawable m18409a(Resources resources, AbstractC2944q abstractC2944q) {
        try {
            String mo16350bq = abstractC2944q.mo16350bq();
            if (TextUtils.isEmpty(mo16350bq)) {
                return null;
            }
            byte[] decode = Base64.decode(mo16350bq, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(decode, 0, decode.length));
            bitmapDrawable.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* compiled from: AdmobOverlayHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.c$a */
    private static class a implements View.OnLayoutChangeListener {

        /* renamed from: a */
        private final Drawable f13075a;

        /* renamed from: b */
        private int f13076b;

        /* renamed from: c */
        private int f13077c;

        public a(Drawable drawable) {
            this.f13075a = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            int i10 = i4 - i2;
            int i11 = i5 - i3;
            if (i10 == this.f13076b && i11 == this.f13077c) {
                return;
            }
            this.f13076b = i10;
            this.f13077c = i11;
            this.f13075a.setBounds(0, 0, i10, i11);
        }
    }
}
