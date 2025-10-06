package com.mbridge.msdk.dycreator.binding;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBApkInfoView;
import com.mbridge.msdk.dycreator.baseview.MBFeedBack;
import com.mbridge.msdk.dycreator.baseview.MBLogoTextView;
import com.mbridge.msdk.dycreator.baseview.MBSplashClickView;
import com.mbridge.msdk.dycreator.baseview.MBSplashImageBgView;
import com.mbridge.msdk.dycreator.baseview.MBSplashPortView;
import com.mbridge.msdk.dycreator.baseview.MBSplashShakeView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p322d.C7441a;
import com.mbridge.msdk.dycreator.p323e.C7445d;
import com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a;
import com.mbridge.msdk.dycreator.p326g.C7453c;
import com.mbridge.msdk.dycreator.p326g.C7454d;
import com.mbridge.msdk.dycreator.p326g.C7456f;
import com.mbridge.msdk.dycreator.p326g.C7458h;
import com.mbridge.msdk.dycreator.p326g.InterfaceC7452b;
import com.mbridge.msdk.dycreator.p326g.InterfaceC7455e;
import com.mbridge.msdk.dycreator.p326g.InterfaceC7457g;
import com.mbridge.msdk.dycreator.p326g.InterfaceC7459i;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.C7751z;
import com.mbridge.msdk.shake.AbstractC8113b;
import com.mbridge.msdk.shake.C8112a;

/* compiled from: MBDataBinding.java */
/* renamed from: com.mbridge.msdk.dycreator.binding.b */
/* loaded from: classes3.dex */
public final class C7435b {

    /* renamed from: a */
    private static volatile C7435b f19685a;

    /* renamed from: b */
    private C7454d f19686b = (C7454d) C7441a.m24751a().m24752a(C7441a.a.VIEW_OBSERVER);

    /* renamed from: c */
    private C7453c f19687c = (C7453c) C7441a.m24751a().m24752a(C7441a.a.CLICK_OBSERVER);

    /* renamed from: d */
    private C7456f f19688d = (C7456f) C7441a.m24751a().m24752a(C7441a.a.EFFECT_OBSERVER);

    /* renamed from: e */
    private C7458h f19689e = (C7458h) C7441a.m24751a().m24752a(C7441a.a.REPORT_OBSERVER);

    /* renamed from: f */
    private BaseViewModel f19690f;

    /* renamed from: g */
    private AbstractC8113b f19691g;

    private C7435b() {
    }

    /* renamed from: a */
    public static C7435b m24713a() {
        if (f19685a == null) {
            synchronized (C7435b.class) {
                if (f19685a == null) {
                    f19685a = new C7435b();
                }
            }
        }
        return f19685a;
    }

    /* renamed from: a */
    public final void m24720a(final View view) {
        InterfaceC7457g interfaceC7457g = new InterfaceC7457g() { // from class: com.mbridge.msdk.dycreator.binding.b.1
            @Override // com.mbridge.msdk.dycreator.p326g.InterfaceC7457g
            /* renamed from: a */
            public final void mo24726a(Object obj) {
                try {
                    KeyEvent.Callback callback = view;
                    if (callback instanceof InterBase) {
                        C7435b.m24717a(C7435b.this, (InterBase) callback, obj);
                    }
                } catch (Exception e2) {
                    C7712aa.m26198d("MBDataBinding", e2.getMessage());
                }
            }
        };
        int id = view.getId();
        C7458h c7458h = this.f19689e;
        if (c7458h != null) {
            c7458h.m24770a(interfaceC7457g, id);
        }
    }

    /* renamed from: b */
    public final void m24723b(final View view) {
        InterfaceC7455e interfaceC7455e = new InterfaceC7455e() { // from class: com.mbridge.msdk.dycreator.binding.b.2
            @Override // com.mbridge.msdk.dycreator.p326g.InterfaceC7455e
            /* renamed from: a */
            public final void mo24727a(Object obj) {
                try {
                    KeyEvent.Callback callback = view;
                    if (callback instanceof InterBase) {
                        C7435b.m24718b(C7435b.this, (InterBase) callback, obj);
                    }
                } catch (Exception e2) {
                    C7712aa.m26198d("MBDataBinding", e2.getMessage());
                }
            }
        };
        int id = view.getId();
        C7456f c7456f = this.f19688d;
        if (c7456f != null) {
            c7456f.m24770a(interfaceC7455e, id);
        }
    }

    /* renamed from: c */
    public final void m24724c(final View view) {
        InterfaceC7459i interfaceC7459i = new InterfaceC7459i() { // from class: com.mbridge.msdk.dycreator.binding.b.3
            @Override // com.mbridge.msdk.dycreator.p326g.InterfaceC7459i
            /* renamed from: a */
            public final void mo24728a(Object obj) {
                try {
                    KeyEvent.Callback callback = view;
                    if (callback instanceof InterBase) {
                        C7435b.m24719c(C7435b.this, (InterBase) callback, obj);
                    }
                } catch (Exception e2) {
                    C7712aa.m26198d("MBDataBinding", e2.getMessage());
                }
            }
        };
        int id = view.getId();
        C7454d c7454d = this.f19686b;
        if (c7454d != null) {
            c7454d.m24770a(interfaceC7459i, id);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final void m24725d(final View view) {
        if (view != 0) {
            try {
                if (view instanceof InterBase) {
                    String actionDes = ((InterBase) view).getActionDes();
                    if (!TextUtils.isEmpty(actionDes)) {
                        if (actionDes.startsWith(CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                            InterfaceC7452b interfaceC7452b = new InterfaceC7452b() { // from class: com.mbridge.msdk.dycreator.binding.b.4
                                @Override // com.mbridge.msdk.dycreator.p326g.InterfaceC7452b
                                /* renamed from: a */
                                public final void mo24729a(Object obj) {
                                    if (obj == null) {
                                        return;
                                    }
                                    try {
                                        if (C7445d.m24762a(view, (InterfaceC7450a) obj)) {
                                            C7435b.m24716a(C7435b.this, view, obj);
                                        }
                                    } catch (Exception e2) {
                                        C7712aa.m26198d("MBDataBinding", e2.getMessage());
                                    }
                                }
                            };
                            int id = view.getId();
                            C7453c c7453c = this.f19687c;
                            if (c7453c != null) {
                                c7453c.m24770a(interfaceC7452b, id);
                            }
                        } else if (!actionDes.equals("move") && !actionDes.equals("long_click")) {
                            actionDes.equals("wobble");
                        }
                    }
                }
            } catch (Exception e2) {
                C7712aa.m26198d("MBDataBinding", e2.getMessage());
            }
        }
    }

    /* renamed from: b */
    public final synchronized void m24722b() {
        C7453c c7453c = this.f19687c;
        if (c7453c != null) {
            c7453c.m24769a();
        }
        C7454d c7454d = this.f19686b;
        if (c7454d != null) {
            c7454d.m24769a();
        }
        C7456f c7456f = this.f19688d;
        if (c7456f != null) {
            c7456f.m24769a();
        }
        if (this.f19690f != null) {
            this.f19690f = null;
        }
        if (this.f19691g != null) {
            this.f19691g = null;
        }
        if (f19685a != null) {
            f19685a = null;
        }
    }

    /* renamed from: a */
    public final void m24721a(BaseViewModel baseViewModel) {
        this.f19690f = baseViewModel;
        if (baseViewModel != null) {
            baseViewModel.setClickSubject(this.f19687c);
            this.f19690f.setConcreteSubject(this.f19686b);
            this.f19690f.setEffectSubject(this.f19688d);
            this.f19690f.setReportSubject(this.f19689e);
        }
    }

    /* renamed from: a */
    private AbstractC8113b m24714a(final View view, final MBSplashData mBSplashData) {
        if (mBSplashData != null) {
            try {
                DyOption dyOption = mBSplashData.getDyOption();
                if (dyOption != null && dyOption.isShakeVisible() && this.f19691g == null) {
                    this.f19691g = new AbstractC8113b(dyOption.getShakeStrenght(), dyOption.getShakeTime() * 1000) { // from class: com.mbridge.msdk.dycreator.binding.b.7
                        @Override // com.mbridge.msdk.shake.AbstractC8113b
                        /* renamed from: a */
                        public final void mo24730a() {
                            View view2 = view;
                            if (view2 != null) {
                                try {
                                    if (view2.getGlobalVisibleRect(new Rect())) {
                                        SplashResData splashResData = new SplashResData();
                                        mBSplashData.setClickType(4);
                                        splashResData.setBaseViewData(mBSplashData);
                                        splashResData.seteAction(EAction.DOWNLOAD);
                                        EventBus.getDefault().post(splashResData);
                                        C8112a.m27553a().m27555b(C7435b.this.f19691g);
                                    }
                                } catch (Exception e2) {
                                    C7712aa.m26198d("MBDataBinding", e2.getMessage());
                                }
                            }
                        }
                    };
                }
            } catch (Exception e2) {
                C7712aa.m26198d("MBDataBinding", e2.getMessage());
            }
        }
        return this.f19691g;
    }

    /* renamed from: a */
    static /* synthetic */ void m24717a(C7435b c7435b, InterBase interBase, Object obj) {
        if (interBase == null || obj == null) {
            return;
        }
        String reportDes = interBase.getReportDes();
        if (TextUtils.isEmpty(reportDes)) {
            return;
        }
        try {
            if (!(obj instanceof InterfaceC7450a) || ((InterfaceC7450a) obj).getBindData() == null) {
                return;
            }
            interBase.setDynamicReport(reportDes, ((InterfaceC7450a) obj).getBindData());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    static /* synthetic */ void m24718b(C7435b c7435b, InterBase interBase, Object obj) {
        int i2;
        final boolean z;
        if (interBase == 0 || obj == null) {
            return;
        }
        String effectDes = interBase.getEffectDes();
        if (TextUtils.isEmpty(effectDes)) {
            return;
        }
        try {
            if (interBase instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) interBase;
                InterfaceC7450a interfaceC7450a = (InterfaceC7450a) obj;
                if (effectDes == null || !(effectDes instanceof String)) {
                    return;
                }
                if (effectDes.equals("wobble") && (viewGroup instanceof MBSplashShakeView)) {
                    if (interfaceC7450a.getEffectData().isShakeVisible()) {
                        if (c7435b.f19691g != null) {
                            C8112a.m27553a().m27555b(c7435b.f19691g);
                        }
                        C8112a.m27553a().m27554a(c7435b.m24714a(viewGroup, (MBSplashData) interfaceC7450a));
                    } else if (c7435b.f19691g != null) {
                        C8112a.m27553a().m27555b(c7435b.f19691g);
                    }
                }
                if (effectDes.equals("visible") && (viewGroup instanceof MBApkInfoView)) {
                    if (interfaceC7450a.getEffectData().isApkInfoVisible()) {
                        if ((interfaceC7450a instanceof MBSplashData) && !TextUtils.isEmpty(((MBSplashData) interfaceC7450a).getAppInfo())) {
                            viewGroup.setVisibility(0);
                        } else {
                            viewGroup.setVisibility(4);
                        }
                    } else {
                        viewGroup.setVisibility(8);
                    }
                }
                effectDes.equals("anim");
                return;
            }
            if (interBase instanceof View) {
                final View view = (View) interBase;
                if (effectDes == null || !(effectDes instanceof String)) {
                    return;
                }
                InterfaceC7450a interfaceC7450a2 = (InterfaceC7450a) obj;
                if (effectDes.equals("countdown") && view != null && (view instanceof TextView) && interfaceC7450a2 != null) {
                    final String str = (String) ((TextView) view).getText();
                    final String m26435g = C7748w.m26435g(view.getContext());
                    DyOption effectData = interfaceC7450a2.getEffectData();
                    if (effectData != null) {
                        boolean isCanSkip = effectData.isCanSkip();
                        i2 = effectData.getCountDownTime();
                        z = isCanSkip;
                    } else {
                        i2 = 5;
                        z = false;
                    }
                    ((TextView) view).setText(C7445d.m24760a(z, i2, str, m26435g));
                    ((InterfaceC7450a) obj).getEffectData().setDyCountDownListenerWrapper(new DyCountDownListenerWrapper() { // from class: com.mbridge.msdk.dycreator.binding.b.5
                        @Override // com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper
                        public final void getCountDownValue(int i3) {
                            if (i3 == 0) {
                                SplashResData splashResData = new SplashResData();
                                splashResData.seteAction(EAction.CLOSE);
                                EventBus.getDefault().post(splashResData);
                            } else {
                                ((TextView) view).setText(C7445d.m24760a(z, i3, str, m26435g));
                            }
                        }
                    });
                }
                effectDes.equals("anim");
                if (effectDes.equals("visible")) {
                    if (view instanceof MBFeedBack) {
                        if (C7532b.m25161a().m25179b()) {
                            view.setVisibility(0);
                        } else {
                            view.setVisibility(8);
                        }
                    }
                    if (!(view instanceof MBLogoTextView) || interfaceC7450a2 == null || interfaceC7450a2.getEffectData() == null || interfaceC7450a2.getEffectData().isLogoVisible()) {
                        return;
                    }
                    ((MBLogoTextView) view).setCompoundDrawables(null, null, null, null);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    static /* synthetic */ void m24719c(C7435b c7435b, InterBase interBase, Object obj) {
        if (interBase == 0 || obj == null) {
            return;
        }
        String bindDataDes = interBase.getBindDataDes();
        if (TextUtils.isEmpty(bindDataDes)) {
            return;
        }
        try {
            Object m24759a = C7445d.m24759a(obj, bindDataDes);
            if (m24759a == null) {
                return;
            }
            if (interBase instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) interBase;
                InterfaceC7450a interfaceC7450a = (InterfaceC7450a) obj;
                if (viewGroup != null) {
                    if (viewGroup instanceof MBSplashClickView) {
                        if (interfaceC7450a != null && interfaceC7450a.getEffectData() != null && interfaceC7450a.getEffectData().isClickButtonVisible() && !interfaceC7450a.getEffectData().isShakeVisible()) {
                            if (m24759a != null && !TextUtils.isEmpty(m24759a.toString())) {
                                viewGroup.setVisibility(0);
                                ((MBSplashClickView) viewGroup).initView(m24759a.toString());
                            }
                        }
                        viewGroup.setVisibility(8);
                    }
                    if (viewGroup instanceof MBSplashShakeView) {
                        if (interfaceC7450a != null && interfaceC7450a.getEffectData() != null && interfaceC7450a.getEffectData().isShakeVisible()) {
                            if (m24759a == null || TextUtils.isEmpty(m24759a.toString())) {
                                return;
                            }
                            viewGroup.setVisibility(0);
                            ((MBSplashShakeView) viewGroup).initView(m24759a.toString());
                            return;
                        }
                        viewGroup.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (interBase instanceof View) {
                final View view = (View) interBase;
                final InterfaceC7450a interfaceC7450a2 = (InterfaceC7450a) obj;
                if (view == null || m24759a == null) {
                    return;
                }
                try {
                    if (view instanceof TextView) {
                        try {
                            ((TextView) view).setText(String.valueOf(m24759a).replace("\\n", "\n"));
                            return;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                    if (!(view instanceof ImageView) || m24759a == null) {
                        return;
                    }
                    if (m24759a instanceof Integer) {
                        ((ImageView) view).setImageResource(((Integer) m24759a).intValue());
                    }
                    if (m24759a instanceof String) {
                        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(m24759a.toString(), new InterfaceC7618c() { // from class: com.mbridge.msdk.dycreator.binding.b.6
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                            public final void onSuccessLoad(Bitmap bitmap, String str) {
                                int orientation;
                                if (bitmap != null) {
                                    try {
                                        if (!bitmap.isRecycled()) {
                                            boolean z = bitmap.getWidth() > bitmap.getHeight();
                                            if (interfaceC7450a2.getEffectData().getOrientation() == 1) {
                                                orientation = view.getResources().getConfiguration().orientation;
                                            } else {
                                                orientation = interfaceC7450a2.getEffectData().getOrientation();
                                            }
                                            if (orientation == 1) {
                                                if (z) {
                                                    View view2 = view;
                                                    if (view2 instanceof MBSplashPortView) {
                                                        if (view2.getParent() != null) {
                                                            ((ViewGroup) view.getParent()).setVisibility(8);
                                                            return;
                                                        }
                                                        return;
                                                    } else if (view2 instanceof MBSplashImageBgView) {
                                                        view2.setVisibility(0);
                                                        Bitmap m26492a = C7751z.m26492a(bitmap);
                                                        ((MBSplashImageBgView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
                                                        ((MBSplashImageBgView) view).setImageBitmap(m26492a);
                                                        return;
                                                    }
                                                } else {
                                                    View view3 = view;
                                                    if (view3 instanceof MBSplashPortView) {
                                                        view3.setVisibility(0);
                                                        ((MBSplashPortView) view).setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                        ((MBSplashPortView) view).setImageBitmap(bitmap);
                                                        return;
                                                    } else if (view3 instanceof MBSplashImageBgView) {
                                                        view3.setVisibility(8);
                                                        return;
                                                    } else if (view3 instanceof InterBase) {
                                                        String effectDes = ((InterBase) view3).getEffectDes();
                                                        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                                                        if (viewGroup2 != null) {
                                                            C7445d.m24761a(effectDes, viewGroup2, true);
                                                        }
                                                    }
                                                }
                                            } else if (z) {
                                                View view4 = view;
                                                if (view4 instanceof MBSplashPortView) {
                                                    view4.setVisibility(0);
                                                    ((MBSplashPortView) view).setScaleType(ImageView.ScaleType.FIT_XY);
                                                    ((ImageView) view).setImageBitmap(bitmap);
                                                    return;
                                                } else if (view4 instanceof MBSplashImageBgView) {
                                                    view4.setVisibility(8);
                                                    ((MBSplashImageBgView) view).setImageBitmap(C7751z.m26492a(bitmap));
                                                    return;
                                                } else if (view4 instanceof InterBase) {
                                                    String effectDes2 = ((InterBase) view4).getEffectDes();
                                                    ViewGroup viewGroup3 = (ViewGroup) view.getParent();
                                                    if (viewGroup3 != null) {
                                                        C7445d.m24761a(effectDes2, viewGroup3, true);
                                                    }
                                                }
                                            } else {
                                                View view5 = view;
                                                if (view5 instanceof MBSplashPortView) {
                                                    view5.setVisibility(0);
                                                    ((MBSplashPortView) view).setImageBitmap(bitmap);
                                                    return;
                                                } else {
                                                    if (view5 instanceof MBSplashImageBgView) {
                                                        view5.setVisibility(0);
                                                        Bitmap m26492a2 = C7751z.m26492a(bitmap);
                                                        ((MBSplashImageBgView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
                                                        ((MBSplashImageBgView) view).setImageBitmap(m26492a2);
                                                        return;
                                                    }
                                                    if (view5 instanceof InterBase) {
                                                        String effectDes3 = ((InterBase) view5).getEffectDes();
                                                        ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                                                        if (viewGroup4 != null) {
                                                            C7445d.m24761a(effectDes3, viewGroup4, true);
                                                        }
                                                    }
                                                }
                                            }
                                            ((ImageView) view).setImageBitmap(bitmap);
                                            return;
                                        }
                                    } catch (Exception e3) {
                                        C7712aa.m26198d("MBDataBinding", e3.getMessage());
                                        return;
                                    }
                                }
                                ((ImageView) view).setBackgroundColor(-7829368);
                            }

                            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                            public final void onFailedLoad(String str, String str2) {
                                View view2 = view;
                                if (view2 != null) {
                                    ((ImageView) view2).setBackgroundColor(-7829368);
                                }
                            }
                        });
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m24716a(C7435b c7435b, View view, Object obj) {
        if (view == null || obj == null || !(obj instanceof InterfaceC7450a)) {
            return;
        }
        view.setOnClickListener(new ViewOnClickListenerC7427a((InterfaceC7450a) obj));
    }
}
